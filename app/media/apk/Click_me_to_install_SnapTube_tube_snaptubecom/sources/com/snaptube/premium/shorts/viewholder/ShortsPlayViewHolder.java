package com.snaptube.premium.shorts.viewholder;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.exoplayer.impl.VideoCreator;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.mixed_list.api.AnnotationEntry;
import com.snaptube.mixed_list.view.card.PlayableViewHolder;
import com.snaptube.premium.R;
import com.snaptube.premium.shorts.ShortsPlayViewModel;
import com.snaptube.premium.shorts.view.ShortsPlaybackView;
import com.snaptube.premium.shorts.viewholder.ShortsPlayViewHolder;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.snaptube.util.ProductionEnv;
import com.snaptube.util.ViewExtKt;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.ref.WeakReference;
import o.ca3;
import o.cr3;
import o.dd8;
import o.dg3;
import o.dq8;
import o.ev8;
import o.f70;
import o.hb9;
import o.hi6;
import o.i14;
import o.j24;
import o.mt8;
import o.nf1;
import o.nt8;
import o.qi0;
import o.qw1;
import o.ri0;
import o.sa3;
import o.tu2;
import o.vc3;
import o.ve6;
import o.x97;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ShortsPlayViewHolder extends PlayableViewHolder implements dg3, ca3 {
    public static final a F0 = new a(null);
    public final i14 B0;
    public final qi0 C0;
    public String D0;
    public boolean E0;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortsPlayViewHolder(@NotNull final RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var, false);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.shorts.viewholder.ShortsPlayViewHolder$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.B0 = FragmentViewModelLazyKt.createViewModelLazy(rxFragment, ve6.b(ShortsPlayViewModel.class), new tu2() { // from class: com.snaptube.premium.shorts.viewholder.ShortsPlayViewHolder$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = ((nt8) tu2.this.invoke()).getViewModelStore();
                cr3.e(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.snaptube.premium.shorts.viewholder.ShortsPlayViewHolder$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                Object invoke = tu2.this.invoke();
                d dVar = invoke instanceof d ? (d) invoke : null;
                n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = rxFragment.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        qi0 a2 = qi0.a(view);
        cr3.e(a2, "bind(view)");
        this.C0 = a2;
    }

    public static final void A2(ShortsPlayViewHolder shortsPlayViewHolder, Card card, View view) {
        cr3.f(shortsPlayViewHolder, "this$0");
        shortsPlayViewHolder.x2(card);
    }

    public static final void z2(ShortsPlayViewHolder shortsPlayViewHolder, Card card, View view) {
        cr3.f(shortsPlayViewHolder, "this$0");
        shortsPlayViewHolder.x2(card);
    }

    public final void B2() {
        this.C.g = v2(this.r);
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder, o.ce3
    public void N0() {
        String str;
        VideoDetailInfo videoDetailInfo = this.C;
        String str2 = null;
        if (videoDetailInfo != null) {
            str = videoDetailInfo.n;
        } else {
            str = null;
        }
        ProductionEnv.d("ShortsPlayViewHolder", "onPlaybackStarted " + str);
        y2();
        RxFragment rxFragment = (RxFragment) this.d.get();
        if (rxFragment != null) {
            if (!(rxFragment instanceof x97)) {
                rxFragment = null;
            }
            x97 x97Var = (x97) rxFragment;
            if (x97Var != null) {
                int adapterPosition = getAdapterPosition();
                VideoDetailInfo videoDetailInfo2 = this.C;
                if (videoDetailInfo2 != null) {
                    str2 = videoDetailInfo2.b;
                }
                x97Var.v0(adapterPosition, str2);
            }
        }
    }

    @Override // o.bw0, o.wu4, o.ln6
    public void P() {
        super.P();
        this.C0.i.setHolderAttachedToWindow(true);
    }

    @Override // o.bw0, o.wu4, o.ln6
    public void Q() {
        this.C0.i.setHolderAttachedToWindow(false);
        super.Q();
    }

    @Override // o.bw0
    public void T0(ImageView imageView, AnnotationEntry annotationEntry, String str, boolean z) {
        cr3.f(imageView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (str != null && str.length() != 0) {
            if (annotationEntry != null && annotationEntry.c == 20002) {
                RxFragment rxFragment = (RxFragment) this.d.get();
                if (rxFragment != null) {
                    qw1 qw1Var = (qw1) ((hi6) ((hi6) com.bumptech.glide.a.x(rxFragment).y(str).j()).o0(true)).E0(new qw1(imageView));
                    return;
                }
                return;
            }
            super.T0(imageView, annotationEntry, str, z);
            return;
        }
        super.T0(imageView, annotationEntry, str, z);
    }

    @Override // o.wu4
    public String Y(Card card) {
        return v2(card);
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder, o.wd3
    public void Y1(int i) {
        String str;
        VideoDetailInfo videoDetailInfo = this.C;
        if (videoDetailInfo != null && (str = videoDetailInfo.n) != null) {
            dq8.a.b(str);
        }
        super.Y1(i);
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder, o.ce3
    public void a(int i, int i2) {
        super.a(i, i2);
        if (!this.E0) {
            this.E0 = true;
            t2();
        }
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder, o.ce3
    public void c(Exception exc) {
        cr3.f(exc, "exception");
        super.c(exc);
        e2(8);
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder, o.ce3
    public void d(VideoInfo videoInfo) {
        super.d(videoInfo);
        e2(8);
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder, o.ce3
    public void j1() {
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder, o.vz3, o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(final Card card) {
        String str;
        String a2;
        super.m(card);
        VideoDetailInfo videoDetailInfo = this.C;
        if (videoDetailInfo == null) {
            return;
        }
        this.E0 = false;
        B2();
        y2();
        VideoCreator videoCreator = videoDetailInfo.H;
        if (videoCreator != null && (a2 = videoCreator.a()) != null) {
            ((hi6) ((hi6) com.bumptech.glide.a.v(V()).y(a2).e0(R.drawable.svg_icon_default_avatar)).f()).H0(this.C0.b);
        }
        TextView textView = this.C0.l;
        String str2 = this.D0;
        if (str2 != null && str2.length() != 0) {
            str = this.D0;
        } else {
            str = videoDetailInfo.l;
        }
        textView.setText(str);
        this.C0.b.setOnClickListener(new View.OnClickListener() { // from class: o.n97
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortsPlayViewHolder.z2(ShortsPlayViewHolder.this, card, view);
            }
        });
        this.C0.l.setOnClickListener(new View.OnClickListener() { // from class: o.o97
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortsPlayViewHolder.A2(ShortsPlayViewHolder.this, card, view);
            }
        });
        qi0 qi0Var = this.C0;
        ShortsPlaybackView shortsPlaybackView = qi0Var.i;
        ProgressBar progressBar = qi0Var.k;
        cr3.e(progressBar, "binding.shortsPlayLoading");
        shortsPlaybackView.setOutsideLoadingProgressBar(progressBar);
        AppCompatImageView appCompatImageView = this.C0.g;
        cr3.e(appCompatImageView, "binding.ivDownload");
        ViewExtKt.g(appCompatImageView, hb9.p(V()));
    }

    @Override // o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, final f70 f70Var) {
        cr3.f(activity, "activity");
        cr3.f(imageView, "startView");
        cr3.f(view, "endView");
        cr3.f(str, "coverUrl");
        cr3.f(f70Var, "downloadEvent");
        ViewAnimatorHelper.u(activity, imageView, view, str, ev8.c(this.C0.e), 0.2f, new tu2() { // from class: com.snaptube.premium.shorts.viewholder.ShortsPlayViewHolder$startDownloadAnim$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m196invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m196invoke() {
                WeakReference weakReference;
                f70 f70Var2 = f70.this;
                weakReference = this.d;
                f70Var2.c((j24) weakReference.get());
            }
        });
    }

    @Override // o.km8, o.bw0, android.view.View.OnClickListener
    public void onClick(View view) {
        X1();
    }

    public final void t2() {
        int height = this.C0.f.getHeight();
        if (height > this.C0.d.getHeight() * 0.8f && height < this.C0.d.getHeight()) {
            ViewGroup.LayoutParams layoutParams = this.C0.f.getLayoutParams();
            cr3.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).gravity = 80;
            ViewGroup.LayoutParams layoutParams2 = this.C0.e.getLayoutParams();
            cr3.d(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams2).gravity = 80;
            this.C0.d.requestLayout();
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = this.C0.f.getLayoutParams();
        cr3.d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
        ViewGroup.LayoutParams layoutParams4 = this.C0.e.getLayoutParams();
        cr3.d(layoutParams4, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams4).gravity = 17;
        this.C0.d.requestLayout();
    }

    public final boolean u2() {
        sa3 R1 = R1();
        if (R1 == null || cr3.a(R1.D(), this)) {
            return false;
        }
        PlayableViewHolder.l2(this, 1, false, false, 4, null);
        return true;
    }

    @Override // o.ca3
    public ImageView v() {
        return this.C0.e;
    }

    public final String v2(Card card) {
        String str;
        String m = ri0.m(card);
        if (getAdapterPosition() > 0) {
            str = "/next_video";
        } else {
            str = "";
        }
        return m + "/shorts_video_detail" + str;
    }

    @Override // com.snaptube.mixed_list.view.card.PlayableViewHolder, o.ic3
    public void w0() {
        super.w0();
        qi0 qi0Var = this.C0;
        qi0Var.i.setOutsideViews(qi0Var.j);
    }

    public final ShortsPlayViewModel w2() {
        return (ShortsPlayViewModel) this.B0.getValue();
    }

    public final void x2(Card card) {
        String d;
        VideoCreator videoCreator;
        VideoDetailInfo videoDetailInfo = this.C;
        if (videoDetailInfo == null || (videoCreator = videoDetailInfo.H) == null || (d = videoCreator.b()) == null) {
            d = ri0.d(card, 20023);
        }
        S(V(), this, card, d);
    }

    public final void y2() {
        VideoDetailInfo videoDetailInfo = this.C;
        if (videoDetailInfo != null && videoDetailInfo.H == null) {
            ShortsPlayViewModel w2 = w2();
            String str = videoDetailInfo.b;
            cr3.e(str, "video.videoId");
            w2.h0(str);
            this.D0 = videoDetailInfo.l;
        }
    }
}
