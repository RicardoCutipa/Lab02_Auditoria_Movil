package com.snaptube.exoplayer.impl;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.ui.R$drawable;
import com.google.android.exoplayer2.ui.R$string;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.snaptube.exoplayer.R$id;
import com.snaptube.exoplayer.R$layout;
import com.snaptube.exoplayer.impl.BasePlayerView;
import o.a78;
import o.it5;
import o.pe3;
import o.xd3;
import o.yd3;
/* loaded from: classes3.dex */
public class BasePlaybackControlView extends FrameLayout implements yd3 {
    public pe3 a;
    public b b;
    public boolean c;
    public int d;
    public long e;
    public ImageButton f;
    public final Runnable g;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePlaybackControlView.this.b();
        }
    }

    /* loaded from: classes3.dex */
    public final class b extends Player.b implements View.OnClickListener {
        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void e(ExoPlaybackException exoPlaybackException) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == BasePlaybackControlView.this.f) {
                BasePlaybackControlView.this.a.setPlayWhenReady(!BasePlaybackControlView.this.a.getPlayWhenReady());
            }
            BasePlaybackControlView.this.l();
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onLoadingChanged(boolean z) {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            BasePlaybackControlView.this.p();
            BasePlaybackControlView.this.q();
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void onPositionDiscontinuity(int i) {
            BasePlaybackControlView.this.o();
            BasePlaybackControlView.this.q();
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void v(k kVar, Object obj, int i) {
            BasePlaybackControlView.this.o();
            BasePlaybackControlView.this.q();
        }

        public b() {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void a(it5 it5Var) {
        }

        @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
        public void s(TrackGroupArray trackGroupArray, a78 a78Var) {
        }
    }

    public BasePlaybackControlView(Context context) {
        super(context);
        this.b = new b();
        this.g = new a();
        m(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        removeCallbacks(this.g);
        if (this.d > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.d;
            this.e = uptimeMillis + i;
            if (this.c) {
                postDelayed(this.g, i);
                return;
            }
            return;
        }
        this.e = C.TIME_UNSET;
    }

    private void n() {
        p();
        o();
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        boolean z;
        int i;
        int i2;
        if (isVisible() && this.c) {
            pe3 pe3Var = this.a;
            if (pe3Var != null && pe3Var.getPlayWhenReady()) {
                z = true;
            } else {
                z = false;
            }
            Resources resources = getResources();
            if (z) {
                i = R$string.exo_controls_pause_description;
            } else {
                i = R$string.exo_controls_play_description;
            }
            this.f.setContentDescription(resources.getString(i));
            ImageButton imageButton = this.f;
            if (z) {
                i2 = R$drawable.exo_controls_pause;
            } else {
                i2 = R$drawable.exo_controls_play;
            }
            imageButton.setImageResource(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
    }

    @Override // o.yd3
    public void a() {
        if (!isVisible()) {
            setVisibility(0);
            n();
        }
        l();
    }

    @Override // o.yd3
    public void b() {
        if (!isVisible()) {
            return;
        }
        setVisibility(8);
        removeCallbacks(this.g);
        this.e = C.TIME_UNSET;
    }

    @Override // o.yd3
    public void e() {
    }

    @Override // o.yd3
    public /* synthetic */ void g() {
        xd3.a(this);
    }

    public int getLayoutRes() {
        return R$layout.base_playback_control_view;
    }

    @Override // o.yd3
    public int getShowTimeoutMs() {
        return 0;
    }

    @Override // o.yd3
    public /* synthetic */ void h(long j) {
        xd3.b(this, j);
    }

    @Override // o.yd3
    public boolean isVisible() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void m(Context context) {
        LayoutInflater.from(context).inflate(getLayoutRes(), this);
        this.d = 5000;
        ImageButton imageButton = (ImageButton) findViewById(R$id.play);
        this.f = imageButton;
        imageButton.setOnClickListener(this.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c = true;
        long j = this.e;
        if (j != C.TIME_UNSET) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                b();
            } else {
                postDelayed(this.g, uptimeMillis);
            }
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c = false;
    }

    @Override // o.yd3
    public void setOnSeekBarTrackingListener(BasePlayerView.h hVar) {
    }

    @Override // o.yd3
    public void setPlayer(pe3 pe3Var) {
        pe3 pe3Var2 = this.a;
        if (pe3Var2 == pe3Var) {
            return;
        }
        if (pe3Var2 != null) {
            pe3Var2.s(this.b);
        }
        this.a = pe3Var;
        if (pe3Var != null) {
            pe3Var.J(this.b);
        }
        n();
    }

    @Override // o.yd3
    public void setShowTimeoutMs(int i) {
    }

    public void setVisibilityListener(PlayerControlView.d dVar) {
    }

    public BasePlaybackControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new b();
        this.g = new a();
        m(context);
    }

    public BasePlaybackControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new b();
        this.g = new a();
        m(context);
    }
}
