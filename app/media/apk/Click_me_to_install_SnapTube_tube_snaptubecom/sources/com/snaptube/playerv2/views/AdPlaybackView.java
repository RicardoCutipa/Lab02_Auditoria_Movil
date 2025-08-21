package com.snaptube.playerv2.views;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.player_guide.f;
import com.snaptube.playerv2.views.AdPlaybackView;
import com.snaptube.playerv2.views.PlaybackControlView;
import com.snaptube.playerv2.views.PlaybackView;
import com.snaptube.premium.R;
import com.snaptube.premium.playback.window.WindowPlaybackService;
import kotlin.Metadata;
import o.cr3;
import o.ev8;
import o.nf1;
import o.q18;
import o.qh3;
import o.vv7;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 w2\u00020\u0001:\u00030\u001a7B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u0015H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000eH\u0016¢\u0006\u0004\b2\u0010\u001bJ\u000f\u00103\u001a\u00020\u000eH\u0016¢\u0006\u0004\b3\u0010\u001bJ\u001b\u00107\u001a\u00020\u000e2\n\u00106\u001a\u000604j\u0002`5H\u0016¢\u0006\u0004\b7\u00108J'\u0010=\u001a\u00020\u000e2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020\u0015H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u000e2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u000209H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ!\u0010E\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\bE\u0010\bJ\u000f\u0010F\u001a\u00020\u000eH\u0002¢\u0006\u0004\bF\u0010\u001bJ\u000f\u0010G\u001a\u00020\u000eH\u0002¢\u0006\u0004\bG\u0010\u001bJ\u000f\u0010H\u001a\u00020\u000eH\u0002¢\u0006\u0004\bH\u0010\u001bJ\u000f\u0010I\u001a\u00020\u000eH\u0002¢\u0006\u0004\bI\u0010\u001bJ\u000f\u0010J\u001a\u00020\u000eH\u0002¢\u0006\u0004\bJ\u0010\u001bJ\u000f\u0010K\u001a\u00020\u0015H\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u000eH\u0002¢\u0006\u0004\bM\u0010\u001bJ\u000f\u0010N\u001a\u00020\u000eH\u0002¢\u0006\u0004\bN\u0010\u001bJ\u000f\u0010O\u001a\u00020\u000eH\u0002¢\u0006\u0004\bO\u0010\u001bR\"\u0010V\u001a\u00020P8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b0\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010]\u001a\u00020W8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u001a\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010d\u001a\u00020^8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b7\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0018\u0010g\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010hR\u0016\u0010l\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010m\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010kR\u0016\u0010n\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010hR\u0016\u0010p\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010oR\u0016\u0010r\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010hR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010u¨\u0006x"}, d2 = {"Lcom/snaptube/playerv2/views/AdPlaybackView;", "Lcom/snaptube/playerv2/views/PlaybackView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/snaptube/playerv2/views/PlaybackView$a;", "callback", "Lo/dd8;", "setCallback", "(Lcom/snaptube/playerv2/views/PlaybackView$a;)V", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "i", "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;)V", "", "verticalEnabled", "horizontalEnabled", "setGestureDetectorEnabled", "(ZZ)V", "b", "()V", "e", "Lcom/snaptube/playerv2/views/c;", "getControlView", "()Lcom/snaptube/playerv2/views/c;", "Landroid/view/ViewGroup;", "getContainerView", "()Landroid/view/ViewGroup;", "Lo/qh3;", "presenter", "t", "(Lo/qh3;)V", "playWhenReady", RemoteConfigConstants$ResponseFieldKey.STATE, "g", "(ZI)V", "visible", "W", "(Z)V", "width", "height", "a", "(II)V", "C", o.a, "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", com.snaptube.player_guide.c.a, "(Ljava/lang/Exception;)V", "", "position", IntentUtil.DURATION, "animate", "b0", "(JJZ)V", h.a, "(JJ)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, SnapAdConstants.KEY_X, "(Landroid/view/View;)V", SnapAdConstants.KEY_Y, "v", "F", "E", "w", "G", "z", "()Z", "D", "B", "u", "Lcom/snaptube/playerv2/views/PlaybackControlView;", "Lcom/snaptube/playerv2/views/PlaybackControlView;", "getMPlaybackControlView$snaptube_classicNormalRelease", "()Lcom/snaptube/playerv2/views/PlaybackControlView;", "setMPlaybackControlView$snaptube_classicNormalRelease", "(Lcom/snaptube/playerv2/views/PlaybackControlView;)V", "mPlaybackControlView", "Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;", "Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;", "getMPlaybackContainer$snaptube_classicNormalRelease", "()Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;", "setMPlaybackContainer$snaptube_classicNormalRelease", "(Lcom/google/android/exoplayer2/ui/AspectRatioFrameLayout;)V", "mPlaybackContainer", "Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView;", "Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView;", "getMGestureDetectorView$snaptube_classicNormalRelease", "()Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView;", "setMGestureDetectorView$snaptube_classicNormalRelease", "(Lcom/snaptube/playerv2/views/PlaybackGestureDetectorView;)V", "mGestureDetectorView", "d", "Lo/qh3;", "mVideoPresenter", "Z", "isAdjustedViewVisible", f.c, "J", "mCurrentPosition", "mDuration", "mPlayWhenReady", "I", "mState", "j", "hasEmitReadyState", "Ljava/lang/Runnable;", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/Runnable;", "mShowLoadingRunnable", "l", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class AdPlaybackView extends PlaybackView {
    public static final b l = new b(null);
    public static boolean m;
    public PlaybackControlView a;
    public AspectRatioFrameLayout b;
    public PlaybackGestureDetectorView c;
    public qh3 d;
    public boolean e;
    public long f;
    public long g;
    public boolean h;
    public int i;
    public boolean j;
    public final Runnable k;

    /* loaded from: classes3.dex */
    public final class a implements PlaybackView.a {
        public final PlaybackView.a a;
        public final /* synthetic */ AdPlaybackView b;

        public a(AdPlaybackView adPlaybackView, PlaybackView.a aVar) {
            cr3.f(aVar, "callback");
            this.b = adPlaybackView;
            this.a = aVar;
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void a() {
            this.a.a();
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public boolean b() {
            this.a.b();
            return true;
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void c(int i) {
            this.a.c(i);
            if (i == 0) {
                this.b.e = true;
                this.b.getMPlaybackControlView$snaptube_classicNormalRelease().b();
            } else if (i == 8) {
                this.b.e = false;
                this.b.G();
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void d(long j) {
            this.a.d(j);
            this.b.getMGestureDetectorView$snaptube_classicNormalRelease().setProgress(j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean e() {
            return this.a.e();
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void f(long j) {
            this.a.f(j);
            this.b.getMPlaybackControlView$snaptube_classicNormalRelease().d(j, this.b.g);
            this.b.getMPlaybackControlView$snaptube_classicNormalRelease().h();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void g() {
            this.a.g();
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean h() {
            return this.a.h();
        }

        @Override // com.snaptube.playerv2.views.PlaybackTinyControlView.a
        public void i() {
            this.a.i();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void j() {
            this.a.j();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void k() {
            this.a.k();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void l(long j) {
            this.a.l(j);
            qh3 qh3Var = this.b.d;
            if (qh3Var != null) {
                qh3Var.c(j, true);
            }
            this.b.getMGestureDetectorView$snaptube_classicNormalRelease().v();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void m(PlaybackControlView.ComponentType componentType) {
            cr3.f(componentType, "type");
            this.a.m(componentType);
            this.b.D();
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void n(long j) {
            this.a.n(j);
            qh3 qh3Var = this.b.d;
            if (qh3Var != null) {
                qh3Var.c(j, true);
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void o() {
            this.a.o();
            if (this.b.h) {
                this.a.a();
            } else {
                this.a.j();
            }
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void p() {
            this.a.p();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void q() {
            this.a.q();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void r() {
            this.a.r();
            this.b.getMGestureDetectorView$snaptube_classicNormalRelease().u();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void s() {
            this.a.s();
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void t(int i) {
            this.a.t(i);
            if (i == 0) {
                if (!AdPlaybackView.m) {
                    WindowPlaybackService.a aVar = WindowPlaybackService.e;
                    Context context = this.b.getContext();
                    cr3.e(context, "context");
                    aVar.b(context);
                    Context context2 = this.b.getContext();
                    cr3.e(context2, "context");
                    aVar.a(context2);
                }
                AdPlaybackView.m = true;
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class c implements PlaybackView.a {
        public static final c a = new c();

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void a() {
            PlaybackView.a.C0387a.g(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public boolean b() {
            return PlaybackView.a.C0387a.d(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void c(int i) {
            PlaybackView.a.C0387a.c(this, i);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void d(long j) {
            PlaybackView.a.C0387a.q(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean e() {
            return PlaybackView.a.C0387a.a(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void f(long j) {
            PlaybackView.a.C0387a.p(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void g() {
            PlaybackView.a.C0387a.l(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackErrorOverlayView.a
        public boolean h() {
            return PlaybackView.a.C0387a.b(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackTinyControlView.a
        public void i() {
            PlaybackView.a.C0387a.k(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void j() {
            PlaybackView.a.C0387a.h(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void k() {
            PlaybackView.a.C0387a.e(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void l(long j) {
            PlaybackView.a.C0387a.t(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void m(PlaybackControlView.ComponentType componentType) {
            PlaybackView.a.C0387a.m(this, componentType);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void n(long j) {
            PlaybackView.a.C0387a.s(this, j);
        }

        @Override // com.snaptube.playerv2.views.PlaybackGestureDetectorView.b
        public void o() {
            PlaybackView.a.C0387a.o(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void p() {
            PlaybackView.a.C0387a.j(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void q() {
            PlaybackView.a.C0387a.f(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void r() {
            PlaybackView.a.C0387a.r(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void s() {
            PlaybackView.a.C0387a.i(this);
        }

        @Override // com.snaptube.playerv2.views.PlaybackControlView.b
        public void t(int i) {
            PlaybackView.a.C0387a.n(this, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPlaybackView(@NotNull Context context) {
        super(context, null);
        cr3.f(context, "context");
        this.i = 1;
        this.k = new Runnable() { // from class: o.va
            @Override // java.lang.Runnable
            public final void run() {
                AdPlaybackView.A(AdPlaybackView.this);
            }
        };
        y(context, null);
    }

    public static final void A(AdPlaybackView adPlaybackView) {
        cr3.f(adPlaybackView, "this$0");
        adPlaybackView.F();
    }

    private final void E() {
        getMPlaybackControlView$snaptube_classicNormalRelease().b();
    }

    public final void B() {
        Activity i = vv7.i(getContext());
        if (i == null) {
            return;
        }
        ev8.d(i.getWindow().getDecorView());
    }

    @Override // o.me3
    public void C() {
        getMPlaybackControlView$snaptube_classicNormalRelease().a();
        D();
    }

    public final void D() {
        if (z()) {
            B();
        } else {
            u();
        }
    }

    public final void F() {
        E();
    }

    public final void G() {
        getMPlaybackControlView$snaptube_classicNormalRelease().i();
    }

    @Override // com.snaptube.playerv2.views.b
    public void W(boolean z) {
    }

    @Override // o.me3
    public void a(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getMPlaybackContainer$snaptube_classicNormalRelease().getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        getMPlaybackContainer$snaptube_classicNormalRelease().setAspectRatio(i / i2);
        getMPlaybackControlView$snaptube_classicNormalRelease().g(i, i2);
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    public void b() {
        getMPlaybackControlView$snaptube_classicNormalRelease().a();
    }

    @Override // com.snaptube.playerv2.views.b
    public void b0(long j, long j2, boolean z) {
        this.f = j;
        this.g = j2;
        getMPlaybackControlView$snaptube_classicNormalRelease().d(j, j2);
    }

    @Override // o.me3
    public void c(Exception exc) {
        cr3.f(exc, "error");
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    public void e() {
        getMPlaybackControlView$snaptube_classicNormalRelease().h();
    }

    @Override // o.me3
    public void g(boolean z, int i) {
        this.h = z;
        int i2 = this.i;
        this.i = i;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 10001 && i != 10003) {
                        w();
                    }
                } else {
                    this.j = true;
                    w();
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3 && i2 != 4) {
                            if (i2 != 10001 && i2 != 10003) {
                                w();
                            }
                        } else {
                            F();
                        }
                    } else if (this.j) {
                        F();
                    } else {
                        v();
                    }
                }
                v();
            }
            getMPlaybackControlView$snaptube_classicNormalRelease().f(z, i);
        }
        this.j = false;
        v();
        getMPlaybackControlView$snaptube_classicNormalRelease().f(z, i);
    }

    @Override // com.snaptube.playerv2.views.PlaybackView, com.snaptube.playerv2.views.b
    @NotNull
    public ViewGroup getContainerView() {
        return getMPlaybackContainer$snaptube_classicNormalRelease();
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    @NotNull
    public com.snaptube.playerv2.views.c getControlView() {
        com.snaptube.playerv2.views.a settings = getMPlaybackControlView$snaptube_classicNormalRelease().getSettings();
        cr3.d(settings, "null cannot be cast to non-null type com.snaptube.playerv2.views.MenuActionControlViewSettings");
        return (com.snaptube.playerv2.views.c) settings;
    }

    @NotNull
    public final PlaybackGestureDetectorView getMGestureDetectorView$snaptube_classicNormalRelease() {
        PlaybackGestureDetectorView playbackGestureDetectorView = this.c;
        if (playbackGestureDetectorView != null) {
            return playbackGestureDetectorView;
        }
        cr3.w("mGestureDetectorView");
        return null;
    }

    @NotNull
    public final AspectRatioFrameLayout getMPlaybackContainer$snaptube_classicNormalRelease() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        if (aspectRatioFrameLayout != null) {
            return aspectRatioFrameLayout;
        }
        cr3.w("mPlaybackContainer");
        return null;
    }

    @NotNull
    public final PlaybackControlView getMPlaybackControlView$snaptube_classicNormalRelease() {
        PlaybackControlView playbackControlView = this.a;
        if (playbackControlView != null) {
            return playbackControlView;
        }
        cr3.w("mPlaybackControlView");
        return null;
    }

    @Override // o.me3
    public void h(long j, long j2) {
        b0(j, j2, true);
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    public void i(VideoDetailInfo videoDetailInfo) {
        cr3.f(videoDetailInfo, "video");
        getMPlaybackControlView$snaptube_classicNormalRelease().j(videoDetailInfo);
    }

    @Override // o.me3
    public void o() {
        this.d = null;
        getMPlaybackControlView$snaptube_classicNormalRelease().setVideoPresenter(null);
        this.e = false;
        getMPlaybackControlView$snaptube_classicNormalRelease().a();
        w();
        q18.a.removeCallbacks(this.k);
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    public void setCallback(@NotNull PlaybackView.a aVar) {
        cr3.f(aVar, "callback");
        a aVar2 = new a(this, aVar);
        getMPlaybackControlView$snaptube_classicNormalRelease().setControlViewListener(aVar2);
        getMGestureDetectorView$snaptube_classicNormalRelease().setDetectorViewListener(aVar2);
    }

    @Override // com.snaptube.playerv2.views.PlaybackView
    public void setGestureDetectorEnabled(boolean z, boolean z2) {
        getMGestureDetectorView$snaptube_classicNormalRelease().setVerticalGestureEnabled(z);
        getMGestureDetectorView$snaptube_classicNormalRelease().setHorizontalGestureEnabled(z2);
    }

    public final void setMGestureDetectorView$snaptube_classicNormalRelease(@NotNull PlaybackGestureDetectorView playbackGestureDetectorView) {
        cr3.f(playbackGestureDetectorView, "<set-?>");
        this.c = playbackGestureDetectorView;
    }

    public final void setMPlaybackContainer$snaptube_classicNormalRelease(@NotNull AspectRatioFrameLayout aspectRatioFrameLayout) {
        cr3.f(aspectRatioFrameLayout, "<set-?>");
        this.b = aspectRatioFrameLayout;
    }

    public final void setMPlaybackControlView$snaptube_classicNormalRelease(@NotNull PlaybackControlView playbackControlView) {
        cr3.f(playbackControlView, "<set-?>");
        this.a = playbackControlView;
    }

    @Override // com.snaptube.playerv2.views.b
    public void t(qh3 qh3Var) {
        cr3.f(qh3Var, "presenter");
        this.d = qh3Var;
        getMPlaybackControlView$snaptube_classicNormalRelease().setVideoPresenter(qh3Var);
        getMGestureDetectorView$snaptube_classicNormalRelease().setVideoPresenter(qh3Var);
    }

    public final void u() {
        Activity i = vv7.i(getContext());
        if (i == null) {
            return;
        }
        ev8.a(i.getWindow().getDecorView());
    }

    public final void v() {
        Handler handler = q18.a;
        handler.removeCallbacks(this.k);
        handler.postDelayed(this.k, 1000L);
    }

    public final void w() {
        q18.a.removeCallbacks(this.k);
        G();
    }

    public final void x(View view) {
        View findViewById = view.findViewById(R.id.playback_control);
        cr3.e(findViewById, "view.findViewById(R.id.playback_control)");
        setMPlaybackControlView$snaptube_classicNormalRelease((PlaybackControlView) findViewById);
        View findViewById2 = view.findViewById(R.id.player_container);
        cr3.e(findViewById2, "view.findViewById(R.id.player_container)");
        setMPlaybackContainer$snaptube_classicNormalRelease((AspectRatioFrameLayout) findViewById2);
        View findViewById3 = view.findViewById(R.id.playback_gesture_detector);
        cr3.e(findViewById3, "view.findViewById(R.id.playback_gesture_detector)");
        setMGestureDetectorView$snaptube_classicNormalRelease((PlaybackGestureDetectorView) findViewById3);
    }

    public final void y(Context context, AttributeSet attributeSet) {
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        LayoutInflater.from(context).inflate(R.layout.ad_playback_view_components, this);
        x(this);
        setCallback(new a(this, c.a));
    }

    public final boolean z() {
        if (getControlView().a() == PlaybackControlView.ComponentType.LANDSCAPE) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPlaybackView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        this.i = 1;
        this.k = new Runnable() { // from class: o.va
            @Override // java.lang.Runnable
            public final void run() {
                AdPlaybackView.A(AdPlaybackView.this);
            }
        };
        y(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPlaybackView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        this.i = 1;
        this.k = new Runnable() { // from class: o.va
            @Override // java.lang.Runnable
            public final void run() {
                AdPlaybackView.A(AdPlaybackView.this);
            }
        };
        y(context, attributeSet);
    }
}
