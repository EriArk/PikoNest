package art.pikoos.runtimelab;

import android.app.Activity;
import android.content.*;
import android.os.Bundle;
import art.pikoos.lab.core.PendingFrontendGame;
import art.pikoos.lab.core.CartridgeFormat;
import android.util.Log;
import android.view.*;
import art.pikoos.lab.core.WorkshopSession.Action;

/** Isolated external-play task. Does not instantiate projects, editor or their journals. */
public final class LaunchActivity extends Activity {
    private ExternalPicoBackend backend;private ControllerInput input;private LaunchView view;
    private boolean dispatched,left,busy;private volatile int generation;
    private SharedPreferences state;
    private static final int SETUP = 2;
    private String setupTicket;
    private boolean setupCompleted, cancelOnResume;
    private boolean history(Intent intent){
        return (intent.getFlags() & Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY) != 0;
    }
    @Override public void onCreate(Bundle saved){
        super.onCreate(saved);if(BackupRecovery.guard(this))return;state=getSharedPreferences("external-launch",0);backend=new ExternalPicoBackend(this);
        view=new LaunchView(this,this::action,getSharedPreferences("library-ui",0).getBoolean("swapAB",false));
        input=new ControllerInput(this::action,()->getSharedPreferences("library-ui",0).getBoolean("swapAB",false));
        setContentView(view);immersive();
        if(state.getBoolean("dispatched",false) && backend.isReturn(getIntent())){dispatched=true;left=true;return;}
        boolean previouslyDispatched = state.getBoolean("dispatched",false);
        reconcileEnded();
        if(previouslyDispatched && !state.getBoolean("dispatched",false) && saved!=null){
            finish();return;
        }
        if(saved!=null&&saved.getBoolean("dispatched")){dispatched=true;left=true;}
        else if(state.getBoolean("dispatched",false)){
            dispatched=true;left=true;
            view.busy=false;view.active=true;view.message="Предыдущая игра уже передана PICO-8. Можно вернуться к ней.";view.invalidate();
        }else if(saved!=null && saved.getString("setupTicket")!=null){
            setupTicket=saved.getString("setupTicket");
            setupCompleted=saved.getBoolean("setupCompleted");
        }else if(history(getIntent())){finish();}
        else{PendingFrontendGame.discard(getNoBackupFilesDir());read(getIntent());}
    }
    @Override protected void onNewIntent(Intent next){
        super.onNewIntent(next);
        if(backend==null || isFinishing())return;
        if(state.getBoolean("dispatched",false) && backend.isReturn(next)){dispatched=true;left=true;return;}
        reconcileEnded();
        // A second request must never replace the snapshot underneath a live game.
        if(dispatched||state.getBoolean("dispatched",false)){
            generation++;busy=false;view.busy=false;left=false;dispatched=true;
            showSession();
            if(backend.sessionPhase()==art.pikoos.lab.core.RuntimeSession.Phase.RUNNING){
                try{backend.resume();}catch(Exception e){failed(e);}
            }
            return;
        }
        if(history(next))return;
        cancelOnResume=false;clearSetup();setIntent(next);read(next);
    }
    private void reconcileEnded(){
        // A completed background session may not have delivered a foreground return.
        if(state.getBoolean("dispatched",false)&&(!backend.hasSession() || backend.sessionEnded())){
            state.edit().putBoolean("dispatched",false).commit();dispatched=false;left=false;
        }
    }
    private void showSession(){
        view.busy=false;
        view.active=true;
        view.recovery=backend.sessionPhase()==art.pikoos.lab.core.RuntimeSession.Phase.UNKNOWN;
        view.message="A game session is already open.";
        view.invalidate();
    }
    private void clearSetup(){
        setupTicket=null;setupCompleted=false;
        PendingFrontendGame.discard(getNoBackupFilesDir());
    }
    private void failed(Exception e){
        busy=false;view.busy=false;
        view.message=e.getMessage()==null?"Cannot start PICO-8.":e.getMessage();
        view.invalidate();
    }
    private void dispatch(PendingFrontendGame game)throws Exception{
        backend.checkAvailableForLaunch();
        if(!state.edit().putBoolean("dispatched",true).commit())throw new java.io.IOException("Cannot record launch.");
        try{
            backend.launchPrepared(game);
            dispatched=true;left=false;view.busy=true;view.invalidate();
        }catch(Exception e){
            state.edit().putBoolean("dispatched",false).commit();throw e;
        }
    }
    private void read(Intent request){
        busy=true;view.busy=true;view.active=false;view.message="Открываем картридж…";view.invalidate();
        final int attempt=++generation;
        new Thread(()->{
            ExternalCartSource source=null;String error=null;
            try{source=new ExternalCartSource(getApplicationContext(),request,()->attempt!=generation);}
            catch(java.util.concurrent.CancellationException e){return;}
            catch(SecurityException e){error="Нет доступа к игре. Выбери этот файл ещё раз.";}
            catch(IllegalArgumentException e){error=e.getMessage();}
            catch(Exception e){error="Не удалось прочитать игру. Проверь накопитель или выбери файл ещё раз.";}
            final ExternalCartSource cart=source;final String failure=error;
            runOnUiThread(()->{
                if(isDestroyed()||isFinishing()||attempt!=generation)return;
                busy=false;view.busy=false;
                if(failure!=null){view.message=failure;view.invalidate();return;}
                try{
                    backend.checkAvailableForLaunch();
                    PendingFrontendGame game = cart.files!=null
                            ? new PendingFrontendGame(PendingFrontendGame.Kind.FILE_SET, cart.files.transport())
                            : new PendingFrontendGame(cart.format==CartridgeFormat.P8_PNG
                                    ? PendingFrontendGame.Kind.PNG : PendingFrontendGame.Kind.TEXT, cart.bytes);
                    if(RuntimeInstallation.integrated(this) && !RuntimeInstallation.ready(this)){
                        setupTicket=game.save(getNoBackupFilesDir());
                        startActivityForResult(new Intent(this,RuntimeSetupActivity.class)
                                .putExtra("continueExternalGame",setupTicket),SETUP);
                    }else dispatch(game);
                }catch(Exception e){clearSetup();failed(e);}
            });
        },"pikoos-external-read").start();
    }
    private void action(Action a){
        if(a==Action.CANCEL){generation++;clearSetup();finish();return;}
        if(busy)return;
        if(a==Action.CONTEXT && view.recovery){
            try{
                if(backend.recoverSession()){reconcileEnded();finish();}
                else failed(new Exception("The runtime still reports an active or unknown session."));
            }catch(Exception e){failed(e);}
            return;
        }
        if(a==Action.CONFIRM){
            if(view.active){
                try{backend.resume();dispatched=true;left=false;}catch(Exception e){view.message="PICO-8 недоступен. Вернись в лаунчер.";view.invalidate();}
            }else{
                Intent pick=new Intent(Intent.ACTION_OPEN_DOCUMENT).setType("*/*").addCategory(Intent.CATEGORY_OPENABLE);
                pick.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                startActivityForResult(pick,1);
            }
        }else if(a==Action.TEST&&!view.active){read(getIntent());}
        else if(a==Action.CONTEXT&&!view.active){startActivity(new Intent(this,MainActivity.class));finish();}
    }
    @Override protected void onActivityResult(int request,int result,Intent data){
        super.onActivityResult(request,result,data);
        if(request==SETUP && setupTicket!=null){
            if(data!=null && !setupTicket.equals(data.getStringExtra("ticket")))return;
            if(result!=RESULT_OK){clearSetup();cancelOnResume=true;return;}
            setupCompleted=true;
        }
        if(request==1 && result!=RESULT_OK){cancelOnResume=true;return;}
        if(request==1&&result==RESULT_OK&&data!=null&&data.getData()!=null){
            Intent selected=new Intent(Intent.ACTION_VIEW,data.getData());setIntent(selected);read(selected);
        }
    }
    @Override protected void onSaveInstanceState(Bundle out){out.putString("setupTicket",setupTicket);out.putBoolean("setupCompleted",setupCompleted);out.putBoolean("dispatched",dispatched);super.onSaveInstanceState(out);}
    @Override protected void onPause(){
        if(input!=null)input.reset();
        // Leaving during a provider read must not pull the user back into a game later.
        if(busy){generation++;busy=false;view.busy=false;view.message="Запуск отложен. Нажми Start, когда будешь готов играть.";view.invalidate();}
        super.onPause();
    }
    @Override protected void onStop(){super.onStop();if(dispatched)left=true;}
    @Override protected void onResume(){
        super.onResume();if(backend==null)return;immersive();
        if((dispatched||state.getBoolean("dispatched",false))&&left){
            if(backend.hasSession()&&!backend.sessionEnded()){showSession();return;}
            state.edit().putBoolean("dispatched",false).commit();dispatched=false;Log.i("PIKOOS-External","returned_to_caller result=unknown");finish();
        }
    }
    @Override protected void onPostResume(){
        super.onPostResume();
        if(cancelOnResume){finish();return;}
        if(!setupCompleted || setupTicket==null || isFinishing())return;
        String ticket=setupTicket;
        setupCompleted=false;setupTicket=null;
        try{dispatch(PendingFrontendGame.take(getNoBackupFilesDir(),ticket));}
        catch(Exception error){failed(error);}
    }
    @Override protected void onDestroy(){generation++;if(input!=null)input.reset();super.onDestroy();}
    @Override public boolean dispatchKeyEvent(KeyEvent event){return input!=null&&input.key(event)||super.dispatchKeyEvent(event);}
    @Override public boolean onGenericMotionEvent(MotionEvent event){return input!=null&&input.motion(event)||super.onGenericMotionEvent(event);}
    @Override public void onBackPressed(){action(Action.CANCEL);}
    @Override public void onWindowFocusChanged(boolean focus){super.onWindowFocusChanged(focus);if(focus)immersive();else if(input!=null)input.reset();}
    private void immersive(){getWindow().getDecorView().setSystemUiVisibility(5894);}
}
