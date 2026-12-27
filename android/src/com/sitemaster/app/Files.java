package com.sitemaster.app;
import android.content.ContentProvider;import android.content.ContentValues;import android.database.Cursor;import android.database.MatrixCursor;import android.net.Uri;import android.os.ParcelFileDescriptor;import android.provider.OpenableColumns;
import java.io.File;import java.io.FileNotFoundException;
public class Files extends ContentProvider{
  File f(Uri u){return new File(new File(getContext().getCacheDir(),"share"),new File(u.getLastPathSegment()).getName());}
  @Override public boolean onCreate(){return true;}
  @Override public ParcelFileDescriptor openFile(Uri u,String mode)throws FileNotFoundException{File x=f(u);
    if(mode.contains("w")){if(!x.getName().startsWith("cap_"))throw new FileNotFoundException();x.getParentFile().mkdirs();return ParcelFileDescriptor.open(x,ParcelFileDescriptor.MODE_READ_WRITE|ParcelFileDescriptor.MODE_CREATE|ParcelFileDescriptor.MODE_TRUNCATE);}
    return ParcelFileDescriptor.open(x,ParcelFileDescriptor.MODE_READ_ONLY);}
  @Override public String getType(Uri u){String n=u.getLastPathSegment();if(n==null)return "application/octet-stream";if(n.endsWith(".jpg"))return "image/jpeg";if(n.endsWith(".json"))return "application/json";return "application/octet-stream";}
  @Override public Cursor query(Uri u,String[] p,String s,String[] a,String o){File x=f(u);MatrixCursor c=new MatrixCursor(new String[]{OpenableColumns.DISPLAY_NAME,OpenableColumns.SIZE});c.addRow(new Object[]{x.getName(),x.length()});return c;}
  @Override public Uri insert(Uri u,ContentValues v){return null;}
  @Override public int delete(Uri u,String s,String[] a){return 0;}
  @Override public int update(Uri u,ContentValues v,String s,String[] a){return 0;}}
