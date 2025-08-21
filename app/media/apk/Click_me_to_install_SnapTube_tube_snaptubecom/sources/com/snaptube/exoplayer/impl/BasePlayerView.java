package com.snaptube.exoplayer.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.exoplayer.R$id;
import com.snaptube.exoplayer.R$layout;
import com.snaptube.exoplayer.fastseek.DisplayPortion;
import com.snaptube.exoplayer.fastseek.PlayFastSeekOverlay;
import com.snaptube.exoplayer.impl.BasePlayerView;
import com.snaptube.exoplayer.view.BrightnessVolumeProgressView;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import o.at8;
import o.e08;
import o.jk1;
import o.ne3;
import o.pe3;
import o.pu2;
import o.pu6;
import o.w3;
import o.yd3;
import o.yh;
import o.zd2;
import rx.subjects.PublishSubject;
@RequiresApi(api = 14)
/* loaded from: classes3.dex */
public class BasePlayerView extends FrameLayout implements ne3 {
    public long A;
    public long B;
    public long C;
    public boolean D;
    public g E;
    public boolean F;
    public PublishSubject G;
    public GestureControlMode H;
    public GestureModifyType I;
    public Runnable J;
    public h K;
    public yd3 a;
    public pe3 b;
    public CardView c;
    public AspectRatioFrameLayout d;
    public View e;
    public com.snaptube.exoplayer.impl.a f;
    public boolean g;
    public boolean h;
    public Window i;
    public AudioManager j;
    public GestureDetector k;
    public boolean l;
    public BrightnessVolumeProgressView m;
    public ConstraintLayout n;

    /* renamed from: o  reason: collision with root package name */
    public SubtitleView f374o;
    public ImageView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public ImageView t;
    public ImageView u;
    public LinearLayout v;
    public View[] w;
    public int x;
    public float y;
    public float z;

    /* loaded from: classes3.dex */
    public enum GestureControlMode {
        DISABLE,
        ENABLE,
        ONLY_ENABLE_PROGRESS
    }

    /* loaded from: classes3.dex */
    public enum GestureModifyType {
        NONE,
        PROGRESS,
        VOLUME,
        BRIGHTNESS
    }

    /* loaded from: classes3.dex */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (BasePlayerView.this.U(motionEvent)) {
                return true;
            }
            if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && BasePlayerView.this.l) {
                BasePlayerView.this.l = false;
                BasePlayerView.this.K();
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePlayerView.this.L();
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BasePlayerView.this.J();
        }
    }

    /* loaded from: classes3.dex */
    public class d implements h {
        public d() {
        }

        @Override // com.snaptube.exoplayer.impl.BasePlayerView.h
        public void a() {
            BasePlayerView.this.M();
            if (BasePlayerView.this.a == null) {
                return;
            }
            BasePlayerView.this.a.g();
        }

        @Override // com.snaptube.exoplayer.impl.BasePlayerView.h
        public void i() {
            BasePlayerView.this.F = true;
        }

        @Override // com.snaptube.exoplayer.impl.BasePlayerView.h
        public void l() {
            BasePlayerView.this.F = false;
        }

        @Override // com.snaptube.exoplayer.impl.BasePlayerView.h
        public void p(long j) {
            BasePlayerView.this.V(GestureModifyType.PROGRESS, true);
            BasePlayerView.this.setProgress(j);
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GestureModifyType.values().length];
            a = iArr;
            try {
                iArr[GestureModifyType.VOLUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GestureModifyType.BRIGHTNESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GestureModifyType.PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface f {
        void a();

        void d(DisplayPortion displayPortion);

        void f(DisplayPortion displayPortion);
    }

    /* loaded from: classes3.dex */
    public interface g {
        void f(int i);

        void onVolumeChanged(int i);
    }

    /* loaded from: classes3.dex */
    public interface h {
        void a();

        void i();

        void l();

        void p(long j);
    }

    /* loaded from: classes3.dex */
    public class i extends GestureDetector.SimpleOnGestureListener {
        public float a;
        public float b;
        public long c;
        public PlayFastSeekOverlay d;
        public f e;
        public boolean f;
        public Handler g;
        public boolean h;
        public Runnable i;

        /* loaded from: classes3.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                i.this.f = false;
                i.this.e.a();
            }
        }

        /* loaded from: classes3.dex */
        public class b implements PlayFastSeekOverlay.b {
            public b() {
            }

            @Override // com.snaptube.exoplayer.fastseek.PlayFastSeekOverlay.b
            public void a() {
                i.this.d.animate().alpha(1.0f).setDuration(300L).start();
                i iVar = i.this;
                iVar.m(BasePlayerView.this.a.isVisible());
                if (BasePlayerView.this.a != null) {
                    BasePlayerView.this.a.b();
                }
            }

            @Override // com.snaptube.exoplayer.fastseek.PlayFastSeekOverlay.b
            public void b(boolean z) {
                long currentPosition;
                if (BasePlayerView.this.b != null) {
                    i.this.l();
                    if (z) {
                        currentPosition = BasePlayerView.this.b.getCurrentPosition() + 10000;
                    } else {
                        currentPosition = BasePlayerView.this.b.getCurrentPosition() - 10000;
                    }
                    i.this.q(currentPosition);
                    VideoTracker.h("forward_or_backward");
                }
            }

            @Override // com.snaptube.exoplayer.fastseek.PlayFastSeekOverlay.b
            public void c() {
                int i;
                BasePlayerView.this.f.u(true);
                i.this.d.animate().alpha(0.0f).setDuration(300L).start();
                if (BasePlayerView.this.a != null && BasePlayerView.this.b != null && i.this.i()) {
                    yd3 yd3Var = BasePlayerView.this.a;
                    if (BasePlayerView.this.b.getPlayWhenReady()) {
                        i = 0;
                    } else {
                        i = 5000;
                    }
                    yd3Var.setShowTimeoutMs(i);
                    BasePlayerView.this.a.a();
                    i.this.m(false);
                }
            }
        }

        public final void h() {
            LayoutInflater.from(BasePlayerView.this.getContext()).inflate(R$layout.playback_gesture_mask, (ViewGroup) BasePlayerView.this, true);
            PlayFastSeekOverlay playFastSeekOverlay = (PlayFastSeekOverlay) BasePlayerView.this.findViewById(R$id.play_fast_seek_layout);
            this.d = playFastSeekOverlay;
            o(playFastSeekOverlay);
            this.d.setPerformListener(new b());
        }

        public final boolean i() {
            return this.h;
        }

        public final Boolean j() {
            boolean z;
            if (this.c > 0) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        public final Boolean k() {
            if (BasePlayerView.this.b != null && !BasePlayerView.this.F && BasePlayerView.this.b.getPlaybackState() != 4 && BasePlayerView.this.b.getCurrentPosition() >= 0) {
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }

        public final void l() {
            this.f = true;
            this.g.removeCallbacks(this.i);
            this.g.postDelayed(this.i, this.c);
        }

        public final void m(boolean z) {
            this.h = z;
        }

        public final long n(long j) {
            if (j < 0) {
                j = 0;
            }
            if (j > BasePlayerView.this.b.getDuration()) {
                return BasePlayerView.this.b.getDuration();
            }
            return j;
        }

        public void o(f fVar) {
            this.e = fVar;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (!k().booleanValue()) {
                return true;
            }
            DisplayPortion a2 = zd2.a(motionEvent, BasePlayerView.this);
            if (a2 == DisplayPortion.MIDDLE) {
                BasePlayerView.this.b.setPlayWhenReady(!BasePlayerView.this.b.getPlayWhenReady());
                return true;
            }
            if (this.d == null) {
                h();
            }
            if (a2 == DisplayPortion.LEFT || a2 == DisplayPortion.RIGHT) {
                p(motionEvent);
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (!k().booleanValue()) {
                return true;
            }
            if (this.e != null && this.f && j().booleanValue()) {
                DisplayPortion a2 = zd2.a(motionEvent, BasePlayerView.this);
                if (a2 == DisplayPortion.MIDDLE) {
                    return true;
                }
                this.e.d(a2);
            } else {
                BasePlayerView basePlayerView = BasePlayerView.this;
                basePlayerView.A = basePlayerView.b.getCurrentPosition();
                BasePlayerView basePlayerView2 = BasePlayerView.this;
                basePlayerView2.B = basePlayerView2.b.getDuration();
                BasePlayerView.this.r.setText(e08.D(BasePlayerView.this.B));
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            boolean z = true;
            if (BasePlayerView.this.b.getCurrentPosition() != 0 && !BasePlayerView.this.a.isVisible() && !BasePlayerView.this.h && BasePlayerView.this.H != GestureControlMode.DISABLE && !this.f) {
                BasePlayerView.this.l = true;
                GestureModifyType gestureModifyType = BasePlayerView.this.I;
                GestureModifyType gestureModifyType2 = GestureModifyType.NONE;
                if (gestureModifyType == gestureModifyType2) {
                    if (Math.abs(f) >= Math.abs(f2)) {
                        BasePlayerView.this.I = GestureModifyType.PROGRESS;
                    } else if (motionEvent.getX() > BasePlayerView.this.getWidth() / 2) {
                        BasePlayerView.this.I = GestureModifyType.VOLUME;
                    } else {
                        BasePlayerView.this.I = GestureModifyType.BRIGHTNESS;
                    }
                }
                BasePlayerView basePlayerView = BasePlayerView.this;
                if (!basePlayerView.P(basePlayerView.I)) {
                    BasePlayerView.this.I = gestureModifyType2;
                    return true;
                }
                float f3 = this.a + f2;
                float f4 = this.b + f;
                int d = jk1.d(BasePlayerView.this.getContext(), f3);
                int d2 = jk1.d(BasePlayerView.this.getContext(), f4);
                if (BasePlayerView.this.I == GestureModifyType.VOLUME) {
                    z = BasePlayerView.this.G(d);
                } else if (BasePlayerView.this.I == GestureModifyType.BRIGHTNESS) {
                    z = BasePlayerView.this.D(d);
                } else if (BasePlayerView.this.I == GestureModifyType.PROGRESS) {
                    z = BasePlayerView.this.F(-d2);
                }
                this.a = (z || this.a * f2 < 0.0f) ? 0.0f : 0.0f;
                this.b = (z || this.b * f < 0.0f) ? 0.0f : 0.0f;
                BasePlayerView basePlayerView2 = BasePlayerView.this;
                basePlayerView2.V(basePlayerView2.I, false);
                return false;
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (!this.f) {
                BasePlayerView.this.J();
                return true;
            }
            return true;
        }

        public final void p(MotionEvent motionEvent) {
            if (!this.f) {
                l();
                this.e.f(zd2.a(motionEvent, BasePlayerView.this));
            }
        }

        public final void q(long j) {
            if (BasePlayerView.this.a == null) {
                return;
            }
            BasePlayerView.this.f.u(false);
            BasePlayerView.this.f.o();
            BasePlayerView.this.a.h(n(j));
        }

        public i() {
            this.c = 1000L;
            this.f = false;
            this.g = new Handler(Looper.getMainLooper());
            this.h = false;
            this.i = new a();
        }
    }

    public BasePlayerView(Context context) {
        super(context);
        this.g = false;
        this.h = false;
        this.x = 0;
        this.y = 0.0f;
        this.z = 0.0f;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = false;
        this.F = false;
        this.H = GestureControlMode.DISABLE;
        this.I = GestureModifyType.NONE;
        this.J = new b();
        this.K = new d();
        N(context);
    }

    private float getPlayerViewAspectRatio() {
        if (getHeight() == 0) {
            return 0.0f;
        }
        return getWidth() / getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgress(long j) {
        S(j);
        long j2 = 0;
        long max = Math.max(Math.min(j, this.B), 0L);
        this.q.setText(e08.D(max));
        this.A = max;
        long j3 = this.B;
        if (j3 > 0) {
            j2 = (max * 1000) / j3;
        }
        this.C = j2;
    }

    private void setTimeViewSize(int i2) {
        float f2 = i2;
        this.r.setTextSize(f2);
        this.q.setTextSize(f2);
    }

    private void setVolume(float f2) {
        if (this.x <= 0) {
            return;
        }
        float f3 = this.y + f2;
        this.y = f3;
        float min = Math.min(Math.max(f3, 0.01f), this.x);
        this.y = min;
        int i2 = (int) min;
        try {
            this.j.setStreamVolume(3, i2, 0);
            this.m.setProgress((i2 * 100) / this.x);
        } catch (SecurityException unused) {
        }
    }

    public final void C() {
        removeCallbacks(this.J);
        postDelayed(this.J, 1500L);
    }

    public final boolean D(int i2) {
        float f2 = i2 * 0.006f;
        if (Math.abs(f2) < 0.01f) {
            return false;
        }
        float f3 = this.z + (f2 * 1.0f);
        this.z = f3;
        this.z = Math.min(Math.max(f3, 0.0f), 1.0f);
        WindowManager.LayoutParams attributes = this.i.getAttributes();
        attributes.screenBrightness = this.z;
        this.i.setAttributes(attributes);
        this.m.setProgress((int) (this.z * 100.0f));
        g gVar = this.E;
        if (gVar != null) {
            gVar.f(i2);
            return true;
        }
        return true;
    }

    public void E(boolean z) {
        this.f.i(z);
    }

    public final boolean F(int i2) {
        float f2 = i2 * 100.0f;
        if (Math.abs(f2) < 1000.0f) {
            return false;
        }
        setProgress(((float) this.A) + f2);
        return true;
    }

    public final boolean G(int i2) {
        float f2 = i2 * 0.006f;
        if (Math.abs(f2) < 0.01f) {
            return false;
        }
        setVolume(f2 * this.x);
        g gVar = this.E;
        if (gVar != null) {
            gVar.onVolumeChanged(i2);
            return true;
        }
        return true;
    }

    public void H() {
        pe3 pe3Var = this.b;
        if (pe3Var != null) {
            pe3Var.n(null);
        }
        com.snaptube.exoplayer.impl.a aVar = this.f;
        if (aVar != null) {
            aVar.w(null);
        }
    }

    public Bitmap I(long j) {
        Bitmap R;
        pe3 pe3Var = this.b;
        if (pe3Var == null || (R = pe3Var.R(j)) == null) {
            return null;
        }
        return R;
    }

    public final void J() {
        removeCallbacks(this.J);
        L();
        yd3 yd3Var = this.a;
        if (yd3Var != null && yd3Var.isVisible()) {
            this.a.b();
        } else {
            T(true);
        }
    }

    public final void K() {
        if (this.b == null) {
            return;
        }
        M();
        if (this.I == GestureModifyType.PROGRESS) {
            VideoTracker.h("slide");
            this.a.h((this.B * this.C) / 1000);
        }
        this.I = GestureModifyType.NONE;
    }

    public final void L() {
        for (View view : this.w) {
            view.setVisibility(8);
        }
    }

    public final void M() {
        this.n.setVisibility(8);
    }

    public final void N(Context context) {
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.G = PublishSubject.W0();
        if (!isInEditMode()) {
            this.G.b0().X(pu6.d(), 1).S(new pu2() { // from class: o.z50
                @Override // o.pu2
                public final Object call(Object obj) {
                    return BasePlayerView.this.I(((Long) obj).longValue());
                }
            }).W(yh.c()).s0(new w3() { // from class: o.a60
                @Override // o.w3
                public final void call(Object obj) {
                    BasePlayerView.this.Q((Bitmap) obj);
                }
            }, new w3() { // from class: o.b60
                @Override // o.w3
                public final void call(Object obj) {
                    ProductionEnv.throwExceptForDebugging("PlayerPreviewException", (Throwable) obj);
                }
            });
        }
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.j = audioManager;
        if (audioManager != null) {
            this.x = audioManager.getStreamMaxVolume(3);
            this.y = this.j.getStreamVolume(3);
        }
        this.k = new GestureDetector(context, new i());
        LayoutInflater.from(context).inflate(getLayoutRes(), this);
        this.d = (AspectRatioFrameLayout) findViewById(R$id.video_frame);
        this.c = (CardView) findViewById(R$id.rc_video_frame_container);
        this.m = (BrightnessVolumeProgressView) findViewById(R$id.brightness_volume_progress_view);
        this.f374o = (SubtitleView) findViewById(R$id.subtitle_view);
        this.w = new View[]{this.m};
        View findViewById = findViewById(R$id.fl_base_player_view_container);
        this.e = findViewById;
        findViewById.setOnTouchListener(new a());
        this.f = new com.snaptube.exoplayer.impl.a(this.d, this);
        O();
    }

    public final void O() {
        LayoutInflater.from(getContext()).inflate(R$layout.player_preview, (ViewGroup) this, true);
        this.n = (ConstraintLayout) findViewById(R$id.preview_control);
        this.p = (ImageView) findViewById(R$id.iv_preview);
        this.q = (TextView) findViewById(R$id.tv_current_time);
        this.r = (TextView) findViewById(R$id.tv_total_time);
        this.s = (TextView) findViewById(R$id.tv_fast_seek_tips);
        this.u = (ImageView) findViewById(R$id.iv_fast_seek_forward);
        this.t = (ImageView) findViewById(R$id.iv_fast_seek_rewind);
        this.v = (LinearLayout) findViewById(R$id.layout_tips);
    }

    public final boolean P(GestureModifyType gestureModifyType) {
        GestureControlMode gestureControlMode = this.H;
        if (gestureControlMode == GestureControlMode.DISABLE) {
            return false;
        }
        if (gestureControlMode == GestureControlMode.ONLY_ENABLE_PROGRESS && gestureModifyType != GestureModifyType.PROGRESS) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ void Q(Bitmap bitmap) {
        if (this.n.getVisibility() == 0) {
            this.p.setImageBitmap(bitmap);
        }
    }

    public final void S(long j) {
        this.n.bringToFront();
        this.n.setVisibility(0);
        this.G.onNext(Long.valueOf(j));
    }

    public final void T(boolean z) {
        pe3 pe3Var;
        boolean z2;
        if (this.a == null || (pe3Var = this.b) == null || pe3Var.p()) {
            return;
        }
        if ((!z && this.b.getPlaybackState() == 2) || this.h) {
            return;
        }
        int playbackState = this.b.getPlaybackState();
        int i2 = 0;
        boolean z3 = true;
        if (playbackState != 1 && playbackState != 4 && this.b.getPlayWhenReady()) {
            z2 = false;
        } else {
            z2 = true;
        }
        z3 = (!this.a.isVisible() || this.a.getShowTimeoutMs() > 0) ? false : false;
        yd3 yd3Var = this.a;
        if (!z2) {
            i2 = 5000;
        }
        yd3Var.setShowTimeoutMs(i2);
        if (z || z2 || z3) {
            this.a.a();
        }
    }

    public final boolean U(MotionEvent motionEvent) {
        pe3 pe3Var;
        if (this.a == null || (pe3Var = this.b) == null || pe3Var.L()) {
            return false;
        }
        return this.k.onTouchEvent(motionEvent);
    }

    public final void V(GestureModifyType gestureModifyType, boolean z) {
        yd3 yd3Var;
        if (z && (yd3Var = this.a) != null) {
            yd3Var.e();
        } else {
            yd3 yd3Var2 = this.a;
            if (yd3Var2 != null) {
                yd3Var2.b();
            }
        }
        L();
        int i2 = e.a[gestureModifyType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    Y();
                }
            } else {
                this.m.setVisibility(0);
                this.m.setIcon(R$drawable.ic_theme_light);
            }
        } else {
            this.m.setVisibility(0);
            this.m.setIcon(R$drawable.ic_volume);
        }
        C();
    }

    public void W(AspectRatio aspectRatio) {
        this.f.x(aspectRatio);
    }

    public final void X(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (this.D) {
            layoutParams.width = jk1.b(view.getContext(), i4);
            layoutParams.height = jk1.b(view.getContext(), i5);
        } else {
            layoutParams.width = jk1.b(view.getContext(), i2);
            layoutParams.height = jk1.b(view.getContext(), i3);
        }
        view.setLayoutParams(layoutParams);
    }

    public final void Y() {
        Z();
        a0();
        b0();
        X(this.u, 30, 24, 40, 30);
        X(this.t, 30, 24, 40, 30);
    }

    public final void Z() {
        ViewGroup.LayoutParams layoutParams = this.p.getLayoutParams();
        if (this.D) {
            layoutParams.width = jk1.b(getContext(), org.mozilla.javascript.Context.VERSION_1_8);
            layoutParams.height = jk1.b(getContext(), 112);
        } else {
            layoutParams.width = jk1.b(getContext(), 120);
            float playerViewAspectRatio = getPlayerViewAspectRatio();
            if (playerViewAspectRatio == 0.0f) {
                layoutParams.height = jk1.b(getContext(), 75);
            } else {
                layoutParams.height = (int) (layoutParams.width / playerViewAspectRatio);
            }
        }
        this.p.setLayoutParams(layoutParams);
    }

    public final void a0() {
        if (this.D) {
            setTimeViewSize(20);
            this.s.setTextSize(16.0f);
            return;
        }
        setTimeViewSize(14);
        this.s.setTextSize(12.0f);
    }

    public final void b0() {
        ConstraintLayout.b bVar = (ConstraintLayout.b) this.v.getLayoutParams();
        if (this.D) {
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = jk1.b(getContext(), 32);
        } else {
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = jk1.b(getContext(), 24);
        }
        this.v.setLayoutParams(bVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchWindowVisibilityChanged(int i2) {
        try {
            super.dispatchWindowVisibilityChanged(i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public View getContainerView() {
        return this.e;
    }

    public long getContinuePlayPosition() {
        pe3 pe3Var = this.b;
        if (pe3Var == null || pe3Var.getDuration() - this.b.getCurrentPosition() <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            return 0L;
        }
        return this.b.getCurrentPosition();
    }

    public int getLayoutRes() {
        return R$layout.base_player_view;
    }

    public View.OnClickListener getOnPlayBackClickListener() {
        return new c();
    }

    public ImageView getPlayerCover() {
        return this.f.m();
    }

    public com.snaptube.exoplayer.impl.a getPlayerViewUIHelper() {
        return this.f;
    }

    @Nullable
    public Bitmap getStaticFrame() {
        pe3 pe3Var = this.b;
        if (pe3Var == null) {
            return null;
        }
        return pe3Var.W();
    }

    public SubtitleView getSubtitleView() {
        return this.f374o;
    }

    public ViewGroup getVideoContainer() {
        if (this.g) {
            this.d.setId(at8.a());
        }
        return this.d;
    }

    @Override // o.ne3
    public void setControlView(yd3 yd3Var) {
        this.a = yd3Var;
        pe3 pe3Var = this.b;
        if (pe3Var != null && yd3Var != null) {
            yd3Var.setPlayer(pe3Var);
            yd3Var.setOnSeekBarTrackingListener(this.K);
        }
    }

    public void setGestureControlMode(GestureControlMode gestureControlMode) {
        this.H = gestureControlMode;
    }

    public void setIsOverlayShown(boolean z) {
        this.h = z;
    }

    public void setNeedGenerateViewId(boolean z) {
        this.g = z;
    }

    public void setOnBrightnessVolumeChangedListener(g gVar) {
        this.E = gVar;
    }

    public void setPlayInLocal() {
        this.f.q();
    }

    @Override // o.ne3
    public void setPlayer(pe3 pe3Var) {
        if (this.b == pe3Var) {
            return;
        }
        this.b = pe3Var;
        this.f.r(pe3Var);
        yd3 yd3Var = this.a;
        if (yd3Var != null) {
            yd3Var.setPlayer(this.b);
        }
        pe3 pe3Var2 = this.b;
        if (pe3Var2 == null) {
            yd3 yd3Var2 = this.a;
            if (yd3Var2 != null) {
                yd3Var2.b();
                return;
            }
            return;
        }
        pe3Var2.n(this);
        T(false);
    }

    public void setPlayerMode(boolean z) {
        this.D = z;
    }

    public void setProgressBarScale(float f2) {
        this.f.t(f2);
    }

    public void setResizeMode(int i2) {
        this.d.setResizeMode(i2);
    }

    public void setVideoFrameRadius(int i2) {
        this.c.setRadius(i2);
    }

    public void setWindow(Window window) {
        this.i = window;
        this.z = window.getAttributes().screenBrightness;
    }

    public BasePlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = false;
        this.h = false;
        this.x = 0;
        this.y = 0.0f;
        this.z = 0.0f;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = false;
        this.F = false;
        this.H = GestureControlMode.DISABLE;
        this.I = GestureModifyType.NONE;
        this.J = new b();
        this.K = new d();
        N(context);
    }

    public BasePlayerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.g = false;
        this.h = false;
        this.x = 0;
        this.y = 0.0f;
        this.z = 0.0f;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.D = false;
        this.F = false;
        this.H = GestureControlMode.DISABLE;
        this.I = GestureModifyType.NONE;
        this.J = new b();
        this.K = new d();
        N(context);
    }
}
