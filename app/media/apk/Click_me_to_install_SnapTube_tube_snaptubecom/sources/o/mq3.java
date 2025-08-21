package o;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.youtube.potoken.exception.PoTokenException;
import com.snaptube.plugin.HostConfigType;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import o.mq3;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class mq3 implements yy5 {
    public static final String[] i = {"jNQXAC9IVRw", "bHQqvYy5KYo"};
    public static final Handler j = new Handler(Looper.getMainLooper());
    public CountDownLatch a;
    public final AtomicInteger b;
    public volatile az5 c;
    public volatile WebView d;
    public long e;
    public final c f;
    public volatile boolean g;
    public final String h;

    /* loaded from: classes3.dex */
    public class a extends WebViewClient {
        public a() {
        }

        public static /* synthetic */ void b(WebView webView) {
            ab4.a("PoTokenGenerator", "onPageFinished click");
            webView.evaluateJavascript("document.querySelector('#movie_player').click();", null);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(final WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (str.contains("https://www.youtube.com/embed/")) {
                mq3.j.postDelayed(new d(mq3.this, new Runnable() { // from class: o.lq3
                    @Override // java.lang.Runnable
                    public final void run() {
                        mq3.a.b(webView);
                    }
                }, null), 1000L);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            webView.evaluateJavascript("javascript: \nvar requestUrl=null;XMLHttpRequest.prototype._open=XMLHttpRequest.prototype.open;XMLHttpRequest.prototype.open=function(f,c,d,a,b){requestUrl=c;const e=d===undefined?true:d;this._open(f,c,e,a,b)};XMLHttpRequest.prototype._send=XMLHttpRequest.prototype.send;XMLHttpRequest.prototype.send=function(a){YouTubeInspector.customAjax(requestUrl,a);requestUrl=null;this._send(a)};", null);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                if (mq3.this.u(webResourceRequest.getUrl())) {
                    return mq3.this.q();
                }
            } catch (Throwable unused) {
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public static final mq3 a = new mq3(null);
    }

    /* loaded from: classes3.dex */
    public class c extends zy5 {
        public c() {
            super("interceptor");
        }

        @Override // o.zy5
        public mf3 a(String str) {
            return super.a(str).setProperty("event_url", mq3.this.h).setProperty("fail_times", Integer.valueOf(mq3.this.b.get()));
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Runnable {
        public final Runnable a;

        public /* synthetic */ d(mq3 mq3Var, Runnable runnable, a aVar) {
            this(runnable);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
            } catch (Throwable th) {
                mq3.this.a.countDown();
                mq3.this.f.i(SystemClock.elapsedRealtime() - mq3.this.e, th.getMessage());
            }
        }

        public d(Runnable runnable) {
            this.a = runnable;
        }
    }

    /* loaded from: classes3.dex */
    public class e {
        public e() {
        }

        @JavascriptInterface
        public void customAjax(String str, String str2) {
            if (TextUtils.isEmpty(str) || !str.contains("/youtubei/v1/player") || TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                ab4.a("PoTokenGenerator", "po token intercept cost: " + (SystemClock.elapsedRealtime() - mq3.this.e));
                JSONObject jSONObject = new JSONObject(str2);
                String h = ts3.h(jSONObject, "context", HostConfigType.CLIENT, "visitorData");
                String h2 = ts3.h(jSONObject, "serviceIntegrityDimensions", "poToken");
                if (!TextUtils.isEmpty(h) && !TextUtils.isEmpty(h2)) {
                    if (bz5.c(h2)) {
                        mq3.this.c = new az5(h2, h);
                        bz5.d(mq3.this.c);
                        if (!mq3.this.g) {
                            mq3.this.f.c(SystemClock.elapsedRealtime() - mq3.this.e);
                        }
                    } else {
                        mq3.this.f.i(SystemClock.elapsedRealtime() - mq3.this.e, "potoken invalid, length: " + h2.length());
                    }
                }
                ab4.a("PoTokenGenerator", "po token parse cost: " + (SystemClock.elapsedRealtime() - mq3.this.e));
                mq3.this.a.countDown();
            } catch (JSONException unused) {
            }
        }

        public /* synthetic */ e(mq3 mq3Var, a aVar) {
            this();
        }
    }

    public /* synthetic */ mq3(a aVar) {
        this();
    }

    public static mq3 t() {
        return b.a;
    }

    @Override // o.yy5
    public az5 a(String str) {
        boolean z;
        if (this.c != null) {
            return this.c;
        }
        if (this.b.get() < 3) {
            az5 b2 = bz5.b();
            if (b2 != null) {
                this.c = b2;
                return b2;
            }
            synchronized (this) {
                try {
                    if (this.c != null) {
                        return this.c;
                    }
                    boolean z2 = true;
                    if (this.a.getCount() <= 0) {
                        this.a = new CountDownLatch(1);
                    }
                    this.e = SystemClock.elapsedRealtime();
                    if (this.d == null) {
                        this.f.g();
                        j.post(new d(this, new Runnable() { // from class: o.jq3
                            @Override // java.lang.Runnable
                            public final void run() {
                                mq3.this.x();
                            }
                        }, null));
                    }
                    this.g = true;
                    try {
                        z = this.a.await(8L, TimeUnit.SECONDS);
                    } catch (InterruptedException unused) {
                        z = false;
                    }
                    try {
                        if (!z) {
                            j.postDelayed(new d(this, new Runnable() { // from class: o.kq3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    mq3.this.r();
                                }
                            }, null), (gm3.d().g().k() - 8) * 1000);
                            az5 b3 = bz5.b();
                            c cVar = this.f;
                            long elapsedRealtime = SystemClock.elapsedRealtime() - this.e;
                            StringBuilder sb = new StringBuilder();
                            sb.append("await_time_out, cache:");
                            if (b3 == null) {
                                z2 = false;
                            }
                            sb.append(z2);
                            cVar.d(elapsedRealtime, sb.toString());
                            if (b3 != null) {
                                this.c = b3;
                                return this.c;
                            }
                            throw new PoTokenException("extract timeout");
                        }
                        j.post(new d(this, new Runnable() { // from class: o.kq3
                            @Override // java.lang.Runnable
                            public final void run() {
                                mq3.this.r();
                            }
                        }, null));
                        if (this.c != null) {
                            this.f.h(SystemClock.elapsedRealtime() - this.e);
                            ab4.a("PoTokenGenerator", "po token generate cost: " + (SystemClock.elapsedRealtime() - this.e));
                            return this.c;
                        }
                        throw new PoTokenException("po token not found");
                    } finally {
                        this.g = false;
                    }
                } finally {
                }
            }
        }
        throw new PoTokenException("fail times reach max");
    }

    @Override // o.yy5
    public az5 b(String str) {
        return this.c;
    }

    public synchronized void p() {
        this.c = null;
        this.a = new CountDownLatch(1);
        bz5.a();
    }

    public final WebResourceResponse q() {
        return new WebResourceResponse("text/plain", "UTF-8", 404, "Not Found", null, new ByteArrayInputStream("Not Found".getBytes(StandardCharsets.UTF_8)));
    }

    public final void r() {
        if (this.d != null) {
            ab4.a("PoTokenGenerator", "destroyWebView: ");
            this.d.destroy();
            this.d = null;
            if (this.a.getCount() > 0) {
                this.a.countDown();
            }
            if (this.c == null) {
                this.b.getAndIncrement();
            }
        }
    }

    public final String s(String str) {
        return String.format("https://www.youtube.com/embed/%s", str);
    }

    public final boolean u(Uri uri) {
        if (uri == null) {
            return false;
        }
        if (!w(uri) && !v(uri)) {
            return false;
        }
        return true;
    }

    public final boolean v(Uri uri) {
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        if (!path.endsWith("log_event") && !path.endsWith("/api/stats/qoe")) {
            return false;
        }
        return true;
    }

    public final boolean w(Uri uri) {
        if (!TextUtils.isEmpty(uri.getPath()) && uri.getPath().endsWith("/youtubei/v1/player")) {
            return true;
        }
        if ((!TextUtils.isEmpty(uri.getHost()) && uri.getHost().endsWith("googlevideo.com")) || !TextUtils.isEmpty(uri.getQueryParameter("itag"))) {
            return true;
        }
        String queryParameter = uri.getQueryParameter(Format.Fields.MIME);
        if (!TextUtils.isEmpty(queryParameter) && (queryParameter.contains("video") || queryParameter.contains(MimeTypes.BASE_TYPE_AUDIO))) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ void x() {
        y(this.h);
    }

    public final void y(String str) {
        ab4.a("PoTokenGenerator", "startExtractPoToken: " + str);
        j.removeCallbacksAndMessages(null);
        r();
        try {
            this.d = new WebView(ax5.a());
            WebSettings settings = this.d.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setUserAgentString("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36");
            this.d.setWebViewClient(new a());
            this.d.addJavascriptInterface(new e(this, null), "YouTubeInspector");
            this.d.loadUrl(s(str));
        } catch (Throwable th) {
            c cVar = this.f;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.e;
            cVar.d(elapsedRealtime, "webview init fail: " + th.getMessage());
            this.a.countDown();
        }
    }

    public mq3() {
        this.a = new CountDownLatch(1);
        this.b = new AtomicInteger(0);
        this.e = 0L;
        this.f = new c();
        this.g = false;
        String[] strArr = i;
        this.h = strArr[new Random().nextInt(strArr.length)];
    }
}
