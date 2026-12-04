package art.pikoos.runtimelab;

import android.content.*;
import android.database.Cursor;
import android.net.Uri;
import android.provider.*;
import art.pikoos.lab.core.*;
import java.io.InputStream;

/** Read-only incoming Android transport. Never treats a raw path as a permission. */
final class ExternalCartSource {
    final byte[] bytes;final RuntimeFileSet files;final String name;final CartridgeFormat format;
    ExternalCartSource(Context context,Intent intent,java.util.function.BooleanSupplier cancelled)throws Exception{
        Uri uri = requestUri(intent);
        if(uri==null)throw new IllegalArgumentException("Лаунчер не передал игру. Выбери .p8 или .p8.png.");
        String scheme=uri.getScheme();
        if("file".equals(scheme)){
            if(uri.getAuthority()!=null&&!uri.getAuthority().isEmpty())throw new IllegalArgumentException("Неизвестный путь. Выбери файл заново.");
            String configured=context.getSharedPreferences("folder-setup",0).getString("GAMES.uri","");
            if(configured.isEmpty())throw new IllegalArgumentException("Папка игр ещё не подключена. Выбери файл заново.");
            Uri tree=Uri.parse(configured);
            if(!"com.android.externalstorage.documents".equals(tree.getAuthority()))throw new IllegalArgumentException("Для этой папки выбери файл заново.");
            String id=LauncherPath.document(uri.getPath(),DocumentsContract.getTreeDocumentId(tree));
            uri=DocumentsContract.buildDocumentUriUsingTree(tree,id);
        }else if(!"content".equals(scheme))throw new IllegalArgumentException("Нужен файл игры: .p8 или .p8.png.");
        String authority = uri.getAuthority();
        if (authority == null || authority.isEmpty() || authority.contains("@")
                || authority.startsWith(context.getPackageName()+"."))
            throw new IllegalArgumentException("Choose the original game document.");
        if (context.checkUriPermission(uri, android.os.Process.myPid(), android.os.Process.myUid(),
                Intent.FLAG_GRANT_READ_URI_PERMISSION) != android.content.pm.PackageManager.PERMISSION_GRANTED)
            throw new SecurityException("File access expired");
        ContentResolver resolver=context.getContentResolver();String filename=null;
        try(Cursor c=resolver.query(uri,new String[]{OpenableColumns.DISPLAY_NAME},null,null,null)){
            if(c!=null&&c.moveToFirst())filename=c.getString(0);
        }
        if(filename==null || filename.length()>512 || filename.matches("(?s).*[\\p{Cntrl}/\\\\].*"))throw new IllegalArgumentException("Не удалось узнать имя картриджа.");
        format=CartridgeFormat.of(filename);name=filename;
        byte[] original;
        try(InputStream in=resolver.openInputStream(uri)){
            if(in==null)throw new IllegalArgumentException("Не удалось прочитать игру.");
            original=CartridgeImport.readBounded(in);
        }
        IncludeSource.Prepared ready=IncludeSource.launch(resolver,context.getSharedPreferences("folder-setup",0).getString("GAMES.uri",""),uri,name,original,cancelled);
        bytes=ready.bytes;files=ready.files;
    }
    static Uri requestUri(Intent intent) {
        String action = intent.getAction();
        if (Intent.ACTION_SEND.equals(action)) {
            Object stream = intent.getParcelableExtra(Intent.EXTRA_STREAM);
            if (!(stream instanceof Uri)) throw new IllegalArgumentException("Share one cartridge file.");
            return (Uri) stream;
        }
        if (!(Intent.ACTION_VIEW.equals(action) || Intent.ACTION_MAIN.equals(action)
                || (action==null && intent.hasExtra("rom") && intent.getData()==null)))
            throw new IllegalArgumentException("Choose a game in the launcher.");
        if (intent.getData() != null) return intent.getData();
        String path = intent.getStringExtra("rom");
        if (path == null) return null;
        return path.startsWith("/") ? Uri.fromFile(new java.io.File(path)) : Uri.parse(path);
    }
}
