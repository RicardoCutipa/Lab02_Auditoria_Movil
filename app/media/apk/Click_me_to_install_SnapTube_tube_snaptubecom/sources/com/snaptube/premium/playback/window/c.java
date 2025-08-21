package com.snaptube.premium.playback.window;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RemoteViews;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.playerv2.manager.PlayerManagerImpl;
import com.snaptube.playerv2.views.PlaybackControlView;
import com.snaptube.playerv2.views.PlaybackView;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.d;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.playback.window.WindowPlayerView;
import com.snaptube.premium.playback.window.b;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import o.ai;
import o.bo6;
import o.d88;
import o.e08;
import o.e45;
import o.f49;
import o.g49;
import o.ie3;
import o.j70;
import o.le3;
import o.lf3;
import o.me3;
import o.no5;
import o.q18;
import o.qr7;
import o.sd7;
import o.ta0;
import o.tg1;
import o.ve3;
import o.vp3;
import o.vr5;
import o.w3;
import o.wv6;
import o.xi6;
import o.yh;
import o.yn5;
/* loaded from: classes4.dex */
public class c extends j70 implements e45.b, me3 {
    public static boolean B = false;
    public final Context b;
    public final le3 c;
    public boolean d;
    public int e;
    public int f;
    public WindowManager g;
    public WindowManager.LayoutParams h;
    public RemoteViews i;
    public FrameLayout j;
    public WindowPlayerView k;
    public PlaybackView l;
    public vr5 m;
    public e45 n;

    /* renamed from: o  reason: collision with root package name */
    public lf3 f454o;
    public View p;
    public View q;
    public VideoPlayInfo r;
    public com.snaptube.premium.playback.window.b s;
    public qr7 t;
    public ve3 u;
    public ValueAnimator v;
    public DisplayMode w = DisplayMode.NORMAL;
    public final b.a x = new g();
    public final Runnable y = new h();
    public final Runnable z = new i();
    public boolean A = false;

    /* loaded from: classes4.dex */
    public class a implements WindowPlayerView.b {
        public a() {
        }

        @Override // com.snaptube.premium.playback.window.WindowPlayerView.b
        public void a() {
            if (c.this.w == DisplayMode.EDIT) {
                c.this.c0();
            }
        }

        @Override // com.snaptube.premium.playback.window.WindowPlayerView.b
        public void b(float f, float f2, float f3, float f4) {
            float f5;
            float f6;
            int i;
            int i2;
            int i3;
            if (c.this.v == null || !c.this.v.isRunning()) {
                c.this.A = true;
                WindowPlayerView windowPlayerView = c.this.k;
                windowPlayerView.getTranslationX();
                windowPlayerView.getTranslationY();
                if (f3 > 0.0f && windowPlayerView.getTranslationX() < 0.0f) {
                    f5 = windowPlayerView.getTranslationX() + f3;
                    if (f5 <= 0.0f) {
                        f5 = 0.0f;
                    }
                    windowPlayerView.setTranslationX((windowPlayerView.getTranslationX() + f3) - f5);
                } else {
                    f5 = f3;
                }
                if (f3 < 0.0f && windowPlayerView.getTranslationX() > 0.0f) {
                    f5 = windowPlayerView.getTranslationX() + f3;
                    if (f5 >= 0.0f) {
                        f5 = 0.0f;
                    }
                    windowPlayerView.setTranslationX((windowPlayerView.getTranslationX() + f3) - f5);
                }
                if (f4 > 0.0f && windowPlayerView.getTranslationY() < 0.0f) {
                    f6 = windowPlayerView.getTranslationY() + f4;
                    if (f6 <= 0.0f) {
                        f6 = 0.0f;
                    }
                    windowPlayerView.setTranslationY((windowPlayerView.getTranslationY() + f4) - f6);
                } else {
                    f6 = f4;
                }
                if (f4 < 0.0f && windowPlayerView.getTranslationY() > 0.0f) {
                    f6 = windowPlayerView.getTranslationY() + f4;
                    if (f6 >= 0.0f) {
                        f6 = 0.0f;
                    }
                    windowPlayerView.setTranslationY((windowPlayerView.getTranslationY() + f4) - f6);
                }
                if (f5 == 0.0f && f6 == 0.0f) {
                    return;
                }
                int i4 = c.this.h.x;
                int i5 = c.this.h.y;
                WindowManager.LayoutParams layoutParams = c.this.h;
                layoutParams.x = (int) (layoutParams.x + f5);
                WindowManager.LayoutParams layoutParams2 = c.this.h;
                layoutParams2.y = (int) (layoutParams2.y + f6);
                WindowManager.LayoutParams layoutParams3 = c.this.h;
                int i6 = 0;
                if (c.this.h.x < 0) {
                    i = 0;
                } else {
                    i = c.this.h.x;
                }
                layoutParams3.x = i;
                WindowManager.LayoutParams layoutParams4 = c.this.h;
                if (c.this.h.y >= 0) {
                    i6 = c.this.h.y;
                }
                layoutParams4.y = i6;
                WindowManager.LayoutParams layoutParams5 = c.this.h;
                if (c.this.h.x + c.this.h.width > c.this.e) {
                    i2 = c.this.e - c.this.h.width;
                } else {
                    i2 = c.this.h.x;
                }
                layoutParams5.x = i2;
                WindowManager.LayoutParams layoutParams6 = c.this.h;
                if (c.this.h.y + c.this.h.height > c.this.f) {
                    i3 = c.this.f - c.this.h.height;
                } else {
                    i3 = c.this.h.y;
                }
                layoutParams6.y = i3;
                if (i4 != c.this.h.x || i5 != c.this.h.y) {
                    f5 -= c.this.h.x - i4;
                    f6 -= c.this.h.y - i5;
                    c.this.g.updateViewLayout(c.this.j, c.this.h);
                }
                if (((int) f5) == 0 && ((int) f6) == 0) {
                    return;
                }
                float translationX = windowPlayerView.getTranslationX() + f3;
                float translationY = windowPlayerView.getTranslationY() + f4;
                windowPlayerView.setTranslationX(translationX);
                windowPlayerView.setTranslationY(translationY);
                if ((-translationX) > windowPlayerView.getLeft()) {
                    windowPlayerView.setTranslationX(-windowPlayerView.getLeft());
                }
                if (translationX + windowPlayerView.getRight() > c.this.h.width) {
                    windowPlayerView.setTranslationX(c.this.h.width - windowPlayerView.getRight());
                }
                if ((-translationY) > windowPlayerView.getTop()) {
                    windowPlayerView.setTranslationY(-windowPlayerView.getTop());
                }
                if (translationY + windowPlayerView.getBottom() > c.this.h.height) {
                    windowPlayerView.setTranslationY(c.this.h.height - windowPlayerView.getBottom());
                }
            }
        }

        @Override // com.snaptube.premium.playback.window.WindowPlayerView.b
        public void c() {
            if (c.this.w == DisplayMode.EDIT) {
                q18.a.removeCallbacks(c.this.y);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends vr5.g {
        public b() {
        }

        @Override // o.vr5.g, o.vr5.f
        public void onCompleted() {
            if (c.this.s.a() == null) {
                c.this.B0();
            } else {
                c.this.r0();
            }
        }
    }

    /* renamed from: com.snaptube.premium.playback.window.c$c  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C0428c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DisplayMode.values().length];
            a = iArr;
            try {
                iArr[DisplayMode.EDIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DisplayMode.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d extends AnimatorListenerAdapter {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ DisplayMode c;

        public d(int i, int i2, DisplayMode displayMode) {
            this.a = i;
            this.b = i2;
            this.c = displayMode;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c.this.k.setScaleX(1.0f);
            c.this.k.setScaleY(1.0f);
            c.this.k.setTranslationX(0.0f);
            c.this.k.setTranslationY(0.0f);
            c.H0(c.this.k, this.a, this.b);
            if (this.c == DisplayMode.EDIT) {
                c.this.l.e();
                c.this.A0();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.l.b();
            c.this.f0();
        }
    }

    /* loaded from: classes4.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        public e(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int U = c.U(this.a, this.b, floatValue);
            int U2 = c.U(this.c, this.d, floatValue);
            c.this.k.setScaleX(U / this.a);
            c.this.k.setScaleY(U2 / this.c);
        }
    }

    /* loaded from: classes4.dex */
    public class f implements w3 {
        public f() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            c cVar = c.this;
            cVar.s = SimilarVideosProviderV2.m(cVar.r.videoDetailInfo);
            c.this.s.d(c.this.x);
            c.this.s.b();
        }
    }

    /* loaded from: classes4.dex */
    public class g implements b.a {
        public g() {
        }

        @Override // com.snaptube.premium.playback.window.b.a
        public void a() {
            if (c.this.l != null && c.this.s.hasNext()) {
                c.this.l.getControlView().b(true);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.w == DisplayMode.EDIT) {
                c.this.Y(DisplayMode.NORMAL);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.q.setVisibility(8);
        }
    }

    /* loaded from: classes4.dex */
    public class j implements Runnable {
        public final /* synthetic */ ViewGroup a;

        public j(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setVisibility(8);
        }
    }

    /* loaded from: classes4.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.e0(true);
        }
    }

    /* loaded from: classes4.dex */
    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (c.this.r != null && c.this.c != null) {
                c.this.r.playWhenReady = true;
                c.this.p.setVisibility(8);
                c.this.r.position = c.this.r.videoDetailInfo.M;
                c.this.c.d(c.this.l, c.this.r, c.this);
            }
        }
    }

    public c(Context context, lf3 lf3Var) {
        ((d.b) context.getApplicationContext()).b().C0(this);
        this.b = context.getApplicationContext();
        this.c = new PlayerManagerImpl();
        this.f454o = lf3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0() {
        VideoPlayInfo videoPlayInfo = this.r;
        videoPlayInfo.playWhenReady = false;
        videoPlayInfo.position = videoPlayInfo.videoDetailInfo.M;
        this.p.setVisibility(0);
    }

    private void C0() {
        if (this.m == null) {
            return;
        }
        this.s.b();
        this.m.q("", 0L, 0.0f, new b());
    }

    private void E0(VideoPlayInfo videoPlayInfo) {
        if (this.n.i()) {
            this.n.j();
            return;
        }
        this.d = false;
        this.r = videoPlayInfo;
        this.p.setVisibility(8);
        this.n.d();
        this.j.setVisibility(0);
        this.j.setKeepScreenOn(true);
        this.k.j();
        A0();
        this.l.getControlView().b(this.s.hasNext());
        this.l.getControlView().d(this.s.hasPrevious());
        this.w = DisplayMode.NORMAL;
        J0(this.r, false);
        VideoPlayInfo videoPlayInfo2 = this.r;
        videoPlayInfo2.playWhenReady = true;
        videoPlayInfo2.setPlayInWindow(true);
        m0(videoPlayInfo.videoDetailInfo);
        this.c.k(this);
        this.c.d(this.l, videoPlayInfo, this);
        B = true;
        if (!this.s.hasNext()) {
            this.s.b();
        }
        bo6.K().f(true);
    }

    private void F0() {
        qr7 qr7Var = this.t;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.t = null;
        }
    }

    public static void H0(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.width == i2 && layoutParams.height == i3) {
            return;
        }
        layoutParams.width = i2;
        layoutParams.height = i3;
        view.setLayoutParams(layoutParams);
    }

    public static void T(WindowManager.LayoutParams layoutParams, int i2, int i3) {
        int i4 = layoutParams.x;
        int i5 = (layoutParams.width + i4) - i2;
        if (i5 > 0) {
            i4 -= i5;
        }
        layoutParams.x = i4;
        int i6 = 0;
        if (i4 < 0) {
            i4 = 0;
        }
        layoutParams.x = i4;
        int i7 = layoutParams.y;
        int i8 = (layoutParams.height + i7) - i3;
        if (i8 > 0) {
            i7 -= i8;
        }
        layoutParams.y = i7;
        if (i7 >= 0) {
            i6 = i7;
        }
        layoutParams.y = i6;
    }

    public static int U(int i2, int i3, float f2) {
        return (int) (i2 + ((i3 - i2) * f2));
    }

    private void d0(String str) {
        Config.N6(false);
        e0(true);
        this.j = null;
        try {
            no5.j(PhoenixApplication.y(), "OP_SYSTEM_ALERT_WINDOW");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static PointF i0(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        float f2 = pointF2.y;
        float f3 = pointF.y;
        float f4 = f2 - f3;
        float f5 = pointF.x;
        float f6 = f5 - pointF2.x;
        float f7 = (f5 * f4) + (f3 * f6);
        float f8 = pointF4.y;
        float f9 = pointF3.y;
        float f10 = f8 - f9;
        float f11 = pointF3.x;
        float f12 = f11 - pointF4.x;
        float f13 = (f11 * f10) + (f9 * f12);
        float f14 = (f4 * f12) - (f10 * f6);
        if (f14 == 0.0f) {
            return new PointF(Float.MAX_VALUE, Float.MAX_VALUE);
        }
        return new PointF(((f12 * f7) - (f6 * f13)) / f14, ((f4 * f13) - (f10 * f7)) / f14);
    }

    public static PointF j0(RectF rectF, RectF rectF2) {
        PointF i0 = i0(new PointF(rectF.left, rectF.top), new PointF(rectF2.left, rectF2.top), new PointF(rectF.right, rectF.top), new PointF(rectF2.right, rectF2.top));
        if (i0.x != Float.MAX_VALUE && i0.y != Float.MAX_VALUE) {
            return i0;
        }
        PointF i02 = i0(new PointF(rectF.left, rectF.bottom), new PointF(rectF2.left, rectF2.bottom), new PointF(rectF.right, rectF.bottom), new PointF(rectF2.right, rectF2.bottom));
        if (i02.x != Float.MAX_VALUE && i02.y != Float.MAX_VALUE) {
            return i02;
        }
        return new PointF(rectF.centerX(), rectF.centerY());
    }

    private void k0() {
        r0();
    }

    private void o0() {
        VideoPlayInfo videoPlayInfo = this.r;
        videoPlayInfo.resetPlayer = false;
        videoPlayInfo.playWhenReady = true;
        e0(false);
        Intent c = vp3.c(this.r.videoDetailInfo);
        c.putExtra("auto_download", false);
        c.putExtra("seek_pos", 0);
        c.putExtra("video_play_info", this.r);
        c.addFlags(268435456);
        c.addFlags(67108864);
        c.setPackage(this.b.getPackageName());
        tg1.A(this.b, c);
        try {
            yn5.e(this.b, 0, c, 134217728, true).send();
        } catch (PendingIntent.CanceledException e2) {
            e2.printStackTrace();
        }
    }

    private void v0(VideoDetailInfo videoDetailInfo) {
        if (videoDetailInfo != null && this.h != null && this.j != null && this.g != null) {
            x0(videoDetailInfo.w, videoDetailInfo.x);
        }
    }

    private void w0(VideoPlayInfo videoPlayInfo) {
        VideoDetailInfo videoDetailInfo;
        if (videoPlayInfo != null && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null) {
            v0(videoDetailInfo);
        }
    }

    private void z0() {
        F0();
        this.t = RxBus.d().c(1075).W(yh.c()).r0(new f());
    }

    public final void A0() {
        q18.a.removeCallbacks(this.z);
        this.q.setVisibility(0);
    }

    @Override // o.me3
    public void C() {
    }

    public final void D0(VideoDetailInfo videoDetailInfo) {
        VideoPlayInfo videoPlayInfo = new VideoPlayInfo(videoDetailInfo.n);
        videoPlayInfo.pos = videoDetailInfo.g;
        videoPlayInfo.playWhenReady = true;
        videoPlayInfo.setMode(false, 2);
        videoPlayInfo.videoDetailInfo = videoDetailInfo;
        videoPlayInfo.playMode = 0;
        E0(videoPlayInfo);
    }

    public final void G0() {
        this.e = wv6.h(this.b);
        this.f = wv6.d(this.b);
    }

    public final void I0(VideoDetailInfo videoDetailInfo, boolean z) {
        if (videoDetailInfo != null && this.h != null && this.j != null && this.g != null) {
            K0(videoDetailInfo.w, videoDetailInfo.x, z);
        }
    }

    public final void J0(VideoPlayInfo videoPlayInfo, boolean z) {
        VideoDetailInfo videoDetailInfo;
        if (videoPlayInfo != null && (videoDetailInfo = videoPlayInfo.videoDetailInfo) != null) {
            I0(videoDetailInfo, z);
        }
    }

    public final void K0(int i2, int i3, boolean z) {
        float left = this.h.x + this.k.getLeft() + (this.k.getWidth() / 2.0f) + this.k.getTranslationX();
        float top = this.h.y + this.k.getTop() + (this.k.getHeight() / 2.0f) + this.k.getTranslationY();
        Pair<Integer, Integer> ratioSize = DisplayMode.getRatioSize(this.b, this.w, i2, i3);
        int intValue = ((Integer) ratioSize.first).intValue();
        int intValue2 = ((Integer) ratioSize.second).intValue();
        H0(this.k, intValue, intValue2);
        WindowManager.LayoutParams layoutParams = this.h;
        float f2 = intValue / 2.0f;
        layoutParams.x = (int) (left - f2);
        float f3 = intValue2 / 2.0f;
        layoutParams.y = (int) (top - f3);
        layoutParams.width = intValue;
        layoutParams.height = intValue2;
        T(layoutParams, this.e, this.f);
        if (!this.A) {
            WindowManager.LayoutParams layoutParams2 = this.h;
            layoutParams2.x = this.e - layoutParams2.width;
            layoutParams2.y = this.f - layoutParams2.height;
        }
        WindowManager.LayoutParams layoutParams3 = this.h;
        float f4 = layoutParams3.y + f3;
        Pair<Integer, Integer> ratioSize2 = DisplayMode.getRatioSize(this.b, DisplayMode.EDIT, i2, i3);
        int intValue3 = ((Integer) ratioSize2.first).intValue();
        int intValue4 = ((Integer) ratioSize2.second).intValue();
        WindowManager.LayoutParams layoutParams4 = this.h;
        int i4 = (int) ((layoutParams3.x + f2) - (intValue3 / 2.0f));
        layoutParams4.x = i4;
        int i5 = (int) (f4 - (intValue4 / 2.0f));
        layoutParams4.y = i5;
        layoutParams4.width = intValue3;
        layoutParams4.height = intValue4;
        T(layoutParams4, this.e, this.f);
        this.g.updateViewLayout(this.j, this.h);
        this.k.setTranslationX(i4 - this.h.x);
        this.k.setTranslationY(i5 - this.h.y);
    }

    public final void V() {
        ValueAnimator valueAnimator = this.v;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.v.cancel();
            this.v.removeAllUpdateListeners();
            this.v.removeAllListeners();
            this.v = null;
        }
    }

    public final void X() {
        int i2 = C0428c.a[this.w.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                Y(DisplayMode.EDIT);
                c0();
                return;
            }
            return;
        }
        Y(DisplayMode.NORMAL);
        q18.a.removeCallbacks(this.y);
    }

    public final void Y(DisplayMode displayMode) {
        VideoDetailInfo videoDetailInfo;
        PointF j0;
        VideoPlayInfo videoPlayInfo = this.r;
        if (videoPlayInfo == null || (videoDetailInfo = videoPlayInfo.videoDetailInfo) == null) {
            return;
        }
        this.w = displayMode;
        Pair<Integer, Integer> ratioSize = DisplayMode.getRatioSize(this.b, displayMode, videoDetailInfo.w, videoDetailInfo.x);
        int intValue = ((Integer) ratioSize.first).intValue();
        int intValue2 = ((Integer) ratioSize.second).intValue();
        int measuredWidth = this.k.getMeasuredWidth();
        int measuredHeight = this.k.getMeasuredHeight();
        V();
        if (measuredWidth == intValue && measuredHeight == intValue2) {
            int i2 = C0428c.a[displayMode.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    this.l.b();
                    f0();
                    return;
                }
                return;
            }
            this.l.e();
            A0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(200L);
        if (measuredWidth * measuredHeight > intValue * intValue2) {
            ofFloat.setInterpolator(new DecelerateInterpolator());
            j0 = new PointF(measuredWidth / 2.0f, measuredHeight / 2.0f);
        } else {
            ofFloat.setInterpolator(new AccelerateInterpolator());
            j0 = j0(new RectF(0.0f, 0.0f, measuredWidth, measuredHeight), new RectF((-this.k.getLeft()) - this.k.getTranslationX(), (-this.k.getTop()) - this.k.getTranslationY(), (intValue - this.k.getLeft()) - this.k.getTranslationX(), (intValue2 - this.k.getTop()) - this.k.getTranslationY()));
        }
        this.k.setPivotX(j0.x);
        this.k.setPivotY(j0.y);
        ofFloat.addListener(new d(intValue, intValue2, displayMode));
        ofFloat.addUpdateListener(new e(measuredWidth, intValue, measuredHeight, intValue2));
        ofFloat.start();
        this.v = ofFloat;
    }

    public void Z() {
        X();
    }

    @Override // o.me3
    public void a(int i2, int i3) {
        VideoDetailInfo videoDetailInfo;
        VideoPlayInfo videoPlayInfo = this.r;
        if (videoPlayInfo == null || (videoDetailInfo = videoPlayInfo.videoDetailInfo) == null || videoDetailInfo.w * i3 == videoDetailInfo.x * i2) {
            return;
        }
        videoDetailInfo.w = i2;
        videoDetailInfo.x = i3;
        I0(videoDetailInfo, true);
    }

    public final void a0() {
        Handler handler = q18.a;
        handler.removeCallbacks(this.z);
        handler.postDelayed(this.z, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    @Override // o.me3
    public void c(Exception exc) {
    }

    public final void c0() {
        if (this.w != DisplayMode.EDIT) {
            return;
        }
        Handler handler = q18.a;
        handler.removeCallbacks(this.y);
        handler.postDelayed(this.y, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    @Override // o.me3
    public void d(VideoInfo videoInfo) {
    }

    public void e0(boolean z) {
        B = false;
        ImageLoaderWrapper.c().b(this.b).b(null, this);
        this.f454o.b();
        this.u = null;
        if (this.j == null) {
            return;
        }
        this.A = false;
        Handler handler = q18.a;
        handler.removeCallbacks(this.y);
        handler.removeCallbacks(this.z);
        if (z) {
            this.k.e(new j(this.j));
        } else {
            this.k.g();
            this.j.setVisibility(8);
        }
        this.q.setVisibility(0);
        this.c.g(z, false, null, false);
        e45 e45Var = this.n;
        if (e45Var != null) {
            e45Var.d();
        }
        this.m.f();
        bo6.K().f(false);
    }

    public final void f0() {
        q18.a.removeCallbacks(this.z);
        this.q.setVisibility(8);
    }

    @Override // o.me3
    public void g(boolean z, int i2) {
        if (i2 != 3) {
            if (i2 == 4) {
                k0();
            }
        } else if (this.q.getVisibility() == 0) {
            a0();
        }
    }

    public final void g0() {
        int i2;
        if (ai.k()) {
            i2 = 2038;
        } else if (Build.VERSION.SDK_INT >= 23) {
            i2 = 2002;
        } else {
            i2 = 2005;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(g49.d(this.b), -2, i2, 17040136, -3);
        this.h = layoutParams;
        layoutParams.gravity = 51;
        try {
            this.h.getClass().getField("privateFlags").set(this.h, Integer.valueOf(((Integer) layoutParams.getClass().getField("privateFlags").get(this.h)).intValue() | 64));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // o.me3
    public void h(long j2, long j3) {
        VideoDetailInfo a2;
        ve3 ve3Var;
        if (j3 - j2 <= 10000 && !this.d && (a2 = this.s.a()) != null && (ve3Var = this.u) != null) {
            ve3Var.f(a2);
            this.d = true;
        }
    }

    public void h0() {
        String message;
        if (this.j != null) {
            return;
        }
        this.g = (WindowManager) this.b.getSystemService("window");
        G0();
        g0();
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.b).inflate(R.layout.service_player_component, (ViewGroup) null, false);
        this.j = frameLayout;
        vr5 vr5Var = new vr5((ViewStub) frameLayout.findViewById(R.id.play_end_stub));
        this.m = vr5Var;
        vr5Var.p(0.6f);
        this.m.o(1);
        e45 e45Var = new e45((ViewStub) this.j.findViewById(R.id.play_network_stub));
        this.n = e45Var;
        e45Var.g(this);
        View findViewById = this.j.findViewById(R.id.close_btn);
        this.q = findViewById;
        findViewById.setOnClickListener(new k());
        View findViewById2 = this.j.findViewById(R.id.replay_btn);
        this.p = findViewById2;
        findViewById2.setOnClickListener(new l());
        WindowPlayerView windowPlayerView = (WindowPlayerView) this.j.findViewById(R.id.video_container);
        this.k = windowPlayerView;
        windowPlayerView.setVisibility(8);
        this.k.setOnMoveListener(new a());
        PlaybackView playbackView = (PlaybackView) this.j.findViewById(R.id.player_view);
        this.l = playbackView;
        playbackView.setGestureDetectorEnabled(false, false);
        com.snaptube.playerv2.views.c controlView = this.l.getControlView();
        controlView.e(PlaybackControlView.ComponentType.WINDOW);
        controlView.c(-1L);
        this.l.setCallback(new f49(this));
        try {
            this.g.addView(this.j, this.h);
            this.j.setVisibility(8);
        } catch (Exception e2) {
            if (e2.getCause() == null) {
                message = "";
            } else {
                message = e2.getCause().getMessage();
            }
            d0(message);
        }
    }

    @Override // o.ax7
    public void l(sd7 sd7Var) {
        sd7Var.e(128, 128);
    }

    @Override // o.ax7
    /* renamed from: l0 */
    public void i(Bitmap bitmap, d88 d88Var) {
        this.i.setImageViewBitmap(R.id.thumbnail, ta0.a(bitmap));
        this.f454o.a();
    }

    public final void m0(VideoDetailInfo videoDetailInfo) {
        com.bumptech.glide.a.v(this.b).c().Q0(videoDetailInfo.q).a((xi6) new xi6().d0(128, 128)).E0(this);
        this.l.i(videoDetailInfo);
        this.i.setTextViewText(R.id.video_title, videoDetailInfo.l);
        this.f454o.a();
    }

    public void n0() {
        c0();
        this.c.pause();
    }

    @Override // o.me3
    public void o() {
    }

    @Override // o.j70, o.h24
    public void onDestroy() {
        e0(true);
        F0();
    }

    public void p0() {
        c0();
        this.c.play();
    }

    public void q0() {
        o0();
    }

    @Override // o.e45.b
    public void r() {
        E0(this.r);
    }

    public void r0() {
        c0();
        VideoDetailInfo a2 = this.s.a();
        if (a2 != null) {
            this.s.e();
            D0(a2);
            return;
        }
        C0();
    }

    public void s0() {
        c0();
        VideoDetailInfo c = this.s.c();
        if (c == null) {
            return;
        }
        this.s.f();
        D0(c);
    }

    public void t0(Intent intent) {
        VideoPlayInfo videoPlayInfo;
        try {
            videoPlayInfo = (VideoPlayInfo) intent.getParcelableExtra("video_play_info");
        } catch (ClassCastException e2) {
            ProductionEnv.throwExceptForDebugging(e2);
            videoPlayInfo = null;
        }
        if (videoPlayInfo == null) {
            e0(true);
            return;
        }
        SimilarVideosProviderV2 l2 = SimilarVideosProviderV2.l(intent);
        this.s = l2;
        l2.d(this.x);
        z0();
        h0();
        w0(videoPlayInfo);
        this.u = com.snaptube.videoPlayer.preload.a.r();
        long z = e08.z(intent.getStringExtra(IntentUtil.DURATION));
        long longExtra = intent.getLongExtra("start_position", 0L);
        long longExtra2 = intent.getLongExtra("end_position", z);
        VideoDetailInfo videoDetailInfo = videoPlayInfo.videoDetailInfo;
        videoDetailInfo.M = longExtra;
        videoDetailInfo.N = longExtra2;
        if (TextUtils.isEmpty(videoDetailInfo.q)) {
            videoPlayInfo.videoDetailInfo.q = intent.getStringExtra(IntentUtil.COVER_URL);
        }
        if (TextUtils.isEmpty(videoPlayInfo.videoDetailInfo.l)) {
            videoPlayInfo.videoDetailInfo.l = intent.getStringExtra(IntentUtil.VIDEO_TITLE);
        }
        E0(videoPlayInfo);
    }

    public void u0() {
        w0(this.r);
    }

    public final void x0(int i2, int i3) {
        G0();
        Pair<Integer, Integer> ratioSize = DisplayMode.getRatioSize(this.b, DisplayMode.EDIT, i2, i3);
        int intValue = ((Integer) ratioSize.first).intValue();
        int intValue2 = ((Integer) ratioSize.second).intValue();
        this.h.width = ((Integer) ratioSize.first).intValue();
        this.h.height = ((Integer) ratioSize.second).intValue();
        WindowManager.LayoutParams layoutParams = this.h;
        layoutParams.x = this.e - layoutParams.width;
        layoutParams.y = this.f - layoutParams.height;
        this.g.updateViewLayout(this.j, layoutParams);
        Pair<Integer, Integer> ratioSize2 = DisplayMode.getRatioSize(this.b, this.w, i2, i3);
        int intValue3 = ((Integer) ratioSize2.first).intValue();
        int intValue4 = ((Integer) ratioSize2.second).intValue();
        H0(this.k, intValue3, intValue4);
        this.k.setTranslationX((intValue - intValue3) / 2.0f);
        this.k.setTranslationY((intValue2 - intValue4) / 2.0f);
    }

    public void y0(RemoteViews remoteViews) {
        this.i = remoteViews;
    }

    @Override // o.ax7
    public void e(sd7 sd7Var) {
    }

    @Override // o.me3
    public void f(ie3 ie3Var, ie3 ie3Var2) {
    }
}
