package o;

import android.webkit.CookieManager;
import com.snaptube.util.ProductionEnv;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class wc2 extends q {
    @Override // o.q
    public boolean a(String str) {
        try {
            String cookie = CookieManager.getInstance().getCookie(str);
            ProductionEnv.d("LoginDelegate", "isLogin: " + cookie);
            cr3.e(cookie, "isLogin$lambda$0");
            return StringsKt__StringsKt.R(cookie, "c_user", false, 2, null);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // o.q
    public boolean b(String str) {
        return qd7.a(str);
    }
}
