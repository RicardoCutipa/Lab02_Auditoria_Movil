package o;

import com.google.android.exoplayer2.Player;
/* loaded from: classes2.dex */
public class pf1 implements h51 {
    @Override // o.h51
    public boolean a(Player player, int i, long j) {
        player.seekTo(i, j);
        return true;
    }

    @Override // o.h51
    public boolean b(Player player, boolean z) {
        player.setShuffleModeEnabled(z);
        return true;
    }

    @Override // o.h51
    public boolean c(Player player, int i) {
        player.setRepeatMode(i);
        return true;
    }

    @Override // o.h51
    public boolean d(Player player, boolean z) {
        player.setPlayWhenReady(z);
        return true;
    }
}
