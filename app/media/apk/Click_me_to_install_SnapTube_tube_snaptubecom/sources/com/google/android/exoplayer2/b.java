package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.k;
/* loaded from: classes2.dex */
public abstract class b implements Player {
    public final k.c a = new k.c();

    /* loaded from: classes2.dex */
    public static final class a {
        public final Player.c a;
        public boolean b;

        public a(Player.c cVar) {
            this.a = cVar;
        }

        public void a(InterfaceC0209b interfaceC0209b) {
            if (!this.b) {
                interfaceC0209b.a(this.a);
            }
        }

        public void b() {
            this.b = true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                return this.a.equals(((a) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    /* renamed from: com.google.android.exoplayer2.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0209b {
        void a(Player.c cVar);
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean b() {
        if (getPlaybackState() == 3 && getPlayWhenReady() && D() == 0) {
            return true;
        }
        return false;
    }

    public final long b0() {
        k currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
        }
        return currentTimeline.n(getCurrentWindowIndex(), this.a).c();
    }

    public final int c0() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getNextWindowIndex() {
        k currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return -1;
        }
        return currentTimeline.e(getCurrentWindowIndex(), c0(), getShuffleModeEnabled());
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getPreviousWindowIndex() {
        k currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return -1;
        }
        return currentTimeline.l(getCurrentWindowIndex(), c0(), getShuffleModeEnabled());
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean hasNext() {
        if (getNextWindowIndex() != -1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean hasPrevious() {
        if (getPreviousWindowIndex() != -1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isCurrentWindowSeekable() {
        k currentTimeline = getCurrentTimeline();
        if (!currentTimeline.q() && currentTimeline.n(getCurrentWindowIndex(), this.a).f) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.Player
    public final void seekTo(long j) {
        seekTo(getCurrentWindowIndex(), j);
    }

    @Override // com.google.android.exoplayer2.Player
    public final void stop() {
        stop(false);
    }
}
