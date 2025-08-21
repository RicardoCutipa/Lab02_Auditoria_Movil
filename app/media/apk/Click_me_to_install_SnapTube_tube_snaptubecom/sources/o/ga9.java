package o;

import android.content.Context;
import android.content.Intent;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.base.utils.RxBus;
/* loaded from: classes4.dex */
public final class ga9 {
    public static final ga9 a = new ga9();
    public static final Runnable b = new Runnable() { // from class: o.fa9
        @Override // java.lang.Runnable
        public final void run() {
            ga9.h();
        }
    };

    public static final void d(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "fromV2");
        f(context, str, null, null, 12, null);
    }

    public static final void e(Context context, String str, String str2, Intent intent) {
        cr3.f(context, "context");
        cr3.f(str, "fromV2");
        NavigationManager.j1(context, intent, str2, null, str);
        k3.d(str);
    }

    public static /* synthetic */ void f(Context context, String str, String str2, Intent intent, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = str;
        }
        if ((i & 8) != 0) {
            intent = null;
        }
        e(context, str, str2, intent);
    }

    public static final void h() {
        if (!PhoenixApplication.B().b().p().isYTLogin()) {
            a.b(null);
            return;
        }
        RxBus.d().i(new RxBus.d(1050, (Object) null));
        bo6.K().g(new ReportPropertyBuilder().setEventName("YouTubeAccount").setProperty("from", "webview_youtube_sign_in").setAction("login_success"));
    }

    public final void b(t69 t69Var) {
        PhoenixApplication.B().b().r().a(t69Var);
        RxBus.d().i(new RxBus.d(1050, (Object) null));
    }

    public final WebViewClient c(WebView webView, WebViewClient webViewClient) {
        cr3.f(webView, "webView");
        return PhoenixApplication.B().b().p().getYTLoginObserverClientFixed(webView, webViewClient, b);
    }

    public final boolean g() {
        return PhoenixApplication.B().b().r().d();
    }
}
