package o;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.plugin.util.WebViewHeadConfigure;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import o.b23;
import o.di6;
/* loaded from: classes3.dex */
public class lz8 {
    public static Map g = new HashMap();
    public static lz8 h = new lz8();
    public volatile String a;
    public ee5 d;
    public WebViewHeadConfigure e = new WebViewHeadConfigure();
    public final String[] f = {"snssdk", "market://", "/foryou?"};
    public String c = b(10);
    public String b = nx5.f();

    public lz8() {
        if (nx5.h()) {
            this.b += this.c;
        }
        g.put("x-requested-with", this.b);
        this.d = new ee5();
    }

    public static lz8 f() {
        return h;
    }

    public WebResourceResponse a(String str, Map map) {
        InputStream byteStream;
        try {
            b23.a aVar = new b23.a();
            for (Map.Entry entry : map.entrySet()) {
                aVar.a((String) entry.getKey(), (String) entry.getValue());
            }
            gk6 execute = FirebasePerfOkHttpClient.execute(this.d.a(new di6.a().i(aVar.f()).s(str.trim()).b()));
            hk6 a = execute.a();
            if (a == null) {
                byteStream = null;
            } else {
                byteStream = a.byteStream();
            }
            return new WebResourceResponse(d(execute), c(execute), byteStream);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String b(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append((int) (97 + (random.nextFloat() * 26)));
        }
        return sb.toString();
    }

    public final String c(gk6 gk6Var) {
        Charset c;
        fp4 e = e(gk6Var);
        if (e == null || (c = e.c()) == null || c.toString() == null) {
            return "utf-8";
        }
        return c.toString().toLowerCase();
    }

    public final String d(gk6 gk6Var) {
        fp4 e = e(gk6Var);
        if (e == null) {
            return null;
        }
        return e.j() + "/" + e.i();
    }

    public final fp4 e(gk6 gk6Var) {
        hk6 a;
        if (gk6Var == null || (a = gk6Var.a()) == null) {
            return null;
        }
        return a.contentType();
    }

    public final boolean g(Context context) {
        return h(((TelephonyManager) context.getSystemService(AttributeType.PHONE)).getNetworkOperatorName());
    }

    public final boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return Pattern.matches(nx5.d(), str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean i(String str) {
        if (!nx5.g()) {
            return false;
        }
        try {
            return Pattern.matches(nx5.e(), str);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean j(String str) {
        String[] strArr;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : this.f) {
            if (str.contains("tiktok") && str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public void k(WebView webView, String str) {
        HashMap hashMap = new HashMap();
        Map a = this.e.a(str);
        if (a != null) {
            hashMap.putAll(a);
        }
        if (i(str) && g(webView.getContext())) {
            hashMap.putAll(g);
        }
        if (!hashMap.isEmpty()) {
            webView.loadUrl(str, hashMap);
        } else {
            webView.loadUrl(str);
        }
    }

    public WebResourceResponse l(WebView webView, String str) {
        InputStream byteStream;
        if (nx5.i() && i(str) && h(this.a)) {
            try {
                gk6 execute = FirebasePerfOkHttpClient.execute(this.d.a(new di6.a().s(str.trim()).a("x-requested-with", this.b).b()));
                hk6 a = execute.a();
                if (a == null) {
                    byteStream = null;
                } else {
                    byteStream = a.byteStream();
                }
                return new WebResourceResponse(d(execute), c(execute), byteStream);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public boolean m(WebView webView, String str) {
        if (j(str)) {
            return true;
        }
        if (i(str) && g(webView.getContext())) {
            webView.loadUrl(str, g);
            return true;
        }
        return false;
    }
}
