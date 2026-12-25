package com.robofoughto.game;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.webkit.WebViewAssetLoader;
import androidx.webkit.WebViewClientCompat;

public class MainActivity extends Activity {
    private WebView webView;

    private static final String MOBILE_LAYOUT_FIX =
        "(function() {" +
        "if (document.getElementById('rf-mobile-layout-fix')) return;" +
        "var s=document.createElement('style'); s.id='rf-mobile-layout-fix';" +
        "s.textContent=" +
        "'html,body{width:100%;height:100%;min-height:100%;overflow:auto!important;overscroll-behavior:auto!important;touch-action:pan-x pan-y!important;-webkit-overflow-scrolling:touch!important;}' +" +
        "'#app{height:auto!important;min-height:calc(100dvh + 54px)!important;min-width:900px!important;overflow:visible!important;}' +" +
        "'.topbar{position:sticky!important;top:0!important;z-index:50!important;}' +" +
        "'.layout{height:440px!important;min-height:440px!important;min-width:900px!important;overflow:visible!important;flex:none!important;align-items:stretch!important;padding:12px!important;gap:12px!important;}' +" +
        "'.leftpanel{width:170px!important;flex:0 0 170px!important;padding:12px!important;}' +" +
        "'.sidepanel{width:180px!important;flex:0 0 180px!important;padding:12px!important;}' +" +
        "'.arenaCol{min-width:500px!important;}' +" +
        "'.view:not(#battleView){min-height:calc(100dvh - 66px)!important;overflow:auto!important;}' +" +
        "'.workgrid{gap:14px!important;}' +" +
        "'.glass{padding:15px!important;}' +" +
        "'.botcard,.abilitycard,.metric{padding:9px!important;}' +" +
        "'.footer{min-width:900px!important;height:24px!important;}' +" +
        "@media(min-width:901px){html,body{overflow:hidden!important}#app{min-width:0!important;min-height:100dvh!important;height:100dvh!important;overflow:hidden!important}.layout{height:auto!important;min-height:0!important;min-width:0!important;overflow:hidden!important;flex:1!important}.leftpanel{width:205px!important;flex:0 0 205px!important}.sidepanel{width:205px!important;flex:0 0 205px!important}.arenaCol{min-width:0!important}.footer{min-width:0!important}}';" +
        "document.head.appendChild(s);" +
        "})();";

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
            View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);

        webView = new WebView(this);
        webView.setBackgroundColor(0xFF070B14);
        webView.setOverScrollMode(View.OVER_SCROLL_IF_CONTENT_SCROLLS);
        webView.setVerticalScrollBarEnabled(true);
        webView.setHorizontalScrollBarEnabled(true);
        webView.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);
        webView.setNestedScrollingEnabled(false);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        webView.getSettings().setSupportZoom(false);
        webView.setWebChromeClient(new WebChromeClient());

        WebViewAssetLoader assetLoader = new WebViewAssetLoader.Builder()
            .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
            .build();

        webView.setWebViewClient(new WebViewClientCompat() {
            @Override public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                return assetLoader.shouldInterceptRequest(request.getUrl());
            }

            @Override public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                view.evaluateJavascript(MOBILE_LAYOUT_FIX, null);
            }
        });

        setContentView(webView);
        webView.loadUrl("https://appassets.androidplatform.net/assets/index.html");
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}