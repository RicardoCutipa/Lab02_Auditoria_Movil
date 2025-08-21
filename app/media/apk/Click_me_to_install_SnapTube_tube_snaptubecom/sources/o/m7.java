package o;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes4.dex */
public class m7 {
    public boolean b;
    public Map a = new WeakHashMap();
    public boolean c = true;

    public final boolean a(String str) {
        if (!this.b && l7.a()) {
            if (!this.a.containsKey(str)) {
                boolean b = aj8.b(str);
                this.a.put(str, Boolean.valueOf(b));
                return b;
            }
            return ((Boolean) this.a.get(str)).booleanValue();
        }
        return false;
    }

    public void b(String str) {
        this.b = l7.e(str);
    }

    public void c(boolean z) {
        this.c = z;
    }

    public WebResourceResponse d(WebView webView, String str) {
        if (this.c && a(str)) {
            return k0.b();
        }
        return null;
    }
}
