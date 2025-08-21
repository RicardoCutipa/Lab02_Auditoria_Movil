package o;

import android.os.Bundle;
import com.mbridge.msdk.foundation.entity.CampaignEx;
/* loaded from: classes4.dex */
public final class ra4 {
    public static final ra4 a = new ra4();

    public final void a(String str, Bundle bundle) {
        cr3.f(str, "from");
        cr3.f(bundle, "extras");
        if (cr3.a("notification_residual", str)) {
            ir0.I("residual_notification_click", bundle.getString(CampaignEx.JSON_KEY_PACKAGE_NAME), -1, -1L);
        }
    }
}
