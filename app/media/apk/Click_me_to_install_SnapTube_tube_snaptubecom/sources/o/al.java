package o;

import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public abstract class al {
    @DoNotInline
    @Deprecated
    public static int a(@NonNull WebSettings webSettings) {
        int forceDark;
        forceDark = webSettings.getForceDark();
        return forceDark;
    }

    @Nullable
    @DoNotInline
    public static WebViewRenderProcess b(@NonNull WebView webView) {
        WebViewRenderProcess webViewRenderProcess;
        webViewRenderProcess = webView.getWebViewRenderProcess();
        return webViewRenderProcess;
    }

    @Nullable
    @DoNotInline
    public static WebViewRenderProcessClient c(@NonNull WebView webView) {
        WebViewRenderProcessClient webViewRenderProcessClient;
        webViewRenderProcessClient = webView.getWebViewRenderProcessClient();
        return webViewRenderProcessClient;
    }

    @DoNotInline
    @Deprecated
    public static void d(@NonNull WebSettings webSettings, int i) {
        webSettings.setForceDark(i);
    }

    @DoNotInline
    public static void e(@NonNull WebView webView, @NonNull Executor executor, @Nullable vz8 vz8Var) {
        wz8 wz8Var;
        if (vz8Var != null) {
            wz8Var = new wz8(vz8Var);
        } else {
            wz8Var = null;
        }
        webView.setWebViewRenderProcessClient(executor, wz8Var);
    }

    @DoNotInline
    public static void f(@NonNull WebView webView, @Nullable vz8 vz8Var) {
        wz8 wz8Var;
        if (vz8Var != null) {
            wz8Var = new wz8(vz8Var);
        } else {
            wz8Var = null;
        }
        webView.setWebViewRenderProcessClient(wz8Var);
    }

    @DoNotInline
    public static boolean g(@NonNull WebViewRenderProcess webViewRenderProcess) {
        boolean terminate;
        terminate = webViewRenderProcess.terminate();
        return terminate;
    }
}
