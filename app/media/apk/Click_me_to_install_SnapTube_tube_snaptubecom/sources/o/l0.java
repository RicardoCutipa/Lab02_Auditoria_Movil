package o;

import android.app.Activity;
import android.content.Intent;
import android.net.MailTo;
import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.dywx.hybrid.HybridChromeClient;
import com.snaptube.ads.mraid.SnapAdConstants;
/* loaded from: classes2.dex */
public abstract class l0 implements ib3 {
    public static final String[] sNativeSchemas = {"http", "https", "about", "file", "filesystem", "content", "ws", "wss", "blob", "data", "ftp", "gopher", "javascript", "ucext"};
    public final Activity a;
    public final WebView b;

    /* loaded from: classes2.dex */
    public class a implements DownloadListener {
        public a() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            l0.this.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    public l0(Activity activity, WebView webView) {
        this.a = activity;
        this.b = webView;
        d29.b(activity).a();
        a();
    }

    public static boolean isNative(@NonNull String str) {
        for (String str2 : sNativeSchemas) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public void a() {
        WebSettings settings = this.b.getSettings();
        settings.setSupportZoom(true);
        settings.setCacheMode(-1);
        settings.setAppCacheEnabled(true);
        settings.setAppCachePath(this.a.getDir("cache", 0).getPath());
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setTextZoom(100);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(this.a.getDir("geolocation", 0).getPath());
        de1.g(this.b, de1.a);
        this.b.setWebChromeClient(new HybridChromeClient(this));
        this.b.setWebViewClient(new x73(this));
        this.b.setDownloadListener(new a());
        e09.c(this.b);
    }

    public Activity getActivity() {
        return this.a;
    }

    public WebView getWebView() {
        return this.b;
    }

    public boolean handleUrl(String str, String str2) {
        if (isNative(str)) {
            return false;
        }
        if (SnapAdConstants.VALUE_FEATURE_TEL.equalsIgnoreCase(str)) {
            this.a.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(str2)));
            return true;
        } else if ("mailto".equalsIgnoreCase(str)) {
            MailTo parse = MailTo.parse(str2);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.EMAIL", new String[]{parse.getTo()});
            intent.putExtra("android.intent.extra.TEXT", parse.getBody());
            intent.putExtra("android.intent.extra.SUBJECT", parse.getSubject());
            intent.putExtra("android.intent.extra.CC", parse.getCc());
            intent.setType("message/rfc822");
            this.a.startActivity(intent);
            return true;
        } else {
            Intent a2 = eq3.a(this.a, str2);
            if (a2 != null) {
                try {
                    this.a.startActivity(a2);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }
            return true;
        }
    }

    public void onDestroy() {
        e09.a(this.a, this.b);
        WebView webView = this.b;
        if (webView != null) {
            e09.b(webView);
            this.b.setOnKeyListener(null);
            this.b.setWebViewClient(null);
            this.b.setWebChromeClient(null);
            this.b.removeAllViews();
            this.b.destroy();
        }
    }

    public void onPause() {
        this.b.onPause();
    }

    public void onResume() {
        this.b.onResume();
    }
}
