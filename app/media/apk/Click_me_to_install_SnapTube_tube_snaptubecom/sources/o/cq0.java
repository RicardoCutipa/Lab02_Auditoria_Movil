package o;

import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.snaptube.premium.configs.Config;
/* loaded from: classes4.dex */
public class cq0 {
    public static long a = -1;

    public static boolean a(Long l) {
        if (a == -1) {
            a = Config.Z1() * ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        }
        if (l.longValue() >= a) {
            return true;
        }
        return false;
    }
}
