package o;

import android.os.Bundle;
import com.snaptube.ad.frequency.core.FrequencyServiceImp;
import com.snaptube.ad.frequency.core.control.HotStartFrequencyControl;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import java.util.HashMap;
import o.uc;
/* loaded from: classes3.dex */
public final class eu2 implements du2 {
    public static final eu2 a = new eu2();
    public static final FrequencyServiceImp b = FrequencyServiceImp.a;
    public static final HashMap c = new HashMap();
    public static final HashMap d;
    public static final HashMap e;

    static {
        HashMap hashMap = new HashMap();
        d = hashMap;
        e = new HashMap();
        String pos = AdsPos.INTERSTITIAL_LAUNCH.pos();
        cr3.e(pos, "INTERSTITIAL_LAUNCH.pos()");
        hashMap.put(pos, new hu0());
        String pos2 = AdsPos.HOT_SPLASH.pos();
        cr3.e(pos2, "HOT_SPLASH.pos()");
        hashMap.put(pos2, new HotStartFrequencyControl());
        String pos3 = AdsPos.START_DOWNLOAD_INTERSTITIAL.pos();
        cr3.e(pos3, "START_DOWNLOAD_INTERSTITIAL.pos()");
        hashMap.put(pos3, new vm7());
        String pos4 = AdsPos.DOWNLOAD_OUTSIDE_REWARD.pos();
        cr3.e(pos4, "DOWNLOAD_OUTSIDE_REWARD.pos()");
        hashMap.put(pos4, new ll6());
        String pos5 = AdsPos.BATCH_DOWNLOAD_REWARD.pos();
        cr3.e(pos5, "BATCH_DOWNLOAD_REWARD.pos()");
        hashMap.put(pos5, new ll6());
    }

    @Override // o.du2
    public Bundle a(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        du2 f = f(str, bundle);
        if (f != null) {
            return f.a(str, bundle);
        }
        return null;
    }

    @Override // o.du2
    public uc b(String str, Bundle bundle) {
        uc b2;
        cr3.f(str, AdFbPostKey.AD_POS);
        du2 f = f(str, bundle);
        if (f == null || (b2 = f.b(str, bundle)) == null) {
            return uc.c.d;
        }
        return b2;
    }

    @Override // o.du2
    public uc c(String str, Bundle bundle) {
        uc c2;
        cr3.f(str, AdFbPostKey.AD_POS);
        du2 f = f(str, bundle);
        if (f == null || (c2 = f.c(str, bundle)) == null) {
            return uc.c.d;
        }
        return c2;
    }

    public final uc d(String str, Bundle bundle) {
        du2 du2Var;
        uc b2;
        cr3.f(str, AdFbPostKey.AD_POS);
        if (m(str, bundle)) {
            du2Var = null;
        } else {
            du2Var = (du2) e.get(str);
        }
        if (du2Var == null || (b2 = du2Var.b(str, bundle)) == null) {
            return new uc.b("not need guide", "");
        }
        return b2;
    }

    public final boolean e(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        return uc.c.a(c(str, bundle));
    }

    public final du2 f(String str, Bundle bundle) {
        if (m(str, bundle)) {
            return (du2) d.get(str);
        }
        return (du2) c.get(str);
    }

    public int g(String str) {
        cr3.f(str, AdFbPostKey.AD_POS);
        return b.d(str);
    }

    public void h(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        b.f(str, bundle);
    }

    public void i(String str) {
        cr3.f(str, AdFbPostKey.AD_POS);
        b.g(str);
    }

    public void j(String str, long j) {
        cr3.f(str, AdFbPostKey.AD_POS);
        b.h(str, j);
    }

    public final void k(String str, du2 du2Var) {
        cr3.f(str, AdFbPostKey.AD_POS);
        cr3.f(du2Var, "frequencyControl");
        c.put(str, du2Var);
    }

    public final void l(String str, du2 du2Var) {
        cr3.f(str, AdFbPostKey.AD_POS);
        cr3.f(du2Var, "frequencyControl");
        e.put(str, du2Var);
    }

    public final boolean m(String str, Bundle bundle) {
        cr3.f(str, AdFbPostKey.AD_POS);
        FrequencyServiceImp frequencyServiceImp = b;
        if (frequencyServiceImp.c().b() && !frequencyServiceImp.c().s(str, bundle)) {
            return true;
        }
        return false;
    }
}
