package art.pikonest.frontendcheck;

import android.content.*;
import android.database.*;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.OpenableColumns;
import java.io.*;

/** Read-only original test fixtures. Client names never become filesystem paths. */
public final class Games extends ContentProvider {
    public boolean onCreate(){ return true; }
    private String asset(Uri uri) {
        String name = uri.getLastPathSegment();
        if ("Луна 1.p8".equals(name)) return "game.p8";
        if ("Луна 1.p8.png".equals(name)) return "game.p8.png";
        if ("bad.p8".equals(name) || "logo.png".equals(name)) return "bad";
        throw new IllegalArgumentException("Unknown fixture");
    }
    public String getType(Uri uri){return asset(uri).endsWith(".png")?"image/png":"application/octet-stream";}
    public Cursor query(Uri uri,String[] projection,String s,String[] args,String order){
        asset(uri);
        MatrixCursor c=new MatrixCursor(new String[]{OpenableColumns.DISPLAY_NAME});
        c.addRow(new Object[]{uri.getLastPathSegment()});
        return c;
    }
    public ParcelFileDescriptor openFile(Uri uri,String mode)throws FileNotFoundException{
        if(!"r".equals(mode))throw new FileNotFoundException();
        String key=asset(uri);
        File f=new File(getContext().getCacheDir(),key);
        try(InputStream in=getContext().getAssets().open(key);OutputStream out=new FileOutputStream(f)){
            byte[] b=new byte[8192];int n;
            while((n=in.read(b))!=-1)out.write(b,0,n);
        }catch(IOException e){throw new FileNotFoundException(e.getMessage());}
        return ParcelFileDescriptor.open(f,ParcelFileDescriptor.MODE_READ_ONLY);
    }
    public int update(Uri u,ContentValues v,String s,String[] a){throw new UnsupportedOperationException();}
    public int delete(Uri u,String s,String[] a){throw new UnsupportedOperationException();}
    public Uri insert(Uri u,ContentValues v){throw new UnsupportedOperationException();}
}
