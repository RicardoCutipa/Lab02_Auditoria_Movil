package com.scwang.smartrefresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.BezierRadarHeader;
import o.a35;
import o.bw6;
import o.cf6;
import o.df6;
import o.ef6;
import o.ff6;
import o.gf6;
import o.hf6;
import o.if6;
import o.me7;
import o.mm1;
import o.sh1;
import o.th1;
import o.tj7;
import o.uh1;
import o.w25;
import o.z25;
@SuppressLint({"RestrictedApi"})
/* loaded from: classes3.dex */
public class SmartRefreshLayout extends ViewGroup implements if6, z25 {
    public static ViewGroup.MarginLayoutParams e1 = new ViewGroup.MarginLayoutParams(-1, -1);
    public int[] A;
    public a35 A0;
    public boolean B;
    public int B0;
    public boolean C;
    public mm1 C0;
    public boolean D;
    public int D0;
    public boolean E;
    public mm1 E0;
    public boolean F;
    public int F0;
    public boolean G;
    public int G0;
    public boolean H;
    public float H0;
    public boolean I;
    public float I0;
    public boolean J;
    public float J0;
    public boolean K;
    public float K0;
    public boolean L;
    public gf6 L0;
    public boolean M;
    public gf6 M0;
    public boolean N;
    public cf6 N0;
    public boolean O;
    public Paint O0;
    public boolean P;
    public Handler P0;
    public boolean Q;
    public hf6 Q0;
    public boolean R;
    public RefreshState R0;
    public boolean S;
    public RefreshState S0;
    public boolean T;
    public long T0;
    public boolean U;
    public int U0;
    public boolean V;
    public int V0;
    public boolean W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public boolean Z0;
    public int a;
    public boolean a1;
    public int b;
    public MotionEvent b1;
    public int c;
    public Runnable c1;
    public int d;
    public ValueAnimator d1;
    public int e;
    public int f;
    public boolean f0;
    public int g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public char m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f360o;
    public boolean p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public bw6 v0;
    public int w;
    public int w0;
    public Scroller x;
    public boolean x0;
    public VelocityTracker y;
    public int[] y0;
    public Interpolator z;
    public w25 z0;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RefreshState.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RefreshState.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RefreshState.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RefreshState.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RefreshState.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RefreshState.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RefreshState.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[RefreshState.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[RefreshState.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public b(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator != null && animator.getDuration() == 0) {
                return;
            }
            SmartRefreshLayout.this.setStateDirectLoading(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public c(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator != null && animator.getDuration() == 0) {
                return;
            }
            SmartRefreshLayout.this.T0 = System.currentTimeMillis();
            SmartRefreshLayout.this.G(RefreshState.Refreshing);
            SmartRefreshLayout.this.getClass();
            SmartRefreshLayout.this.getClass();
            SmartRefreshLayout.this.y(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            gf6 gf6Var = smartRefreshLayout.L0;
            if (gf6Var != null) {
                int i = smartRefreshLayout.B0;
                gf6Var.h(smartRefreshLayout, i, (int) (smartRefreshLayout.H0 * i));
            }
            SmartRefreshLayout.this.getClass();
        }
    }

    /* loaded from: classes3.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            RefreshState refreshState;
            RefreshState refreshState2;
            if (animator != null && animator.getDuration() == 0) {
                return;
            }
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.d1 = null;
            if (smartRefreshLayout.b == 0 && (refreshState = smartRefreshLayout.R0) != (refreshState2 = RefreshState.None) && !refreshState.isOpening && !refreshState.isDragging) {
                smartRefreshLayout.G(refreshState2);
                return;
            }
            RefreshState refreshState3 = smartRefreshLayout.R0;
            if (refreshState3 != smartRefreshLayout.S0) {
                smartRefreshLayout.setViceState(refreshState3);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.d1 != null) {
                smartRefreshLayout.Q0.g(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout.this.getClass();
            SmartRefreshLayout.this.getClass();
            SmartRefreshLayout.this.t(2000);
            SmartRefreshLayout.this.getClass();
        }
    }

    /* loaded from: classes3.dex */
    public class g implements Runnable {
        public int a = 0;
        public final /* synthetic */ int b;
        public final /* synthetic */ Boolean c;
        public final /* synthetic */ boolean d;

        public g(int i, Boolean bool, boolean z) {
            this.b = i;
            this.c = bool;
            this.d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.a;
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout.R0;
                RefreshState refreshState2 = RefreshState.None;
                if (refreshState == refreshState2 && smartRefreshLayout.S0 == RefreshState.Refreshing) {
                    smartRefreshLayout.S0 = refreshState2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.d1;
                    if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.d1.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.d1 = null;
                        if (smartRefreshLayout2.Q0.c(0) == null) {
                            SmartRefreshLayout.this.G(refreshState2);
                        } else {
                            SmartRefreshLayout.this.G(RefreshState.PullDownCanceled);
                        }
                    } else if (refreshState == RefreshState.Refreshing && smartRefreshLayout.L0 != null && smartRefreshLayout.N0 != null) {
                        this.a = i + 1;
                        smartRefreshLayout.P0.postDelayed(this, this.b);
                        SmartRefreshLayout.this.G(RefreshState.RefreshFinish);
                        if (this.c == Boolean.FALSE) {
                            SmartRefreshLayout.this.I(false);
                        }
                    }
                }
                if (this.c == Boolean.TRUE) {
                    SmartRefreshLayout.this.I(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int b = smartRefreshLayout3.L0.b(smartRefreshLayout3, this.d);
            SmartRefreshLayout.this.getClass();
            if (b < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                if (smartRefreshLayout4.n || smartRefreshLayout4.x0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (smartRefreshLayout5.n) {
                        float f = smartRefreshLayout5.k;
                        smartRefreshLayout5.i = f;
                        smartRefreshLayout5.d = 0;
                        smartRefreshLayout5.n = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout5.j, (f + smartRefreshLayout5.b) - (smartRefreshLayout5.a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout6.j, smartRefreshLayout6.k + smartRefreshLayout6.b, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                    if (smartRefreshLayout7.x0) {
                        smartRefreshLayout7.w0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout7.j, smartRefreshLayout7.k, 0));
                        SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                        smartRefreshLayout8.x0 = false;
                        smartRefreshLayout8.d = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout9.b;
                if (i2 > 0) {
                    ValueAnimator p = smartRefreshLayout9.p(0, b, smartRefreshLayout9.z, smartRefreshLayout9.f);
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.O) {
                        animatorUpdateListener = smartRefreshLayout10.N0.c(smartRefreshLayout10.b);
                    }
                    if (p != null && animatorUpdateListener != null) {
                        p.addUpdateListener(animatorUpdateListener);
                    }
                } else if (i2 < 0) {
                    smartRefreshLayout9.p(0, b, smartRefreshLayout9.z, smartRefreshLayout9.f);
                } else {
                    smartRefreshLayout9.Q0.g(0, false);
                    SmartRefreshLayout.this.Q0.a(RefreshState.None);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class h implements Runnable {
        public int a = 0;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;

        /* loaded from: classes3.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            /* renamed from: com.scwang.smartrefresh.layout.SmartRefreshLayout$h$a$a  reason: collision with other inner class name */
            /* loaded from: classes3.dex */
            public class C0351a extends AnimatorListenerAdapter {
                public C0351a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator != null && animator.getDuration() == 0) {
                        return;
                    }
                    h hVar = h.this;
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.Z0 = false;
                    if (hVar.c) {
                        smartRefreshLayout.I(true);
                    }
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.R0 == RefreshState.LoadFinish) {
                        smartRefreshLayout2.G(RefreshState.None);
                    }
                }
            }

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
                ValueAnimator valueAnimator;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.N && this.a < 0) {
                    animatorUpdateListener = smartRefreshLayout.N0.c(smartRefreshLayout.b);
                    if (animatorUpdateListener != null) {
                        animatorUpdateListener.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                } else {
                    animatorUpdateListener = null;
                }
                C0351a c0351a = new C0351a();
                h hVar = h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.b;
                if (i > 0) {
                    valueAnimator = smartRefreshLayout2.Q0.c(0);
                } else {
                    if (animatorUpdateListener == null && i != 0) {
                        if (hVar.c && smartRefreshLayout2.H) {
                            int i2 = smartRefreshLayout2.D0;
                            if (i >= (-i2)) {
                                smartRefreshLayout2.G(RefreshState.None);
                            } else {
                                valueAnimator = smartRefreshLayout2.Q0.c(-i2);
                            }
                        } else {
                            valueAnimator = smartRefreshLayout2.Q0.c(0);
                        }
                    } else {
                        ValueAnimator valueAnimator2 = smartRefreshLayout2.d1;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(0L);
                            SmartRefreshLayout.this.d1.cancel();
                            SmartRefreshLayout.this.d1 = null;
                        }
                        SmartRefreshLayout.this.Q0.g(0, false);
                        SmartRefreshLayout.this.Q0.a(RefreshState.None);
                    }
                    valueAnimator = null;
                }
                if (valueAnimator != null) {
                    valueAnimator.addListener(c0351a);
                } else {
                    c0351a.onAnimationEnd(null);
                }
            }
        }

        public h(int i, boolean z, boolean z2) {
            this.b = i;
            this.c = z;
            this.d = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
            if (r6.N0.i() != false) goto L44;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 315
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.h.run():void");
        }
    }

    /* loaded from: classes3.dex */
    public class i implements Runnable {
        public int c;
        public float f;
        public int a = 0;
        public int b = 10;
        public float e = 0.0f;
        public long d = AnimationUtils.currentAnimationTimeMillis();

        public i(float f, int i) {
            this.f = f;
            this.c = i;
            SmartRefreshLayout.this.P0.postDelayed(this, this.b);
            if (f > 0.0f) {
                SmartRefreshLayout.this.Q0.a(RefreshState.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.Q0.a(RefreshState.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.c1 == this && !smartRefreshLayout.R0.isFinishing) {
                if (Math.abs(smartRefreshLayout.b) >= Math.abs(this.c)) {
                    if (this.c != 0) {
                        int i = this.a + 1;
                        this.a = i;
                        this.f = (float) (this.f * Math.pow(0.44999998807907104d, i * 2));
                    } else {
                        int i2 = this.a + 1;
                        this.a = i2;
                        this.f = (float) (this.f * Math.pow(0.8500000238418579d, i2 * 2));
                    }
                } else {
                    int i3 = this.a + 1;
                    this.a = i3;
                    this.f = (float) (this.f * Math.pow(0.949999988079071d, i3 * 2));
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float f = this.f * ((((float) (currentAnimationTimeMillis - this.d)) * 1.0f) / 1000.0f);
                if (Math.abs(f) >= 1.0f) {
                    this.d = currentAnimationTimeMillis;
                    float f2 = this.e + f;
                    this.e = f2;
                    SmartRefreshLayout.this.F(f2);
                    SmartRefreshLayout.this.P0.postDelayed(this, this.b);
                    return;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout2.S0;
                boolean z = refreshState.isDragging;
                if (z && refreshState.isHeader) {
                    smartRefreshLayout2.Q0.a(RefreshState.PullDownCanceled);
                } else if (z && refreshState.isFooter) {
                    smartRefreshLayout2.Q0.a(RefreshState.PullUpCanceled);
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                smartRefreshLayout3.c1 = null;
                if (Math.abs(smartRefreshLayout3.b) >= Math.abs(this.c)) {
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    smartRefreshLayout4.p(this.c, 0, smartRefreshLayout4.z, Math.min(Math.max((int) me7.j(Math.abs(SmartRefreshLayout.this.b - this.c)), 30), 100) * 10);
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public class j implements Runnable {
        public int a;
        public float d;
        public int b = 0;
        public int c = 10;
        public float e = 0.98f;
        public long f = 0;
        public long g = AnimationUtils.currentAnimationTimeMillis();

        public j(float f) {
            this.d = f;
            this.a = SmartRefreshLayout.this.b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
            if (r0.b >= (-r0.D0)) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
            if (r0.b > r0.B0) goto L17;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Runnable a() {
            /*
                r11 = this;
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                com.scwang.smartrefresh.layout.constant.RefreshState r1 = r0.R0
                boolean r2 = r1.isFinishing
                r3 = 0
                if (r2 == 0) goto La
                return r3
            La:
                int r2 = r0.b
                if (r2 == 0) goto Lab
                boolean r1 = r1.isOpening
                if (r1 != 0) goto L26
                boolean r1 = r0.T
                if (r1 == 0) goto L59
                boolean r1 = r0.H
                if (r1 == 0) goto L59
                boolean r1 = r0.U
                if (r1 == 0) goto L59
                boolean r1 = r0.C
                boolean r0 = r0.D(r1)
                if (r0 == 0) goto L59
            L26:
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                com.scwang.smartrefresh.layout.constant.RefreshState r1 = r0.R0
                com.scwang.smartrefresh.layout.constant.RefreshState r2 = com.scwang.smartrefresh.layout.constant.RefreshState.Loading
                if (r1 == r2) goto L42
                boolean r1 = r0.T
                if (r1 == 0) goto L4b
                boolean r1 = r0.H
                if (r1 == 0) goto L4b
                boolean r1 = r0.U
                if (r1 == 0) goto L4b
                boolean r1 = r0.C
                boolean r0 = r0.D(r1)
                if (r0 == 0) goto L4b
            L42:
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                int r1 = r0.b
                int r0 = r0.D0
                int r0 = -r0
                if (r1 < r0) goto L59
            L4b:
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                com.scwang.smartrefresh.layout.constant.RefreshState r1 = r0.R0
                com.scwang.smartrefresh.layout.constant.RefreshState r2 = com.scwang.smartrefresh.layout.constant.RefreshState.Refreshing
                if (r1 != r2) goto Lab
                int r1 = r0.b
                int r0 = r0.B0
                if (r1 <= r0) goto Lab
            L59:
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                int r0 = r0.b
                float r1 = r11.d
                r2 = 0
                r4 = r0
            L61:
                int r5 = r0 * r4
                if (r5 <= 0) goto Lab
                double r5 = (double) r1
                float r1 = r11.e
                double r7 = (double) r1
                int r2 = r2 + 1
                int r1 = r11.c
                int r1 = r1 * r2
                float r1 = (float) r1
                r9 = 1092616192(0x41200000, float:10.0)
                float r1 = r1 / r9
                double r9 = (double) r1
                double r7 = java.lang.Math.pow(r7, r9)
                double r5 = r5 * r7
                float r1 = (float) r5
                int r5 = r11.c
                float r5 = (float) r5
                r6 = 1065353216(0x3f800000, float:1.0)
                float r5 = r5 * r6
                r7 = 1148846080(0x447a0000, float:1000.0)
                float r5 = r5 / r7
                float r5 = r5 * r1
                float r7 = java.lang.Math.abs(r5)
                int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                if (r6 >= 0) goto La7
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                com.scwang.smartrefresh.layout.constant.RefreshState r1 = r0.R0
                boolean r2 = r1.isOpening
                if (r2 == 0) goto La6
                com.scwang.smartrefresh.layout.constant.RefreshState r2 = com.scwang.smartrefresh.layout.constant.RefreshState.Refreshing
                if (r1 != r2) goto L9f
                int r5 = r0.B0
                if (r4 > r5) goto La6
            L9f:
                if (r1 == r2) goto Lab
                int r0 = r0.D0
                int r0 = -r0
                if (r4 >= r0) goto Lab
            La6:
                return r3
            La7:
                float r4 = (float) r4
                float r4 = r4 + r5
                int r4 = (int) r4
                goto L61
            Lab:
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r11.f = r0
                com.scwang.smartrefresh.layout.SmartRefreshLayout r0 = com.scwang.smartrefresh.layout.SmartRefreshLayout.this
                android.os.Handler r0 = r0.P0
                int r1 = r11.c
                long r1 = (long) r1
                r0.postDelayed(r11, r1)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.j.a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.c1 == this && !smartRefreshLayout.R0.isFinishing) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float pow = (float) (this.d * Math.pow(this.e, ((float) (currentAnimationTimeMillis - this.f)) / (1000.0f / this.c)));
                this.d = pow;
                float f = pow * ((((float) (currentAnimationTimeMillis - this.g)) * 1.0f) / 1000.0f);
                if (Math.abs(f) > 1.0f) {
                    this.g = currentAnimationTimeMillis;
                    int i = (int) (this.a + f);
                    this.a = i;
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.b * i > 0) {
                        smartRefreshLayout2.Q0.g(i, true);
                        SmartRefreshLayout.this.P0.postDelayed(this, this.c);
                        return;
                    }
                    smartRefreshLayout2.c1 = null;
                    smartRefreshLayout2.Q0.g(0, true);
                    me7.e(SmartRefreshLayout.this.N0.f(), (int) (-this.d));
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.Z0 && f > 0.0f) {
                        smartRefreshLayout3.Z0 = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.c1 = null;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class l implements hf6 {

        /* loaded from: classes3.dex */
        public class a extends AnimatorListenerAdapter {
            public a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator != null && animator.getDuration() == 0) {
                    return;
                }
                SmartRefreshLayout.this.Q0.a(RefreshState.TwoLevel);
            }
        }

        public l() {
        }

        @Override // o.hf6
        public hf6 a(RefreshState refreshState) {
            switch (a.a[refreshState.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout.R0;
                    RefreshState refreshState3 = RefreshState.None;
                    if (refreshState2 != refreshState3 && smartRefreshLayout.b == 0) {
                        smartRefreshLayout.G(refreshState3);
                        return null;
                    } else if (smartRefreshLayout.b != 0) {
                        c(0);
                        return null;
                    } else {
                        return null;
                    }
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.R0.isOpening && smartRefreshLayout2.D(smartRefreshLayout2.B)) {
                        SmartRefreshLayout.this.G(RefreshState.PullDownToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.D(smartRefreshLayout3.C)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        RefreshState refreshState4 = smartRefreshLayout4.R0;
                        if (!refreshState4.isOpening && !refreshState4.isFinishing && (!smartRefreshLayout4.T || !smartRefreshLayout4.H || !smartRefreshLayout4.U)) {
                            smartRefreshLayout4.G(RefreshState.PullUpToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout5.R0.isOpening && smartRefreshLayout5.D(smartRefreshLayout5.B)) {
                        SmartRefreshLayout.this.G(RefreshState.PullDownCanceled);
                        a(RefreshState.None);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.D(smartRefreshLayout6.C)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.R0.isOpening && (!smartRefreshLayout7.T || !smartRefreshLayout7.H || !smartRefreshLayout7.U)) {
                            smartRefreshLayout7.G(RefreshState.PullUpCanceled);
                            a(RefreshState.None);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout8.R0.isOpening && smartRefreshLayout8.D(smartRefreshLayout8.B)) {
                        SmartRefreshLayout.this.G(RefreshState.ReleaseToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.D(smartRefreshLayout9.C)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        RefreshState refreshState5 = smartRefreshLayout10.R0;
                        if (!refreshState5.isOpening && !refreshState5.isFinishing && (!smartRefreshLayout10.T || !smartRefreshLayout10.H || !smartRefreshLayout10.U)) {
                            smartRefreshLayout10.G(RefreshState.ReleaseToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    return null;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout11.R0.isOpening && smartRefreshLayout11.D(smartRefreshLayout11.B)) {
                        SmartRefreshLayout.this.G(RefreshState.ReleaseToTwoLevel);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout12.R0.isOpening && smartRefreshLayout12.D(smartRefreshLayout12.B)) {
                        SmartRefreshLayout.this.G(RefreshState.RefreshReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout13.R0.isOpening && smartRefreshLayout13.D(smartRefreshLayout13.C)) {
                        SmartRefreshLayout.this.G(RefreshState.LoadReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                    return null;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
                default:
                    SmartRefreshLayout.this.G(refreshState);
                    return null;
            }
        }

        @Override // o.hf6
        public hf6 b() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.R0 == RefreshState.TwoLevel) {
                smartRefreshLayout.Q0.a(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.b == 0) {
                    g(0, false);
                    SmartRefreshLayout.this.G(RefreshState.None);
                } else {
                    c(0).setDuration(SmartRefreshLayout.this.e);
                }
            }
            return this;
        }

        @Override // o.hf6
        public ValueAnimator c(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.p(i, 0, smartRefreshLayout.z, smartRefreshLayout.f);
        }

        @Override // o.hf6
        public hf6 d(gf6 gf6Var, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.O0 == null && i != 0) {
                smartRefreshLayout.O0 = new Paint();
            }
            if (gf6Var.equals(SmartRefreshLayout.this.L0)) {
                SmartRefreshLayout.this.U0 = i;
            } else if (gf6Var.equals(SmartRefreshLayout.this.M0)) {
                SmartRefreshLayout.this.V0 = i;
            }
            return this;
        }

        @Override // o.hf6
        public hf6 e(int i) {
            SmartRefreshLayout.this.e = i;
            return this;
        }

        @Override // o.hf6
        public hf6 f(boolean z) {
            if (z) {
                a aVar = new a();
                ValueAnimator c = c(SmartRefreshLayout.this.getMeasuredHeight());
                if (c != null) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (c == smartRefreshLayout.d1) {
                        c.setDuration(smartRefreshLayout.e);
                        c.addListener(aVar);
                    }
                }
                aVar.onAnimationEnd(null);
            } else if (c(0) == null) {
                SmartRefreshLayout.this.G(RefreshState.None);
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
        @Override // o.hf6
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o.hf6 g(int r17, boolean r18) {
            /*
                Method dump skipped, instructions count: 825
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.l.g(int, boolean):o.hf6");
        }

        @Override // o.hf6
        public hf6 h(gf6 gf6Var, boolean z) {
            if (gf6Var.equals(SmartRefreshLayout.this.L0)) {
                SmartRefreshLayout.this.W0 = z;
            } else if (gf6Var.equals(SmartRefreshLayout.this.M0)) {
                SmartRefreshLayout.this.X0 = z;
            }
            return this;
        }

        @Override // o.hf6
        public if6 i() {
            return SmartRefreshLayout.this;
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public if6 A(boolean z) {
        if (z) {
            return z(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.T0))), 300) << 16, true, Boolean.FALSE);
        }
        return z(0, false, null);
    }

    public if6 B() {
        return z(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.T0))), 300) << 16, true, Boolean.TRUE);
    }

    public boolean C(int i2) {
        if (i2 == 0) {
            if (this.d1 != null) {
                RefreshState refreshState = this.R0;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.Q0.a(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.Q0.a(RefreshState.PullUpToLoad);
                }
                this.d1.setDuration(0L);
                this.d1.cancel();
                this.d1 = null;
            }
            this.c1 = null;
        }
        if (this.d1 != null) {
            return true;
        }
        return false;
    }

    public boolean D(boolean z) {
        if (z && !this.M) {
            return true;
        }
        return false;
    }

    public boolean E(boolean z, gf6 gf6Var) {
        if (!z && !this.M && gf6Var != null && gf6Var.getSpinnerStyle() != tj7.f) {
            return false;
        }
        return true;
    }

    public void F(float f2) {
        float f3;
        RefreshState refreshState;
        if (this.x0 && !this.P && f2 < 0.0f && !this.N0.i()) {
            f3 = 0.0f;
        } else {
            f3 = f2;
        }
        if (f3 > this.g * 5 && getTag() == null) {
            float f4 = this.k;
            int i2 = this.g;
            if (f4 < i2 / 6.0f && this.j < i2 / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag("你这么死拉，臣妾做不到啊！");
            }
        }
        RefreshState refreshState2 = this.R0;
        if (refreshState2 == RefreshState.TwoLevel && f3 > 0.0f) {
            this.Q0.g(Math.min((int) f3, getMeasuredHeight()), true);
        } else if (refreshState2 == RefreshState.Refreshing && f3 >= 0.0f) {
            int i3 = this.B0;
            if (f3 < i3) {
                this.Q0.g((int) f3, true);
            } else {
                double d2 = (this.H0 - 1.0f) * i3;
                int max = Math.max((this.g * 4) / 3, getHeight());
                int i4 = this.B0;
                double d3 = max - i4;
                double max2 = Math.max(0.0f, (f3 - i4) * this.l);
                double d4 = -max2;
                if (d3 == 0.0d) {
                    d3 = 1.0d;
                }
                this.Q0.g(((int) Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), max2)) + this.B0, true);
            }
        } else if (f3 < 0.0f && (refreshState2 == RefreshState.Loading || ((this.H && this.T && this.U && D(this.C)) || (this.L && !this.T && D(this.C))))) {
            int i5 = this.D0;
            if (f3 > (-i5)) {
                this.Q0.g((int) f3, true);
            } else {
                double d5 = (this.I0 - 1.0f) * i5;
                int max3 = Math.max((this.g * 4) / 3, getHeight());
                int i6 = this.D0;
                double d6 = max3 - i6;
                double d7 = -Math.min(0.0f, (i6 + f3) * this.l);
                double d8 = -d7;
                if (d6 == 0.0d) {
                    d6 = 1.0d;
                }
                this.Q0.g(((int) (-Math.min(d5 * (1.0d - Math.pow(100.0d, d8 / d6)), d7))) - this.D0, true);
            }
        } else if (f3 >= 0.0f) {
            double d9 = this.H0 * this.B0;
            double max4 = Math.max(this.g / 2, getHeight());
            double max5 = Math.max(0.0f, this.l * f3);
            double d10 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            this.Q0.g((int) Math.min(d9 * (1.0d - Math.pow(100.0d, d10 / max4)), max5), true);
        } else {
            double d11 = this.I0 * this.D0;
            double max6 = Math.max(this.g / 2, getHeight());
            double d12 = -Math.min(0.0f, this.l * f3);
            double d13 = -d12;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            this.Q0.g((int) (-Math.min(d11 * (1.0d - Math.pow(100.0d, d13 / max6)), d12)), true);
        }
        if (this.L && !this.T && D(this.C) && f3 < 0.0f && (refreshState = this.R0) != RefreshState.Refreshing && refreshState != RefreshState.Loading && refreshState != RefreshState.LoadFinish) {
            if (this.S) {
                this.c1 = null;
                this.Q0.c(-this.D0);
            }
            setStateDirectLoading(false);
            this.P0.postDelayed(new f(), this.f);
        }
    }

    public void G(RefreshState refreshState) {
        RefreshState refreshState2 = this.R0;
        if (refreshState2 != refreshState) {
            this.R0 = refreshState;
            this.S0 = refreshState;
            gf6 gf6Var = this.L0;
            gf6 gf6Var2 = this.M0;
            if (gf6Var != null) {
                gf6Var.g(this, refreshState2, refreshState);
            }
            if (gf6Var2 != null) {
                gf6Var2.g(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.Z0 = false;
            }
        } else if (this.S0 != refreshState2) {
            this.S0 = refreshState2;
        }
    }

    public void H() {
        RefreshState refreshState = this.R0;
        if (refreshState == RefreshState.TwoLevel) {
            if (this.w > -1000 && this.b > getMeasuredHeight() / 2) {
                ValueAnimator c2 = this.Q0.c(getMeasuredHeight());
                if (c2 != null) {
                    c2.setDuration(this.e);
                    return;
                }
                return;
            } else if (this.n) {
                this.Q0.b();
                return;
            } else {
                return;
            }
        }
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2 && (!this.H || !this.T || !this.U || this.b >= 0 || !D(this.C))) {
            RefreshState refreshState3 = this.R0;
            RefreshState refreshState4 = RefreshState.Refreshing;
            if (refreshState3 == refreshState4) {
                int i2 = this.b;
                int i3 = this.B0;
                if (i2 > i3) {
                    this.Q0.c(i3);
                    return;
                } else if (i2 < 0) {
                    this.Q0.c(0);
                    return;
                } else {
                    return;
                }
            } else if (refreshState3 == RefreshState.PullDownToRefresh) {
                this.Q0.a(RefreshState.PullDownCanceled);
                return;
            } else if (refreshState3 == RefreshState.PullUpToLoad) {
                this.Q0.a(RefreshState.PullUpCanceled);
                return;
            } else if (refreshState3 == RefreshState.ReleaseToRefresh) {
                this.Q0.a(refreshState4);
                return;
            } else if (refreshState3 == RefreshState.ReleaseToLoad) {
                this.Q0.a(refreshState2);
                return;
            } else if (refreshState3 == RefreshState.ReleaseToTwoLevel) {
                this.Q0.a(RefreshState.TwoLevelReleased);
                return;
            } else if (refreshState3 == RefreshState.RefreshReleased) {
                if (this.d1 == null) {
                    this.Q0.c(this.B0);
                    return;
                }
                return;
            } else if (refreshState3 == RefreshState.LoadReleased) {
                if (this.d1 == null) {
                    this.Q0.c(-this.D0);
                    return;
                }
                return;
            } else if (this.b != 0) {
                this.Q0.c(0);
                return;
            } else {
                return;
            }
        }
        int i4 = this.b;
        int i5 = this.D0;
        if (i4 < (-i5)) {
            this.Q0.c(-i5);
        } else if (i4 > 0) {
            this.Q0.c(0);
        }
    }

    public if6 I(boolean z) {
        RefreshState refreshState = this.R0;
        if (refreshState == RefreshState.Refreshing && z) {
            B();
        } else if (refreshState == RefreshState.Loading && z) {
            w();
        } else if (this.T != z) {
            this.T = z;
            gf6 gf6Var = this.M0;
            if (gf6Var instanceof ef6) {
                if (((ef6) gf6Var).a(z)) {
                    this.U = true;
                    if (this.T && this.H && this.b > 0 && this.M0.getSpinnerStyle() == tj7.d && D(this.C) && E(this.B, this.L0)) {
                        this.M0.getView().setTranslationY(this.b);
                    }
                } else {
                    this.U = false;
                    new RuntimeException("Footer:" + this.M0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    public if6 J(ef6 ef6Var) {
        return K(ef6Var, 0, 0);
    }

    public if6 K(ef6 ef6Var, int i2, int i3) {
        boolean z;
        gf6 gf6Var;
        gf6 gf6Var2 = this.M0;
        if (gf6Var2 != null) {
            super.removeView(gf6Var2.getView());
        }
        this.M0 = ef6Var;
        this.Z0 = false;
        this.V0 = 0;
        this.U = false;
        this.X0 = false;
        this.E0 = this.E0.c();
        if (this.V && !this.C) {
            z = false;
        } else {
            z = true;
        }
        this.C = z;
        if (this.M0 != null) {
            if (i2 == 0) {
                i2 = -1;
            }
            if (i3 == 0) {
                i3 = -2;
            }
            k kVar = new k(i2, i3);
            ViewGroup.LayoutParams layoutParams = ef6Var.getView().getLayoutParams();
            if (layoutParams instanceof k) {
                kVar = (k) layoutParams;
            }
            if (this.M0.getSpinnerStyle().b) {
                super.addView(this.M0.getView(), getChildCount(), kVar);
            } else {
                super.addView(this.M0.getView(), 0, kVar);
            }
            int[] iArr = this.A;
            if (iArr != null && (gf6Var = this.M0) != null) {
                gf6Var.setPrimaryColors(iArr);
            }
        }
        return this;
    }

    public if6 L(ff6 ff6Var) {
        return M(ff6Var, 0, 0);
    }

    public if6 M(ff6 ff6Var, int i2, int i3) {
        gf6 gf6Var;
        gf6 gf6Var2 = this.L0;
        if (gf6Var2 != null) {
            super.removeView(gf6Var2.getView());
        }
        this.L0 = ff6Var;
        this.U0 = 0;
        this.W0 = false;
        this.C0 = this.C0.c();
        if (this.L0 != null) {
            if (i2 == 0) {
                i2 = -1;
            }
            if (i3 == 0) {
                i3 = -2;
            }
            k kVar = new k(i2, i3);
            ViewGroup.LayoutParams layoutParams = ff6Var.getView().getLayoutParams();
            if (layoutParams instanceof k) {
                kVar = (k) layoutParams;
            }
            if (this.L0.getSpinnerStyle().b) {
                super.addView(this.L0.getView(), getChildCount(), kVar);
            } else {
                super.addView(this.L0.getView(), 0, kVar);
            }
            int[] iArr = this.A;
            if (iArr != null && (gf6Var = this.L0) != null) {
                gf6Var.setPrimaryColors(iArr);
            }
        }
        return this;
    }

    public boolean N(float f2) {
        if (f2 == 0.0f) {
            f2 = this.w;
        }
        if (Build.VERSION.SDK_INT > 27 && this.N0 != null) {
            getScaleY();
            View view = this.N0.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f2 = -f2;
            }
        }
        if (Math.abs(f2) > this.u) {
            int i2 = this.b;
            if (i2 * f2 < 0.0f) {
                RefreshState refreshState = this.R0;
                if (refreshState != RefreshState.Refreshing && refreshState != RefreshState.Loading && (i2 >= 0 || !this.T)) {
                    if (refreshState.isReleaseToOpening) {
                        return true;
                    }
                } else {
                    this.c1 = new j(f2).a();
                    return true;
                }
            }
            if ((f2 < 0.0f && ((this.J && (this.C || this.K)) || ((this.R0 == RefreshState.Loading && i2 >= 0) || (this.L && D(this.C))))) || (f2 > 0.0f && ((this.J && this.B) || this.K || (this.R0 == RefreshState.Refreshing && this.b <= 0)))) {
                this.a1 = false;
                this.x.fling(0, 0, 0, (int) (-f2), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.x.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // o.if6
    public if6 a(boolean z) {
        this.L = z;
        return this;
    }

    @Override // o.if6
    public if6 b(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        float currVelocity;
        this.x.getCurrY();
        if (this.x.computeScrollOffset()) {
            int finalY = this.x.getFinalY();
            if ((finalY < 0 && ((this.B || this.K) && this.N0.g())) || (finalY > 0 && ((this.C || this.K) && this.N0.i()))) {
                if (this.a1) {
                    if (finalY > 0) {
                        currVelocity = -this.x.getCurrVelocity();
                    } else {
                        currVelocity = this.x.getCurrVelocity();
                    }
                    q(currVelocity);
                }
                this.x.forceFinished(true);
                return;
            }
            this.a1 = true;
            invalidate();
        }
    }

    @Override // o.if6
    public if6 d() {
        RefreshState refreshState;
        RefreshState refreshState2 = this.R0;
        RefreshState refreshState3 = RefreshState.None;
        if (refreshState2 == refreshState3 && ((refreshState = this.S0) == RefreshState.Refreshing || refreshState == RefreshState.Loading)) {
            this.S0 = refreshState3;
        }
        if (refreshState2 == RefreshState.Refreshing) {
            x();
        } else if (refreshState2 == RefreshState.Loading) {
            s();
        } else if (this.Q0.c(0) == null) {
            G(refreshState3);
        } else if (this.R0.isHeader) {
            G(RefreshState.PullDownCanceled);
        } else {
            G(RefreshState.PullUpCanceled);
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c6, code lost:
        if (r2.isFinishing == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ca, code lost:
        if (r2.isHeader == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00d8, code lost:
        if (r2.isFinishing == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00dc, code lost:
        if (r2.isFooter == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0108, code lost:
        if (r6 != 3) goto L99;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        View view2;
        Paint paint;
        Paint paint2;
        cf6 cf6Var = this.N0;
        if (cf6Var != null) {
            view2 = cf6Var.getView();
        } else {
            view2 = null;
        }
        gf6 gf6Var = this.L0;
        if (gf6Var != null && gf6Var.getView() == view) {
            if (!D(this.B) || (!this.I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.b, view.getTop());
                int i2 = this.U0;
                if (i2 != 0 && (paint2 = this.O0) != null) {
                    paint2.setColor(i2);
                    if (this.L0.getSpinnerStyle().c) {
                        max = view.getBottom();
                    } else if (this.L0.getSpinnerStyle() == tj7.d) {
                        max = view.getBottom() + this.b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.O0);
                }
                if ((this.D && this.L0.getSpinnerStyle() == tj7.f) || this.L0.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        gf6 gf6Var2 = this.M0;
        if (gf6Var2 != null && gf6Var2.getView() == view) {
            if (!D(this.C) || (!this.I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.b, view.getBottom());
                int i3 = this.V0;
                if (i3 != 0 && (paint = this.O0) != null) {
                    paint.setColor(i3);
                    if (this.M0.getSpinnerStyle().c) {
                        min = view.getTop();
                    } else if (this.M0.getSpinnerStyle() == tj7.d) {
                        min = view.getTop() + this.b;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.O0);
                }
                if ((this.E && this.M0.getSpinnerStyle() == tj7.f) || this.M0.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), min, view.getRight(), view.getBottom());
                    boolean drawChild2 = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return drawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // o.if6
    public if6 e(float f2) {
        this.H0 = f2;
        gf6 gf6Var = this.L0;
        if (gf6Var != null && this.Y0) {
            hf6 hf6Var = this.Q0;
            int i2 = this.B0;
            gf6Var.f(hf6Var, i2, (int) (f2 * i2));
        } else {
            this.C0 = this.C0.c();
        }
        return this;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new k(getContext(), attributeSet);
    }

    @Override // o.if6
    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.A0.a();
    }

    @Nullable
    public ef6 getRefreshFooter() {
        gf6 gf6Var = this.M0;
        if (gf6Var instanceof ef6) {
            return (ef6) gf6Var;
        }
        return null;
    }

    @Nullable
    public ff6 getRefreshHeader() {
        gf6 gf6Var = this.L0;
        if (gf6Var instanceof ff6) {
            return (ff6) gf6Var;
        }
        return null;
    }

    @Override // o.if6
    @NonNull
    public RefreshState getState() {
        return this.R0;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        if (this.Q && (this.K || this.B || this.C)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        gf6 gf6Var;
        super.onAttachedToWindow();
        boolean z = true;
        this.Y0 = true;
        if (!isInEditMode()) {
            if (this.L0 == null) {
                L(new BezierRadarHeader(getContext()));
            }
            if (this.M0 == null) {
                boolean z2 = this.C;
                J(new BallPulseFooter(getContext()));
                this.C = z2;
            } else {
                if (!this.C && this.V) {
                    z = false;
                }
                this.C = z;
            }
            if (this.N0 == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    gf6 gf6Var2 = this.L0;
                    if ((gf6Var2 == null || childAt != gf6Var2.getView()) && ((gf6Var = this.M0) == null || childAt != gf6Var.getView())) {
                        this.N0 = new df6(childAt);
                    }
                }
            }
            if (this.N0 == null) {
                int d2 = me7.d(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R$string.srl_content_empty);
                super.addView(textView, 0, new k(-1, -1));
                df6 df6Var = new df6(textView);
                this.N0 = df6Var;
                df6Var.getView().setPadding(d2, d2, d2, d2);
            }
            View findViewById = findViewById(this.q);
            View findViewById2 = findViewById(this.r);
            this.N0.e(this.v0);
            this.N0.b(this.P);
            this.N0.d(this.Q0, findViewById, findViewById2);
            if (this.b != 0) {
                G(RefreshState.None);
                cf6 cf6Var = this.N0;
                this.b = 0;
                cf6Var.h(0, this.s, this.t);
            }
        }
        int[] iArr = this.A;
        if (iArr != null) {
            gf6 gf6Var3 = this.L0;
            if (gf6Var3 != null) {
                gf6Var3.setPrimaryColors(iArr);
            }
            gf6 gf6Var4 = this.M0;
            if (gf6Var4 != null) {
                gf6Var4.setPrimaryColors(this.A);
            }
        }
        cf6 cf6Var2 = this.N0;
        if (cf6Var2 != null) {
            super.bringChildToFront(cf6Var2.getView());
        }
        gf6 gf6Var5 = this.L0;
        if (gf6Var5 != null && gf6Var5.getSpinnerStyle().b) {
            super.bringChildToFront(this.L0.getView());
        }
        gf6 gf6Var6 = this.M0;
        if (gf6Var6 != null && gf6Var6.getSpinnerStyle().b) {
            super.bringChildToFront(this.M0.getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Y0 = false;
        this.Q0.g(0, true);
        G(RefreshState.None);
        Handler handler = this.P0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.V = true;
        this.c1 = null;
        ValueAnimator valueAnimator = this.d1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.d1.removeAllUpdateListeners();
            this.d1.setDuration(0L);
            this.d1.cancel();
            this.d1 = null;
        }
        this.Z0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L9f
            r2 = -1
            r3 = 0
            r4 = 0
            r5 = -1
            r6 = 0
        Lf:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L33
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = o.me7.f(r9)
            if (r10 == 0) goto L24
            if (r6 < r7) goto L21
            if (r4 != r8) goto L24
        L21:
            r5 = r4
            r6 = 2
            goto L30
        L24:
            boolean r7 = r9 instanceof o.gf6
            if (r7 != 0) goto L30
            if (r6 >= r8) goto L30
            if (r4 <= 0) goto L2e
            r6 = 1
            goto L2f
        L2e:
            r6 = 0
        L2f:
            r5 = r4
        L30:
            int r4 = r4 + 1
            goto Lf
        L33:
            if (r5 < 0) goto L4e
            o.df6 r4 = new o.df6
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.N0 = r4
            if (r5 != r8) goto L49
            if (r0 != r1) goto L46
            r1 = 0
            goto L50
        L46:
            r1 = 0
        L47:
            r7 = -1
            goto L50
        L49:
            if (r0 != r7) goto L4e
            r1 = -1
            r7 = 1
            goto L50
        L4e:
            r1 = -1
            goto L47
        L50:
            r4 = 0
        L51:
            if (r4 >= r0) goto L9e
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L8c
            if (r4 == r7) goto L66
            if (r1 != r2) goto L66
            o.gf6 r6 = r11.L0
            if (r6 != 0) goto L66
            boolean r6 = r5 instanceof o.ff6
            if (r6 == 0) goto L66
            goto L8c
        L66:
            if (r4 == r7) goto L6e
            if (r7 != r2) goto L9b
            boolean r6 = r5 instanceof o.ef6
            if (r6 == 0) goto L9b
        L6e:
            boolean r6 = r11.C
            if (r6 != 0) goto L79
            boolean r6 = r11.V
            if (r6 != 0) goto L77
            goto L79
        L77:
            r6 = 0
            goto L7a
        L79:
            r6 = 1
        L7a:
            r11.C = r6
            boolean r6 = r5 instanceof o.ef6
            if (r6 == 0) goto L83
            o.ef6 r5 = (o.ef6) r5
            goto L89
        L83:
            com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L89:
            r11.M0 = r5
            goto L9b
        L8c:
            boolean r6 = r5 instanceof o.ff6
            if (r6 == 0) goto L93
            o.ff6 r5 = (o.ff6) r5
            goto L99
        L93:
            com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper r6 = new com.scwang.smartrefresh.layout.impl.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L99:
            r11.L0 = r5
        L9b:
            int r4 = r4 + 1
            goto L51
        L9e:
            return
        L9f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i6;
        int i7;
        int i8;
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        boolean z3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = super.getChildAt(i9);
            if (childAt.getVisibility() != 8 && childAt.getTag(R$string.srl_component_falsify) != childAt) {
                cf6 cf6Var = this.N0;
                boolean z4 = true;
                if (cf6Var != null && cf6Var.getView() == childAt) {
                    if (isInEditMode() && this.I && D(this.B) && this.L0 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    View view = this.N0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams3 = e1;
                    }
                    int i10 = marginLayoutParams3.leftMargin + paddingLeft;
                    int i11 = marginLayoutParams3.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i10;
                    int measuredHeight = view.getMeasuredHeight() + i11;
                    if (z3 && E(this.F, this.L0)) {
                        int i12 = this.B0;
                        i11 += i12;
                        measuredHeight += i12;
                    }
                    view.layout(i10, i11, measuredWidth, measuredHeight);
                }
                gf6 gf6Var = this.L0;
                if (gf6Var != null && gf6Var.getView() == childAt) {
                    if (isInEditMode() && this.I && D(this.B)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    View view2 = this.L0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    } else {
                        marginLayoutParams2 = e1;
                    }
                    int i13 = marginLayoutParams2.leftMargin;
                    int i14 = marginLayoutParams2.topMargin + this.F0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i13;
                    int measuredHeight2 = view2.getMeasuredHeight() + i14;
                    if (!z2 && this.L0.getSpinnerStyle() == tj7.d) {
                        int i15 = this.B0;
                        i14 -= i15;
                        measuredHeight2 -= i15;
                    }
                    view2.layout(i13, i14, measuredWidth2, measuredHeight2);
                }
                gf6 gf6Var2 = this.M0;
                if (gf6Var2 != null && gf6Var2.getView() == childAt) {
                    z4 = (isInEditMode() && this.I && D(this.C)) ? false : false;
                    View view3 = this.M0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    } else {
                        marginLayoutParams = e1;
                    }
                    tj7 spinnerStyle = this.M0.getSpinnerStyle();
                    int i16 = marginLayoutParams.leftMargin;
                    int measuredHeight3 = (marginLayoutParams.topMargin + getMeasuredHeight()) - this.G0;
                    if (this.T && this.U && this.H && this.N0 != null && this.M0.getSpinnerStyle() == tj7.d && D(this.C)) {
                        View view4 = this.N0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                            i8 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                        } else {
                            i8 = 0;
                        }
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + i8;
                    }
                    if (spinnerStyle == tj7.h) {
                        measuredHeight3 = marginLayoutParams.topMargin - this.G0;
                    } else {
                        if (!z4 && spinnerStyle != tj7.g && spinnerStyle != tj7.f) {
                            if (spinnerStyle.c && this.b < 0) {
                                if (D(this.C)) {
                                    i7 = -this.b;
                                } else {
                                    i7 = 0;
                                }
                                i6 = Math.max(i7, 0);
                            }
                        } else {
                            i6 = this.D0;
                        }
                        measuredHeight3 -= i6;
                    }
                    view3.layout(i16, measuredHeight3, view3.getMeasuredWidth() + i16, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smartrefresh.layout.SmartRefreshLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return this.z0.a(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f2, float f3) {
        if ((!this.Z0 || f3 <= 0.0f) && !N(-f3) && !this.z0.b(f2, f3)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        int i4 = this.w0;
        int i5 = 0;
        if (i3 * i4 > 0) {
            if (Math.abs(i3) > Math.abs(this.w0)) {
                int i6 = this.w0;
                this.w0 = 0;
                i5 = i6;
            } else {
                this.w0 -= i3;
                i5 = i3;
            }
            F(this.w0);
        } else if (i3 > 0 && this.Z0) {
            int i7 = i4 - i3;
            this.w0 = i7;
            F(i7);
            i5 = i3;
        }
        this.z0.c(i2, i3 - i5, iArr, null);
        iArr[1] = iArr[1] + i5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        bw6 bw6Var;
        RefreshState refreshState;
        bw6 bw6Var2;
        boolean f2 = this.z0.f(i2, i3, i4, i5, this.y0);
        int i6 = i5 + this.y0[1];
        if ((i6 < 0 && ((this.B || this.K) && (this.w0 != 0 || (bw6Var2 = this.v0) == null || bw6Var2.a(this.N0.getView())))) || (i6 > 0 && ((this.C || this.K) && (this.w0 != 0 || (bw6Var = this.v0) == null || bw6Var.b(this.N0.getView()))))) {
            RefreshState refreshState2 = this.S0;
            if (refreshState2 == RefreshState.None || refreshState2.isOpening) {
                hf6 hf6Var = this.Q0;
                if (i6 > 0) {
                    refreshState = RefreshState.PullUpToLoad;
                } else {
                    refreshState = RefreshState.PullDownToRefresh;
                }
                hf6Var.a(refreshState);
                if (!f2) {
                    ViewParent parent = getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            int i7 = this.w0 - i6;
            this.w0 = i7;
            F(i7);
        }
        if (this.Z0 && i3 < 0) {
            this.Z0 = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i2) {
        this.A0.b(view, view2, i2);
        this.z0.p(i2 & 2);
        this.w0 = this.b;
        this.x0 = true;
        C(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i2) {
        if (isEnabled() && isNestedScrollingEnabled() && (i2 & 2) != 0 && (this.K || this.B || this.C)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.A0.d(view);
        this.x0 = false;
        this.w0 = 0;
        H();
        this.z0.r();
    }

    public ValueAnimator p(int i2, int i3, Interpolator interpolator, int i4) {
        if (this.b == i2) {
            return null;
        }
        ValueAnimator valueAnimator = this.d1;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.d1.cancel();
            this.d1 = null;
        }
        this.c1 = null;
        ValueAnimator ofInt = ValueAnimator.ofInt(this.b, i2);
        this.d1 = ofInt;
        ofInt.setDuration(i4);
        this.d1.setInterpolator(interpolator);
        this.d1.addListener(new d());
        this.d1.addUpdateListener(new e());
        this.d1.setStartDelay(i3);
        this.d1.start();
        return this.d1;
    }

    public void q(float f2) {
        RefreshState refreshState;
        if (this.d1 == null) {
            if (f2 > 0.0f && ((refreshState = this.R0) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
                this.c1 = new i(f2, this.B0);
            } else if (f2 < 0.0f && (this.R0 == RefreshState.Loading || ((this.H && this.T && this.U && D(this.C)) || (this.L && !this.T && D(this.C) && this.R0 != RefreshState.Refreshing)))) {
                this.c1 = new i(f2, -this.D0);
            } else if (this.b == 0 && this.J) {
                this.c1 = new i(f2, 0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (ViewCompat.isNestedScrollingEnabled(this.N0.f())) {
            this.p = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    public if6 s() {
        return v(true);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.Q = z;
        this.z0.n(z);
    }

    public void setStateDirectLoading(boolean z) {
        RefreshState refreshState = this.R0;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.T0 = System.currentTimeMillis();
            this.Z0 = true;
            G(refreshState2);
            t(2000);
            gf6 gf6Var = this.M0;
            if (gf6Var != null) {
                int i2 = this.D0;
                gf6Var.h(this, i2, (int) (this.I0 * i2));
            }
        }
    }

    public void setStateLoading(boolean z) {
        b bVar = new b(z);
        G(RefreshState.LoadReleased);
        ValueAnimator c2 = this.Q0.c(-this.D0);
        if (c2 != null) {
            c2.addListener(bVar);
        }
        gf6 gf6Var = this.M0;
        if (gf6Var != null) {
            int i2 = this.D0;
            gf6Var.c(this, i2, (int) (this.I0 * i2));
        }
        if (c2 == null) {
            bVar.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        c cVar = new c(z);
        G(RefreshState.RefreshReleased);
        ValueAnimator c2 = this.Q0.c(this.B0);
        if (c2 != null) {
            c2.addListener(cVar);
        }
        gf6 gf6Var = this.L0;
        if (gf6Var != null) {
            int i2 = this.B0;
            gf6Var.c(this, i2, (int) (this.H0 * i2));
        }
        if (c2 == null) {
            cVar.onAnimationEnd(null);
        }
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.R0;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            G(RefreshState.None);
        }
        if (this.S0 != refreshState) {
            this.S0 = refreshState;
        }
    }

    public if6 t(int i2) {
        return u(i2, true, false);
    }

    public if6 u(int i2, boolean z, boolean z2) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        h hVar = new h(i3, z2, z);
        if (i4 > 0) {
            this.P0.postDelayed(hVar, i4);
        } else {
            hVar.run();
        }
        return this;
    }

    public if6 v(boolean z) {
        int i2;
        long currentTimeMillis = System.currentTimeMillis() - this.T0;
        if (z) {
            i2 = Math.min(Math.max(0, 300 - ((int) currentTimeMillis)), 300) << 16;
        } else {
            i2 = 0;
        }
        return u(i2, z, false);
    }

    public if6 w() {
        return u(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.T0))), 300) << 16, true, true);
    }

    public if6 x() {
        return A(true);
    }

    public if6 y(int i2) {
        return z(i2, true, Boolean.FALSE);
    }

    public if6 z(int i2, boolean z, Boolean bool) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        g gVar = new g(i3, bool, z);
        if (i4 > 0) {
            this.P0.postDelayed(gVar, i4);
        } else {
            gVar.run();
        }
        return this;
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 300;
        this.f = 300;
        this.l = 0.5f;
        this.m = 'n';
        this.q = -1;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.B = true;
        this.C = false;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = false;
        this.I = true;
        this.J = true;
        this.K = false;
        this.L = true;
        this.M = false;
        this.N = true;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.f0 = false;
        this.y0 = new int[2];
        this.z0 = new w25(this);
        this.A0 = new a35(this);
        mm1 mm1Var = mm1.c;
        this.C0 = mm1Var;
        this.E0 = mm1Var;
        this.H0 = 2.5f;
        this.I0 = 2.5f;
        this.J0 = 1.0f;
        this.K0 = 1.0f;
        this.Q0 = new l();
        RefreshState refreshState = RefreshState.None;
        this.R0 = refreshState;
        this.S0 = refreshState;
        this.T0 = 0L;
        this.U0 = 0;
        this.V0 = 0;
        this.Z0 = false;
        this.a1 = false;
        this.b1 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.P0 = new Handler();
        this.x = new Scroller(context);
        this.y = VelocityTracker.obtain();
        this.g = context.getResources().getDisplayMetrics().heightPixels;
        this.z = new me7(me7.b);
        this.a = viewConfiguration.getScaledTouchSlop();
        this.u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.D0 = me7.d(60.0f);
        this.B0 = me7.d(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout);
        if (!obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        this.l = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlDragRate, this.l);
        this.H0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.H0);
        this.I0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.I0);
        this.J0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.J0);
        this.K0 = obtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterTriggerRate, this.K0);
        this.B = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableRefresh, this.B);
        this.f = obtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_srlReboundDuration, this.f);
        int i2 = R$styleable.SmartRefreshLayout_srlEnableLoadMore;
        this.C = obtainStyledAttributes.getBoolean(i2, this.C);
        int i3 = R$styleable.SmartRefreshLayout_srlHeaderHeight;
        this.B0 = obtainStyledAttributes.getDimensionPixelOffset(i3, this.B0);
        int i4 = R$styleable.SmartRefreshLayout_srlFooterHeight;
        this.D0 = obtainStyledAttributes.getDimensionPixelOffset(i4, this.D0);
        this.F0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderInsetStart, this.F0);
        this.G0 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterInsetStart, this.G0);
        this.R = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.R);
        this.S = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.S);
        int i5 = R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent;
        this.F = obtainStyledAttributes.getBoolean(i5, this.F);
        int i6 = R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent;
        this.G = obtainStyledAttributes.getBoolean(i6, this.G);
        this.I = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.I);
        this.L = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.L);
        this.J = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.J);
        this.M = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.M);
        this.N = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.N);
        this.O = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.O);
        this.P = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.P);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.H);
        this.H = z;
        this.H = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z);
        this.D = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.D);
        this.E = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.E);
        this.K = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.K);
        this.q = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.q);
        this.r = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedFooterViewId, this.r);
        this.s = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.s);
        this.t = obtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.t);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.Q);
        this.Q = z2;
        this.z0.n(z2);
        this.V = this.V || obtainStyledAttributes.hasValue(i2);
        this.W = this.W || obtainStyledAttributes.hasValue(i5);
        this.f0 = this.f0 || obtainStyledAttributes.hasValue(i6);
        this.C0 = obtainStyledAttributes.hasValue(i3) ? mm1.i : this.C0;
        this.E0 = obtainStyledAttributes.hasValue(i4) ? mm1.i : this.E0;
        int color = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.A = new int[]{color2, color};
            } else {
                this.A = new int[]{color2};
            }
        } else if (color != 0) {
            this.A = new int[]{0, color};
        }
        if (this.M && !this.V && !this.C) {
            this.C = true;
        }
        obtainStyledAttributes.recycle();
    }

    /* loaded from: classes3.dex */
    public static class k extends ViewGroup.MarginLayoutParams {
        public int a;
        public tj7 b;

        public k(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout_Layout);
            this.a = obtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.a);
            int i = R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle;
            if (obtainStyledAttributes.hasValue(i)) {
                this.b = tj7.i[obtainStyledAttributes.getInt(i, tj7.d.a)];
            }
            obtainStyledAttributes.recycle();
        }

        public k(int i, int i2) {
            super(i, i2);
            this.a = 0;
            this.b = null;
        }
    }

    public static void setDefaultRefreshFooterCreator(@NonNull sh1 sh1Var) {
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull th1 th1Var) {
    }

    public static void setDefaultRefreshInitializer(@NonNull uh1 uh1Var) {
    }
}
