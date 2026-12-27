package com.sitemaster.app;
import android.content.Intent;import android.net.Uri;import android.webkit.*;
public class Client extends WebViewClient{final MainActivity a;Client(MainActivity a){this.a=a;}
  @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){Uri u=r.getUrl();String sc=u.getScheme();
    if(sc!=null&&sc.startsWith("file"))return false;try{a.startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception e){}return true;}}
