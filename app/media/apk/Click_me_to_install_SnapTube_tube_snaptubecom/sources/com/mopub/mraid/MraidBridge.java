package com.mopub.mraid;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mopub.mraid.CloseableLayout;
import com.mopub.mraid.b;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.av4;
import o.b31;
import o.c26;
import o.fw4;
import o.jw4;
import o.kw4;
import o.rs8;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class MraidBridge {
    public final AdReport a;
    public final PlacementType b;
    public final fw4 c;
    public e d;
    public MraidWebView e;
    public rs8 f;
    public boolean g;
    public final WebViewClient h;

    /* loaded from: classes3.dex */
    public static class MraidWebView extends BaseWebView {
        public b c;
        public com.mopub.mraid.b d;
        public boolean e;

        /* loaded from: classes3.dex */
        public class a implements b.e {
            public a() {
            }

            @Override // com.mopub.mraid.b.e
            public void a(List list, List list2) {
                c26.a(list);
                c26.a(list2);
                MraidWebView mraidWebView = MraidWebView.this;
                mraidWebView.setMraidViewable(list.contains(mraidWebView));
            }
        }

        /* loaded from: classes3.dex */
        public interface b {
            void b(boolean z);
        }

        public MraidWebView(Context context) {
            super(context);
            boolean z;
            if (Build.VERSION.SDK_INT <= 22) {
                if (getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.e = z;
                return;
            }
            this.d = new com.mopub.mraid.b(context);
            this.d.j(new a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMraidViewable(boolean z) {
            if (this.e == z) {
                return;
            }
            this.e = z;
            b bVar = this.c;
            if (bVar != null) {
                bVar.b(z);
            }
        }

        public boolean d() {
            return this.e;
        }

        @Override // com.mopub.mraid.BaseWebView, android.webkit.WebView
        public void destroy() {
            super.destroy();
            this.d = null;
            this.c = null;
        }

        @Override // android.webkit.WebView, android.view.View
        public void onVisibilityChanged(View view, int i) {
            super.onVisibilityChanged(view, i);
            com.mopub.mraid.b bVar = this.d;
            boolean z = false;
            if (bVar == null) {
                if (i == 0) {
                    z = true;
                }
                setMraidViewable(z);
            } else if (i == 0) {
                bVar.f();
                this.d.e(view, this, 0, 0, 1);
            } else {
                bVar.g(this);
                setMraidViewable(false);
            }
        }

        public void setVisibilityChangedListener(@Nullable b bVar) {
            this.c = bVar;
        }
    }

    /* loaded from: classes3.dex */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            MraidBridge.this.f.onTouchEvent(motionEvent);
            int action = motionEvent.getAction();
            if ((action == 0 || action == 1) && !view.hasFocus()) {
                view.requestFocus();
                return false;
            }
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public class b implements MraidWebView.b {
        public b() {
        }

        @Override // com.mopub.mraid.MraidBridge.MraidWebView.b
        public void b(boolean z) {
            if (MraidBridge.this.d != null) {
                MraidBridge.this.d.b(z);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c extends kw4 {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(final WebView webView, String str) {
            webView.postDelayed(new Runnable() { // from class: o.aw4
                @Override // java.lang.Runnable
                public final void run() {
                    webView.loadUrl("javascript:(function() { var iframe = document.querySelector('iframe');\nvar doc = iframe ? iframe.contentWindow.document : document;\nvar anchors = doc.querySelectorAll('a'); \nfor( i = 0; i < anchors.length; i++) { \nvar anchor_item = anchors[i]; \nanchor_item.target=\"_blank\"; \n}})()");
                }
            }, 100L);
            MraidBridge.this.i();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // o.kw4, android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            MraidBridge.this.j(renderProcessGoneDetail);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return MraidBridge.this.k(str);
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MraidJavascriptCommand.values().length];
            a = iArr;
            try {
                iArr[MraidJavascriptCommand.CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MraidJavascriptCommand.RESIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[MraidJavascriptCommand.EXPAND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MraidJavascriptCommand.USE_CUSTOM_CLOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MraidJavascriptCommand.OPEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[MraidJavascriptCommand.SET_ORIENTATION_PROPERTIES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[MraidJavascriptCommand.PLAY_VIDEO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[MraidJavascriptCommand.STORE_PICTURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[MraidJavascriptCommand.CREATE_CALENDAR_EVENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[MraidJavascriptCommand.UNSPECIFIED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
        void a();

        void b(boolean z);

        void c(MoPubErrorCode moPubErrorCode);

        boolean d(String str, JsResult jsResult);

        void e(URI uri, boolean z);

        boolean f(ConsoleMessage consoleMessage);

        void g();

        void h(URI uri);

        void i(boolean z, MraidOrientation mraidOrientation);

        void j(int i, int i2, int i3, int i4, CloseableLayout.ClosePosition closePosition, boolean z);

        void k(URI uri);

        void l(boolean z);

        void m();
    }

    public MraidBridge(AdReport adReport, PlacementType placementType) {
        this(adReport, placementType, new fw4());
    }

    public final int A(String str) {
        try {
            return Integer.parseInt(str, 10);
        } catch (NumberFormatException unused) {
            throw new MraidCommandException("Invalid numeric parameter: " + str);
        }
    }

    public final URI B(String str) {
        if (str != null) {
            try {
                return new URI(str);
            } catch (URISyntaxException unused) {
                throw new MraidCommandException("Invalid URL parameter: " + str);
            }
        }
        throw new MraidCommandException("Parameter cannot be null");
    }

    public final URI C(String str, URI uri) {
        if (str == null) {
            return uri;
        }
        return B(str);
    }

    public void D(MraidJavascriptCommand mraidJavascriptCommand, Map map) {
        if (mraidJavascriptCommand.requiresClick(this.b) && !n()) {
            throw new MraidCommandException("Cannot execute this command unless the user clicks");
        }
        if (this.d != null) {
            if (this.e != null) {
                switch (d.a[mraidJavascriptCommand.ordinal()]) {
                    case 1:
                        this.d.a();
                        return;
                    case 2:
                        this.d.j(e(A((String) map.get("width")), 0, DefaultOggSeeker.MATCH_BYTE_RANGE), e(A((String) map.get("height")), 0, DefaultOggSeeker.MATCH_BYTE_RANGE), e(A((String) map.get("offsetX")), -100000, DefaultOggSeeker.MATCH_BYTE_RANGE), e(A((String) map.get("offsetY")), -100000, DefaultOggSeeker.MATCH_BYTE_RANGE), y((String) map.get("customClosePosition"), CloseableLayout.ClosePosition.TOP_RIGHT), x((String) map.get("allowOffscreen"), true));
                        return;
                    case 3:
                        this.d.e(C((String) map.get("url"), null), x((String) map.get("shouldUseCustomClose"), false));
                        return;
                    case 4:
                        this.d.l(x((String) map.get("shouldUseCustomClose"), false));
                        return;
                    case 5:
                        this.d.h(B((String) map.get("url")));
                        return;
                    case 6:
                        this.d.i(w((String) map.get(SnapAdConstants.KEY_ALLOW_ORI_CHANGE)), z((String) map.get(SnapAdConstants.KEY_FORCE_ORI)));
                        return;
                    case 7:
                        this.d.k(B((String) map.get("uri")));
                        return;
                    case 8:
                    case 9:
                        throw new MraidCommandException("Unsupported MRAID Javascript command");
                    case 10:
                        throw new MraidCommandException("Unspecified MRAID Javascript command");
                    default:
                        return;
                }
            }
            throw new MraidCommandException("The current WebView is being destroyed");
        }
        throw new MraidCommandException("Invalid state to execute this command");
    }

    public void E(String str) {
        MraidWebView mraidWebView = this.e;
        if (mraidWebView == null) {
            return;
        }
        this.g = false;
        mraidWebView.loadDataWithBaseURL(Format.DOWNLOAD_HTTP + b31.a + "/", str, "text/html", "UTF-8", null);
    }

    public void F(String str) {
        MraidWebView mraidWebView = this.e;
        if (mraidWebView == null) {
            return;
        }
        this.g = false;
        mraidWebView.loadUrl(str);
    }

    public void G(e eVar) {
        this.d = eVar;
    }

    public final String H(Rect rect) {
        return rect.left + RequestTimeModel.DELIMITER + rect.top + RequestTimeModel.DELIMITER + rect.width() + RequestTimeModel.DELIMITER + rect.height();
    }

    public final String I(Rect rect) {
        return rect.width() + RequestTimeModel.DELIMITER + rect.height();
    }

    public void d(MraidWebView mraidWebView) {
        this.e = mraidWebView;
        mraidWebView.getSettings().setJavaScriptEnabled(true);
        if (this.b == PlacementType.INTERSTITIAL) {
            mraidWebView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        this.e.setScrollContainer(false);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setHorizontalScrollBarEnabled(false);
        this.e.setBackgroundColor(0);
        this.e.setWebViewClient(this.h);
        this.e.setWebChromeClient(new WebChromeClient() { // from class: com.mopub.mraid.MraidBridge.1

            /* renamed from: com.mopub.mraid.MraidBridge$1$a */
            /* loaded from: classes3.dex */
            public class a extends WebViewClient {
                public final /* synthetic */ WebView a;

                public a(WebView webView) {
                    this.a = webView;
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (MraidBridge.this.d != null) {
                        MraidBridge.this.d.h(URI.create(str));
                    } else {
                        Context applicationContext = this.a.getContext().getApplicationContext();
                        Uri parse = Uri.parse(str);
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(parse);
                        try {
                            intent.addFlags(268435456);
                            applicationContext.startActivity(intent);
                        } catch (Exception unused) {
                        }
                    }
                    return true;
                }
            }

            @Override // android.webkit.WebChromeClient
            public Bitmap getDefaultVideoPoster() {
                Bitmap bitmap;
                try {
                    bitmap = super.getDefaultVideoPoster();
                } catch (Exception unused) {
                    bitmap = null;
                }
                if (bitmap == null) {
                    return Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
                }
                return bitmap;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(@NonNull ConsoleMessage consoleMessage) {
                if (MraidBridge.this.d != null) {
                    return MraidBridge.this.d.f(consoleMessage);
                }
                return super.onConsoleMessage(consoleMessage);
            }

            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
                WebView webView2 = new WebView(webView.getContext());
                ((WebView.WebViewTransport) message.obj).setWebView(webView2);
                message.sendToTarget();
                webView2.setWebViewClient(new a(webView));
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
                if (MraidBridge.this.d != null) {
                    return MraidBridge.this.d.d(str2, jsResult);
                }
                return super.onJsAlert(webView, str, str2, jsResult);
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
            }
        });
        this.f = new rs8(this.e.getContext(), this.e, this.a);
        this.e.setOnTouchListener(new a());
        this.e.setVisibilityChangedListener(new b());
    }

    public final int e(int i, int i2, int i3) {
        if (i >= i2 && i <= i3) {
            return i;
        }
        throw new MraidCommandException("Integer parameter out of range: " + i);
    }

    public void f() {
        MraidWebView mraidWebView = this.e;
        if (mraidWebView != null) {
            mraidWebView.destroy();
            this.e = null;
        }
    }

    public final void g(MraidJavascriptCommand mraidJavascriptCommand, String str) {
        l("window.mraidbridge.notifyErrorEvent(" + JSONObject.quote(mraidJavascriptCommand.toJavascriptString()) + ", " + JSONObject.quote(str) + ")");
    }

    public final void h(MraidJavascriptCommand mraidJavascriptCommand) {
        l("window.mraidbridge.nativeCallComplete(" + JSONObject.quote(mraidJavascriptCommand.toJavascriptString()) + ")");
    }

    public final void i() {
        if (this.g) {
            return;
        }
        this.g = true;
        e eVar = this.d;
        if (eVar != null) {
            eVar.g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(android.webkit.RenderProcessGoneDetail r2) {
        /*
            r1 = this;
            if (r2 == 0) goto Lb
            boolean r2 = o.zv4.a(r2)
            if (r2 == 0) goto Lb
            com.mopub.mraid.MoPubErrorCode r2 = com.mopub.mraid.MoPubErrorCode.RENDER_PROCESS_GONE_WITH_CRASH
            goto Ld
        Lb:
            com.mopub.mraid.MoPubErrorCode r2 = com.mopub.mraid.MoPubErrorCode.RENDER_PROCESS_GONE_UNSPECIFIED
        Ld:
            r1.f()
            com.mopub.mraid.MraidBridge$e r0 = r1.d
            if (r0 == 0) goto L17
            r0.c(r2)
        L17:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mopub.mraid.MraidBridge.j(android.webkit.RenderProcessGoneDetail):void");
    }

    public boolean k(String str) {
        e eVar;
        try {
            new URI(str);
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            if ("mopub".equals(scheme)) {
                if ("failLoad".equals(host) && this.b == PlacementType.INLINE && (eVar = this.d) != null) {
                    eVar.m();
                }
                return true;
            }
            if (n() && !CampaignEx.JSON_KEY_MRAID.equals(scheme)) {
                try {
                    parse = Uri.parse("mraid://open?url=" + URLEncoder.encode(str, "UTF-8"));
                    host = parse.getHost();
                    scheme = parse.getScheme();
                } catch (UnsupportedEncodingException unused) {
                    g(MraidJavascriptCommand.OPEN, "Non-mraid URL is invalid");
                    return false;
                }
            }
            if (!CampaignEx.JSON_KEY_MRAID.equals(scheme)) {
                return false;
            }
            MraidJavascriptCommand fromJavascriptString = MraidJavascriptCommand.fromJavascriptString(host);
            try {
                D(fromJavascriptString, av4.a(parse));
            } catch (MraidCommandException | IllegalArgumentException e2) {
                g(fromJavascriptString, e2.getMessage());
            }
            h(fromJavascriptString);
            return true;
        } catch (URISyntaxException unused2) {
            g(MraidJavascriptCommand.UNSPECIFIED, "Mraid command sent an invalid URL");
            return true;
        }
    }

    public void l(String str) {
        MraidWebView mraidWebView = this.e;
        if (mraidWebView == null) {
            return;
        }
        mraidWebView.loadUrl("javascript:" + str);
    }

    public boolean m() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    public boolean n() {
        rs8 rs8Var = this.f;
        if (rs8Var != null && rs8Var.a()) {
            return true;
        }
        return false;
    }

    public boolean o() {
        return this.g;
    }

    public boolean p() {
        MraidWebView mraidWebView = this.e;
        if (mraidWebView != null && mraidWebView.d()) {
            return true;
        }
        return false;
    }

    public void q(PlacementType placementType) {
        l("mraidbridge.setPlacementType(" + JSONObject.quote(placementType.toJavascriptString()) + ")");
    }

    public void r() {
        l("mraidbridge.notifyReadyEvent();");
    }

    public void s(jw4 jw4Var) {
        l("mraidbridge.setScreenSize(" + I(jw4Var.g()) + ");mraidbridge.setMaxSize(" + I(jw4Var.f()) + ");mraidbridge.setCurrentPosition(" + H(jw4Var.b()) + ");mraidbridge.setDefaultPosition(" + H(jw4Var.d()) + ")");
        StringBuilder sb = new StringBuilder();
        sb.append("mraidbridge.notifySizeChangeEvent(");
        sb.append(I(jw4Var.b()));
        sb.append(")");
        l(sb.toString());
    }

    public void t(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        l("mraidbridge.setSupports(" + z + RequestTimeModel.DELIMITER + z2 + RequestTimeModel.DELIMITER + z3 + RequestTimeModel.DELIMITER + z4 + RequestTimeModel.DELIMITER + z5 + ")");
    }

    public void u(ViewState viewState) {
        l("mraidbridge.setState(" + JSONObject.quote(viewState.toJavascriptString()) + ")");
    }

    public void v(boolean z) {
        l("mraidbridge.setIsViewable(" + z + ")");
    }

    public final boolean w(String str) {
        if ("true".equals(str)) {
            return true;
        }
        if ("false".equals(str)) {
            return false;
        }
        throw new MraidCommandException("Invalid boolean parameter: " + str);
    }

    public final boolean x(String str, boolean z) {
        if (str == null) {
            return z;
        }
        return w(str);
    }

    public final CloseableLayout.ClosePosition y(String str, CloseableLayout.ClosePosition closePosition) {
        if (TextUtils.isEmpty(str)) {
            return closePosition;
        }
        if (str.equals("top-left")) {
            return CloseableLayout.ClosePosition.TOP_LEFT;
        }
        if (str.equals("top-right")) {
            return CloseableLayout.ClosePosition.TOP_RIGHT;
        }
        if (str.equals("center")) {
            return CloseableLayout.ClosePosition.CENTER;
        }
        if (str.equals("bottom-left")) {
            return CloseableLayout.ClosePosition.BOTTOM_LEFT;
        }
        if (str.equals("bottom-right")) {
            return CloseableLayout.ClosePosition.BOTTOM_RIGHT;
        }
        if (str.equals("top-center")) {
            return CloseableLayout.ClosePosition.TOP_CENTER;
        }
        if (str.equals("bottom-center")) {
            return CloseableLayout.ClosePosition.BOTTOM_CENTER;
        }
        throw new MraidCommandException("Invalid close position: " + str);
    }

    public final MraidOrientation z(String str) {
        if (SnapAdConstants.VALUE_ORI_PORTRAIT.equals(str)) {
            return MraidOrientation.PORTRAIT;
        }
        if (SnapAdConstants.VALUE_ORI_LANDSCAPE.equals(str)) {
            return MraidOrientation.LANDSCAPE;
        }
        if ("none".equals(str)) {
            return MraidOrientation.NONE;
        }
        throw new MraidCommandException("Invalid orientation: " + str);
    }

    public MraidBridge(AdReport adReport, PlacementType placementType, fw4 fw4Var) {
        this.h = new c();
        this.a = adReport;
        this.b = placementType;
        this.c = fw4Var;
    }
}
