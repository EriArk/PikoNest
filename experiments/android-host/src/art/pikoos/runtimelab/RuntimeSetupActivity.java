package art.pikoos.runtimelab;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Build;
import android.view.*;
import art.pikoos.lab.core.RuntimeSetup;
import art.pikoos.lab.core.WorkshopSession.Action;

/** Purchased archive preparation, trial launch and runtime-data entry. */
public final class RuntimeSetupActivity extends Activity {
    private static final int PICK=71;
    private RuntimeSetup state;private RuntimeSetupView view;private ControllerInput input;private RuntimeArchiveJob job;
    private boolean resumed;private String probeFailure="";private final android.os.Handler handler=new android.os.Handler();
    private final Runnable monitor=new Runnable(){public void run(){observeProbe();if(resumed&&state.testing)handler.postDelayed(this,700);}};
    private final RuntimeArchiveJob.Listener listener=next->{
        if(isDestroyed()||isFinishing()||next!=job)return;
        if(!next.done){state.begin(next.phase);}
        else if(next.cancelled){state.cancelled();if(externalSetup()){finish();return;}}
        else if(next.result!=null){
            state.complete(next.result.name,next.result.bytes,null);state.prepared=RuntimeInstallation.matchesSaved(this);
            if(!next.recheck&&!next.followup&&resumed&&state.arm64){next.followup=true;prepareArchive();return;}
            if(next.prepare && state.prepared && resumed && externalSetup()){
                setExternalResult(RESULT_OK);
                finish();
                return;
            }
            if(next.prepare&&state.prepared)state.notice="Prepared inside PikoNest / test when you are ready";
            if(next.probe&&!next.dispatched&&resumed)launchPrepared();
        }
        else{
            if(next.recheck)state.verified=next.archiveVerified;state.prepared=RuntimeInstallation.matchesSaved(this);state.complete("",0,next.error);
            if(next.prepare&&next.archiveVerified)state.notice="Archive saved / preparation can be retried";
        }
        if(!probeFailure.isEmpty())state.problem=probeFailure;
        view.invalidate();
    };
    @Override public void onCreate(Bundle saved){
        super.onCreate(saved);if(BackupRecovery.guard(this))return;
        if(externalSetup())setExternalResult(RESULT_CANCELED);
        state=new RuntimeSetup(new RuntimeSetup.Port(){
            public void pick(){
                try{
                    Intent intent=new Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("*/*");
                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    startActivityForResult(intent,PICK);
                }catch(Exception error){state.problem="Cannot open the file picker. Try again.";view.invalidate();}
            }
            public void recheck(){attach(RuntimeArchiveJob.start(RuntimeSetupActivity.this,null,""));}
            public void prepare(){prepareArchive();}
            public void cancel(){if(job!=null)job.cancel();}
            public void leave(){finish();}
            public void test(){
                try{
                    ExternalPicoBackend backend=new ExternalPicoBackend(RuntimeSetupActivity.this);
                    if(state.testing){backend.resume();return;}
                    backend.checkProbeAvailable();state.returned=false;probeFailure="";
                    attach(RuntimeArchiveJob.prepareProbe(RuntimeSetupActivity.this));
                }catch(Exception error){state.problem=error.getMessage();view.invalidate();}
            }
        });
        state.arm64=java.util.Arrays.asList(Build.SUPPORTED_ABIS).contains("arm64-v8a");
        state.adapterPresent=new ExternalPicoBackend(this).detect().launcherPresent;
        boolean swap=getSharedPreferences("library-ui",0).getBoolean("swapAB",false);
        view=new RuntimeSetupView(this,state,swap);input=new ControllerInput(this::action,()->swap);
        setContentView(view);view.requestFocus();immersive();
        try{
            RuntimeArchiveJob.Saved archive=RuntimeArchiveJob.saved(this);
            if(archive!=null){state.hasArchive=true;state.filename=archive.name;state.archiveBytes=archive.bytes;}
            if(RuntimeArchiveJob.current!=null&&!RuntimeArchiveJob.current.done)attach(RuntimeArchiveJob.current);
            else if(archive!=null&&state.arm64)prepareArchive();
        }catch(Exception e){state.problem="Cannot read the saved archive record. Choose your ZIP again.";}
    }
    private boolean externalSetup(){return getIntent().hasExtra("continueExternalGame");}
    private void setExternalResult(int result){
        setResult(result,new Intent().putExtra("ticket",getIntent().getStringExtra("continueExternalGame")));
    }
    private void attach(RuntimeArchiveJob next){if(job!=null)job.detach(listener);job=next;job.attach(listener);}
    private void prepareArchive(){
        if(BackupActivity.inProgress()){state.problem="Finish backup or restore before preparing PICO-8.";view.invalidate();return;}
        ExternalPicoBackend backend=new ExternalPicoBackend(this);
        if(RuntimeMigrationJob.pending()||backend.hasSession()&&!art.pikoos.lab.core.RuntimeSession.ended(backend.sessionPhase())){
            state.problem="Finish the current game or data import before preparing PICO-8.";view.invalidate();return;
        }
        attach(RuntimeArchiveJob.prepareOnly(this));
    }
    void action(Action action){
        if(action==Action.MENU&&!state.busy&&!state.testing){startActivity(new Intent(this,RuntimeDataActivity.class));return;}
        view.action(action);
    }
    private void launchPrepared(){
        try{
            ExternalPicoBackend backend=new ExternalPicoBackend(this);backend.checkProbeAvailable();
            if(!getSharedPreferences("runtime-setup",0).edit().putBoolean("dispatched",true).commit())throw new Exception("Cannot save the test state. Try again.");
            job.dispatched=true;state.testing=true;handler.removeCallbacks(monitor);backend.launchProbe();
        }catch(Exception error){getSharedPreferences("runtime-setup",0).edit().putBoolean("dispatched",false).commit();state.testing=false;state.problem=error.getMessage();}
    }
    private void observeProbe(){
        if(!getSharedPreferences("runtime-setup",0).getBoolean("dispatched",false)){state.testing=false;return;}
        state.testing=true;String phase=new ExternalPicoBackend(this).probePhase();
        if(phase.equals("EXITED")||phase.equals("FAILED")){
            getSharedPreferences("runtime-setup",0).edit().putBoolean("dispatched",false).commit();state.testing=false;state.returned=true;
            state.notice="Runtime prepared inside PikoNest";
            if(phase.equals("FAILED"))state.problem=probeFailure="Test interrupted. Verify the archive and try again.";
        }view.invalidate();
    }
    @Override protected void onActivityResult(int request,int result,Intent data){
        super.onActivityResult(request,result,data);if(request!=PICK)return;
        if(result!=RESULT_OK||data==null||data.getData()==null){if(externalSetup()){finish();return;}state.cancelled();view.invalidate();return;}
        attach(RuntimeArchiveJob.start(this,data.getData(),"PICO-8.zip"));
    }
    private void immersive(){
        if(Build.VERSION.SDK_INT>=30){getWindow().setDecorFitsSystemWindows(false);WindowInsetsController c=getWindow().getInsetsController();if(c!=null){c.hide(WindowInsets.Type.systemBars());c.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);}}
        else getWindow().getDecorView().setSystemUiVisibility(5894);
    }
    @Override public void onWindowFocusChanged(boolean focus){super.onWindowFocusChanged(focus);if(focus)immersive();else if(input!=null)input.reset();}
    @Override protected void onResume(){super.onResume();resumed=true;observeProbe();if(job!=null)listener.changed(job);handler.post(monitor);}
    @Override protected void onPause(){resumed=false;handler.removeCallbacks(monitor);if(input!=null)input.reset();super.onPause();}
    @Override protected void onDestroy(){handler.removeCallbacks(monitor);if(job!=null)job.detach(listener);super.onDestroy();}
    @Override public boolean dispatchKeyEvent(KeyEvent e){return input!=null&&input.key(e)||super.dispatchKeyEvent(e);}
    @Override public boolean onGenericMotionEvent(MotionEvent e){return input!=null&&input.motion(e)||super.onGenericMotionEvent(e);}
    @Override public void onBackPressed(){view.action(Action.CANCEL);}
}
