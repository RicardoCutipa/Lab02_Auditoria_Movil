package o;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class wa0 {
    public static final b a = new b(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public final WebView a;

        public a(WebView webView) {
            cr3.f(webView, "webView");
            this.a = webView;
        }

        @JavascriptInterface
        public final void getBase64FromBlobData(@NotNull String str, @NotNull String str2) {
            cr3.f(str, "base64Data");
            cr3.f(str2, "url");
            ya0 a = za0.a.a(str2);
            if (a != null) {
                a.c(str2, str);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public b() {
        }

        public final ya0 a(String str) {
            cr3.f(str, "url");
            return za0.a.a(str);
        }

        public final void b(WebView webView) {
            cr3.f(webView, "webview");
            webView.addJavascriptInterface(new a(webView), "BlobDownloader");
        }

        public final boolean c(String str) {
            cr3.f(str, "url");
            if (!wq7.M(str, "blob", false, 2, null) || a(str) == null) {
                return false;
            }
            return true;
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }
}
