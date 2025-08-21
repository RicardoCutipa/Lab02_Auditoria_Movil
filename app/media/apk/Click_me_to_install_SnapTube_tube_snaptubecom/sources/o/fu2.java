package o;

import com.snaptube.ads.base.AdsPos;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class fu2 {
    public static final List a;
    public static final List b;
    public static final List c;

    static {
        AdsPos adsPos = AdsPos.DOWNLOAD_OUTSIDE_REWARD;
        String pos = adsPos.pos();
        AdsPos adsPos2 = AdsPos.BATCH_DOWNLOAD_REWARD;
        a = vu0.m(pos, adsPos2.pos());
        b = vu0.m(AdsPos.START_DOWNLOAD_INTERSTITIAL.pos(), adsPos.pos(), adsPos2.pos());
        c = vu0.m(AdsPos.HOT_SPLASH.pos(), AdsPos.INTERSTITIAL_LAUNCH.pos());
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
}
