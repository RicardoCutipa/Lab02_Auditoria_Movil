package o;

import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public abstract class bu3 {
    public static final void a(WebView webView, String str, String str2, String str3) {
        cr3.f(webView, "<this>");
        cr3.f(str, "className");
        cr3.f(str2, "method");
        cr3.f(str3, DbParams.KEY_CHANNEL_RESULT);
        ProductionEnv.d("callBackToJs", "callBackToJs: javascript:SnappeaJS.invokeWeb('" + str + "/" + str2 + "', '" + str3 + "')");
        webView.loadUrl("javascript:SnappeaJS.invokeWeb('" + str + "/" + str2 + "', '" + str3 + "')");
    }
}
