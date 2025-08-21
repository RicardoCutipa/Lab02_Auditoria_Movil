package o;

import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.playerv2.player.IPlayer;
/* loaded from: classes3.dex */
public abstract class qu5 {
    public static final boolean b(VideoPlayInfo videoPlayInfo, IPlayer iPlayer) {
        if (!videoPlayInfo.resetPlayer && iPlayer != null && iPlayer.getPlaybackState() != 1 && !c(videoPlayInfo)) {
            return true;
        }
        return false;
    }

    public static final boolean c(VideoPlayInfo videoPlayInfo) {
        cr3.f(videoPlayInfo, "<this>");
        if (!videoPlayInfo.hasLogError && !videoPlayInfo.hasLogStop) {
            return false;
        }
        return true;
    }
}
