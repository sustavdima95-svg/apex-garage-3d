package com.apexgarage.mobile;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.webkit.WebViewAssetLoader;

public final class MainActivity extends Activity {
 private WebView browser;
 private static final String LOCAL = "https://appassets.androidplatform.net/assets/www/index.html";
 private WebViewAssetLoader assets;

 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  assets = new WebViewAssetLoader.Builder()
   .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this)).build();
  getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
  immersive();
  browser = new WebView(this);
  browser.setBackgroundColor(Color.rgb(16, 21, 27));
  browser.setLayerType(View.LAYER_TYPE_HARDWARE, null);
  browser.setWebChromeClient(new WebChromeClient());
  browser.setWebViewClient(new WebViewClient() {
   @Override public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
    return assets.shouldInterceptRequest(request.getUrl());
   }
   @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
    Uri url = request.getUrl();
    if ("appassets.androidplatform.net".equals(url.getHost())) return false;
    if (request.isForMainFrame() && ("https".equals(url.getScheme()) || "http".equals(url.getScheme()))) {
     startActivity(new Intent(Intent.ACTION_VIEW, url));
     return true;
    }
    return !"https".equals(url.getScheme());
   }
  });
  WebSettings settings = browser.getSettings();
  settings.setJavaScriptEnabled(true);
  settings.setDomStorageEnabled(true);
  settings.setAllowFileAccess(false);
  settings.setAllowContentAccess(false);
  settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
  settings.setMediaPlaybackRequiresUserGesture(false);
  settings.setUserAgentString(settings.getUserAgentString() + " ApexGarageMobile/1.8.3");
  setContentView(browser);
  browser.loadUrl(LOCAL);
 }

 private void immersive() {
  getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
   | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
   | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
   | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
 }
 @Override public void onWindowFocusChanged(boolean focus) { super.onWindowFocusChanged(focus); if (focus) immersive(); }
 @Override protected void onPause() { if(browser != null) browser.onPause(); super.onPause(); }
 @Override protected void onResume() { super.onResume(); if(browser != null) browser.onResume(); immersive(); }
 @Override protected void onDestroy() { if(browser != null) { browser.destroy(); browser=null; } super.onDestroy(); }
 @Override public void onBackPressed() {
  if(browser != null && browser.canGoBack())browser.goBack(); else super.onBackPressed();
 }
}
