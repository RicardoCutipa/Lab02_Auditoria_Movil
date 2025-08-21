package o;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.net.URI;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public final class yq5 extends v {
    public String b = "https://pin.it";
    public String c = "https://www.pinterest.com";

    @Override // o.v
    public boolean a(String str) {
        boolean z = false;
        if (str != null) {
            z = wq7.M(str, this.b, false, 2, null);
        }
        if (z) {
            return true;
        }
        return b(str);
    }

    @Override // o.v
    public boolean b(String str) {
        String cookie = CookieManager.getInstance().getCookie(this.c);
        if (TextUtils.isEmpty(cookie)) {
            return false;
        }
        cr3.e(cookie, SiteExtractLog.INFO_COOKIE);
        if (!StringsKt__StringsKt.R(cookie, "csrftoken", false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // o.v
    public boolean c(String str) {
        boolean z;
        if (str != null) {
            if (wq7.w(str, "/", false, 2, null)) {
                str = yq7.c1(str, 1);
            }
        } else {
            str = null;
        }
        if (new com.snaptube.video.videoextractor.impl.o().e(new URI(str))) {
            return true;
        }
        if (str != null) {
            z = wq7.M(str, this.b, false, 2, null);
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }
}
