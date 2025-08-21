package o;

import android.os.Bundle;
import com.snaptube.ad.frequency.core.control.BaseDownloadFrequencyControl;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import o.uc;
/* loaded from: classes3.dex */
public final class vm7 extends BaseDownloadFrequencyControl {
    @Override // com.snaptube.ad.frequency.core.control.BaseDownloadFrequencyControl, o.t20, o.du2
    public uc b(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        if (d().b(bundle)) {
            return uc.c.d;
        }
        return super.b(str, bundle);
    }

    @Override // com.snaptube.ad.frequency.core.control.BaseDownloadFrequencyControl, o.t20, o.du2
    public uc c(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        if (d().b(bundle)) {
            return uc.c.d;
        }
        return d().e().a(str, bundle);
    }
}
