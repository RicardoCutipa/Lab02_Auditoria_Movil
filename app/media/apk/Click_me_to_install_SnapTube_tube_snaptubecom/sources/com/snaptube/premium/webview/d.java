package com.snaptube.premium.webview;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.fragment.VideoWebViewFragment;
import com.snaptube.premium.webview.f;
import com.snaptube.util.ProductionEnv;
import java.io.IOException;
import java.lang.ref.WeakReference;
import net.pubnative.library.request.PubnativeRequest;
import o.au3;
import o.di6;
import o.gk6;
import o.hb9;
import o.ig0;
import o.kg0;
import o.o18;
import o.q99;
/* loaded from: classes4.dex */
public class d extends f.a {
    public final Handler c;
    public boolean d;
    public String e;
    public String f = "";
    public String g = "";
    public boolean h = false;
    public WebView i;

    /* loaded from: classes4.dex */
    public class b {
        @JavascriptInterface
        public void onAudioSourcesItercept(String str, String str2) {
            ProductionEnv.d(PubnativeRequest.Parameters.TEST, "onAudioSourcesItercept: url=" + str + ", json=" + str2);
        }

        @JavascriptInterface
        public void onAudioSrcItercept(String str, String str2) {
            d.this.l(str, false, str2);
        }

        @JavascriptInterface
        public void onVideoSourcesItercept(String str, String str2) {
            ProductionEnv.d(PubnativeRequest.Parameters.TEST, "onVideoSourcesItercept: url=" + str + ", json=" + str2);
        }

        @JavascriptInterface
        public void onVideoSrcItercept(String str, String str2) {
            d.this.l(str, true, str2);
        }

        public b() {
        }
    }

    /* loaded from: classes4.dex */
    public static class c implements Runnable {
        public WeakReference a;
        public String b;

        public c(d dVar, String str) {
            this.a = new WeakReference(dVar);
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d dVar = (d) this.a.get();
                if (dVar != null) {
                    String str = this.b;
                    if (str != null) {
                        if (d.m(str)) {
                            ProductionEnv.d(PubnativeRequest.Parameters.TEST, "inject video js");
                            o18.k(new c(dVar, null));
                        }
                    } else {
                        dVar.k();
                    }
                }
            } catch (Throwable th) {
                ProductionEnv.errorLog(PubnativeRequest.Parameters.TEST, "inject video js e = " + th.toString());
            }
        }
    }

    public d(Handler handler) {
        this.c = handler;
    }

    public static boolean m(String str) {
        if (PhoenixApplication.N().e(str) || q99.H(VideoWebViewFragment.Q0, str)) {
            return false;
        }
        if (au3.h() && q99.H(VideoWebViewFragment.R0, str)) {
            return false;
        }
        return true;
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void e(WebView webView, String str) {
        this.g = str;
        super.e(webView, str);
        if (!this.d && this.e != null) {
            this.d = true;
            o18.i(new c(this, str));
        }
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void j(WebView webView, String str) {
        this.f = str;
        super.j(webView, str);
        this.d = false;
    }

    public void k() {
        WebView webView = this.i;
        if (webView != null) {
            webView.loadUrl(this.e);
        }
    }

    public final void l(String str, boolean z, String str2) {
        String str3;
        ProductionEnv.d(PubnativeRequest.Parameters.TEST, "onVideoDetectedByJs: source=" + str + ", downloadUrl=" + str2);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if ((hb9.B(str) && !hb9.p(PhoenixApplication.y())) || PhoenixApplication.N().e(str)) {
                return;
            }
            if (z) {
                str3 = MimeTypes.VIDEO_MP4;
            } else {
                str3 = "audio/mp3";
            }
            VideoInfo g = q99.g(str, str2, str3, null, null);
            if (g != null && !TextUtils.isEmpty(Uri.parse(str).getHost())) {
                Handler handler = this.c;
                handler.sendMessage(handler.obtainMessage(3, g));
                return;
            }
            ProductionEnv.throwExceptForDebugging(new IllegalStateException("videoInfo is Null. source: " + str + ", isVideo: " + z + ", downloadUrl: " + str2 + ", pageStartUrl: " + this.f + ", pageEndUrl: " + this.g + ", isJsUpdated: " + this.h + ", injected: " + this.d));
        }
    }

    public final void n() {
        FirebasePerfOkHttpClient.enqueue(PhoenixApplication.B().E().a(new di6.a().s("https://www.snaptube.in/static/js/detect-video-v2.js").b()), new a());
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void z(Context context, WebView webView) {
        super.z(context, webView);
        this.i = webView;
        n();
        webView.addJavascriptInterface(new b(), "VideoCallback");
    }

    /* loaded from: classes4.dex */
    public class a implements kg0 {
        public a() {
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            d dVar = d.this;
            dVar.e = "javascript:" + gk6Var.a().string();
            d.this.h = true;
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
        }
    }
}
