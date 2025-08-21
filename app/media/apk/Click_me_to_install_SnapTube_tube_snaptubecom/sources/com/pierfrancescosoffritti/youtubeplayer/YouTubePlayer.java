package com.pierfrancescosoffritti.youtubeplayer;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.snaptube.premium.Caption;
import com.snaptube.premium.web.BaseWebChromeClient;
import com.snaptube.premium.web.NoCrashWebView;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import o.gj8;
import o.m52;
import o.n42;
import o.v70;
import o.z35;
import o.z69;
/* loaded from: classes3.dex */
public class YouTubePlayer extends NoCrashWebView {
    public final Handler a;
    public final Set b;
    public View.OnClickListener c;
    public int d;
    public float e;
    public float f;
    public boolean g;
    public boolean h;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            YouTubePlayer youTubePlayer = YouTubePlayer.this;
            youTubePlayer.q("javascript:seekTo(" + this.a + ")");
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ float b;

        public c(String str, float f) {
            this.a = str;
            this.b = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            YouTubePlayer youTubePlayer = YouTubePlayer.this;
            youTubePlayer.q("javascript:loadVideo('" + this.a + "', " + this.b + ")");
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            YouTubePlayer.this.q("javascript:playVideo()");
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            YouTubePlayer.this.q("javascript:pauseVideo()");
        }
    }

    /* loaded from: classes3.dex */
    public class f implements Runnable {
        public final /* synthetic */ Caption a;

        public f(Caption caption) {
            this.a = caption;
        }

        @Override // java.lang.Runnable
        public void run() {
            Caption caption = this.a;
            if (caption == null) {
                YouTubePlayer.this.q("javascript:closeCaption()");
                return;
            }
            YouTubePlayer youTubePlayer = YouTubePlayer.this;
            youTubePlayer.q(String.format(Locale.US, "javascript:setCaption('%s','%s','%s','%s')", youTubePlayer.h(caption.b()), YouTubePlayer.this.h(this.a.c()), YouTubePlayer.this.h(this.a.a()), YouTubePlayer.this.h(this.a.d())));
        }
    }

    /* loaded from: classes3.dex */
    public interface g {
        void a(double d);

        void b(String str);

        void e(int i);

        void k(String str);

        void m(float f);

        void n();

        void onError(int i);

        void onReady();

        void p(String str);

        void r(int i);

        void v(float f);
    }

    public YouTubePlayer(Context context) {
        this(context, null);
    }

    @Override // com.snaptube.premium.web.NoCrashWebView, android.webkit.WebView
    public void destroy() {
        super.destroy();
        this.g = true;
    }

    @NonNull
    public Set<g> getListeners() {
        return this.b;
    }

    public final String h(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void i() {
        View.OnClickListener onClickListener = this.c;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void j(g gVar, m52 m52Var) {
        if (gVar != null) {
            this.b.add(gVar);
        }
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        if (z35.G(getContext())) {
            this.d = -1;
        } else {
            this.d = 1;
        }
        settings.setCacheMode(this.d);
        addJavascriptInterface(new com.pierfrancescosoffritti.youtubeplayer.b(this), "YouTubePlayerBridge");
        String c2 = z69.c();
        if (this.h || o() || TextUtils.isEmpty(c2)) {
            c2 = z69.f(getResources().openRawResource(R$raw.youtube_player));
        }
        String str = c2;
        setWebChromeClient(new BaseWebChromeClient() { // from class: com.pierfrancescosoffritti.youtubeplayer.YouTubePlayer.1
            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                ProductionEnv.debugLog("ytplayer", "js console: " + consoleMessage.message());
                return false;
            }
        });
        setWebViewClient(new b(m52Var));
        loadDataWithBaseURL("https://www.youtube.com", str, "text/html", "utf-8", null);
    }

    public void k(Caption caption) {
        this.a.post(new f(caption));
    }

    public void l(String str, float f2) {
        this.a.post(new c(str, f2));
    }

    public void m() {
        this.a.post(new e());
    }

    public void n() {
        this.a.post(new d());
    }

    public final boolean o() {
        return GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.getAppContext().getPackageName() + "_preferences", 0).getBoolean("setting_use_local_webview", false);
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                if (gj8.a(this.e, motionEvent.getRawX(), this.f, motionEvent.getRawY())) {
                    i();
                }
            }
        } else {
            this.e = motionEvent.getRawX();
            this.f = motionEvent.getRawY();
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean p(g gVar) {
        return this.b.remove(gVar);
    }

    public final void q(String str) {
        if (this.g) {
            return;
        }
        try {
            loadUrl(str);
        } catch (NullPointerException e2) {
            ProductionEnv.throwExceptForDebugging(new Exception("WebView 'origin url is : " + getOriginalUrl(), e2));
        }
    }

    public void r(int i) {
        this.a.post(new a(i));
    }

    public void setOnPlayBackClickListener(View.OnClickListener onClickListener) {
        this.c = onClickListener;
    }

    public YouTubePlayer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YouTubePlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = -1;
        this.h = false;
        this.a = new Handler(Looper.getMainLooper());
        this.b = new HashSet();
    }

    /* loaded from: classes3.dex */
    public class b extends v70 {
        public final /* synthetic */ m52 b;

        public b(m52 m52Var) {
            this.b = m52Var;
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            super.onLoadResource(webView, str);
            ProductionEnv.debugLog("ytplayer", "load url: " + str);
            this.b.c();
            this.b.i(new n42.c(str));
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            ProductionEnv.debugLog("ytplayer", "page finished, url: " + str);
            if (YouTubePlayer.this.d == 1) {
                YouTubePlayer.this.d = -1;
                webView.getSettings().setCacheMode(-1);
            }
        }

        @Override // o.v70, android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            m52 m52Var = this.b;
            m52Var.i(new n42.c("page start " + str));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            ProductionEnv.errorLog("ytplayer", String.format(Locale.ENGLISH, "youtube player received error, error code: %d, description: %s, failing url: %s", Integer.valueOf(i), str, str2));
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            int errorCode;
            CharSequence description;
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (Build.VERSION.SDK_INT >= 23) {
                Locale locale = Locale.ENGLISH;
                errorCode = webResourceError.getErrorCode();
                Integer valueOf = Integer.valueOf(errorCode);
                description = webResourceError.getDescription();
                ProductionEnv.errorLog("ytplayer", String.format(locale, "youtube player received resources error, error code: %d, description: %s, failing url: %s", valueOf, description, webResourceRequest.getUrl()));
            }
        }
    }
}
