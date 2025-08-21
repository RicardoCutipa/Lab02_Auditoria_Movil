package o;

import android.text.TextUtils;
import android.webkit.WebView;
import com.dywx.hybrid.bridge.ResultObject;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class p05 {
    public String a;
    public String b;
    public String c;
    public String d;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public final /* synthetic */ WebView a;

        public a(WebView webView) {
            this.a = webView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.loadUrl(p05.this.toString());
        }
    }

    public p05(String str) {
        this.a = str;
    }

    public static p05 b(String str) {
        return new p05(str);
    }

    public void a(WebView webView) {
        de1.e(webView, "[>>] " + toString());
        webView.post(new a(webView));
    }

    public void c(String str, ResultObject resultObject, WebView webView) {
        if (TextUtils.isEmpty(this.a)) {
            this.a = "SnappeaJS";
        }
        this.c = str;
        if (resultObject != null) {
            this.d = new b03().x(resultObject);
        }
        a(webView);
    }

    public p05 d(String str) {
        this.b = str;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("javascript:");
        if (!TextUtils.isEmpty(this.a)) {
            sb.append(this.a + ".");
        }
        if (TextUtils.isEmpty(this.b)) {
            this.b = "invokeWeb";
        }
        sb.append(this.b + "(");
        if (!TextUtils.isEmpty(this.c)) {
            sb.append("'" + this.c + "'");
        }
        if (!TextUtils.isEmpty(this.d)) {
            sb.append(RequestTimeModel.DELIMITER + JSONObject.quote(this.d));
        }
        sb.append(")");
        return sb.toString();
    }
}
