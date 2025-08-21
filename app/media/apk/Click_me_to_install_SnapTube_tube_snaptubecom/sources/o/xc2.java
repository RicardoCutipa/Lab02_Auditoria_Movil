package o;

import android.webkit.CookieManager;
import com.snaptube.premium.configs.Config;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class xc2 extends v {
    @Override // o.v
    public boolean a(String str) {
        return Config.v3();
    }

    @Override // o.v
    public boolean b(String str) {
        try {
            String cookie = CookieManager.getInstance().getCookie(str);
            cr3.e(cookie, "isLogin$lambda$0");
            return StringsKt__StringsKt.R(cookie, "c_user", false, 2, null);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // o.v
    public boolean c(String str) {
        return dd2.i(str);
    }
}
