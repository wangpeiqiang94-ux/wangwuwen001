package io.github.wangpeiqiang94.rihe;
import android.app.Activity;
import android.webkit.*;
import android.content.Intent;
import android.widget.*;
import android.view.*;
import java.io.*;
public class Main extends Activity {
 String pending;
 final String home="https://appassets.androidplatform.net/index.html";
 public void onCreate(android.os.Bundle state){
 super.onCreate(state);
 FrameLayout root=new FrameLayout(this);
 WebView web=new WebView(this);
 root.addView(web);setContentView(root);
 root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener(){public WindowInsets onApplyWindowInsets(View v,WindowInsets i){v.setPadding(i.getSystemWindowInsetLeft(),i.getSystemWindowInsetTop(),i.getSystemWindowInsetRight(),i.getSystemWindowInsetBottom());return i;}});
 WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(false);s.setAllowContentAccess(false);
 web.setWebViewClient(new WebViewClient(){
 public WebResourceResponse shouldInterceptRequest(WebView w,WebResourceRequest r){
 String url=r.getUrl().toString();
 if(!url.startsWith("https://appassets.androidplatform.net/"))return null;
 String name=r.getUrl().getLastPathSegment();
 try{if(url.equals(home)||"192.png".equals(name)||"512.png".equals(name)||"manifest.webmanifest".equals(name))
 return new WebResourceResponse(name.endsWith("png")?"image/png":name.endsWith("html")?"text/html":"application/manifest+json","UTF-8",getAssets().open(name));}catch(IOException ignored){}
 return new WebResourceResponse("text/plain","UTF-8",null);
 }
 public boolean shouldOverrideUrlLoading(WebView w,WebResourceRequest r){
 if(r.isForMainFrame()&&("https".equals(r.getUrl().getScheme())||"http".equals(r.getUrl().getScheme())))
 try{startActivity(new Intent(Intent.ACTION_VIEW,r.getUrl()));}catch(Exception ex){toast("未找到浏览器");}
 return true;
 }
 });
 web.setWebChromeClient(new WebChromeClient(){
 public boolean onJsPrompt(WebView w,String url,String msg,String value,JsPromptResult result){
 result.cancel();
 if(home.equals(url)&&"rihe-export".equals(msg)){
 pending=value;
 try{startActivityForResult(new Intent(Intent.ACTION_CREATE_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("application/json").putExtra(Intent.EXTRA_TITLE,"rihe.json"),1);}catch(Exception e){toast("无法打开文件选择器");}
 }return true;
 }
 });
 web.loadUrl(home);
 }
 void toast(String s){Toast.makeText(this,s,Toast.LENGTH_SHORT).show();}
 protected void onActivityResult(int code,int status,Intent data){
 super.onActivityResult(code,status,data);
 if(code==1&&status==RESULT_OK&&pending!=null&&data!=null){
 try(OutputStream out=getContentResolver().openOutputStream(data.getData())){out.write(pending.getBytes("UTF-8"));toast("备份已保存");}catch(Exception e){toast("保存失败");}
 }pending=null;
 }
}
