package ir.autofixo.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        WebView web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                Intent intent = null;
                if ("tel".equals(uri.getScheme())) {
                    intent = new Intent(Intent.ACTION_DIAL, uri);
                } else if ("sms".equals(uri.getScheme())) {
                    String[] p = uri.getSchemeSpecificPart().split("\\?body=", 2);
                    intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + p[0]));
                    if (p.length > 1) intent.putExtra("sms_body", p[1]);
                }
                if (intent == null) return false;
                try { startActivity(intent); } catch (Exception ignored) { }
                return true;
            }
        });
        web.loadUrl("file:///android_asset/index.html");
        setContentView(web);
    }
}
