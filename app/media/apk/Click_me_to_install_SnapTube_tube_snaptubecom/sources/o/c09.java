package o;

import android.content.Context;
import android.webkit.WebView;
import androidx.webkit.WebSettingsCompat;
import androidx.webkit.WebViewFeature;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class c09 {
    public static final c09 a = new c09();

    public static final void a(Context context, WebView webView) {
        cr3.f(context, "context");
        cr3.f(webView, "webView");
        try {
            if (ai.e()) {
                a.c(context, webView);
            } else {
                a.b(context, webView);
            }
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("WebViewUnsupportedOperationException", e);
        }
    }

    public final void b(Context context, WebView webView) {
        int i = 0;
        if (WebViewFeature.a("FORCE_DARK_STRATEGY")) {
            WebSettingsCompat.d(webView.getSettings(), 0);
        }
        if (WebViewFeature.a("FORCE_DARK")) {
            int k = v45.k();
            if (k != 1 && (k == 2 || v45.o(context))) {
                i = 2;
            }
            WebSettingsCompat.c(webView.getSettings(), i);
        }
    }

    public final void c(Context context, WebView webView) {
        int k = v45.k();
        boolean z = true;
        if (k != 1) {
            if (k != 2) {
                z = v45.o(context);
            }
        } else {
            z = false;
        }
        WebSettingsCompat.b(webView.getSettings(), z);
    }
}
