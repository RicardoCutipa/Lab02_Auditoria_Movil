package o;

import android.webkit.CookieManager;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class un3 extends v {
    @Override // o.v
    public boolean a(String str) {
        Boolean instagramToChooseFormatDirectly = GlobalConfig.getInstagramToChooseFormatDirectly();
        cr3.e(instagramToChooseFormatDirectly, "getInstagramToChooseFormatDirectly()");
        if (instagramToChooseFormatDirectly.booleanValue()) {
            return true;
        }
        if (Config.G3() && b(str)) {
            return true;
        }
        return false;
    }

    @Override // o.v
    public boolean b(String str) {
        try {
            String cookie = CookieManager.getInstance().getCookie(str);
            cr3.e(cookie, "isLogin$lambda$0");
            return StringsKt__StringsKt.R(cookie, "sessionid", false, 2, null);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // o.v
    public boolean c(String str) {
        return dy4.e(str);
    }
}
