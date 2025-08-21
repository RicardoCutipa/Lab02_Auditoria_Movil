package com.snaptube.mixed_list.view.card;

import android.app.ActivityOptions;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.mixed_list.view.AnimShareLayout;
import com.snaptube.mixed_list.view.SlideFollowView;
import com.snaptube.mixed_list.view.card.PlayableViewHolder;
import com.snaptube.mixed_list.view.card.immerse.ImmersiveFocusDelegate;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardData;
import com.wandoujia.em.common.protomodel.VideoCardData;
import java.util.Map;
import javax.inject.Inject;
import o.ce3;
import o.cr3;
import o.dd8;
import o.fb1;
import o.i14;
import o.ic3;
import o.ie3;
import o.l66;
import o.lb3;
import o.mi0;
import o.mk3;
import o.nf1;
import o.q18;
import o.qr7;
import o.qs5;
import o.ra3;
import o.sa3;
import o.td3;
import o.tu2;
import o.vc3;
import o.vu2;
import o.vv7;
import o.vz3;
import o.w3;
import o.xe3;
import org.jetbrains.annotations.Nullable;
import rx.c;
/* loaded from: classes3.dex */
public class PlayableViewHolder extends vz3 implements ra3, ce3, lb3 {
    public boolean A0;
    public final View S;
    public final boolean T;
    public final /* synthetic */ ImmersiveFocusDelegate U;
    public final ImageView V;
    public SlideFollowView W;
    public ImageView X;
    public ImageView Y;
    public LinearLayout Z;
    public TextView f0;
    public TextView v0;
    public ConstraintLayout w0;
    @Inject
    public l66 x0;
    public qr7 y0;
    public final i14 z0;

    /* loaded from: classes3.dex */
    public interface a {
        void u(PlayableViewHolder playableViewHolder);
    }

    public /* synthetic */ PlayableViewHolder(RxFragment rxFragment, View view, vc3 vc3Var, boolean z, int i, nf1 nf1Var) {
        this(rxFragment, view, vc3Var, (i & 8) != 0 ? false : z);
    }

    public static final void P1(PlayableViewHolder playableViewHolder) {
        cr3.f(playableViewHolder, "this$0");
        playableViewHolder.O1();
    }

    public static final void V1(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void W1(Throwable th) {
        ProductionEnv.throwExceptForDebugging(th);
    }

    public static final void c2(PlayableViewHolder playableViewHolder, ImageView imageView, View view) {
        cr3.f(playableViewHolder, "this$0");
        cr3.f(imageView, "$this_apply");
        playableViewHolder.Z1(imageView);
    }

    public static /* synthetic */ boolean l2(PlayableViewHolder playableViewHolder, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            return playableViewHolder.k2(i, z, z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPlay");
    }

    public static final void m2(PlayableViewHolder playableViewHolder) {
        ImageView imageView = playableViewHolder.Y;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        CardData cardData = playableViewHolder.r.data;
        cr3.e(cardData, "card.data");
        if (!(cardData instanceof VideoCardData)) {
            cardData = null;
        }
        VideoCardData videoCardData = (VideoCardData) cardData;
        if (videoCardData != null) {
            videoCardData.setHasPlayed(true);
        }
    }

    public static final void o2(PlayableViewHolder playableViewHolder) {
        cr3.f(playableViewHolder, "this$0");
        playableViewHolder.O1();
    }

    @Override // o.bw0, o.uh3
    public void B() {
        e0();
    }

    @Override // o.bw0, o.la3
    public boolean D() {
        if (!super.D()) {
            return false;
        }
        return true;
    }

    @Override // o.lb3
    public void E() {
        this.U.E();
    }

    @Override // o.lb3
    public boolean G() {
        return this.U.G();
    }

    @Override // o.ra3
    public int K1() {
        return getAdapterPosition();
    }

    @Override // o.rc3
    public void M(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        n1(view);
    }

    @Override // o.ce3
    public void N0() {
        ce3.a.h(this);
    }

    public void N1(VideoDetailInfo videoDetailInfo) {
        cr3.f(videoDetailInfo, "video");
    }

    public final void O1() {
        sa3 R1;
        if (this.T && !this.A0 && !a0()) {
            sa3 R12 = R1();
            if (R12 == null || !R12.l()) {
                RecyclerView X = X();
                if (X != null && X.getScrollState() == 0) {
                    VideoDetailInfo T1 = T1();
                    if (T1 != null && (R1 = R1()) != null) {
                        R1.P(this, T1, 0);
                    }
                    this.A0 = true;
                    return;
                }
                q18.a.post(new Runnable() { // from class: o.ms5
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlayableViewHolder.P1(PlayableViewHolder.this);
                    }
                });
            }
        }
    }

    @Override // o.ce3
    public void P0() {
        ce3.a.a(this);
    }

    public final TextView Q1() {
        return this.v0;
    }

    public final sa3 R1() {
        return (sa3) this.z0.getValue();
    }

    @Override // o.ic3
    public ViewGroup S0() {
        return x1();
    }

    public final ImageView S1() {
        return this.Y;
    }

    @Override // o.ic3
    public void T() {
        e2(0);
        sa3 R1 = R1();
        if (R1 != null) {
            R1.L(this);
        }
        qr7 qr7Var = this.y0;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
    }

    public final VideoDetailInfo T1() {
        VideoDetailInfo videoDetailInfo = this.C;
        if (videoDetailInfo == null && (videoDetailInfo = IntentDecoder.b(this.r)) == null) {
            return null;
        }
        videoDetailInfo.T = String.valueOf(mi0.s((Fragment) this.d.get(), this.r, getAdapterPosition()));
        videoDetailInfo.V = C();
        return videoDetailInfo;
    }

    @Override // o.ra3
    public Fragment U0() {
        return (Fragment) this.d.get();
    }

    public boolean U1() {
        sa3 R1 = R1();
        if (R1 != null) {
            return R1.b();
        }
        return false;
    }

    @Override // o.ic3
    public boolean V0() {
        ic3 ic3Var;
        sa3 R1 = R1();
        if (R1 != null) {
            ic3Var = R1.D();
        } else {
            ic3Var = null;
        }
        return cr3.a(ic3Var, this);
    }

    @Override // o.wu4
    public RecyclerView X() {
        MixedListFragment mixedListFragment;
        Object obj = this.d.get();
        if (obj instanceof MixedListFragment) {
            mixedListFragment = (MixedListFragment) obj;
        } else {
            mixedListFragment = null;
        }
        if (mixedListFragment == null) {
            return null;
        }
        return mixedListFragment.w3();
    }

    public final void X1() {
        sa3 R1 = R1();
        if (R1 == null) {
            return;
        }
        if (!cr3.a(R1.D(), this)) {
            l2(this, 1, true, false, 4, null);
        } else if (U1()) {
            ImageView imageView = this.Y;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            b2(true);
        } else {
            ImageView imageView2 = this.Y;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            d2();
        }
    }

    @Override // o.wd3
    public void Y1(int i) {
        ic3 ic3Var;
        sa3 R1 = R1();
        if (R1 != null) {
            ic3Var = R1.D();
        } else {
            ic3Var = null;
        }
        if (cr3.a(ic3Var, this)) {
            sa3 R12 = R1();
            if (R12 != null && R12.p()) {
                m2(this);
                return;
            }
            ImageView imageView = this.Y;
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        m2(this);
        l2(this, i, false, false, 4, null);
    }

    public final void Z1(View view) {
        if (j2()) {
            onClick(view);
        } else {
            X1();
        }
    }

    @Override // o.ce3
    public void a(int i, int i2) {
        ce3.a.k(this, i, i2);
    }

    public void a2(boolean z) {
        RxFragment rxFragment;
        RecyclerView w3;
        if (!z && (this.d.get() instanceof MixedListFragment) && !this.T && (rxFragment = (RxFragment) this.d.get()) != null) {
            if (!(rxFragment instanceof MixedListFragment)) {
                rxFragment = null;
            }
            MixedListFragment mixedListFragment = (MixedListFragment) rxFragment;
            if (mixedListFragment != null && (w3 = mixedListFragment.w3()) != null) {
                w3.smoothScrollToPosition(getAdapterPosition());
            }
        }
    }

    @Override // o.ce3
    public void b() {
        ce3.a.i(this);
    }

    @Override // o.bw0, o.wu4
    public void b0() {
        super.b0();
        if (this.T) {
            this.A0 = false;
            sa3 R1 = R1();
            if (R1 != null) {
                R1.B(this);
            }
        }
    }

    public void b2(boolean z) {
        sa3 R1 = R1();
        if (R1 != null) {
            R1.Y(z);
        }
    }

    @Override // o.ce3
    public void c(Exception exc) {
        ce3.a.c(this, exc);
    }

    @Override // o.ce3
    public void c1() {
        ce3.a.d(this);
    }

    @Override // o.ce3
    public void d(VideoInfo videoInfo) {
        ce3.a.j(this, videoInfo);
    }

    public void d2() {
        sa3 R1 = R1();
        if (R1 != null) {
            R1.resume();
        }
    }

    @Override // o.wd3
    public void e0() {
        sa3 R1 = R1();
        if (R1 != null) {
            R1.B(this);
        }
    }

    public void e2(int i) {
        this.V.setVisibility(i);
        TextView textView = this.f0;
        if (textView != null) {
            textView.setVisibility(i);
        }
        ImageView imageView = this.Y;
        if (imageView != null) {
            imageView.setVisibility(i);
        }
        LinearLayout linearLayout = this.Z;
        if (linearLayout != null) {
            linearLayout.setVisibility(i);
        }
        ImageView imageView2 = this.X;
        if (imageView2 != null) {
            imageView2.setVisibility(i);
        }
        TextView textView2 = this.v0;
        if (textView2 != null) {
            textView2.setVisibility(i);
        }
    }

    @Override // o.ce3
    public void f(ie3 ie3Var, ie3 ie3Var2) {
        ce3.a.f(this, ie3Var, ie3Var2);
    }

    public final void f2(TextView textView) {
        this.v0 = textView;
    }

    @Override // o.kq4
    public void g1(Intent intent) {
        Map b;
        Object obj;
        String obj2;
        cr3.f(intent, "intent");
        super.g1(intent);
        VideoDetailInfo videoDetailInfo = this.C;
        String str = "";
        intent.putExtra("card_pos", (videoDetailInfo == null || (r0 = videoDetailInfo.T) == null) ? "" : "");
        VideoDetailInfo videoDetailInfo2 = this.C;
        if (videoDetailInfo2 != null && (b = videoDetailInfo2.b()) != null && (obj = b.get("trigger_pos")) != null && (obj2 = obj.toString()) != null) {
            str = obj2;
        }
        intent.putExtra("trigger_pos", str);
    }

    public final void g2(boolean z) {
        sa3 R1 = R1();
        if (R1 != null) {
            R1.m(z);
        }
    }

    @Override // o.j24
    public Lifecycle getLifecycle() {
        Lifecycle lifecycle;
        RxFragment rxFragment = (RxFragment) this.d.get();
        if (rxFragment != null) {
            lifecycle = rxFragment.getLifecycle();
        } else {
            lifecycle = null;
        }
        cr3.c(lifecycle);
        return lifecycle;
    }

    public final View getView() {
        return this.S;
    }

    @Override // o.ce3
    public void h(long j, long j2) {
        AnimShareLayout z1 = z1();
        if (z1 != null) {
            z1.p(j, j2);
        }
    }

    @Override // o.km8, o.kq4
    public boolean h1(View view, MenuItem menuItem) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(menuItem, "item");
        if (menuItem.getItemId() == R$id.action_not_interested) {
            e0();
        }
        return super.h1(view, menuItem);
    }

    public final void h2(ImageView imageView) {
        this.Y = imageView;
    }

    @Override // o.km8, o.bw0, o.uh3
    public void i() {
        ic3 ic3Var;
        sa3 R1 = R1();
        if (R1 != null) {
            ic3Var = R1.D();
        } else {
            ic3Var = null;
        }
        if (cr3.a(ic3Var, this)) {
            return;
        }
        super.i();
    }

    @Override // o.rc3
    public void j() {
        Z0();
    }

    @Override // o.ce3
    public void j1() {
        td3 td3Var;
        e0();
        Object obj = this.d.get();
        if (obj instanceof td3) {
            td3Var = (td3) obj;
        } else {
            td3Var = null;
        }
        if (td3Var != null) {
            td3.a.a(td3Var, getAdapterPosition(), false, 2, null);
        }
    }

    public boolean j2() {
        return GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean(GlobalConfig.KEY_SHOULD_CLICK_FEED_CARD_TO_DETAIL, false);
    }

    public final boolean k2(int i, boolean z, boolean z2) {
        sa3 R1;
        sa3 R12;
        if (getAdapterPosition() == -1 || !ViewCompat.isAttachedToWindow(this.itemView) || R1() == null) {
            return false;
        }
        p2(false);
        VideoDetailInfo T1 = T1();
        if (T1 == null) {
            return false;
        }
        if (z) {
            mi0.h(this.r, this.h, u0(), mi0.s((Fragment) this.d.get(), this.r, getAdapterPosition()), true, Y(this.r));
            mk3.j.b(X(), K1());
        }
        n2(T1);
        N1(T1);
        if (this.T && (R1 = R1()) != null && R1.l()) {
            if (z2 && (R12 = R1()) != null) {
                R12.J();
            }
            sa3 R13 = R1();
            if (R13 != null) {
                R13.resume();
            }
        } else {
            sa3 R14 = R1();
            if (R14 != null) {
                R14.v(this, T1, i);
            }
        }
        a2(VideoPlayInfo.isAutoPlay(i));
        return true;
    }

    @Override // o.lb3
    public void l() {
        this.U.l();
    }

    @Override // o.vz3, o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        ImageView imageView = this.Y;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        SlideFollowView slideFollowView = this.W;
        if (slideFollowView != null) {
            slideFollowView.setVisibility(8);
        }
        TextView A1 = A1();
        if (A1 != null) {
            A1.setVisibility(0);
        }
        TextView A12 = A1();
        if (A12 != null) {
            A12.setAlpha(1.0f);
        }
        ConstraintLayout constraintLayout = this.w0;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        if (this.T) {
            sa3 R1 = R1();
            if (R1 != null && R1.l() && !cr3.a(R1.D(), this)) {
                R1.x(this, false);
            }
            q18.a.post(new Runnable() { // from class: o.is5
                @Override // java.lang.Runnable
                public final void run() {
                    PlayableViewHolder.o2(PlayableViewHolder.this);
                }
            });
        }
    }

    public final void n2(VideoDetailInfo videoDetailInfo) {
        xe3 xe3Var;
        Object obj = this.d.get();
        if (obj instanceof xe3) {
            xe3Var = (xe3) obj;
        } else {
            xe3Var = null;
        }
        if (xe3Var != null) {
            xe3Var.u0(videoDetailInfo);
        }
    }

    public void p2(boolean z) {
    }

    @Override // o.lb3
    public boolean r(int i, int i2) {
        return this.U.r(i, i2);
    }

    @Override // o.kq4, o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        x1().setBackground(null);
    }

    @Override // o.ic3
    public boolean v1() {
        return ViewCompat.isAttachedToWindow(this.itemView);
    }

    @Override // o.ic3
    public void w0() {
        sa3 R1 = R1();
        if (R1 != null) {
            R1.G(this);
        }
        c g = RxBus.d().c(1066, 1067, 1102).g(RxBus.f);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.mixed_list.view.card.PlayableViewHolder$onAttached$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                sa3 R12;
                int i = dVar.a;
                if (i == 1066) {
                    sa3 R13 = PlayableViewHolder.this.R1();
                    if (R13 != null) {
                        R13.Y(false);
                    }
                } else if (i != 1067) {
                    if (i == 1102 && (R12 = PlayableViewHolder.this.R1()) != null) {
                        R12.B(PlayableViewHolder.this);
                    }
                } else {
                    sa3 R14 = PlayableViewHolder.this.R1();
                    if (R14 != null) {
                        R14.p();
                    }
                }
            }
        };
        this.y0 = g.s0(new w3() { // from class: o.ks5
            @Override // o.w3
            public final void call(Object obj) {
                PlayableViewHolder.V1(vu2.this, obj);
            }
        }, new w3() { // from class: o.ls5
            @Override // o.w3
            public final void call(Object obj) {
                PlayableViewHolder.W1((Throwable) obj);
            }
        });
    }

    @Override // o.ce3
    public void w1() {
        ce3.a.g(this);
    }

    @Override // o.km8, o.bw0
    public Intent y0(Intent intent) {
        cr3.f(intent, "intent");
        sa3 R1 = R1();
        if (R1 != null) {
            sa3.a.a(R1, this, intent, false, 4, null);
        }
        FixedAspectRatioFrameLayout x1 = x1();
        View findViewById = x1.findViewById(R$id.cover);
        if (findViewById == null) {
            Intent y0 = super.y0(intent);
            cr3.e(y0, "super.interceptIntent(intent)");
            return y0;
        }
        String string = findViewById.getContext().getString(R$string.transition_cover_to_detail);
        cr3.e(string, "animationView.context.ge…ansition_cover_to_detail)");
        findViewById.setTransitionName(string);
        Bitmap createBitmap = Bitmap.createBitmap(x1.getWidth(), x1.getHeight(), Bitmap.Config.RGB_565);
        cr3.e(createBitmap, "createBitmap(animationLa…t, Bitmap.Config.RGB_565)");
        findViewById.draw(new Canvas(createBitmap));
        x1.setBackground(new BitmapDrawable(createBitmap));
        intent.putExtra("activity_transition_bundle", ActivityOptions.makeSceneTransitionAnimation(vv7.i(findViewById.getContext()), findViewById, string).toBundle());
        Intent y02 = super.y0(intent);
        cr3.e(y02, "super.interceptIntent(intent)");
        return y02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableViewHolder(final RxFragment rxFragment, View view, vc3 vc3Var, boolean z) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.S = view;
        this.T = z;
        this.U = new ImmersiveFocusDelegate(view, null, 0.0f, 0.0f, 14, null);
        View findViewById = view.findViewById(R$id.cover);
        cr3.e(findViewById, "view.findViewById(R.id.cover)");
        this.V = (ImageView) findViewById;
        this.W = (SlideFollowView) view.findViewById(R$id.slide_follow);
        this.X = (ImageView) view.findViewById(R$id.shape_black_cover);
        final ImageView imageView = (ImageView) view.findViewById(R$id.play_btn);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.js5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PlayableViewHolder.c2(PlayableViewHolder.this, imageView, view2);
                }
            });
        } else {
            imageView = null;
        }
        this.Y = imageView;
        this.Z = (LinearLayout) view.findViewById(R$id.video_bottom_bar);
        this.f0 = (TextView) view.findViewById(R$id.hot_tag);
        this.v0 = (TextView) view.findViewById(R$id.duration);
        this.w0 = (ConstraintLayout) view.findViewById(R$id.cl_video_mark);
        this.z0 = kotlin.b.b(new tu2() { // from class: com.snaptube.mixed_list.view.card.PlayableViewHolder$mPlaybackController$2
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final sa3 invoke() {
                return qs5.f(RxFragment.this, false, 2, null);
            }
        });
        ((a) fb1.a(V())).u(this);
    }
}
