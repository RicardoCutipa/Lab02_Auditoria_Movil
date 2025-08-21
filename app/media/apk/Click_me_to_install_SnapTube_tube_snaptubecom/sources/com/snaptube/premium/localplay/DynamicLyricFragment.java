package com.snaptube.premium.localplay;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import com.bumptech.glide.Priority;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ads.view.AdPlayerView;
import com.snaptube.ktx.FlowKt;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.c;
import com.snaptube.premium.R;
import com.snaptube.premium.localplay.DynamicLyricFragment;
import com.snaptube.premium.localplay.DynamicLyricFragment$scrollViewCallback$2;
import com.snaptube.premium.localplay.DynamicLyricsGuideFragment;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.lyric.model.LyricsInfo;
import com.snaptube.premium.lyric.view.LPInterceptConstraintLayout;
import com.snaptube.premium.lyric.view.LpLyricsDetailView;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.view.SpectrumView;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.snaptube.premium.views.PopupFragment;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.ui.scrollview.ObservableScrollView;
import com.snaptube.ui.scrollview.ScrollState;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.az1;
import o.cr3;
import o.d88;
import o.dd8;
import o.dn7;
import o.hi6;
import o.i14;
import o.io7;
import o.it3;
import o.j24;
import o.k24;
import o.k93;
import o.kb0;
import o.mc8;
import o.md5;
import o.mt8;
import o.mv2;
import o.nf1;
import o.nt8;
import o.p44;
import o.q60;
import o.rd5;
import o.rf4;
import o.rj0;
import o.sf4;
import o.sl4;
import o.ti6;
import o.tu2;
import o.uf4;
import o.uv2;
import o.ve6;
import o.vu2;
import o.wh7;
import o.xi6;
import o.xm1;
import o.xq2;
import o.y91;
import o.yb3;
import o.yl4;
import o.yw1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000©\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b*\u0001U\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0001[B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010'\u001a\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004J\u0019\u00102\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00106\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u00106\u001a\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u00106\u001a\u0004\bW\u0010X¨\u0006\\"}, d2 = {"Lcom/snaptube/premium/localplay/DynamicLyricFragment;", "Lcom/snaptube/premium/views/PopupFragment;", "Lo/k93;", "<init>", "()V", "Lo/dd8;", "m3", "o3", "Landroid/support/v4/media/MediaMetadataCompat;", TtmlNode.TAG_METADATA, "u3", "(Landroid/support/v4/media/MediaMetadataCompat;)V", "s3", "", "fileName", "t3", "(Ljava/lang/String;)V", "r3", "triggerTag", "q3", "h3", "Landroid/support/v4/media/session/PlaybackStateCompat;", RemoteConfigConstants$ResponseFieldKey.STATE, "v3", "(Landroid/support/v4/media/session/PlaybackStateCompat;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroid/widget/FrameLayout$LayoutParams;", "P2", "()Landroid/widget/FrameLayout$LayoutParams;", "Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "G2", "()Lcom/snaptube/premium/viewmodel/UiDarkConfig;", "", "M2", "()Z", "onStart", "Lcom/snaptube/premium/log/model/DismissReason;", "dismissReason", "H0", "(Lcom/snaptube/premium/log/model/DismissReason;)V", "Lo/xq2;", "q", "Lo/i14;", "i3", "()Lo/xq2;", "binding", "Lo/az1;", CampaignEx.JSON_KEY_AD_R, "l3", "()Lo/az1;", "viewModel", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "s", "j3", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "playbackViewModel", "Lo/mc8;", "t", "H2", "()Lo/mc8;", "uiDarkModeViewModel", "Lcom/snaptube/premium/lyric/model/LyricsInfo;", "u", "Lcom/snaptube/premium/lyric/model/LyricsInfo;", "lyricsInfo", "Landroid/animation/AnimatorSet;", "v", "Landroid/animation/AnimatorSet;", "gotoGuideAnimator", "Lo/it3;", "w", "Lo/it3;", "gotoGuideJob", "com/snaptube/premium/localplay/DynamicLyricFragment$scrollViewCallback$2$a", SnapAdConstants.KEY_X, "k3", "()Lcom/snaptube/premium/localplay/DynamicLyricFragment$scrollViewCallback$2$a;", "scrollViewCallback", SnapAdConstants.KEY_Y, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDynamicLyricFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicLyricFragment.kt\ncom/snaptube/premium/localplay/DynamicLyricFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,350:1\n24#2:351\n56#3,10:352\n84#3,6:362\n84#3,6:368\n262#4,2:374\n262#4,2:376\n262#4,2:378\n262#4,2:380\n262#4,2:396\n262#4,2:398\n262#4,2:400\n95#5,14:382\n*S KotlinDebug\n*F\n+ 1 DynamicLyricFragment.kt\ncom/snaptube/premium/localplay/DynamicLyricFragment\n*L\n70#1:351\n71#1:352,10\n72#1:362,6\n73#1:368,6\n143#1:374,2\n144#1:376,2\n227#1:378,2\n234#1:380,2\n266#1:396,2\n270#1:398,2\n274#1:400,2\n237#1:382,14\n*E\n"})
/* loaded from: classes4.dex */
public final class DynamicLyricFragment extends PopupFragment implements k93 {
    public static final a y = new a(null);
    public final i14 q = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final xq2 invoke() {
            Object invoke = xq2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (xq2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentDynamicLyricBinding");
        }
    });
    public final i14 r;
    public final i14 s;
    public final i14 t;
    public LyricsInfo u;
    public AnimatorSet v;
    public it3 w;
    public final i14 x;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final dd8 a(FragmentManager fragmentManager) {
            cr3.f(fragmentManager, "fm");
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag("DynamicLyricFragment");
            if (findFragmentByTag == null) {
                return null;
            }
            if (!(findFragmentByTag instanceof DynamicLyricFragment)) {
                findFragmentByTag = null;
            }
            DynamicLyricFragment dynamicLyricFragment = (DynamicLyricFragment) findFragmentByTag;
            if (dynamicLyricFragment == null) {
                return null;
            }
            dynamicLyricFragment.dismiss();
            return dd8.a;
        }

        public final boolean b(FragmentManager fragmentManager) {
            cr3.f(fragmentManager, "fm");
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag("DynamicLyricFragment");
            if (findFragmentByTag != null) {
                return FragmentKt.d(findFragmentByTag);
            }
            return false;
        }

        public final void c(FragmentManager fragmentManager, String str) {
            cr3.f(fragmentManager, "fm");
            cr3.f(str, "triggerTag");
            if (fragmentManager.findFragmentByTag("DynamicLyricFragment") != null) {
                return;
            }
            DynamicLyricFragment dynamicLyricFragment = new DynamicLyricFragment();
            Bundle bundle = new Bundle();
            bundle.putString("from", str);
            dynamicLyricFragment.setArguments(bundle);
            dynamicLyricFragment.show(fragmentManager, "DynamicLyricFragment");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public b(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements Animator.AnimatorListener {
        public final /* synthetic */ String b;

        public c(String str) {
            this.b = str;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
            DynamicLyricsGuideFragment.a aVar = DynamicLyricsGuideFragment.p;
            FragmentManager childFragmentManager = DynamicLyricFragment.this.getChildFragmentManager();
            cr3.e(childFragmentManager, "childFragmentManager");
            aVar.a(childFragmentManager, R.id.fl_guide_page, this.b);
            rf4.a.b("close_music_detail_full_lyrics_popup", DismissReason.GUIDE_VIEW.toTriggerTag(), DynamicLyricFragment.this.j3().Z());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends y91 {
        public final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, int i, int i2) {
            super(i, i2);
            this.e = str;
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            DynamicLyricFragment.this.i3().g.setImageDrawable(drawable);
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            if (!FragmentKt.d(DynamicLyricFragment.this)) {
                return;
            }
            ti6 v = com.bumptech.glide.a.v(DynamicLyricFragment.this.requireContext());
            cr3.e(v, "with(requireContext())");
            Context requireContext = DynamicLyricFragment.this.requireContext();
            cr3.e(requireContext, "requireContext()");
            ((hi6) ((hi6) sl4.m(v, requireContext, this.e, false, 4, null).r0(new rj0())).c0(sl4.g())).H0(DynamicLyricFragment.this.i3().g);
        }
    }

    public DynamicLyricFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(az1.class), new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$special$$inlined$viewModels$default$3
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
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.s = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = Fragment.this.requireActivity().getViewModelStore();
                cr3.e(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                n.b defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
                cr3.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.t = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(mc8.class), new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = Fragment.this.requireActivity().getViewModelStore();
                cr3.e(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                n.b defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
                cr3.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.v = new AnimatorSet();
        this.x = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$scrollViewCallback$2

            /* loaded from: classes4.dex */
            public static final class a implements md5 {
                public final /* synthetic */ DynamicLyricFragment a;

                public a(DynamicLyricFragment dynamicLyricFragment) {
                    this.a = dynamicLyricFragment;
                }

                @Override // o.md5
                public void a(ScrollState scrollState) {
                    this.a.o3();
                }

                @Override // o.md5
                public void b(int i, boolean z, boolean z2) {
                }

                @Override // o.md5
                public void c() {
                }
            }

            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final a invoke() {
                return new a(DynamicLyricFragment.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaybackViewModel j3() {
        return (LocalPlaybackViewModel) this.s.getValue();
    }

    public static final void n3(DynamicLyricFragment dynamicLyricFragment, MediaMetadataCompat mediaMetadataCompat) {
        String str;
        String str2;
        String str3;
        cr3.f(dynamicLyricFragment, "this$0");
        String str4 = null;
        if (mediaMetadataCompat != null) {
            str = yl4.h(mediaMetadataCompat);
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            TaskInfo.ContentType contentType = TaskInfo.ContentType.AUDIO;
            if (mediaMetadataCompat != null) {
                str3 = yl4.h(mediaMetadataCompat);
            } else {
                str3 = null;
            }
            str2 = wh7.e(contentType, str3);
        } else {
            str2 = null;
        }
        if (str2 != null) {
            rf4 rf4Var = rf4.a;
            Bundle arguments = dynamicLyricFragment.getArguments();
            if (arguments != null) {
                str4 = arguments.getString("from");
            }
            rf4Var.a(str4, mediaMetadataCompat, wh7.a.i(str2));
        }
    }

    public static final void p3(DynamicLyricFragment dynamicLyricFragment, View view) {
        cr3.f(dynamicLyricFragment, "this$0");
        dynamicLyricFragment.N2(DismissReason.CLOSE_BUTTON);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v3(PlaybackStateCompat playbackStateCompat) {
        String str;
        if (playbackStateCompat == null) {
            return;
        }
        LyricsInfo lyricsInfo = this.u;
        if (lyricsInfo != null) {
            str = lyricsInfo.f();
        } else {
            str = null;
        }
        if (cr3.a(str, "LRC")) {
            LpLyricsDetailView lpLyricsDetailView = i3().p;
            cr3.e(lpLyricsDetailView, "binding.viewDynamicLyric");
            uf4.a.a(lpLyricsDetailView, playbackStateCompat.getPosition(), false, 2, null);
        }
        int state = playbackStateCompat.getState();
        if (state != 2) {
            if (state != 3) {
                SpectrumView spectrumView = i3().f682o;
                cr3.e(spectrumView, "binding.vSpectrum");
                spectrumView.setVisibility(8);
                return;
            }
            SpectrumView spectrumView2 = i3().f682o;
            cr3.e(spectrumView2, "binding.vSpectrum");
            spectrumView2.setVisibility(0);
            i3().f682o.setSelected(true);
            return;
        }
        SpectrumView spectrumView3 = i3().f682o;
        cr3.e(spectrumView3, "binding.vSpectrum");
        spectrumView3.setVisibility(0);
        i3().f682o.setSelected(false);
    }

    @Override // com.snaptube.base.BaseFragment
    public UiDarkConfig G2() {
        return new UiDarkConfig(new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$getUiDarkConfig$1
            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.TRUE;
            }
        }, null, null, null, 14, null);
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.premium.views.CommonPopupView.g
    public void H0(DismissReason dismissReason) {
        super.H0(dismissReason);
        if (dismissReason != null) {
            rf4.a.b("close_music_detail_full_lyrics_popup", dismissReason.toTriggerTag(), j3().Z());
        }
    }

    public final mc8 H2() {
        return (mc8) this.t.getValue();
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public boolean M2() {
        return false;
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public FrameLayout.LayoutParams P2() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final void h3() {
        it3 it3Var;
        it3 it3Var2 = this.w;
        if (it3Var2 != null && it3Var2.isActive() && (it3Var = this.w) != null) {
            it3.a.a(it3Var, null, 1, null);
        }
    }

    public final xq2 i3() {
        return (xq2) this.q.getValue();
    }

    public final DynamicLyricFragment$scrollViewCallback$2.a k3() {
        return (DynamicLyricFragment$scrollViewCallback$2.a) this.x.getValue();
    }

    public final az1 l3() {
        return (az1) this.r.getValue();
    }

    public final void m3() {
        LiveData playbackState;
        yb3 j0 = j3().j0();
        if (j0 != null && (playbackState = j0.getPlaybackState()) != null) {
            playbackState.i(getViewLifecycleOwner(), new b(new vu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$initEvents$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((PlaybackStateCompat) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable PlaybackStateCompat playbackStateCompat) {
                    DynamicLyricFragment.this.v3(playbackStateCompat);
                }
            }));
        }
        dn7 k0 = j3().k0();
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        FlowKt.c(k0, viewLifecycleOwner, null, new vu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$initEvents$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull String str) {
                LiveData metadata;
                cr3.f(str, "it");
                DynamicLyricFragment dynamicLyricFragment = DynamicLyricFragment.this;
                yb3 j02 = dynamicLyricFragment.j3().j0();
                dynamicLyricFragment.u3((j02 == null || (metadata = j02.getMetadata()) == null) ? null : (MediaMetadataCompat) metadata.f());
            }
        }, 2, null);
    }

    public final void o3() {
        rf4.c(rf4.a, "slide_music_detail_full_lyrics", null, j3().Z(), 2, null);
        q3("slide_music_detail_full_lyrics");
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b2 = i3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.v.cancel();
        h3();
        i3().p.G();
        i3().j.f(k3());
        H2().t(new UiDarkConfig(null, null, null, null, 15, null));
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        LiveData metadata;
        super.onStart();
        yb3 j0 = j3().j0();
        if (j0 != null && (metadata = j0.getMetadata()) != null) {
            j24 viewLifecycleOwner = getViewLifecycleOwner();
            cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
            p44.c(metadata, viewLifecycleOwner, new rd5() { // from class: o.gz1
                @Override // o.rd5
                public final void onChanged(Object obj) {
                    DynamicLyricFragment.n3(DynamicLyricFragment.this, (MediaMetadataCompat) obj);
                }
            });
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Q2().setFullScreenEnable(true);
        Q2().k();
        FrameLayout frameLayout = i3().k;
        cr3.e(frameLayout, "binding.toolbar");
        io7.f(frameLayout, true, false, true, 2, null);
        ObservableScrollView observableScrollView = i3().j;
        cr3.e(observableScrollView, "binding.scrollStaticLyric");
        io7.f(observableScrollView, false, true, true, 1, null);
        i3().k.setOnClickListener(new View.OnClickListener() { // from class: o.fz1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DynamicLyricFragment.p3(DynamicLyricFragment.this, view2);
            }
        });
        i3().p.setOnTouchScrolled(new vu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$onViewCreated$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return dd8.a;
            }

            public final void invoke(float f) {
                DynamicLyricFragment.this.h3();
            }
        });
        i3().p.setOnTouchFinished(new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$onViewCreated$3
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m144invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m144invoke() {
                DynamicLyricFragment.this.o3();
            }
        });
        i3().p.setOnPlayClick(new vu2() { // from class: com.snaptube.premium.localplay.DynamicLyricFragment$onViewCreated$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((sf4) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull sf4 sf4Var) {
                cr3.f(sf4Var, "it");
                yb3 j0 = DynamicLyricFragment.this.j3().j0();
                if (j0 != null) {
                    j0.seekTo(sf4Var.d());
                }
            }
        });
        i3().j.a(k3());
        i3().i.setPlayer(l3().t());
        i3().i.requestFocus();
        m3();
    }

    public final void q3(String str) {
        h3();
        r3();
        i3().f.setImageBitmap(l3().y());
        AdPlayerView adPlayerView = i3().i;
        cr3.e(adPlayerView, "binding.playerView");
        adPlayerView.setVisibility(8);
        this.v.cancel();
        this.v.setDuration(300L);
        this.v.addListener(new c(str));
        this.v.playTogether(ObjectAnimator.ofFloat(i3().h, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(i3().b, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(i3().n, "alpha", 0.0f, 0.6f));
        this.v.start();
    }

    public final void r3() {
        LiveData metadata;
        LiveData playbackState;
        yb3 j0 = j3().j0();
        if (j0 != null && (playbackState = j0.getPlaybackState()) != null) {
            playbackState.o(getViewLifecycleOwner());
        }
        yb3 j02 = j3().j0();
        if (j02 != null && (metadata = j02.getMetadata()) != null) {
            metadata.o(getViewLifecycleOwner());
        }
        l3().W();
        l3().S(i3().i.getCurrentFrameSmall());
        l3().T(i3().p.getSelectedItem());
        LPInterceptConstraintLayout lPInterceptConstraintLayout = i3().h;
        cr3.e(lPInterceptConstraintLayout, "binding.lyricViewContainer");
        lPInterceptConstraintLayout.setVisibility(8);
    }

    public final void s3(MediaMetadataCompat mediaMetadataCompat) {
        if (!FragmentKt.d(this)) {
            return;
        }
        q60 r0 = ((xi6) ((xi6) ((xi6) ((xi6) new xi6().c()).i(xm1.b)).o0(true)).g0(Priority.LOW)).r0(new kb0(25, 10));
        cr3.e(r0, "RequestOptions()\n      .…urTransformation(25, 10))");
        String h = yl4.h(mediaMetadataCompat);
        String j = yl4.j(mediaMetadataCompat);
        ti6 v = com.bumptech.glide.a.v(requireContext());
        cr3.e(v, "with(requireContext())");
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        ((hi6) ((hi6) sl4.j(v, requireContext, h, j, false).a((xi6) r0).e0(R.drawable.local_play_music_bg_gradient)).m(R.drawable.local_play_music_bg_gradient)).Y0(yw1.k(500)).H0(i3().f);
        ti6 v2 = com.bumptech.glide.a.v(requireContext());
        cr3.e(v2, "with(requireContext())");
        Context requireContext2 = requireContext();
        cr3.e(requireContext2, "requireContext()");
        ((hi6) sl4.k(v2, requireContext2, h, j, false, 8, null).r0(new rj0())).E0(new d(j, sl4.g(), sl4.g()));
    }

    public final void t3(String str) {
        if (this.u != null) {
            return;
        }
        k24.a(this).f(new DynamicLyricFragment$updateLyric$1(str, this, null));
        this.w = k24.a(this).f(new DynamicLyricFragment$updateLyric$2(this, null));
    }

    public final void u3(MediaMetadataCompat mediaMetadataCompat) {
        MediaDescriptionCompat mediaDescriptionCompat;
        dd8 dd8Var = null;
        if (mediaMetadataCompat != null) {
            mediaDescriptionCompat = yl4.t(mediaMetadataCompat);
        } else {
            mediaDescriptionCompat = null;
        }
        if (mediaDescriptionCompat != null) {
            s3(mediaMetadataCompat);
            i3().l.setText(mediaDescriptionCompat.getTitle());
            String h = yl4.h(mediaMetadataCompat);
            if (h != null) {
                t3(h);
                dd8Var = dd8.a;
            }
            if (dd8Var == null) {
                LpLyricsDetailView lpLyricsDetailView = i3().p;
                cr3.e(lpLyricsDetailView, "binding.viewDynamicLyric");
                lpLyricsDetailView.setVisibility(8);
                ObservableScrollView observableScrollView = i3().j;
                cr3.e(observableScrollView, "binding.scrollStaticLyric");
                observableScrollView.setVisibility(8);
            }
        }
    }
}
