package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.ui.a;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import o.a78;
import o.c82;
import o.h51;
import o.it5;
import o.jt5;
import o.ju;
import o.ni8;
import o.pf1;
import o.tt5;
/* loaded from: classes2.dex */
public class PlayerControlView extends FrameLayout {
    public final Drawable A;
    public final Drawable B;
    public final float C;
    public final float D;
    public final String E;
    public final String F;
    public Player G;
    public h51 H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public boolean R;
    public long S;
    public long[] T;
    public boolean[] U;
    public long[] V;
    public boolean[] W;
    public final b a;
    public final CopyOnWriteArrayList b;
    public final View c;
    public final View d;
    public final View e;
    public final View f;
    public long f0;
    public final View g;
    public final View h;
    public final ImageView i;
    public final ImageView j;
    public final View k;
    public final TextView l;
    public final TextView m;
    public final com.google.android.exoplayer2.ui.a n;

    /* renamed from: o  reason: collision with root package name */
    public final StringBuilder f226o;
    public final Formatter p;
    public final k.b q;
    public final k.c r;
    public final Runnable s;
    public final Runnable t;
    public final Drawable u;
    public final Drawable v;
    public final Drawable w;
    public final String x;
    public final String y;
    public final String z;

    /* loaded from: classes2.dex */
    public final class b implements Player.c, a.InterfaceC0225a, View.OnClickListener {
        public b() {
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void a(it5 it5Var) {
            tt5.c(this, it5Var);
        }

        @Override // com.google.android.exoplayer2.ui.a.InterfaceC0225a
        public void b(com.google.android.exoplayer2.ui.a aVar, long j) {
            if (PlayerControlView.this.m != null) {
                PlayerControlView.this.m.setText(ni8.Y(PlayerControlView.this.f226o, PlayerControlView.this.p, j));
            }
        }

        @Override // com.google.android.exoplayer2.ui.a.InterfaceC0225a
        public void c(com.google.android.exoplayer2.ui.a aVar, long j, boolean z) {
            PlayerControlView.this.L = false;
            if (!z && PlayerControlView.this.G != null) {
                PlayerControlView playerControlView = PlayerControlView.this;
                playerControlView.T(playerControlView.G, j);
            }
        }

        @Override // com.google.android.exoplayer2.ui.a.InterfaceC0225a
        public void d(com.google.android.exoplayer2.ui.a aVar, long j) {
            PlayerControlView.this.L = true;
            if (PlayerControlView.this.m != null) {
                PlayerControlView.this.m.setText(ni8.Y(PlayerControlView.this.f226o, PlayerControlView.this.p, j));
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void e(ExoPlaybackException exoPlaybackException) {
            tt5.e(this, exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void f(int i) {
            tt5.d(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void g(k kVar, int i) {
            PlayerControlView.this.Y();
            PlayerControlView.this.d0();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Player player = PlayerControlView.this.G;
            if (player == null) {
                return;
            }
            if (PlayerControlView.this.d == view) {
                PlayerControlView.this.M(player);
            } else if (PlayerControlView.this.c == view) {
                PlayerControlView.this.N(player);
            } else if (PlayerControlView.this.g == view) {
                PlayerControlView.this.G(player);
            } else if (PlayerControlView.this.h == view) {
                PlayerControlView.this.Q(player);
            } else if (PlayerControlView.this.e == view) {
                if (player.getPlaybackState() == 1) {
                    PlayerControlView.p(PlayerControlView.this);
                } else if (player.getPlaybackState() == 4) {
                    PlayerControlView.this.R(player, player.getCurrentWindowIndex(), C.TIME_UNSET);
                }
                PlayerControlView.this.H.d(player, true);
            } else if (PlayerControlView.this.f == view) {
                PlayerControlView.this.H.d(player, false);
            } else if (PlayerControlView.this.i == view) {
                PlayerControlView.this.H.c(player, RepeatModeUtil.a(player.getRepeatMode(), PlayerControlView.this.Q));
            } else if (PlayerControlView.this.j == view) {
                PlayerControlView.this.H.b(player, !player.getShuffleModeEnabled());
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onLoadingChanged(boolean z) {
            tt5.b(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            PlayerControlView.this.Z();
            PlayerControlView.this.a0();
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onPositionDiscontinuity(int i) {
            PlayerControlView.this.Y();
            PlayerControlView.this.d0();
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onRepeatModeChanged(int i) {
            PlayerControlView.this.b0();
            PlayerControlView.this.Y();
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onSeekProcessed() {
            tt5.i(this);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onShuffleModeEnabledChanged(boolean z) {
            PlayerControlView.this.c0();
            PlayerControlView.this.Y();
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void s(TrackGroupArray trackGroupArray, a78 a78Var) {
            tt5.m(this, trackGroupArray, a78Var);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void v(k kVar, Object obj, int i) {
            tt5.l(this, kVar, obj, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void y(boolean z) {
            PlayerControlView.this.a0();
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
    }

    /* loaded from: classes2.dex */
    public interface d {
        void b(int i);
    }

    static {
        c82.a("goog.exo.ui");
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    public static boolean E(k kVar, k.c cVar) {
        if (kVar.p() > 100) {
            return false;
        }
        int p = kVar.p();
        for (int i = 0; i < p; i++) {
            if (kVar.n(i, cVar).l == C.TIME_UNSET) {
                return false;
            }
        }
        return true;
    }

    public static int H(TypedArray typedArray, int i) {
        return typedArray.getInt(R$styleable.PlayerControlView_repeat_toggle_modes, i);
    }

    public static boolean K(int i) {
        return i == 90 || i == 89 || i == 85 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    public static /* synthetic */ jt5 p(PlayerControlView playerControlView) {
        playerControlView.getClass();
        return null;
    }

    public void D(d dVar) {
        this.b.add(dVar);
    }

    public boolean F(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        Player player = this.G;
        if (player == null || !K(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                G(player);
            } else if (keyCode == 89) {
                Q(player);
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode != 85) {
                    if (keyCode != 87) {
                        if (keyCode != 88) {
                            if (keyCode != 126) {
                                if (keyCode == 127) {
                                    this.H.d(player, false);
                                }
                            } else {
                                this.H.d(player, true);
                            }
                        } else {
                            N(player);
                        }
                    } else {
                        M(player);
                    }
                } else {
                    this.H.d(player, !player.getPlayWhenReady());
                }
            }
        }
        return true;
    }

    public final void G(Player player) {
        int i;
        if (player.isCurrentWindowSeekable() && (i = this.N) > 0) {
            S(player, i);
        }
    }

    public void I() {
        if (L()) {
            setVisibility(8);
            Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                ((d) it2.next()).b(getVisibility());
            }
            removeCallbacks(this.s);
            removeCallbacks(this.t);
            this.S = C.TIME_UNSET;
        }
    }

    public final void J() {
        removeCallbacks(this.t);
        if (this.O > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.O;
            this.S = uptimeMillis + i;
            if (this.I) {
                postDelayed(this.t, i);
                return;
            }
            return;
        }
        this.S = C.TIME_UNSET;
    }

    public boolean L() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void M(Player player) {
        k currentTimeline = player.getCurrentTimeline();
        if (!currentTimeline.q() && !player.isPlayingAd()) {
            int currentWindowIndex = player.getCurrentWindowIndex();
            int nextWindowIndex = player.getNextWindowIndex();
            if (nextWindowIndex != -1) {
                R(player, nextWindowIndex, C.TIME_UNSET);
            } else if (currentTimeline.n(currentWindowIndex, this.r).g) {
                R(player, currentWindowIndex, C.TIME_UNSET);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
        if (r2.f == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N(com.google.android.exoplayer2.Player r8) {
        /*
            r7 = this;
            com.google.android.exoplayer2.k r0 = r8.getCurrentTimeline()
            boolean r1 = r0.q()
            if (r1 != 0) goto L43
            boolean r1 = r8.isPlayingAd()
            if (r1 == 0) goto L11
            goto L43
        L11:
            int r1 = r8.getCurrentWindowIndex()
            com.google.android.exoplayer2.k$c r2 = r7.r
            r0.n(r1, r2)
            int r0 = r8.getPreviousWindowIndex()
            r2 = -1
            if (r0 == r2) goto L3e
            long r2 = r8.getCurrentPosition()
            r4 = 3000(0xbb8, double:1.482E-320)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L35
            com.google.android.exoplayer2.k$c r2 = r7.r
            boolean r3 = r2.g
            if (r3 == 0) goto L3e
            boolean r2 = r2.f
            if (r2 != 0) goto L3e
        L35:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7.R(r8, r0, r1)
            goto L43
        L3e:
            r2 = 0
            r7.R(r8, r1, r2)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerControlView.N(com.google.android.exoplayer2.Player):void");
    }

    public void O(d dVar) {
        this.b.remove(dVar);
    }

    public final void P() {
        View view;
        View view2;
        boolean V = V();
        if (!V && (view2 = this.e) != null) {
            view2.requestFocus();
        } else if (V && (view = this.f) != null) {
            view.requestFocus();
        }
    }

    public final void Q(Player player) {
        int i;
        if (player.isCurrentWindowSeekable() && (i = this.M) > 0) {
            S(player, -i);
        }
    }

    public final boolean R(Player player, int i, long j) {
        return this.H.a(player, i, j);
    }

    public final void S(Player player, long j) {
        long currentPosition = player.getCurrentPosition() + j;
        long duration = player.getDuration();
        if (duration != C.TIME_UNSET) {
            currentPosition = Math.min(currentPosition, duration);
        }
        R(player, player.getCurrentWindowIndex(), Math.max(currentPosition, 0L));
    }

    public final void T(Player player, long j) {
        int currentWindowIndex;
        k currentTimeline = player.getCurrentTimeline();
        if (this.K && !currentTimeline.q()) {
            int p = currentTimeline.p();
            currentWindowIndex = 0;
            while (true) {
                long c2 = currentTimeline.n(currentWindowIndex, this.r).c();
                if (j < c2) {
                    break;
                } else if (currentWindowIndex == p - 1) {
                    j = c2;
                    break;
                } else {
                    j -= c2;
                    currentWindowIndex++;
                }
            }
        } else {
            currentWindowIndex = player.getCurrentWindowIndex();
        }
        if (!R(player, currentWindowIndex, j)) {
            a0();
        }
    }

    public final void U(boolean z, View view) {
        float f;
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        if (z) {
            f = this.C;
        } else {
            f = this.D;
        }
        view.setAlpha(f);
        view.setVisibility(0);
    }

    public final boolean V() {
        Player player = this.G;
        if (player != null && player.getPlaybackState() != 4 && this.G.getPlaybackState() != 1 && this.G.getPlayWhenReady()) {
            return true;
        }
        return false;
    }

    public void W() {
        if (!L()) {
            setVisibility(0);
            Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                ((d) it2.next()).b(getVisibility());
            }
            X();
            P();
        }
        J();
    }

    public final void X() {
        Z();
        Y();
        b0();
        c0();
        d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y() {
        /*
            r8 = this;
            boolean r0 = r8.L()
            if (r0 == 0) goto L80
            boolean r0 = r8.I
            if (r0 != 0) goto Lc
            goto L80
        Lc:
            com.google.android.exoplayer2.Player r0 = r8.G
            r1 = 0
            if (r0 == 0) goto L61
            com.google.android.exoplayer2.k r2 = r0.getCurrentTimeline()
            boolean r3 = r2.q()
            if (r3 != 0) goto L61
            boolean r3 = r0.isPlayingAd()
            if (r3 != 0) goto L61
            int r3 = r0.getCurrentWindowIndex()
            com.google.android.exoplayer2.k$c r4 = r8.r
            r2.n(r3, r4)
            com.google.android.exoplayer2.k$c r2 = r8.r
            boolean r3 = r2.f
            r4 = 1
            if (r3 != 0) goto L3e
            boolean r2 = r2.g
            if (r2 == 0) goto L3e
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L3c
            goto L3e
        L3c:
            r2 = 0
            goto L3f
        L3e:
            r2 = 1
        L3f:
            if (r3 == 0) goto L47
            int r5 = r8.M
            if (r5 <= 0) goto L47
            r5 = 1
            goto L48
        L47:
            r5 = 0
        L48:
            if (r3 == 0) goto L50
            int r6 = r8.N
            if (r6 <= 0) goto L50
            r6 = 1
            goto L51
        L50:
            r6 = 0
        L51:
            com.google.android.exoplayer2.k$c r7 = r8.r
            boolean r7 = r7.g
            if (r7 != 0) goto L5d
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L5e
        L5d:
            r1 = 1
        L5e:
            r0 = r1
            r1 = r2
            goto L65
        L61:
            r0 = 0
            r3 = 0
            r5 = 0
            r6 = 0
        L65:
            android.view.View r2 = r8.c
            r8.U(r1, r2)
            android.view.View r1 = r8.h
            r8.U(r5, r1)
            android.view.View r1 = r8.g
            r8.U(r6, r1)
            android.view.View r1 = r8.d
            r8.U(r0, r1)
            com.google.android.exoplayer2.ui.a r0 = r8.n
            if (r0 == 0) goto L80
            r0.setEnabled(r3)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.PlayerControlView.Y():void");
    }

    public final void Z() {
        boolean z;
        int i;
        if (L() && this.I) {
            boolean V = V();
            View view = this.e;
            int i2 = 8;
            boolean z2 = true;
            if (view != null) {
                if (V && view.isFocused()) {
                    z = true;
                } else {
                    z = false;
                }
                View view2 = this.e;
                if (V) {
                    i = 8;
                } else {
                    i = 0;
                }
                view2.setVisibility(i);
            } else {
                z = false;
            }
            View view3 = this.f;
            if (view3 != null) {
                z |= (V || !view3.isFocused()) ? false : false;
                View view4 = this.f;
                if (V) {
                    i2 = 0;
                }
                view4.setVisibility(i2);
            }
            if (z) {
                P();
            }
        }
    }

    public final void a0() {
        long j;
        long j2;
        int playbackState;
        long j3;
        if (L() && this.I) {
            Player player = this.G;
            if (player != null) {
                j = this.f0 + player.getContentPosition();
                j2 = this.f0 + player.X();
            } else {
                j = 0;
                j2 = 0;
            }
            TextView textView = this.m;
            if (textView != null && !this.L) {
                textView.setText(ni8.Y(this.f226o, this.p, j));
            }
            com.google.android.exoplayer2.ui.a aVar = this.n;
            if (aVar != null) {
                aVar.setPosition(j);
                this.n.setBufferedPosition(j2);
            }
            removeCallbacks(this.s);
            if (player == null) {
                playbackState = 1;
            } else {
                playbackState = player.getPlaybackState();
            }
            long j4 = 1000;
            if (player != null && player.b()) {
                com.google.android.exoplayer2.ui.a aVar2 = this.n;
                if (aVar2 != null) {
                    j3 = aVar2.getPreferredUpdateDelay();
                } else {
                    j3 = 1000;
                }
                long min = Math.min(j3, 1000 - (j % 1000));
                float f = player.getPlaybackParameters().a;
                if (f > 0.0f) {
                    j4 = ((float) min) / f;
                }
                postDelayed(this.s, ni8.s(j4, this.P, 1000L));
            } else if (playbackState != 4 && playbackState != 1) {
                postDelayed(this.s, 1000L);
            }
        }
    }

    public final void b0() {
        ImageView imageView;
        if (L() && this.I && (imageView = this.i) != null) {
            if (this.Q == 0) {
                imageView.setVisibility(8);
                return;
            }
            Player player = this.G;
            if (player == null) {
                U(false, imageView);
                this.i.setImageDrawable(this.u);
                this.i.setContentDescription(this.x);
                return;
            }
            U(true, imageView);
            int repeatMode = player.getRepeatMode();
            if (repeatMode != 0) {
                if (repeatMode != 1) {
                    if (repeatMode == 2) {
                        this.i.setImageDrawable(this.w);
                        this.i.setContentDescription(this.z);
                    }
                } else {
                    this.i.setImageDrawable(this.v);
                    this.i.setContentDescription(this.y);
                }
            } else {
                this.i.setImageDrawable(this.u);
                this.i.setContentDescription(this.x);
            }
            this.i.setVisibility(0);
        }
    }

    public final void c0() {
        ImageView imageView;
        Drawable drawable;
        String str;
        if (L() && this.I && (imageView = this.j) != null) {
            Player player = this.G;
            if (!this.R) {
                imageView.setVisibility(8);
            } else if (player == null) {
                U(false, imageView);
                this.j.setImageDrawable(this.B);
                this.j.setContentDescription(this.F);
            } else {
                U(true, imageView);
                ImageView imageView2 = this.j;
                if (player.getShuffleModeEnabled()) {
                    drawable = this.A;
                } else {
                    drawable = this.B;
                }
                imageView2.setImageDrawable(drawable);
                ImageView imageView3 = this.j;
                if (player.getShuffleModeEnabled()) {
                    str = this.E;
                } else {
                    str = this.F;
                }
                imageView3.setContentDescription(str);
            }
        }
    }

    public final void d0() {
        boolean z;
        int i;
        int i2;
        int i3;
        k.c cVar;
        int length;
        Player player = this.G;
        if (player == null) {
            return;
        }
        boolean z2 = true;
        if (this.J && E(player.getCurrentTimeline(), this.r)) {
            z = true;
        } else {
            z = false;
        }
        this.K = z;
        long j = 0;
        this.f0 = 0L;
        k currentTimeline = player.getCurrentTimeline();
        if (!currentTimeline.q()) {
            int currentWindowIndex = player.getCurrentWindowIndex();
            boolean z3 = this.K;
            if (z3) {
                i2 = 0;
            } else {
                i2 = currentWindowIndex;
            }
            if (z3) {
                i3 = currentTimeline.p() - 1;
            } else {
                i3 = currentWindowIndex;
            }
            long j2 = 0;
            i = 0;
            while (true) {
                if (i2 > i3) {
                    break;
                }
                if (i2 == currentWindowIndex) {
                    this.f0 = com.google.android.exoplayer2.C.b(j2);
                }
                currentTimeline.n(i2, this.r);
                k.c cVar2 = this.r;
                if (cVar2.l == C.TIME_UNSET) {
                    ju.g(this.K ^ z2);
                    break;
                }
                int i4 = cVar2.i;
                while (true) {
                    cVar = this.r;
                    if (i4 <= cVar.j) {
                        currentTimeline.f(i4, this.q);
                        int c2 = this.q.c();
                        for (int i5 = 0; i5 < c2; i5++) {
                            long f = this.q.f(i5);
                            if (f == Long.MIN_VALUE) {
                                long j3 = this.q.d;
                                if (j3 != C.TIME_UNSET) {
                                    f = j3;
                                }
                            }
                            long m = f + this.q.m();
                            if (m >= 0) {
                                long[] jArr = this.T;
                                if (i == jArr.length) {
                                    if (jArr.length == 0) {
                                        length = 1;
                                    } else {
                                        length = jArr.length * 2;
                                    }
                                    this.T = Arrays.copyOf(jArr, length);
                                    this.U = Arrays.copyOf(this.U, length);
                                }
                                this.T[i] = com.google.android.exoplayer2.C.b(j2 + m);
                                this.U[i] = this.q.n(i5);
                                i++;
                            }
                        }
                        i4++;
                    }
                }
                j2 += cVar.l;
                i2++;
                z2 = true;
            }
            j = j2;
        } else {
            i = 0;
        }
        long b2 = com.google.android.exoplayer2.C.b(j);
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(ni8.Y(this.f226o, this.p, b2));
        }
        com.google.android.exoplayer2.ui.a aVar = this.n;
        if (aVar != null) {
            aVar.setDuration(b2);
            int length2 = this.V.length;
            int i6 = i + length2;
            long[] jArr2 = this.T;
            if (i6 > jArr2.length) {
                this.T = Arrays.copyOf(jArr2, i6);
                this.U = Arrays.copyOf(this.U, i6);
            }
            System.arraycopy(this.V, 0, this.T, i, length2);
            System.arraycopy(this.W, 0, this.U, i, length2);
            this.n.setAdGroupTimesMs(this.T, this.U, i6);
        }
        a0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!F(keyEvent) && !super.dispatchKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.t);
        } else if (motionEvent.getAction() == 1) {
            J();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Nullable
    public Player getPlayer() {
        return this.G;
    }

    public int getRepeatToggleModes() {
        return this.Q;
    }

    public boolean getShowShuffleButton() {
        return this.R;
    }

    public int getShowTimeoutMs() {
        return this.O;
    }

    public boolean getShowVrButton() {
        View view = this.k;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.I = true;
        long j = this.S;
        if (j != C.TIME_UNSET) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                I();
            } else {
                postDelayed(this.t, uptimeMillis);
            }
        } else if (L()) {
            J();
        }
        X();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I = false;
        removeCallbacks(this.s);
        removeCallbacks(this.t);
    }

    public void setControlDispatcher(@Nullable h51 h51Var) {
        if (h51Var == null) {
            h51Var = new pf1();
        }
        this.H = h51Var;
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        boolean z = false;
        if (jArr == null) {
            this.V = new long[0];
            this.W = new boolean[0];
        } else {
            boolean[] zArr2 = (boolean[]) ju.e(zArr);
            if (jArr.length == zArr2.length) {
                z = true;
            }
            ju.a(z);
            this.V = jArr;
            this.W = zArr2;
        }
        d0();
    }

    public void setFastForwardIncrementMs(int i) {
        this.N = i;
        Y();
    }

    public void setPlayer(@Nullable Player player) {
        boolean z;
        boolean z2 = false;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        ju.a((player == null || player.E() == Looper.getMainLooper()) ? true : true);
        Player player2 = this.G;
        if (player2 == player) {
            return;
        }
        if (player2 != null) {
            player2.s(this.a);
        }
        this.G = player;
        if (player != null) {
            player.J(this.a);
        }
        X();
    }

    public void setProgressUpdateListener(@Nullable c cVar) {
    }

    public void setRepeatToggleModes(int i) {
        this.Q = i;
        Player player = this.G;
        if (player != null) {
            int repeatMode = player.getRepeatMode();
            if (i == 0 && repeatMode != 0) {
                this.H.c(this.G, 0);
            } else if (i == 1 && repeatMode == 2) {
                this.H.c(this.G, 1);
            } else if (i == 2 && repeatMode == 1) {
                this.H.c(this.G, 2);
            }
        }
        b0();
    }

    public void setRewindIncrementMs(int i) {
        this.M = i;
        Y();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.J = z;
        d0();
    }

    public void setShowShuffleButton(boolean z) {
        this.R = z;
        c0();
    }

    public void setShowTimeoutMs(int i) {
        this.O = i;
        if (L()) {
            J();
        }
    }

    public void setShowVrButton(boolean z) {
        int i;
        View view = this.k;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.P = ni8.r(i, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        int i2 = R$layout.exo_player_control_view;
        this.M = 5000;
        this.N = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        this.O = 5000;
        this.Q = 0;
        this.P = 200;
        this.S = C.TIME_UNSET;
        this.R = false;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.PlayerControlView, 0, 0);
            try {
                this.M = obtainStyledAttributes.getInt(R$styleable.PlayerControlView_rewind_increment, this.M);
                this.N = obtainStyledAttributes.getInt(R$styleable.PlayerControlView_fastforward_increment, this.N);
                this.O = obtainStyledAttributes.getInt(R$styleable.PlayerControlView_show_timeout, this.O);
                i2 = obtainStyledAttributes.getResourceId(R$styleable.PlayerControlView_controller_layout_id, i2);
                this.Q = H(obtainStyledAttributes, this.Q);
                this.R = obtainStyledAttributes.getBoolean(R$styleable.PlayerControlView_show_shuffle_button, this.R);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(R$styleable.PlayerControlView_time_bar_min_update_interval, this.P));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.b = new CopyOnWriteArrayList();
        this.q = new k.b();
        this.r = new k.c();
        StringBuilder sb = new StringBuilder();
        this.f226o = sb;
        this.p = new Formatter(sb, Locale.getDefault());
        this.T = new long[0];
        this.U = new boolean[0];
        this.V = new long[0];
        this.W = new boolean[0];
        b bVar = new b();
        this.a = bVar;
        this.H = new pf1();
        this.s = new Runnable() { // from class: o.vt5
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.a0();
            }
        };
        this.t = new Runnable() { // from class: o.wt5
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.I();
            }
        };
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        int i3 = R$id.exo_progress;
        com.google.android.exoplayer2.ui.a aVar = (com.google.android.exoplayer2.ui.a) findViewById(i3);
        View findViewById = findViewById(R$id.exo_progress_placeholder);
        if (aVar != null) {
            this.n = aVar;
        } else if (findViewById != null) {
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2);
            defaultTimeBar.setId(i3);
            defaultTimeBar.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(defaultTimeBar, indexOfChild);
            this.n = defaultTimeBar;
        } else {
            this.n = null;
        }
        this.l = (TextView) findViewById(R$id.exo_duration);
        this.m = (TextView) findViewById(R$id.exo_position);
        com.google.android.exoplayer2.ui.a aVar2 = this.n;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        View findViewById2 = findViewById(R$id.exo_play);
        this.e = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(bVar);
        }
        View findViewById3 = findViewById(R$id.exo_pause);
        this.f = findViewById3;
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(bVar);
        }
        View findViewById4 = findViewById(R$id.exo_prev);
        this.c = findViewById4;
        if (findViewById4 != null) {
            findViewById4.setOnClickListener(bVar);
        }
        View findViewById5 = findViewById(R$id.exo_next);
        this.d = findViewById5;
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(bVar);
        }
        View findViewById6 = findViewById(R$id.exo_rew);
        this.h = findViewById6;
        if (findViewById6 != null) {
            findViewById6.setOnClickListener(bVar);
        }
        View findViewById7 = findViewById(R$id.exo_ffwd);
        this.g = findViewById7;
        if (findViewById7 != null) {
            findViewById7.setOnClickListener(bVar);
        }
        ImageView imageView = (ImageView) findViewById(R$id.exo_repeat_toggle);
        this.i = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(bVar);
        }
        ImageView imageView2 = (ImageView) findViewById(R$id.exo_shuffle);
        this.j = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(bVar);
        }
        this.k = findViewById(R$id.exo_vr);
        setShowVrButton(false);
        Resources resources = context.getResources();
        this.C = resources.getInteger(R$integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.D = resources.getInteger(R$integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.u = resources.getDrawable(R$drawable.exo_controls_repeat_off);
        this.v = resources.getDrawable(R$drawable.exo_controls_repeat_one);
        this.w = resources.getDrawable(R$drawable.exo_controls_repeat_all);
        this.A = resources.getDrawable(R$drawable.exo_controls_shuffle_on);
        this.B = resources.getDrawable(R$drawable.exo_controls_shuffle_off);
        this.x = resources.getString(R$string.exo_controls_repeat_off_description);
        this.y = resources.getString(R$string.exo_controls_repeat_one_description);
        this.z = resources.getString(R$string.exo_controls_repeat_all_description);
        this.E = resources.getString(R$string.exo_controls_shuffle_on_description);
        this.F = resources.getString(R$string.exo_controls_shuffle_off_description);
    }

    public void setPlaybackPreparer(@Nullable jt5 jt5Var) {
    }
}
