package o;

import android.content.Context;
import android.webkit.URLUtil;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.app_guide_tnb.AppGuideInfo;
/* loaded from: classes4.dex */
public final class e25 implements u83 {
    @Override // o.u83
    public boolean a(AppGuideInfo appGuideInfo, Context context) {
        cr3.f(appGuideInfo, "info");
        cr3.f(context, "context");
        if (!URLUtil.isValidUrl(appGuideInfo.getWebUrl())) {
            return false;
        }
        NavigationManager.W0(context, appGuideInfo.getWebUrl(), null, false, null);
        return true;
    }
}
