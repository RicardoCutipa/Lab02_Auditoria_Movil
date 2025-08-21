package com.snaptube.premium.webview;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.premium.webview.f;
import com.snaptube.util.ProductionEnv;
import java.io.ByteArrayInputStream;
import java.io.Serializable;
import net.pubnative.library.request.PubnativeRequest;
import o.d03;
import o.q99;
/* loaded from: classes4.dex */
public class PluginForIndividualVideoSites extends f.a {
    public static final String[] f = {"dailymotion.com", "facebook.com", "vimeo.com", "instagram.com"};
    public static final String[] g = {"serve.vdopia.com", "cdn.vdopia.com", "sdk.adspruce.com", "cdn.admoda.com", "my.mobfox.com", "ads.adiquity.com", "show.ketads.com", "ad.atdmt.com"};
    public final Handler c;
    public long d;
    public String e;

    /* loaded from: classes4.dex */
    public static class FBVideoInfo implements Serializable {
        String pageUrl;
        String poster;
        String src;
        String videoId;

        private FBVideoInfo() {
        }
    }

    /* loaded from: classes4.dex */
    public class a {
        @JavascriptInterface
        public void downloadFacebookVideo(String str) {
            PluginForIndividualVideoSites.this.c.post(new b(str));
        }

        @JavascriptInterface
        public void downloadVideo(String str) {
            synchronized (this) {
                try {
                    long nanoTime = System.nanoTime();
                    long j = nanoTime - PluginForIndividualVideoSites.this.d;
                    if (j >= 100000000 || j <= -100000000 || !TextUtils.equals(str, PluginForIndividualVideoSites.this.e)) {
                        PluginForIndividualVideoSites.this.d = nanoTime;
                        PluginForIndividualVideoSites.this.e = str;
                        PluginForIndividualVideoSites.this.c.sendMessage(PluginForIndividualVideoSites.this.c.obtainMessage(4, str));
                        return;
                    }
                    PluginForIndividualVideoSites.this.d = nanoTime;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @JavascriptInterface
        public void hideSpinner() {
        }

        @JavascriptInterface
        public void injectDone() {
        }

        @JavascriptInterface
        public void log(String str) {
            ProductionEnv.d(PubnativeRequest.Parameters.TEST, "js log: " + str);
        }

        @JavascriptInterface
        public void showToast(String str) {
        }

        public a() {
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final String a;

        @Override // java.lang.Runnable
        public void run() {
            try {
                FBVideoInfo fBVideoInfo = (FBVideoInfo) d03.b(this.a, FBVideoInfo.class);
                PluginForIndividualVideoSites.this.c.sendMessage(PluginForIndividualVideoSites.this.c.obtainMessage(5, q99.g(fBVideoInfo.pageUrl, fBVideoInfo.src, MimeTypes.VIDEO_MP4, null, fBVideoInfo.poster)));
            } catch (Exception unused) {
            }
        }

        public b(String str) {
            this.a = str;
        }
    }

    public PluginForIndividualVideoSites(Handler handler) {
        this.c = handler;
    }

    public final boolean l(String str) {
        for (String str2 : g) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public WebResourceResponse x(WebView webView, String str) {
        Uri parse = Uri.parse(str);
        if (!l(parse.getHost()) || !parse.getPath().endsWith("js")) {
            return null;
        }
        return new WebResourceResponse("text/javascript", "UTF-8", new ByteArrayInputStream("".getBytes()));
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void z(Context context, WebView webView) {
        super.z(context, webView);
        webView.addJavascriptInterface(new a(), "Android");
    }
}
