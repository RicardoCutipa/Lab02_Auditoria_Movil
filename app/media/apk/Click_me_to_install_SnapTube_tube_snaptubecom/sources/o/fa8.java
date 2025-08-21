package o;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.configs.Config;
import java.net.URI;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class fa8 extends v {
    @Override // o.v
    public boolean a(String str) {
        return Config.x4();
    }

    @Override // o.v
    public boolean b(String str) {
        String cookie = CookieManager.getInstance().getCookie(str);
        if (TextUtils.isEmpty(cookie)) {
            return false;
        }
        cr3.e(cookie, SiteExtractLog.INFO_COOKIE);
        if (!StringsKt__StringsKt.R(cookie, "auth_token", false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // o.v
    public boolean c(String str) {
        return new com.snaptube.video.videoextractor.impl.u().e(new URI(str));
    }
}
