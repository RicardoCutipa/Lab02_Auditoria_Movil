package com.snaptube.mixed_list.player.mediacontrol;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.mixed_list.R$id;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.ui.library.R$color;
import com.snaptube.ui.library.R$drawable;
import java.util.ArrayList;
import java.util.List;
import o.a78;
import o.ik3;
import o.it5;
import o.jc3;
import o.pe3;
import o.vv7;
/* loaded from: classes3.dex */
public abstract class MediaControlView extends AbstractMediaControlView {
    public final Runnable A;
    public List B;
    public boolean C;
    public Style D;
    public int E;
    public boolean F;
    public e G;
    public jc3 a;
    public boolean b;
    public boolean c;
    public View d;
    public d e;
    public f f;
    public TextView g;
    public TextView h;
    public SeekBar i;
    public ProgressBar j;
    public ImageView k;
    public TextView l;
    public k.c m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public ImageView f380o;
    public ImageView p;
    public ImageView q;
    public ImageView r;
    public pe3 s;
    public PlayerControlView.d t;
    public boolean u;
    public boolean v;
    public int w;
    public long x;
    public long y;
    public final Runnable z;

    /* loaded from: classes3.dex */
    public enum Style {
        NO_TITLE_STYLE,
        DEFAULT_STYLE
    }

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaControlView.this.d0();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaControlView.this.b();
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MediaControlView.this.G.a();
        }
    }

    /* loaded from: classes3.dex */
    public final class d extends Player.b implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {
        public final void d() {
            if (MediaControlView.this.s == null) {
                return;
            }
            if (MediaControlView.this.s.getPlayWhenReady()) {
                MediaControlView.this.w = 5000;
            } else {
                MediaControlView.this.w = 0;
            }
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void e(ExoPlaybackException exoPlaybackException) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MediaControlView.this.s == null) {
                return;
            }
            if (view.getId() == R$id.iv_play_pause) {
                if (MediaControlView.this.L()) {
                    MediaControlView.this.f.a();
                    VideoTracker.f("stop");
                    return;
                }
                boolean z = !MediaControlView.this.s.getPlayWhenReady();
                MediaControlView.this.s.setPlayWhenReady(z);
                if (MediaControlView.this.f != null) {
                    MediaControlView.this.f.d(z);
                }
                d();
                MediaControlView.this.F();
            } else if (view.getId() == R$id.iv_play_next && MediaControlView.this.f != null) {
                VideoTracker.e(MediaControlView.this.s.e());
                MediaControlView.this.f.c();
            } else if (view.getId() == R$id.iv_play_previous && MediaControlView.this.f != null) {
                MediaControlView.this.f.b();
            }
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onLoadingChanged(boolean z) {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            MediaControlView.this.c0();
            MediaControlView.this.d0();
            MediaControlView.this.C(i);
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPositionDiscontinuity(int i) {
            MediaControlView.this.a0();
            MediaControlView.this.d0();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            MediaControlView.this.S();
            if (z && MediaControlView.this.v) {
                MediaControlView.this.Q(i);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            MediaControlView mediaControlView = MediaControlView.this;
            mediaControlView.removeCallbacks(mediaControlView.A);
            MediaControlView.this.v = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            VideoTracker.h("drag");
            MediaControlView mediaControlView = MediaControlView.this;
            mediaControlView.y = mediaControlView.T(seekBar.getProgress());
            MediaControlView mediaControlView2 = MediaControlView.this;
            mediaControlView2.e0(mediaControlView2.y, false);
            MediaControlView.this.v = false;
            MediaControlView.this.F();
            MediaControlView.this.P();
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void v(k kVar, Object obj, int i) {
            MediaControlView.this.a0();
            MediaControlView.this.d0();
        }

        public d() {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void a(it5 it5Var) {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void s(TrackGroupArray trackGroupArray, a78 a78Var) {
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
        void a();
    }

    /* loaded from: classes3.dex */
    public interface f {
        void a();

        void b();

        void c();

        void d(boolean z);
    }

    public MediaControlView(Context context) {
        super(context);
        this.n = "";
        this.y = -1L;
        this.z = new a();
        this.A = new b();
        this.B = new ArrayList(2);
        this.D = Style.NO_TITLE_STYLE;
        this.E = 1;
        this.F = false;
    }

    public void B(BasePlayerView.h hVar) {
        if (this.B.contains(hVar)) {
            return;
        }
        this.B.add(hVar);
    }

    public void C(int i) {
        if (i != 1 && i != 3) {
            if (i == 4) {
                R();
                this.y = -1L;
                R();
            }
        } else {
            this.y = -1L;
        }
        this.E = i;
    }

    public final String D(long j) {
        if (j == C.TIME_UNSET) {
            j = 0;
        }
        StringBuilder sb = new StringBuilder("");
        int i = (int) (j / 3600000);
        int i2 = (int) ((j % 3600000) / ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        int i3 = (int) ((j % ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) / 1000);
        if (i > 0) {
            sb.append(E(i));
            sb.append(":");
        }
        sb.append(E(i2));
        sb.append(":");
        sb.append(E(i3));
        return sb.toString();
    }

    public final String E(int i) {
        StringBuilder sb;
        if (i > 9) {
            sb = new StringBuilder();
            sb.append(i);
            sb.append("");
        } else {
            sb = new StringBuilder();
            sb.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
            sb.append(i);
        }
        return sb.toString();
    }

    public final void F() {
        removeCallbacks(this.A);
        if (this.w > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.w;
            this.x = uptimeMillis + i;
            if (this.u) {
                postDelayed(this.A, i);
                return;
            }
            return;
        }
        this.x = C.TIME_UNSET;
    }

    public void G() {
        ProgressBar progressBar = this.j;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    public void H() {
        I();
        setVisibility(8);
    }

    public final void I() {
        int i;
        this.w = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        this.m = new k.c();
        this.e = new d();
        this.g = (TextView) findViewById(R$id.tv_total_time);
        this.h = (TextView) findViewById(R$id.tv_current_time);
        SeekBar seekBar = (SeekBar) findViewById(R$id.play_process);
        this.i = seekBar;
        seekBar.setOnSeekBarChangeListener(this.e);
        this.i.setMax(1000);
        this.f380o = (ImageView) findViewById(R$id.video_source);
        this.r = (ImageView) findViewById(R$id.iv_play_pause);
        this.p = (ImageView) findViewById(R$id.iv_play_next);
        this.q = (ImageView) findViewById(R$id.iv_play_previous);
        this.d = findViewById(R$id.controller_top_container);
        this.r.setOnClickListener(this.e);
        this.p.setOnClickListener(this.e);
        this.q.setOnClickListener(this.e);
        ImageView imageView = (ImageView) findViewById(R$id.iv_fullscreen);
        this.k = imageView;
        imageView.setOnClickListener(new c());
        this.l = (TextView) findViewById(R$id.video_title);
        d();
        View findViewById = findViewById(R$id.iv_more);
        if (findViewById != null) {
            if (J()) {
                i = 0;
            } else {
                i = 8;
            }
            findViewById.setVisibility(i);
        }
    }

    public boolean J() {
        return false;
    }

    public final boolean K() {
        Activity j;
        boolean isInPictureInPictureMode;
        if (Build.VERSION.SDK_INT >= 26 && (j = vv7.j(this)) != null) {
            isInPictureInPictureMode = j.isInPictureInPictureMode();
            if (!isInPictureInPictureMode) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean L() {
        pe3 pe3Var = this.s;
        if (pe3Var == null) {
            return false;
        }
        if (pe3Var.getPlaybackState() != 4 && this.y != this.s.getDuration()) {
            return false;
        }
        return true;
    }

    public boolean M() {
        pe3 pe3Var = this.s;
        if (pe3Var != null && pe3Var.getPlayWhenReady()) {
            return true;
        }
        return false;
    }

    public boolean N() {
        return this.F;
    }

    public final boolean O(long j) {
        long j2 = this.y;
        if (j2 == -1) {
            return true;
        }
        if (Math.abs(j - j2) < 1500) {
            this.y = -1L;
            return true;
        }
        return false;
    }

    public final void P() {
        for (BasePlayerView.h hVar : this.B) {
            hVar.a();
        }
    }

    public final void Q(int i) {
        for (BasePlayerView.h hVar : this.B) {
            hVar.p(T(i));
        }
    }

    public final void R() {
        for (BasePlayerView.h hVar : this.B) {
            hVar.i();
        }
    }

    public final void S() {
        for (BasePlayerView.h hVar : this.B) {
            hVar.l();
        }
    }

    public final long T(int i) {
        long duration;
        pe3 pe3Var = this.s;
        if (pe3Var == null) {
            duration = -9223372036854775807L;
        } else {
            duration = pe3Var.getDuration();
        }
        if (duration == C.TIME_UNSET) {
            return 0L;
        }
        return (duration * i) / 1000;
    }

    public final int U(long j) {
        long duration;
        pe3 pe3Var = this.s;
        if (pe3Var == null) {
            duration = -9223372036854775807L;
        } else {
            duration = pe3Var.getDuration();
        }
        if (duration != C.TIME_UNSET && duration != 0) {
            return (int) ((j * 1000) / duration);
        }
        return 0;
    }

    public void V() {
        this.B.clear();
    }

    public final void W(boolean z) {
        this.p.setVisibility(0);
        this.p.setEnabled(this.b);
        this.q.setVisibility(0);
        this.q.setEnabled(this.c);
        this.r.setVisibility(0);
        if (!z && M()) {
            this.w = 5000;
        } else {
            this.w = 0;
        }
    }

    public void X(boolean z) {
        if (z) {
            W(true);
        } else {
            W(false);
        }
        b0(L(), M());
        setVisibility(0);
        PlayerControlView.d dVar = this.t;
        if (dVar != null) {
            dVar.b(getVisibility());
        }
        a0();
        d0();
        String str = this.n;
        if (str == null) {
            str = "";
        }
        setTitle(str);
        ProgressBar progressBar = this.j;
        if (progressBar != null) {
            progressBar.setVisibility(4);
        }
    }

    public void Y() {
        ProgressBar progressBar = this.j;
        if (progressBar != null) {
            progressBar.setVisibility(0);
            d0();
        }
    }

    public final void Z() {
        c0();
        a0();
        d0();
        String str = this.n;
        if (str == null) {
            str = "";
        }
        setTitle(str);
    }

    @Override // o.yd3
    public void a() {
        int i = this.E;
        if (i != 1 && i != 4) {
            if (i == 3) {
                this.C = true;
            }
            if (K()) {
                return;
            }
            if (!isVisible()) {
                animate().alpha(1.0f).setDuration(300L).start();
                setVisibility(0);
                W(false);
                PlayerControlView.d dVar = this.t;
                if (dVar != null) {
                    dVar.b(getVisibility());
                }
                Z();
                ProgressBar progressBar = this.j;
                if (progressBar != null) {
                    progressBar.setVisibility(4);
                }
            }
            F();
            return;
        }
        X(true);
    }

    public final void a0() {
        k kVar;
        boolean z;
        if (isVisible() && this.u) {
            pe3 pe3Var = this.s;
            if (pe3Var != null) {
                kVar = pe3Var.getCurrentTimeline();
            } else {
                kVar = null;
            }
            boolean z2 = false;
            if (kVar != null && !kVar.q()) {
                z = true;
            } else {
                z = false;
            }
            pe3 pe3Var2 = this.s;
            if (pe3Var2 != null && pe3Var2.getDuration() > 0) {
                z2 = true;
            }
            if (z) {
                kVar.n(this.s.getCurrentWindowIndex(), this.m);
                z2 = this.m.f;
            }
            this.i.setEnabled(z2);
        }
    }

    @Override // o.yd3
    public void b() {
        if (isVisible()) {
            setVisibility(8);
            PlayerControlView.d dVar = this.t;
            if (dVar != null) {
                dVar.b(getVisibility());
            }
            if (this.j == null) {
                removeCallbacks(this.z);
            }
            removeCallbacks(this.A);
            this.x = C.TIME_UNSET;
            ProgressBar progressBar = this.j;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
        }
    }

    public void b0(boolean z, boolean z2) {
        int i;
        if (z) {
            this.r.setImageResource(R$drawable.ic_refresh);
            return;
        }
        ImageView imageView = this.r;
        if (z2) {
            i = R$drawable.ic_pause_filled;
        } else {
            i = R$drawable.ic_play_filled;
        }
        ik3.b(imageView, i, R$color.content_main_dark);
    }

    public final void c0() {
        if (isVisible() && this.u) {
            b0(L(), M());
        }
    }

    public final void d0() {
        long currentPosition;
        int playbackState;
        long duration;
        if (!this.u) {
            return;
        }
        if (this.j == null && !isVisible()) {
            return;
        }
        pe3 pe3Var = this.s;
        long j = 0;
        if (pe3Var == null) {
            currentPosition = 0;
        } else {
            currentPosition = pe3Var.getCurrentPosition();
        }
        boolean O = (!this.v) & O(currentPosition);
        if (this.h.getVisibility() == 0 && O) {
            this.h.setText(D(currentPosition));
        }
        pe3 pe3Var2 = this.s;
        if (pe3Var2 != null && !pe3Var2.getPlayWhenReady()) {
            return;
        }
        if (this.g.getVisibility() == 0) {
            pe3 pe3Var3 = this.s;
            if (pe3Var3 == null) {
                duration = 0;
            } else {
                duration = pe3Var3.getDuration();
            }
            this.g.setText(D(duration));
        }
        int U = U(currentPosition);
        pe3 pe3Var4 = this.s;
        if (pe3Var4 != null) {
            j = pe3Var4.getBufferedPosition();
        }
        int U2 = U(j);
        if (this.i.getVisibility() == 0) {
            if (O) {
                this.i.setProgress(U);
            }
            this.i.setSecondaryProgress(U2);
        }
        ProgressBar progressBar = this.j;
        if (progressBar != null) {
            if (O) {
                progressBar.setProgress(U);
            }
            this.j.setSecondaryProgress(U2);
        }
        removeCallbacks(this.z);
        pe3 pe3Var5 = this.s;
        if (pe3Var5 == null) {
            playbackState = 1;
        } else {
            playbackState = pe3Var5.getPlaybackState();
        }
        if (playbackState != 1 && playbackState != 4) {
            long j2 = 1000;
            if (this.s.getPlayWhenReady() && playbackState == 3) {
                j2 = 1000 - (currentPosition % 1000);
            }
            postDelayed(this.z, j2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.s != null && keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 85) {
                if (keyCode != 126) {
                    if (keyCode != 127) {
                        return false;
                    }
                    this.s.setPlayWhenReady(false);
                } else {
                    this.s.setPlayWhenReady(true);
                }
            } else {
                pe3 pe3Var = this.s;
                pe3Var.setPlayWhenReady(!pe3Var.getPlayWhenReady());
            }
            a();
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // o.yd3
    public void e() {
        this.p.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(8);
    }

    public final void e0(long j, boolean z) {
        pe3 pe3Var = this.s;
        if (pe3Var == null) {
            return;
        }
        if (z) {
            pe3Var.setPlayWhenReady(true);
        }
        this.s.seekTo(j);
    }

    public void f0(int i) {
        ImageView imageView = this.f380o;
        if (imageView != null) {
            if (i == -1) {
                imageView.setVisibility(8);
            } else {
                imageView.setImageResource(i);
            }
        }
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView, o.yd3
    public void g() {
        pe3 pe3Var = this.s;
        if (pe3Var != null && pe3Var.getPlaybackState() == 4) {
            W(true);
            return;
        }
        W(false);
        F();
    }

    public ProgressBar getOuterProgressBar() {
        return this.j;
    }

    public pe3 getPlayer() {
        return this.s;
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView, o.yd3
    public int getShowTimeoutMs() {
        return this.w;
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView, o.yd3
    public void h(long j) {
        e0(j, false);
        d0();
    }

    @Override // o.yd3
    public boolean isVisible() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.u = true;
        long j = this.x;
        if (j != C.TIME_UNSET) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                b();
            } else {
                postDelayed(this.A, uptimeMillis);
            }
        }
        Z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.u = false;
        removeCallbacks(this.z);
        removeCallbacks(this.A);
        V();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        H();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null && motionEvent.getAction() == 2) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return false;
    }

    public void setFullscreenListener(e eVar) {
        this.G = eVar;
    }

    public void setMediaControlListener(jc3 jc3Var) {
        this.a = jc3Var;
    }

    public void setNextButtonVisible(boolean z) {
        this.b = z;
        this.p.setVisibility(0);
        this.p.setEnabled(this.b);
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView
    public abstract /* synthetic */ void setOnCloseClickListener(View.OnClickListener onClickListener);

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        setOnCloseClickListener(onClickListener);
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView, o.yd3
    public void setOnSeekBarTrackingListener(BasePlayerView.h hVar) {
        B(hVar);
    }

    public void setOnUserActionListener(f fVar) {
        this.f = fVar;
    }

    public void setOuterProgressBar(ProgressBar progressBar) {
        this.j = progressBar;
        if (progressBar != null) {
            progressBar.setMax(1000);
        }
        Y();
    }

    public void setOuterProgressBarToEnd() {
        ProgressBar progressBar = this.j;
        if (progressBar != null) {
            progressBar.setProgress(1000);
        }
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView, o.yd3
    public void setPlayer(pe3 pe3Var) {
        pe3 pe3Var2 = this.s;
        if (pe3Var2 == pe3Var) {
            return;
        }
        if (pe3Var2 != null) {
            pe3Var2.s(this.e);
        }
        this.s = pe3Var;
        if (pe3Var != null) {
            pe3Var.J(this.e);
            this.E = pe3Var.getPlaybackState();
        }
        this.C = false;
        setVisibility(8);
        Z();
    }

    public void setPortraitMode(boolean z) {
        int i;
        this.F = z;
        ImageView imageView = this.k;
        if (N()) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
    }

    public void setPreviousButtonVisible(boolean z) {
        this.c = z;
        this.q.setVisibility(0);
        this.q.setEnabled(this.c);
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView, o.yd3
    public void setShowTimeoutMs(int i) {
        this.w = i;
    }

    public void setStyle(Style style) {
        this.D = style;
    }

    public void setTitle(String str) {
        int i;
        this.n = str;
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.l;
        if (N()) {
            i = 8;
        } else {
            i = 0;
        }
        textView2.setVisibility(i);
    }

    public void setTitleBarVisible(boolean z) {
        int i;
        View view = this.d;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // com.snaptube.mixed_list.player.mediacontrol.AbstractMediaControlView
    public void setVisibilityListener(PlayerControlView.d dVar) {
        this.t = dVar;
    }

    public MediaControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = "";
        this.y = -1L;
        this.z = new a();
        this.A = new b();
        this.B = new ArrayList(2);
        this.D = Style.NO_TITLE_STYLE;
        this.E = 1;
        this.F = false;
    }

    public MediaControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = "";
        this.y = -1L;
        this.z = new a();
        this.A = new b();
        this.B = new ArrayList(2);
        this.D = Style.NO_TITLE_STYLE;
        this.E = 1;
        this.F = false;
    }
}
