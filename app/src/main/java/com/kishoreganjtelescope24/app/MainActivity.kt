package com.kishoreganjtelescope24.app
import android.content.Intent;import android.graphics.Bitmap;import android.net.Uri;import android.os.Bundle;import android.view.View;import android.webkit.*
import androidx.appcompat.app.AppCompatActivity;import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
class MainActivity:AppCompatActivity(){
private lateinit var web:WebView;private lateinit var refresh:SwipeRefreshLayout
private val home="https://muse.ai/s/kishoreganj-telescope-24-uxh6x0gtx0rdxdxg/axFcCx19Mo63WD6Yw5RaE4tRsuZjAbjGJYhhKE3bSK0"
override fun onCreate(s:Bundle?){super.onCreate(s);setContentView(R.layout.activity_main)
web=findViewById(R.id.webView);refresh=findViewById(R.id.refresh)
web.settings.javaScriptEnabled=true;web.settings.domStorageEnabled=true;web.settings.loadWithOverviewMode=true;web.settings.useWideViewPort=true
web.webViewClient=object:WebViewClient(){
override fun onPageStarted(v:WebView,u:String,f:Bitmap?){refresh.isRefreshing=true}
override fun onPageFinished(v:WebView,u:String){refresh.isRefreshing=false;findViewById<View>(R.id.offline).visibility=View.GONE}
override fun onReceivedError(v:WebView,r:WebResourceRequest,e:WebResourceError){if(r.isForMainFrame){refresh.isRefreshing=false;findViewById<View>(R.id.offline).visibility=View.VISIBLE}}
override fun shouldOverrideUrlLoading(v:WebView,r:WebResourceRequest):Boolean{val u=r.url.toString();return if(u.contains("muse.ai")||u.contains("kishoreganjtelescope24"))false else{startActivity(Intent(Intent.ACTION_VIEW,Uri.parse(u)));true}}
}
refresh.setOnRefreshListener{web.reload()}
findViewById<View>(R.id.retry).setOnClickListener{findViewById<View>(R.id.offline).visibility=View.GONE;web.loadUrl(home)}
if(s==null)web.loadUrl(home) else web.restoreState(s)
}
fun shareNews(){val i=Intent(Intent.ACTION_SEND).apply{type="text/plain";putExtra(Intent.EXTRA_TEXT,web.title+"\n"+(web.url?:home))};startActivity(Intent.createChooser(i,"শেয়ার করুন"))}
override fun onSaveInstanceState(o:Bundle){super.onSaveInstanceState(o);web.saveState(o)}
@Deprecated("back") override fun onBackPressed(){if(web.canGoBack())web.goBack() else super.onBackPressed()}
}
