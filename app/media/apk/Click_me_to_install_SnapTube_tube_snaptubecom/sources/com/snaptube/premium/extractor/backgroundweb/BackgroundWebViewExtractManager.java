package com.snaptube.premium.extractor.backgroundweb;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.snaptube.extractor.pluginlib.sites.extract.BackgroundWebExtractProvider;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.extractor.backgroundweb.BackgroundWebViewExtractManager;
import com.snaptube.premium.web.NoCrashWebView;
import com.snaptube.premium.webview.c;
import com.snaptube.util.ProductionEnv;
import o.cr3;
import o.i14;
import o.o18;
import o.sr8;
import o.tu2;
import o.wz;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class BackgroundWebViewExtractManager {
    public static NoCrashWebView b;
    public static sr8 c;
    public static c d;
    public static final BackgroundWebViewExtractManager a = new BackgroundWebViewExtractManager();
    public static final i14 e = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.extractor.backgroundweb.BackgroundWebViewExtractManager$webViewDelegate$2
        @Override // o.tu2
        @NotNull
        public final wz invoke() {
            return new wz();
        }
    });
    public static final b f = new b(Looper.getMainLooper());
    public static final a g = new a(Looper.getMainLooper());

    /* loaded from: classes4.dex */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            cr3.f(message, "msg");
            int i = message.what;
            ProductionEnv.d("BackgroundWebViewExtractManager", "extractHandler >> " + i);
            int i2 = message.what;
            if (i2 != 1000) {
                if (i2 == 1001) {
                    BackgroundWebViewExtractManager.a.p();
                    return;
                }
                return;
            }
            BackgroundWebViewExtractManager backgroundWebViewExtractManager = BackgroundWebViewExtractManager.a;
            Object obj = message.obj;
            cr3.d(obj, "null cannot be cast to non-null type kotlin.String");
            backgroundWebViewExtractManager.m((String) obj);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            cr3.f(message, "msg");
            int i = message.what;
            ProductionEnv.d("BackgroundWebViewExtractManager", "jsHandler >> " + i);
            if (message.what == 36) {
                Object obj = message.obj;
                cr3.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                BackgroundWebViewExtractManager backgroundWebViewExtractManager = BackgroundWebViewExtractManager.a;
                backgroundWebViewExtractManager.j((JSONObject) obj);
                backgroundWebViewExtractManager.l();
            }
        }
    }

    public static final void k(JSONObject jSONObject) {
        cr3.f(jSONObject, "$extractResult");
        BackgroundWebExtractProvider.getInstance().sendBackgroundWebResultToExtractor(jSONObject.toString());
    }

    public final boolean f() {
        return c.k();
    }

    public final NoCrashWebView g() {
        return b;
    }

    public final wz h() {
        return (wz) e.getValue();
    }

    public final void i(NoCrashWebView noCrashWebView) {
        ProductionEnv.d("BackgroundWebViewExtractManager", "initWebView >> " + noCrashWebView);
        c = new sr8(h(), noCrashWebView, System.currentTimeMillis());
        if (c.k()) {
            c cVar = new c(f, null);
            d = cVar;
            cVar.z(PhoenixApplication.y(), noCrashWebView);
            h().a(d);
        }
    }

    public final void j(final JSONObject jSONObject) {
        o18.g(new Runnable() { // from class: o.xz
            @Override // java.lang.Runnable
            public final void run() {
                BackgroundWebViewExtractManager.k(jSONObject);
            }
        });
    }

    public final void l() {
        sr8 sr8Var = c;
        if (sr8Var != null) {
            sr8Var.f("about:blank");
        }
    }

    public final void m(String str) {
        q();
        r();
        if (b == null) {
            b = n();
        }
        NoCrashWebView noCrashWebView = b;
        if (noCrashWebView != null) {
            if (c == null) {
                a.i(noCrashWebView);
            }
            a.h().b(str);
            sr8 sr8Var = c;
            if (sr8Var != null) {
                sr8Var.f(str);
            }
        }
    }

    public final NoCrashWebView n() {
        try {
            return (NoCrashWebView) com.snaptube.premium.web.a.d(PhoenixApplication.y(), NoCrashWebView.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void o(String str) {
        cr3.f(str, "url");
        a aVar = g;
        aVar.sendMessage(aVar.obtainMessage(1000, str));
    }

    public final void p() {
        NoCrashWebView noCrashWebView = b;
        ProductionEnv.d("BackgroundWebViewExtractManager", "releaseWebView >> " + noCrashWebView);
        sr8 sr8Var = c;
        if (sr8Var != null) {
            sr8Var.g();
        }
        c = null;
        b = null;
    }

    public final void q() {
        g.removeMessages(1001);
    }

    public final void r() {
        g.sendEmptyMessageDelayed(1001, 180000L);
    }
}
