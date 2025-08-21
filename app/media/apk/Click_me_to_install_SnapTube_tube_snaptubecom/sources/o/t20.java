package o;

import android.os.Bundle;
import com.snaptube.ad.frequency.core.FrequencyServiceImp;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import o.du2;
import o.uc;
/* loaded from: classes3.dex */
public class t20 implements du2 {
    public final FrequencyServiceImp a = FrequencyServiceImp.a;

    @Override // o.du2
    public Bundle a(String str, Bundle bundle) {
        return du2.a.a(this, str, bundle);
    }

    @Override // o.du2
    public uc b(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        return this.a.e().f(str, bundle);
    }

    @Override // o.du2
    public uc c(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        return uc.c.d;
    }

    public final FrequencyServiceImp d() {
        return this.a;
    }
}
