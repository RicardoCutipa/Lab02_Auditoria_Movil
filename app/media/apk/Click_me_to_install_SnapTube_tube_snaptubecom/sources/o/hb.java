package o;

import com.snaptube.ads.base.AdsPos;
import java.util.List;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
/* loaded from: classes3.dex */
public final class hb {
    public static final hb a = new hb();
    public static final List b = uu0.d(AdsPos.NATIVE_YOUTUBE_FEEDSTREAM);
    public static final List c = vu0.m(AdsPos.NATIVE_MYFILE_ALL_PLAY_LIST.pos(), AdsPos.NATIVE_BROWSER_BANNER.pos());

    public final boolean a(String str) {
        if (str == null) {
            return false;
        }
        String adPosToParent = AdLogDataFromAdModel.adPosToParent(str);
        if (c.contains(adPosToParent)) {
            return false;
        }
        AdsPos.NATIVE_YOUTUBE_FEEDSTREAM.pos().equals(adPosToParent);
        return true;
    }

    public final List b() {
        return b;
    }
}
