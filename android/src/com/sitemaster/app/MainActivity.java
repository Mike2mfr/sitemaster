package com.sitemaster.app;
import android.app.Activity;import android.content.Intent;import android.net.Uri;import android.os.Bundle;
import android.webkit.*;
public class MainActivity extends Activity {
  WebView w; ValueCallback<Uri[]> cb; static final int PICK=1;
  @Override protected void onCreate(Bundle b){super.onCreate(b);w=new WebView(this);setContentView(w);
    WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setDatabaseEnabled(true);s.setAllowFileAccess(true);
    w.setWebViewClient(new Client(this));w.setWebChromeClient(new Chrome(this));
    if(b!=null)w.restoreState(b);else w.loadUrl("file:///android_asset/index.html");}
  Uri camUri;
  boolean pick(ValueCallback<Uri[]> c,WebChromeClient.FileChooserParams p){if(cb!=null)cb.onReceiveValue(null);cb=c;camUri=null;
    boolean img=false;for(String t:p.getAcceptTypes())if(t==null||t.isEmpty()||t.contains("image"))img=true;
    android.content.Intent cam=null;
    if(img){try{java.io.File dir=new java.io.File(getCacheDir(),"share");dir.mkdirs();String n="cap_"+System.currentTimeMillis()+".jpg";new java.io.File(dir,n).createNewFile();camUri=Uri.parse("content://com.sitemaster.app.files/"+n);
      cam=new android.content.Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);cam.putExtra(android.provider.MediaStore.EXTRA_OUTPUT,camUri);
      cam.addFlags(android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION|android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION);cam.setClipData(android.content.ClipData.newRawUri("",camUri));}catch(Exception e){cam=null;}}
    android.content.Intent i;
    if(cam!=null&&p.isCaptureEnabled())i=cam;
    else{android.content.Intent f=p.createIntent();if(cam!=null){i=android.content.Intent.createChooser(f,"Photo ou fichier");i.putExtra(android.content.Intent.EXTRA_INITIAL_INTENTS,new android.content.Intent[]{cam});}else i=f;}
    try{startActivityForResult(i,PICK);}catch(Exception e){cb=null;return false;}return true;}
  Uri[] pickResult(int rs,android.content.Intent d){if(rs!=RESULT_OK)return null;
    if(d!=null&&(d.getData()!=null||d.getClipData()!=null))return WebChromeClient.FileChooserParams.parseResult(rs,d);
    if(camUri!=null){java.io.File f=new java.io.File(new java.io.File(getCacheDir(),"share"),camUri.getLastPathSegment());if(f.length()>0)return new Uri[]{camUri};}
    return null;}
  @Override protected void onActivityResult(int rq,int rs,Intent d){if(rq==PICK&&cb!=null){cb.onReceiveValue(pickResult(rs,d));cb=null;}}
  @Override protected void onSaveInstanceState(Bundle o){super.onSaveInstanceState(o);w.saveState(o);}
  @Override public void onBackPressed(){if(w.canGoBack())w.goBack();else super.onBackPressed();}
}
