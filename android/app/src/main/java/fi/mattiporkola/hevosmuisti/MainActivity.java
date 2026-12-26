package fi.mattiporkola.hevosmuisti;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window w = getWindow();
        w.setStatusBarColor(Color.parseColor("#7b4fd6"));
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setUserAgentString(s.getUserAgentString() + " HevosmuistiApp");
        web.setWebViewClient(new WebViewClient());
        web.setBackgroundColor(Color.parseColor("#e9d9ff"));
        setContentView(web);
        if (savedInstanceState != null) web.restoreState(savedInstanceState);
        else web.loadUrl("file:///android_asset/index.html");
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        web.saveState(out);
    }

    @Override
    protected void onPause() {
        super.onPause();
        web.evaluateJavascript("try{pause()}catch(e){}", null);
    }

    @Override
    public void onBackPressed() {
        // Pelin aikana takaisin-nappi avaa valikon, valikosta poistutaan sovelluksesta
        web.evaluateJavascript("(function(){var o=document.getElementById('overlay');if(o&&o.style.display==='none'){menu();return 'menu'}return 'exit'})()",
            v -> { if (v != null && v.contains("exit")) finish(); });
    }
}
