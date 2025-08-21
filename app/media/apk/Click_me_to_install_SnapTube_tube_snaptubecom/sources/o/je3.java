package o;

import com.snaptube.playerv2.player.IPlayer;
/* loaded from: classes3.dex */
public abstract class je3 {
    public static final boolean a(IPlayer iPlayer) {
        cr3.f(iPlayer, "<this>");
        if (iPlayer.getPlaybackState() == 1 && iPlayer.getPlaybackError() == null) {
            return true;
        }
        return false;
    }
}
