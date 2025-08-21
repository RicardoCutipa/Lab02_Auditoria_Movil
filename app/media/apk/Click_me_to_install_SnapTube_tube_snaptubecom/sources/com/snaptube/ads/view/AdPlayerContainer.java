package com.snaptube.ads.view;

import android.content.Context;
import android.database.Observable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.snaptube.ad.tracker.TrackManager;
import com.snaptube.ads.R$id;
import com.snaptube.ads.R$layout;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.ads.view.AdPlayerContainer;
import com.snaptube.ads.view.AdPlayerView;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.a78;
import o.db;
import o.du8;
import o.eo8;
import o.fu8;
import o.ig1;
import o.it5;
import o.j24;
import o.jg1;
import o.qr7;
import o.tt5;
import o.v68;
import o.vc;
import o.w3;
import o.wd;
/* loaded from: classes3.dex */
public class AdPlayerContainer extends FrameLayout implements j.c, jg1, AdView.e {
    public final f A;
    public PubnativeAdModel B;
    public int C;
    public int D;
    public float E;
    public RenderState F;
    public h G;
    public final RecyclerView.q H;
    public final Player.c I;
    public String a;
    public View b;
    public int c;
    public int d;
    public int e;
    public AdPlayerView f;
    public String g;
    public String h;
    public qr7 i;
    public boolean j;
    public boolean k;
    public String l;
    public AdView m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f370o;
    public boolean p;
    public long q;
    public final AtomicInteger r;
    public long s;
    public long t;
    public boolean u;
    public db v;
    public final Handler w;
    public View x;
    public AdPlayerView.b y;
    public v68 z;

    /* loaded from: classes3.dex */
    public enum AdPlayerListenerStatus {
        AdPlayerEnd,
        AdPlayerFinish,
        AdPlayerStart,
        StartPlayer,
        RenderedFistFrame,
        PlayerError
    }

    /* loaded from: classes3.dex */
    public enum RenderState {
        INITIAL("initial"),
        NORMAL("normal"),
        BUFFERING("buffering"),
        ERROR("error"),
        DESTROY("destroy");
        
        private final String msg;

        RenderState(String str) {
            this.msg = str;
        }

        public String getMsg() {
            return this.msg;
        }
    }

    /* loaded from: classes3.dex */
    public class a extends RecyclerView.q {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0) {
                AdPlayerContainer.this.E0();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements ViewTreeObserver.OnPreDrawListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            AdPlayerContainer.this.getViewTreeObserver().removeOnPreDrawListener(this);
            AdPlayerContainer.this.E0();
            return false;
        }
    }

    /* loaded from: classes3.dex */
    public class c implements fu8 {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // o.fu8
        public void a(View view) {
        }

        @Override // o.fu8
        public void b(View view) {
            view.setVisibility(this.a);
        }

        @Override // o.fu8
        public void c(View view) {
            view.setVisibility(0);
            if (this.a == 0) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Player.c {
        public d() {
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void a(it5 it5Var) {
            tt5.c(this, it5Var);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void e(ExoPlaybackException exoPlaybackException) {
            AdPlayerContainer.this.g0(AdPlayerListenerStatus.PlayerError, exoPlaybackException);
            AdPlayerContainer.this.setRenderState(RenderState.ERROR);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void f(int i) {
            tt5.d(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void g(k kVar, int i) {
            tt5.k(this, kVar, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onLoadingChanged(boolean z) {
            tt5.b(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public void onPlayerStateChanged(boolean z, int i) {
            int i2;
            if (!z || i != 3) {
                AdPlayerContainer.this.F0();
            } else {
                AdPlayerContainer.this.D0(0L);
            }
            View view = AdPlayerContainer.this.x;
            if (z) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            view.setVisibility(i2);
            j e = AdPlayerContainer.this.v.e();
            if (i == 1) {
                AdPlayerContainer.this.setRenderState(RenderState.NORMAL);
                if (AdPlayerContainer.this.n && e != null && z && TextUtils.isEmpty(AdPlayerContainer.this.g) && !TextUtils.isEmpty(AdPlayerContainer.this.h)) {
                    AdPlayerContainer.this.p0();
                    if (wd.u(AdPlayerContainer.this.a)) {
                        AdPlayerContainer.this.v.j(AdPlayerContainer.this.f, AdPlayerContainer.this.h, AdPlayerContainer.this.g, AdPlayerContainer.this.a);
                        return;
                    }
                    AdPlayerContainer.this.H0(true);
                    AdPlayerContainer.this.g0(AdPlayerListenerStatus.AdPlayerEnd, null);
                }
            } else if (i == 2) {
                AdPlayerContainer.this.setRenderState(RenderState.BUFFERING);
            } else if (i != 3) {
                if (i == 4) {
                    AdPlayerContainer.this.p0();
                    if (e != null && wd.u(AdPlayerContainer.this.a)) {
                        if (!TextUtils.isEmpty(AdPlayerContainer.this.h)) {
                            AdPlayerContainer.this.v.j(AdPlayerContainer.this.f, AdPlayerContainer.this.h, AdPlayerContainer.this.g, AdPlayerContainer.this.a);
                            return;
                        } else {
                            e.seekTo(0L);
                            return;
                        }
                    }
                    AdPlayerContainer.this.H0(true);
                    AdPlayerContainer.this.g0(AdPlayerListenerStatus.AdPlayerEnd, null);
                }
            } else {
                TrackManager.a(AdPlayerContainer.this.z);
                AdPlayerContainer.this.s0();
            }
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            tt5.g(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onRepeatModeChanged(int i) {
            tt5.h(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onSeekProcessed() {
            tt5.i(this);
        }

        @Override // com.google.android.exoplayer2.Player.c
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            tt5.j(this, z);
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
        public /* synthetic */ void y(boolean z) {
            tt5.a(this, z);
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class e {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[AdEvent.AdEventType.values().length];
            b = iArr;
            try {
                iArr[AdEvent.AdEventType.CLICKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[AdEvent.AdEventType.TAPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[AdPlayerListenerStatus.values().length];
            a = iArr2;
            try {
                iArr2[AdPlayerListenerStatus.AdPlayerEnd.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[AdPlayerListenerStatus.StartPlayer.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[AdPlayerListenerStatus.PlayerError.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[AdPlayerListenerStatus.AdPlayerStart.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[AdPlayerListenerStatus.AdPlayerFinish.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[AdPlayerListenerStatus.RenderedFistFrame.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class f extends Observable {
        public List a() {
            ArrayList arrayList;
            synchronized (((Observable) this).mObservers) {
                arrayList = new ArrayList(((Observable) this).mObservers);
            }
            return arrayList;
        }

        @Override // android.database.Observable
        /* renamed from: b */
        public void registerObserver(g gVar) {
            try {
                super.registerObserver(gVar);
            } catch (IllegalStateException unused) {
            }
        }

        @Override // android.database.Observable
        /* renamed from: c */
        public void unregisterObserver(g gVar) {
            try {
                super.unregisterObserver(gVar);
            } catch (IllegalStateException unused) {
            }
        }

        public f() {
        }
    }

    /* loaded from: classes3.dex */
    public interface g {
        void a();

        void b();

        void c();

        void d(float f);

        void e(ExoPlaybackException exoPlaybackException);

        void f();
    }

    /* loaded from: classes3.dex */
    public interface h {
        void onStateChange(String str);
    }

    public AdPlayerContainer(@NonNull Context context) {
        this(context, null);
    }

    private void h0() {
        if (getContext() instanceof j24) {
            ((j24) getContext()).getLifecycle().a(this);
        }
    }

    private void i0(Context context) {
        View.inflate(context, R$layout.ad_feed_player_view, this);
        this.v = new db(context.getApplicationContext());
        this.x = findViewById(R$id.play_btn);
        setId(com.snaptube.premium.base.ui.R$id.nativeAdPlayerContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRenderState(RenderState renderState) {
        if (this.F != RenderState.NORMAL) {
            h hVar = this.G;
            if (hVar != null) {
                hVar.onStateChange(renderState.getMsg());
            }
            this.F = renderState;
        }
    }

    private void u0(boolean z) {
        x0();
        RxBus.d().g(1104, this.l);
        I0();
        v0();
        setAdCoverViewVisibility(0, z);
        AdView adView = this.m;
        if (adView != null) {
            adView.l0(this);
        }
        if (getContext() instanceof j24) {
            ((j24) getContext()).getLifecycle().d(this);
        }
    }

    private void x0() {
        if (this.n && !this.p) {
            long j = this.s;
            if (j > 0) {
                r0(j, this.q, 0L);
            }
        }
        this.n = false;
        this.f370o = false;
        this.p = false;
        this.q = 0L;
        this.s = 0L;
        F0();
    }

    public final void A0(View view, int i) {
        float f2;
        if (view != null && view.getVisibility() != i) {
            du8 animate = ViewCompat.animate(view);
            if (i == 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            animate.b(f2).f(300L).h(new c(i)).l();
        }
    }

    public final void B0(ImageView imageView, boolean z) {
        if (z) {
            imageView.setImageResource(R$drawable.ic_ad_voice_mute);
        } else {
            imageView.setImageResource(R$drawable.ic_ad_voice_normal);
        }
    }

    public final boolean C0(j jVar) {
        AdView adView;
        if (jVar == null || (adView = this.m) == null || adView.e0()) {
            return false;
        }
        return !jVar.getPlayWhenReady();
    }

    public final void D0(long j) {
        final j e2 = this.v.e();
        if (e2 == null || this.p || this.u) {
            return;
        }
        this.u = true;
        this.w.postDelayed(new Runnable() { // from class: o.za
            @Override // java.lang.Runnable
            public final void run() {
                AdPlayerContainer.this.k0(e2);
            }
        }, j);
    }

    public final void E0() {
        AdPlayerView adPlayerView = this.f;
        if (adPlayerView == null) {
            this.f = new AdPlayerView(getContext());
        } else {
            adPlayerView.setVisibility(0);
        }
        if (this.f.getParent() == null) {
            removeView(findViewById(R$id.playerContainer));
            addView(this.f, 0, new FrameLayout.LayoutParams(-1, -1));
        }
        g0(AdPlayerListenerStatus.StartPlayer, null);
        this.f.requestFocus();
        this.f.setAdPlayerListener(this.y);
        this.v.f(this.I);
        this.v.n(this);
        if (!TextUtils.isEmpty(this.h)) {
            this.v.m(new AdEvent.AdEventListener() { // from class: o.wa
                @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
                public final void onAdEvent(AdEvent adEvent) {
                    AdPlayerContainer.this.l0(adEvent);
                }
            });
        }
        z0(true);
        this.v.j(this.f, this.h, this.g, this.a);
    }

    @Override // o.jg1
    public void F(j24 j24Var) {
        c();
    }

    public final void F0() {
        if (this.u) {
            this.u = false;
        }
    }

    public final void G0() {
        if (this.i != null) {
            return;
        }
        this.i = RxBus.d().c(1066, 1067, 1103, 1104).g(RxBus.f).s0(new w3() { // from class: o.xa
            @Override // o.w3
            public final void call(Object obj) {
                AdPlayerContainer.this.m0((RxBus.d) obj);
            }
        }, new w3() { // from class: o.ya
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.throwExceptForDebugging("AdPlayerException", (Throwable) obj);
            }
        });
    }

    public void H0(boolean z) {
        View view;
        AdPlayerView adPlayerView = this.f;
        if (adPlayerView != null) {
            adPlayerView.setVisibility(8);
        }
        if (this.c >= 0 && (view = this.b) != null && (view.getParent() instanceof AdPlayerContainer)) {
            ((AdPlayerContainer) this.b.getParent()).removeView(this.b);
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.removeView(this);
                this.b.getLayoutParams().width = this.d;
                this.b.getLayoutParams().height = this.e;
                View view2 = this.b;
                viewGroup.addView(view2, this.c, view2.getLayoutParams());
            }
        }
        this.c = -1;
        u0(z);
    }

    public final void I0() {
        qr7 qr7Var = this.i;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.i = null;
        }
    }

    @Override // o.jg1
    public void M(j24 j24Var) {
        a();
    }

    @Override // com.snaptube.ads.nativead.AdView.e
    public void a() {
        G0();
        z0(false);
    }

    public void b0(g gVar) {
        this.A.registerObserver(gVar);
    }

    @Override // com.snaptube.ads.nativead.AdView.e
    public void c() {
        I0();
        t0(false);
    }

    @Override // com.snaptube.ads.nativead.AdView.e
    public void d() {
        u0(false);
    }

    public void d0(PubnativeAdModel pubnativeAdModel, View view, AdView adView) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        this.B = pubnativeAdModel;
        this.z = pubnativeAdModel.getTrackingModel();
        f0(pubnativeAdModel);
        x0();
        this.E = pubnativeAdModel.getAdVideoWidth() / pubnativeAdModel.getAdVideoHeight();
        this.t = wd.d(this.a);
        if (getParent() == null) {
            this.b = view;
            ViewGroup viewGroup = null;
            if (view != null) {
                layoutParams2 = view.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            View view2 = this.b;
            if (view2 != null && (view2.getParent() instanceof ViewGroup)) {
                viewGroup = (ViewGroup) this.b.getParent();
            }
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        if (viewGroup.getChildAt(i) == view) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i > -1 && this.b != null) {
                    viewGroup.removeViewAt(i);
                    if (getParent() != null) {
                        ((ViewGroup) getParent()).removeView(this);
                    }
                    this.d = this.b.getLayoutParams().width;
                    this.e = this.b.getLayoutParams().height;
                    this.c = i;
                    addView(this.b);
                    if (layoutParams2 == null) {
                        layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
                    } else {
                        layoutParams2.width = -1;
                        layoutParams2.height = -1;
                    }
                    if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
                    }
                    viewGroup.addView(this, i, layoutParams2);
                    ViewTreeObserver viewTreeObserver = getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnPreDrawListener(new b());
                    }
                }
            }
        }
        AdView adView2 = this.m;
        if (adView2 != null) {
            adView2.l0(this);
        }
        this.m = adView;
        if (adView != null) {
            adView.C(this);
        }
        View view3 = this.b;
        if (view3 != null && (layoutParams = view3.getLayoutParams()) != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.b.setLayoutParams(layoutParams);
        }
        setAdCoverViewVisibility(0, false);
        this.h = pubnativeAdModel.getAdVastUrl();
        this.g = pubnativeAdModel.getVideoUrl();
        E0();
    }

    public void e0(final ImageView imageView) {
        if (imageView != null) {
            B0(imageView, this.v.g());
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.ab
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AdPlayerContainer.this.j0(imageView, view);
                }
            });
        }
    }

    public final void f0(PubnativeAdModel pubnativeAdModel) {
        this.l = String.valueOf(System.identityHashCode(pubnativeAdModel));
    }

    public final void g0(AdPlayerListenerStatus adPlayerListenerStatus, ExoPlaybackException exoPlaybackException) {
        for (g gVar : this.A.a()) {
            switch (e.a[adPlayerListenerStatus.ordinal()]) {
                case 1:
                    gVar.f();
                    break;
                case 2:
                    gVar.b();
                    break;
                case 3:
                    gVar.e(exoPlaybackException);
                    break;
                case 4:
                    gVar.a();
                    break;
                case 5:
                    gVar.c();
                    break;
                case 6:
                    gVar.d(this.E);
                    break;
            }
        }
    }

    public String getAdVastUrl() {
        return this.h;
    }

    public long getCurrentPosition() {
        j player = getPlayer();
        if (player == null) {
            return -1L;
        }
        return player.getCurrentPosition();
    }

    public long getDuration() {
        j player = getPlayer();
        if (player == null) {
            return -1L;
        }
        return player.getDuration();
    }

    public String getPlacement() {
        return this.a;
    }

    public j getPlayer() {
        db dbVar = this.v;
        if (dbVar == null) {
            return null;
        }
        return dbVar.e();
    }

    public String getVideoUrl() {
        return this.g;
    }

    public final /* synthetic */ void j0(ImageView imageView, View view) {
        boolean z = !this.v.g();
        this.v.h(z);
        B0(imageView, z);
    }

    public final /* synthetic */ void k0(j jVar) {
        this.u = false;
        if (this.p) {
            return;
        }
        long duration = jVar.getDuration();
        long currentPosition = jVar.getCurrentPosition();
        q0(currentPosition, duration);
        long j = this.t;
        if (j > currentPosition) {
            D0(j - currentPosition);
        }
    }

    public final /* synthetic */ void l0(AdEvent adEvent) {
        int i = e.b[adEvent.getType().ordinal()];
        if (i == 1 || i == 2) {
            PubnativeAdModel pubnativeAdModel = this.B;
            if (pubnativeAdModel instanceof SnaptubeNativeAdModel) {
                ((SnaptubeNativeAdModel) pubnativeAdModel).model.handleClick(this, null);
            }
        }
    }

    public final /* synthetic */ void m0(RxBus.d dVar) {
        Object obj = dVar.d;
        if ((obj instanceof String) && TextUtils.equals(this.l, (String) obj)) {
            return;
        }
        int i = dVar.a;
        if (i != 1066) {
            if (i != 1067) {
                if (i != 1103) {
                    if (i == 1104) {
                        if (this.k) {
                            z0(false);
                        }
                        this.k = false;
                        this.j = false;
                        return;
                    }
                    return;
                }
                this.k = t0(false);
                this.j = false;
                return;
            }
            if (this.j) {
                z0(false);
            }
            this.j = false;
            this.k = false;
            return;
        }
        this.j = t0(false);
        this.k = false;
    }

    @Override // o.fo8
    public /* synthetic */ void n(int i, int i2) {
        eo8.a(this, i, i2);
    }

    public void o0(h hVar) {
        this.G = hVar;
        hVar.onStateChange(this.F.getMsg());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        h0();
        G0();
        E0();
    }

    @Override // o.jg1
    public void onDestroy(j24 j24Var) {
        d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t0(false);
        u0(false);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 || action == 1 || action == 2) {
            return true;
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.C = View.MeasureSpec.getSize(i);
        this.D = View.MeasureSpec.getSize(i2);
    }

    @Override // o.fo8
    public void onRenderedFirstFrame() {
        setAdCoverViewVisibility(4, true);
        g0(AdPlayerListenerStatus.RenderedFistFrame, null);
        TrackManager.e(this.z);
    }

    @Override // o.jg1
    public /* synthetic */ void onStart(j24 j24Var) {
        ig1.e(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    @Override // o.fo8
    public void onVideoSizeChanged(int i, int i2, int i3, float f2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        float f3 = i / i2;
        if (layoutParams != null && this.C != 0 && getHeight() != 0 && f3 != getWidth() / getHeight()) {
            int i4 = this.D;
            if (i4 != 0 && f3 < this.C / i4) {
                layoutParams.height = i4;
                layoutParams.width = (int) (i4 * f3);
            } else {
                int i5 = this.C;
                layoutParams.width = i5;
                layoutParams.height = (int) (i5 / f3);
            }
            this.E = f3;
            setLayoutParams(layoutParams);
        }
    }

    public void p0() {
        PubnativeAdModel pubnativeAdModel;
        g0(AdPlayerListenerStatus.AdPlayerFinish, null);
        s0();
        long j = this.q;
        q0(j, j);
        if (!this.f370o && (pubnativeAdModel = this.B) != null) {
            this.f370o = true;
            vc.b(pubnativeAdModel, this.r.get(), this.q);
            F0();
        }
    }

    public void q0(long j, long j2) {
        r0(j, j2, this.t);
    }

    public final void r0(long j, long j2, long j3) {
        this.s = j;
        this.q = j2;
        s0();
        if (!this.p && j >= j3) {
            this.p = true;
        }
    }

    public void s0() {
        j e2 = this.v.e();
        if (this.q <= 0 && e2 != null) {
            this.q = e2.getDuration();
        }
        if (!this.n && this.B != null) {
            g0(AdPlayerListenerStatus.AdPlayerStart, null);
            this.n = true;
            vc.d(this.B, this.r.incrementAndGet(), this.q);
        }
    }

    public void setAdCoverViewVisibility(int i, boolean z) {
        View findViewById;
        float f2;
        View view = this.b;
        float f3 = 0.0f;
        if (view != null && view.getVisibility() != i) {
            if (z) {
                A0(this.b, i);
            } else {
                this.b.setVisibility(i);
                View view2 = this.b;
                if (i == 0) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                view2.setAlpha(f2);
            }
        }
        AdView adView = this.m;
        if (adView != null && (findViewById = adView.findViewById(R$id.nativeAdBlackBackground2)) != null && findViewById.getVisibility() != i) {
            if (z) {
                A0(findViewById, i);
                return;
            }
            findViewById.setVisibility(i);
            if (i == 0) {
                f3 = 1.0f;
            }
            findViewById.setAlpha(f3);
        }
    }

    public void setAdPlayerViewListener(AdPlayerView.b bVar) {
        this.y = bVar;
    }

    public void setPlacement(String str) {
        this.a = str;
    }

    public boolean t0(boolean z) {
        j e2 = this.v.e();
        if (e2 != null && e2.getVolume() > 0.0f && e2.getPlayWhenReady()) {
            if (z) {
                RxBus.d().g(1104, this.l);
            }
            this.v.i();
            F0();
            return true;
        }
        return false;
    }

    @Override // o.jg1
    public /* synthetic */ void u(j24 j24Var) {
        ig1.a(this, j24Var);
    }

    public final void v0() {
        this.v.k();
        try {
            AdPlayerView adPlayerView = this.f;
            if (adPlayerView != null) {
                adPlayerView.setPlayer(null);
                h hVar = this.G;
                if (hVar != null) {
                    hVar.onStateChange(RenderState.DESTROY.getMsg());
                }
                if (this.f.getParent() != null) {
                    ((ViewGroup) this.f.getParent()).removeView(this.f);
                }
            }
        } catch (Exception e2) {
            ProductionEnv.toastExceptionForDebugging(e2);
        }
    }

    public void w0(g gVar) {
        this.A.unregisterObserver(gVar);
    }

    public void y0() {
        j e2 = this.v.e();
        if (!TextUtils.isEmpty(this.h)) {
            this.v.j(this.f, this.h, this.g, this.a);
        } else if (e2 != null) {
            e2.seekTo(0L);
        }
    }

    public final void z0(boolean z) {
        if (C0(this.v.e())) {
            if (z) {
                RxBus.d().g(1103, this.l);
            }
            this.v.l();
        }
    }

    public AdPlayerContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdPlayerContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = -1;
        this.i = null;
        this.r = new AtomicInteger(0);
        this.w = new Handler(Looper.getMainLooper());
        this.A = new f();
        this.F = RenderState.INITIAL;
        this.H = new a();
        this.I = new d();
        i0(context);
    }
}
