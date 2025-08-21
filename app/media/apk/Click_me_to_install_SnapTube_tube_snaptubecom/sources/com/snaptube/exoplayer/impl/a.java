package com.snaptube.exoplayer.impl;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.snaptube.exoplayer.R$id;
import o.a78;
import o.eo8;
import o.it5;
import o.pe3;
import o.q18;
/* loaded from: classes3.dex */
public class a extends Player.b implements j.c {
    public AspectRatioFrameLayout a;
    public ViewGroup b;
    public ProgressBar c;
    public ImageView d;
    public View e;
    public int f;
    public int g;
    public pe3 j;
    public c l;
    public boolean h = true;
    public boolean i = false;
    public boolean k = true;
    public Runnable m = null;
    public int n = 1;

    /* renamed from: com.snaptube.exoplayer.impl.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class RunnableC0379a implements Runnable {
        public RunnableC0379a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.c.setVisibility(0);
            a.this.m = null;
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AspectRatio.values().length];
            a = iArr;
            try {
                iArr[AspectRatio.AR_ASPECT_FILL_PARENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[AspectRatio.AR_ASPECT_FILL_PARENT_WIDTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[AspectRatio.AR_ASPECT_FILL_PARENT_HEIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[AspectRatio.AR_ASPECT_WRAP_CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void a(int i, int i2);
    }

    public a(AspectRatioFrameLayout aspectRatioFrameLayout, ViewGroup viewGroup) {
        this.a = aspectRatioFrameLayout;
        this.b = viewGroup;
        this.c = (ProgressBar) viewGroup.findViewById(R$id.loading_progress_bar);
        this.d = (ImageView) viewGroup.findViewById(R$id.waiting_background);
        this.e = viewGroup.findViewById(R$id.waiting_background_mask);
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void e(ExoPlaybackException exoPlaybackException) {
    }

    public void i(boolean z) {
        if (z) {
            this.d.setVisibility(0);
            this.e.setVisibility(0);
            return;
        }
        this.d.setVisibility(8);
        if (this.k) {
            this.e.setVisibility(8);
        }
    }

    public final void j(boolean z, int i) {
        int i2 = this.n;
        this.n = i;
        if (!this.h) {
            return;
        }
        Runnable runnable = this.m;
        if (runnable != null) {
            q18.a.removeCallbacks(runnable);
            this.m = null;
        }
        if (!z) {
            this.c.setVisibility(8);
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 10001 && i != 10003) {
                    this.c.setVisibility(8);
                    return;
                }
            } else if (i2 == 3 || i2 == 4) {
                this.c.setVisibility(0);
                return;
            }
        }
        l();
    }

    public final void k(int i) {
        if (this.i) {
            return;
        }
        if (i == 1 || i == 4 || i == 10001 || i == 10003) {
            i(true);
        }
    }

    public final void l() {
        RunnableC0379a runnableC0379a = new RunnableC0379a();
        this.m = runnableC0379a;
        q18.a.postDelayed(runnableC0379a, 1000L);
    }

    public ImageView m() {
        return this.d;
    }

    @Override // o.fo8
    public /* synthetic */ void n(int i, int i2) {
        eo8.a(this, i, i2);
    }

    public void o() {
        this.c.setVisibility(8);
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void onLoadingChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void onPlayerStateChanged(boolean z, int i) {
        k(i);
        j(z, i);
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void onPositionDiscontinuity(int i) {
    }

    @Override // o.fo8
    public void onRenderedFirstFrame() {
        i(false);
    }

    @Override // o.fo8
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        this.f = (int) (i * f);
        this.g = i2;
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        this.a.setLayoutParams(layoutParams);
        AspectRatioFrameLayout aspectRatioFrameLayout = this.a;
        if (i2 == 0) {
            f2 = 1.0f;
        } else {
            f2 = this.f / this.g;
        }
        aspectRatioFrameLayout.setAspectRatio(f2);
        c cVar = this.l;
        if (cVar != null) {
            cVar.a(i, i2);
        }
        i(false);
    }

    public void p(boolean z) {
        this.k = z;
    }

    public void q() {
        this.i = true;
        i(false);
    }

    public void r(pe3 pe3Var) {
        if (this.j == pe3Var) {
            return;
        }
        Runnable runnable = this.m;
        if (runnable != null) {
            q18.a.removeCallbacks(runnable);
            this.m = null;
        }
        i(false);
        this.c.setVisibility(8);
        pe3 pe3Var2 = this.j;
        if (pe3Var2 != null) {
            pe3Var2.s(this);
            this.j.d(this);
        }
        this.j = pe3Var;
        if (pe3Var == null) {
            return;
        }
        pe3Var.a(this);
        this.j.J(this);
        u(!this.j.p());
        onPlayerStateChanged(this.j.getPlayWhenReady(), this.j.getPlaybackState());
    }

    public void t(float f) {
        if (f > 0.0f) {
            this.c.setScaleX(f);
            this.c.setScaleY(f);
        }
    }

    public void u(boolean z) {
        this.h = z;
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void v(k kVar, Object obj, int i) {
    }

    public void w(c cVar) {
        this.l = cVar;
    }

    public void x(AspectRatio aspectRatio) {
        if (this.g != 0 && this.f != 0) {
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            int i = b.a[aspectRatio.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            layoutParams.height = -1;
                            layoutParams.width = -1;
                        } else {
                            layoutParams.height = this.g;
                            layoutParams.width = this.f;
                        }
                    } else {
                        layoutParams.height = this.b.getHeight();
                        layoutParams.width = (this.b.getHeight() * this.f) / this.g;
                    }
                } else {
                    layoutParams.height = (this.b.getWidth() * this.g) / this.f;
                    layoutParams.width = this.b.getWidth();
                }
            } else {
                layoutParams.height = -1;
                layoutParams.width = -1;
            }
            this.a.setLayoutParams(layoutParams);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void a(it5 it5Var) {
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void s(TrackGroupArray trackGroupArray, a78 a78Var) {
    }
}
