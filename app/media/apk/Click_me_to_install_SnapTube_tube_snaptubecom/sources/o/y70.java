package o;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.snaptube.premium.webview.f;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public abstract class y70 extends f.a {
    public static final a e = new a(null);
    public final Activity c;
    public boolean d;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public y70(Activity activity) {
        cr3.f(activity, "activity");
        this.c = activity;
    }

    public static final void h(y70 y70Var, String str) {
        cr3.f(y70Var, "this$0");
        if (y70Var.c() != null && !TextUtils.equals(y70Var.c().getUrl(), str)) {
            String url = y70Var.c().getUrl();
            ProductionEnv.debugLog("YtbWebInterceptor", "reload url: " + url);
            y70Var.c().reload();
        }
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void A(WebView webView, String str, boolean z) {
        super.A(webView, str, z);
        if (!z && k(str)) {
            if (this.d) {
                ProductionEnv.debugLog("YtbWebInterceptor", "url intercepted: " + str);
                f(str);
            }
            g(str);
        }
    }

    public abstract void f(String str);

    public final void g(final String str) {
        c().stopLoading();
        if (!c().canGoBack() && k(c().getUrl())) {
            i70 i70Var = i70.a;
            tw7 m = i70Var.m();
            if (m != null) {
                i70Var.D(m);
            }
            this.c.finish();
            return;
        }
        c().goBack();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: o.x70
            @Override // java.lang.Runnable
            public final void run() {
                y70.h(y70.this, str);
            }
        }, 200L);
    }

    public abstract boolean k(String str);

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void onPause() {
        this.d = false;
    }

    @Override // com.snaptube.premium.webview.f.a, com.snaptube.premium.webview.f
    public void onResume() {
        this.d = true;
    }
}
