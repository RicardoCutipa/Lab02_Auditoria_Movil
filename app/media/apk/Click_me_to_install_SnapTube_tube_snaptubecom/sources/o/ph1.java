package o;

import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.premium.configs.Config;
/* loaded from: classes4.dex */
public final class ph1 implements xe3 {
    public static final ph1 a = new ph1();

    @Override // o.xe3
    public rx.c j2(VideoDetailInfo videoDetailInfo) {
        String str;
        if (videoDetailInfo == null || (str = videoDetailInfo.n) == null || !cq7.a(str) || !f36.k()) {
            return null;
        }
        return com.snaptube.videoPlayer.preload.a.r().f(videoDetailInfo);
    }

    @Override // o.xe3
    public void u0(VideoDetailInfo videoDetailInfo) {
        if (Config.i4() && videoDetailInfo != null) {
            com.snaptube.videoPlayer.preload.a.r().e(videoDetailInfo);
        }
    }
}
