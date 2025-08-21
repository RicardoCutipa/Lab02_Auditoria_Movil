package o;

import com.snaptube.ads.base.AdsPos;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class br3 {
    public static final List a;
    public static final List b;
    public static final List c;
    public static final String d;

    static {
        AdsPos adsPos = AdsPos.BATTERY_SAVER_INTERSTITIAL;
        AdsPos adsPos2 = AdsPos.PHONE_BOOST_INTERSTITIAL;
        a = vu0.m(adsPos, adsPos2);
        AdsPos adsPos3 = AdsPos.CLEAN_INTERSTITIAL;
        b = vu0.m(adsPos3, adsPos2);
        c = vu0.m(adsPos3, adsPos);
        d = "other_scene_preload";
    }

    public static final List a() {
        return b;
    }

    public static final List b() {
        return a;
    }

    public static final List c() {
        return c;
    }

    public static final void d(List list, wp0 wp0Var) {
        cr3.f(list, "adsPosList");
        cr3.f(wp0Var, "callback");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AdsPos adsPos = (AdsPos) it2.next();
            if (wd.c(adsPos.pos())) {
                wp0Var.L(adsPos, d);
            }
        }
    }
}
