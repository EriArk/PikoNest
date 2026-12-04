package art.pikonest.frontendcheck;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;

/** Synthetic Android caller for grant, setup, cancellation and task-return checks. */
public final class Sender extends Activity {
    @Override public void onCreate(Bundle saved){
        super.onCreate(saved);
        TextView t=new TextView(this);t.setText("Returned to test caller");setContentView(t);
        if(saved!=null)return;
        String name=getIntent().getStringExtra("name");
        if(name==null)name="Луна 1.p8";
        Uri uri=Uri.parse("content://art.pikonest.frontendcheck.games").buildUpon().appendPath(name).build();
        Intent next=new Intent();
        next.setClassName("art.pikoos.runtimelab","art.pikoos.runtimelab.LaunchActivity");
        if(getIntent().getBooleanExtra("send",false)){
            next.setAction(Intent.ACTION_SEND).setType("application/octet-stream").putExtra(Intent.EXTRA_STREAM,uri);
            next.setClipData(android.content.ClipData.newRawUri("test",uri));
        }else next.setAction(Intent.ACTION_VIEW).setData(uri);
        if(!getIntent().getBooleanExtra("deny",false))next.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(next);
    }
}
