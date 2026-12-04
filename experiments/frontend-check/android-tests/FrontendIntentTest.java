package art.pikoos.runtimelab;

import android.content.Intent;
import android.net.Uri;

/** Run with app_process on Android; exercises the production entry parser. */
public class FrontendIntentTest {
    private static void same(Uri expected, Intent intent) {
        Uri actual=ExternalCartSource.requestUri(intent);
        if(expected==null ? actual!=null : !expected.equals(actual))throw new AssertionError(intent);
    }
    private static void refuse(Intent intent) {
        try{ExternalCartSource.requestUri(intent);}catch(IllegalArgumentException ok){return;}
        throw new AssertionError(intent);
    }
    public static void main(String[] args) {
        Uri game=Uri.parse("content://example/document/ABCD-1234%3AGames%2F%D0%9B%201.p8.png");
        same(game,new Intent(Intent.ACTION_VIEW,game).putExtra("rom","/sdcard/other.p8"));
        same(game,new Intent(Intent.ACTION_MAIN,game));
        same(game,new Intent(Intent.ACTION_SEND).putExtra(Intent.EXTRA_STREAM,game));
        same(game,new Intent(Intent.ACTION_VIEW).putExtra("rom",game.toString()));
        same(Uri.fromFile(new java.io.File("/sdcard/Луна 1.p8")),new Intent(Intent.ACTION_VIEW).putExtra("rom","/sdcard/Луна 1.p8"));
        same(null,new Intent(Intent.ACTION_VIEW));
        refuse(new Intent(Intent.ACTION_SEND,game));
        refuse(new Intent("invalid",game).putExtra("rom","/sdcard/file.p8"));
        System.out.println("FrontendIntentTest passed");
    }
}
