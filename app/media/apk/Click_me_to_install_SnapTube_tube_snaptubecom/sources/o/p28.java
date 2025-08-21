package o;

import android.webkit.CookieManager;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class p28 extends v {
    @Override // o.v
    public boolean a(String str) {
        return true;
    }

    @Override // o.v
    public boolean b(String str) {
        try {
            String cookie = CookieManager.getInstance().getCookie(str);
            cr3.e(cookie, "isLogin$lambda$0");
            if (!StringsKt__StringsKt.R(cookie, "sessionid", false, 2, null)) {
                return false;
            }
            if (!StringsKt__StringsKt.R(cookie, "tt-target-idc", false, 2, null)) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // o.v
    public boolean c(String str) {
        return new l28().hostMatches(str);
    }
}
