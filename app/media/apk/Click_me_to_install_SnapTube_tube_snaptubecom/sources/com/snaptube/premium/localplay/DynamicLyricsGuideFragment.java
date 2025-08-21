package com.snaptube.premium.localplay;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.base.BaseFragment;
import com.snaptube.ktx.FlowKt;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.c;
import com.snaptube.premium.helper.ForegroundTimeTrackHelper;
import com.snaptube.premium.localplay.DynamicLyricsGuideFragment;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.lyric.model.LyricsInfo;
import com.snaptube.premium.lyric.view.LpLyricsDetailView;
import com.snaptube.premium.preview.log.a;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.PopupFragment;
import java.util.HashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.az1;
import o.cr3;
import o.d88;
import o.dd8;
import o.dn7;
import o.ee4;
import o.i14;
import o.j24;
import o.k24;
import o.m03;
import o.mt8;
import o.mv2;
import o.nf1;
import o.nt8;
import o.pn2;
import o.rd5;
import o.sl4;
import o.ti6;
import o.tu2;
import o.uf4;
import o.uv2;
import o.v54;
import o.ve6;
import o.vu2;
import o.y91;
import o.yb3;
import o.yl4;
import o.yq2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 [2\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b%\u0010 J\u0019\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010\u0003JE\u0010/\u001a\"\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010-0,j\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010-`.2\b\u0010+\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\rH\u0002¢\u0006\u0004\b1\u0010\u0003R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00104\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u00104\u001a\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0016\u0010R\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010MR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006]"}, d2 = {"Lcom/snaptube/premium/localplay/DynamicLyricsGuideFragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "h3", "i3", "", "triggerPos", "g3", "(Ljava/lang/String;)V", "fileName", "r3", "Landroid/support/v4/media/MediaMetadataCompat;", TtmlNode.TAG_METADATA, "p3", "(Landroid/support/v4/media/MediaMetadataCompat;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "q3", "(Landroid/graphics/drawable/Drawable;)V", "s3", "Landroid/support/v4/media/session/PlaybackStateCompat;", RemoteConfigConstants$ResponseFieldKey.STATE, "t3", "(Landroid/support/v4/media/session/PlaybackStateCompat;)V", "o3", "triggerTag", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "d3", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;", "Z2", "Lo/yq2;", com.snaptube.player_guide.f.c, "Lo/i14;", "a3", "()Lo/yq2;", "binding", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "g", "b3", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "playbackViewModel", "Lo/az1;", h.a, "f3", "()Lo/az1;", "viewModel", "Lcom/snaptube/player_guide/IPlayerGuide;", "i", "c3", "()Lcom/snaptube/player_guide/IPlayerGuide;", "playerGuide", "Lcom/snaptube/premium/lyric/model/LyricsInfo;", "j", "Lcom/snaptube/premium/lyric/model/LyricsInfo;", "lyricsInfo", "Landroid/animation/AnimatorSet;", CampaignEx.JSON_KEY_AD_K, "Landroid/animation/AnimatorSet;", "titleAnimator", "l", "contentAnimator", "m", "buttonAnimator", "Lcom/snaptube/premium/log/model/DismissReason;", "n", "Lcom/snaptube/premium/log/model/DismissReason;", "dismissReason", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", o.a, "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "timeTrackHelper", TtmlNode.TAG_P, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nDynamicLyricsGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicLyricsGuideFragment.kt\ncom/snaptube/premium/localplay/DynamicLyricsGuideFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 Any.kt\ncom/snaptube/ktx/AnyKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n+ 6 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,349:1\n24#2:350\n84#3,6:351\n56#3,10:357\n8#4:367\n262#5,2:368\n262#5,2:370\n95#6,14:372\n95#6,14:386\n95#6,14:400\n*S KotlinDebug\n*F\n+ 1 DynamicLyricsGuideFragment.kt\ncom/snaptube/premium/localplay/DynamicLyricsGuideFragment\n*L\n64#1:350\n65#1:351,6\n66#1:357,10\n116#1:367\n215#1:368,2\n216#1:370,2\n236#1:372,14\n254#1:386,14\n272#1:400,14\n*E\n"})
/* loaded from: classes4.dex */
public final class DynamicLyricsGuideFragment extends BaseFragment {
    public static final a p = new a(null);
    public final i14 f = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricsGuideFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final yq2 invoke() {
            Object invoke = yq2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (yq2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentDynamicLyricGuideBinding");
        }
    });
    public final i14 g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricsGuideFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricsGuideFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 h;
    public final i14 i;
    public LyricsInfo j;
    public AnimatorSet k;
    public AnimatorSet l;
    public AnimatorSet m;
    public DismissReason n;

    /* renamed from: o  reason: collision with root package name */
    public ForegroundTimeTrackHelper f443o;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentManager fragmentManager, int i, String str) {
            cr3.f(fragmentManager, "fm");
            cr3.f(str, "triggerTag");
            if (fragmentManager.findFragmentByTag("DynamicLyricsGuideFragment") != null) {
                return;
            }
            DynamicLyricsGuideFragment dynamicLyricsGuideFragment = new DynamicLyricsGuideFragment();
            Bundle bundle = new Bundle();
            bundle.putString("from", str);
            dynamicLyricsGuideFragment.setArguments(bundle);
            fragmentManager.beginTransaction().replace(i, dynamicLyricsGuideFragment, "DynamicLyricsGuideFragment").commitNowAllowingStateLoss();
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
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
            TextView textView = DynamicLyricsGuideFragment.this.a3().n;
            cr3.e(textView, "binding.title");
            textView.setVisibility(0);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements Animator.AnimatorListener {
        public d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
            DynamicLyricsGuideFragment dynamicLyricsGuideFragment = DynamicLyricsGuideFragment.this;
            long startDelay = animator.getStartDelay();
            j24 viewLifecycleOwner = dynamicLyricsGuideFragment.getViewLifecycleOwner();
            cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
            k24.a(viewLifecycleOwner).f(new DynamicLyricsGuideFragment$startEnterAnim$lambda$14$lambda$13$$inlined$doOnAnimStartDelayed$1(startDelay, null, DynamicLyricsGuideFragment.this));
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements Animator.AnimatorListener {
        public e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            cr3.f(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animator");
            DynamicLyricsGuideFragment dynamicLyricsGuideFragment = DynamicLyricsGuideFragment.this;
            long startDelay = animator.getStartDelay();
            j24 viewLifecycleOwner = dynamicLyricsGuideFragment.getViewLifecycleOwner();
            cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
            k24.a(viewLifecycleOwner).f(new DynamicLyricsGuideFragment$startEnterAnim$lambda$17$lambda$16$$inlined$doOnAnimStartDelayed$1(startDelay, null, DynamicLyricsGuideFragment.this));
        }
    }

    /* loaded from: classes4.dex */
    public static final class f extends y91 {
        public final /* synthetic */ MediaMetadataCompat e;

        /* loaded from: classes4.dex */
        public static final class a extends y91 {
            public final /* synthetic */ DynamicLyricsGuideFragment d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DynamicLyricsGuideFragment dynamicLyricsGuideFragment, int i, int i2) {
                super(i, i2);
                this.d = dynamicLyricsGuideFragment;
            }

            @Override // o.ax7
            /* renamed from: a */
            public void i(Drawable drawable, d88 d88Var) {
                cr3.f(drawable, "resource");
                this.d.q3(drawable);
            }

            @Override // o.ax7
            public void p(Drawable drawable) {
            }

            @Override // o.y91, o.ax7
            public void s(Drawable drawable) {
                this.d.q3(drawable);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MediaMetadataCompat mediaMetadataCompat, int i, int i2) {
            super(i, i2);
            this.e = mediaMetadataCompat;
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            DynamicLyricsGuideFragment.this.q3(drawable);
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            if (!FragmentKt.d(DynamicLyricsGuideFragment.this)) {
                return;
            }
            ti6 v = com.bumptech.glide.a.v(DynamicLyricsGuideFragment.this.requireContext());
            cr3.e(v, "with(requireContext())");
            Context requireContext = DynamicLyricsGuideFragment.this.requireContext();
            cr3.e(requireContext, "requireContext()");
            sl4.m(v, requireContext, yl4.j(this.e), false, 4, null).E0(new a(DynamicLyricsGuideFragment.this, sl4.e(), sl4.e()));
        }
    }

    public DynamicLyricsGuideFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricsGuideFragment$viewModel$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final nt8 invoke() {
                Fragment requireParentFragment = DynamicLyricsGuideFragment.this.requireParentFragment();
                cr3.e(requireParentFragment, "requireParentFragment()");
                return requireParentFragment;
            }
        };
        this.h = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(az1.class), new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricsGuideFragment$special$$inlined$viewModels$default$1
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
        }, new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricsGuideFragment$special$$inlined$viewModels$default$2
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
        this.i = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.localplay.DynamicLyricsGuideFragment$playerGuide$2
            @Override // o.tu2
            public final IPlayerGuide invoke() {
                return m03.b0();
            }
        });
        this.k = new AnimatorSet();
        this.l = new AnimatorSet();
        this.m = new AnimatorSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaybackViewModel b3() {
        return (LocalPlaybackViewModel) this.g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IPlayerGuide c3() {
        Object value = this.i.getValue();
        cr3.e(value, "<get-playerGuide>(...)");
        return (IPlayerGuide) value;
    }

    public static /* synthetic */ HashMap e3(DynamicLyricsGuideFragment dynamicLyricsGuideFragment, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return dynamicLyricsGuideFragment.d3(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final az1 f3() {
        return (az1) this.h.getValue();
    }

    private final void h3() {
        CommonPopupView Q2;
        LiveData dismissReasonLivaData;
        LiveData playbackState;
        yb3 j0 = b3().j0();
        if (j0 != null && (playbackState = j0.getPlaybackState()) != null) {
            playbackState.i(getViewLifecycleOwner(), new b(new vu2() { // from class: com.snaptube.premium.localplay.DynamicLyricsGuideFragment$initEvents$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((PlaybackStateCompat) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable PlaybackStateCompat playbackStateCompat) {
                    DynamicLyricsGuideFragment.this.t3(playbackStateCompat);
                }
            }));
        }
        dn7 k0 = b3().k0();
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        FlowKt.c(k0, viewLifecycleOwner, null, new vu2() { // from class: com.snaptube.premium.localplay.DynamicLyricsGuideFragment$initEvents$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull String str) {
                LocalPlaybackViewModel b3;
                LiveData metadata;
                cr3.f(str, "it");
                DynamicLyricsGuideFragment dynamicLyricsGuideFragment = DynamicLyricsGuideFragment.this;
                b3 = dynamicLyricsGuideFragment.b3();
                yb3 j02 = b3.j0();
                dynamicLyricsGuideFragment.s3((j02 == null || (metadata = j02.getMetadata()) == null) ? null : (MediaMetadataCompat) metadata.f());
            }
        }, 2, null);
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof PopupFragment)) {
                parentFragment = null;
            }
            PopupFragment popupFragment = (PopupFragment) parentFragment;
            if (popupFragment != null && (Q2 = popupFragment.Q2()) != null && (dismissReasonLivaData = Q2.getDismissReasonLivaData()) != null) {
                dismissReasonLivaData.i(getViewLifecycleOwner(), new b(new vu2() { // from class: com.snaptube.premium.localplay.DynamicLyricsGuideFragment$initEvents$3
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((DismissReason) obj);
                        return dd8.a;
                    }

                    public final void invoke(DismissReason dismissReason) {
                        DynamicLyricsGuideFragment.this.n = dismissReason;
                    }
                }));
            }
        }
    }

    public static final void j3(DynamicLyricsGuideFragment dynamicLyricsGuideFragment, View view) {
        cr3.f(dynamicLyricsGuideFragment, "this$0");
        dynamicLyricsGuideFragment.g3("ad_cta_title");
    }

    public static final void k3(DynamicLyricsGuideFragment dynamicLyricsGuideFragment, View view) {
        cr3.f(dynamicLyricsGuideFragment, "this$0");
        dynamicLyricsGuideFragment.g3("material_trigger");
    }

    public static final void l3(DynamicLyricsGuideFragment dynamicLyricsGuideFragment, View view) {
        cr3.f(dynamicLyricsGuideFragment, "this$0");
        dynamicLyricsGuideFragment.g3("material_trigger");
    }

    public static final void m3(DynamicLyricsGuideFragment dynamicLyricsGuideFragment, View view) {
        cr3.f(dynamicLyricsGuideFragment, "this$0");
        dynamicLyricsGuideFragment.g3("material_trigger");
    }

    public static final void n3(DynamicLyricsGuideFragment dynamicLyricsGuideFragment, View view) {
        cr3.f(dynamicLyricsGuideFragment, "this$0");
        dynamicLyricsGuideFragment.g3("ad_cta_btn");
    }

    private final void p3(MediaMetadataCompat mediaMetadataCompat) {
        if (!FragmentKt.d(this)) {
            return;
        }
        ti6 v = com.bumptech.glide.a.v(requireContext());
        cr3.e(v, "with(requireContext())");
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        sl4.k(v, requireContext, yl4.h(mediaMetadataCompat), yl4.j(mediaMetadataCompat), false, 8, null).E0(new f(mediaMetadataCompat, sl4.e(), sl4.e()));
    }

    private final void r3(String str) {
        if (this.j != null) {
            return;
        }
        k24.a(this).f(new DynamicLyricsGuideFragment$updateLyric$1(str, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s3(MediaMetadataCompat mediaMetadataCompat) {
        MediaDescriptionCompat mediaDescriptionCompat;
        dd8 dd8Var = null;
        if (mediaMetadataCompat != null) {
            mediaDescriptionCompat = yl4.t(mediaMetadataCompat);
        } else {
            mediaDescriptionCompat = null;
        }
        if (mediaDescriptionCompat != null) {
            p3(mediaMetadataCompat);
            String h = yl4.h(mediaMetadataCompat);
            if (h != null) {
                r3(h);
                dd8Var = dd8.a;
            }
            if (dd8Var == null) {
                LpLyricsDetailView lpLyricsDetailView = a3().r;
                cr3.e(lpLyricsDetailView, "binding.viewDynamicLyric");
                lpLyricsDetailView.setVisibility(8);
                TextView textView = a3().f688o;
                cr3.e(textView, "binding.tvStaticLyric");
                textView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t3(PlaybackStateCompat playbackStateCompat) {
        String str;
        if (playbackStateCompat == null) {
            return;
        }
        LyricsInfo lyricsInfo = this.j;
        if (lyricsInfo != null) {
            str = lyricsInfo.f();
        } else {
            str = null;
        }
        if (cr3.a(str, "LRC")) {
            LpLyricsDetailView lpLyricsDetailView = a3().r;
            cr3.e(lpLyricsDetailView, "binding.viewDynamicLyric");
            uf4.a.a(lpLyricsDetailView, playbackStateCompat.getPosition(), false, 2, null);
        }
    }

    public final void Z2() {
        this.k.cancel();
        this.l.cancel();
        this.m.cancel();
        this.k.removeAllListeners();
        this.l.removeAllListeners();
        this.m.removeAllListeners();
    }

    public final yq2 a3() {
        return (yq2) this.f.getValue();
    }

    public final HashMap d3(String str, String str2) {
        HashMap hashMap = new HashMap();
        com.snaptube.premium.preview.log.b.a.a(hashMap, b3().Z());
        hashMap.put("trigger_tag", str);
        hashMap.put("trigger_pos", str2);
        return hashMap;
    }

    public final void g3(String str) {
        String str2;
        this.n = DismissReason.GUIDE;
        IPlayerGuide c3 = c3();
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_AUDIO_FULL_SCREEN_LYRIC;
        HashMap hashMap = new HashMap();
        hashMap.put(SnaptubeAdModel.KEY_HAS_CLICK_NOTIFIED, "true");
        dd8 dd8Var = dd8.a;
        Bundle arguments = getArguments();
        if (arguments != null) {
            str2 = arguments.getString("from");
        } else {
            str2 = null;
        }
        HashMap d3 = d3(str2, str);
        d3.putAll(a3().l.e());
        c3.h(playerGuideAdPos, hashMap, d3);
    }

    public final void i3() {
        a3().n.setOnClickListener(new View.OnClickListener() { // from class: o.hz1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DynamicLyricsGuideFragment.j3(DynamicLyricsGuideFragment.this, view);
            }
        });
        a3().e.setOnClickListener(new View.OnClickListener() { // from class: o.iz1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DynamicLyricsGuideFragment.k3(DynamicLyricsGuideFragment.this, view);
            }
        });
        a3().b.setOnClickListener(new View.OnClickListener() { // from class: o.jz1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DynamicLyricsGuideFragment.l3(DynamicLyricsGuideFragment.this, view);
            }
        });
        a3().c.setOnClickListener(new View.OnClickListener() { // from class: o.kz1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DynamicLyricsGuideFragment.m3(DynamicLyricsGuideFragment.this, view);
            }
        });
        a3().l.setOnClickListener(new View.OnClickListener() { // from class: o.lz1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DynamicLyricsGuideFragment.n3(DynamicLyricsGuideFragment.this, view);
            }
        });
    }

    public final void o3() {
        AnimatorSet animatorSet = this.k;
        animatorSet.cancel();
        animatorSet.setDuration(300L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(a3().n, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(a3().n, "translationY", pn2.a(40.0f), 0.0f));
        animatorSet.addListener(new c());
        animatorSet.start();
        AnimatorSet animatorSet2 = this.l;
        animatorSet2.cancel();
        animatorSet2.setDuration(300L);
        animatorSet2.setStartDelay(100L);
        animatorSet2.playTogether(ObjectAnimator.ofFloat(a3().e, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(a3().e, "translationY", pn2.a(40.0f), 0.0f), ObjectAnimator.ofFloat(a3().b, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(a3().b, "translationY", pn2.a(40.0f), 0.0f), ObjectAnimator.ofFloat(a3().c, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(a3().c, "translationY", pn2.a(40.0f), 0.0f));
        animatorSet2.addListener(new d());
        animatorSet2.start();
        AnimatorSet animatorSet3 = this.m;
        animatorSet3.cancel();
        animatorSet3.setDuration(300L);
        animatorSet3.setStartDelay(200L);
        animatorSet3.playTogether(ObjectAnimator.ofFloat(a3().l, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(a3().l, "translationY", pn2.a(40.0f), 0.0f));
        animatorSet3.addListener(new e());
        animatorSet3.start();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f443o = new ForegroundTimeTrackHelper(this);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b2 = a3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Long l;
        Z2();
        DismissReason dismissReason = this.n;
        if (dismissReason != null) {
            a.C0429a c0429a = com.snaptube.premium.preview.log.a.d;
            PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_AUDIO_FULL_SCREEN_LYRIC;
            cr3.e(playerGuideAdPos, "AD_POS_AUDIO_FULL_SCREEN_LYRIC");
            com.snaptube.premium.preview.log.a a2 = c0429a.a(playerGuideAdPos, dismissReason.toTriggerTag()).a(b3().Z());
            ForegroundTimeTrackHelper foregroundTimeTrackHelper = this.f443o;
            if (foregroundTimeTrackHelper != null) {
                l = Long.valueOf(foregroundTimeTrackHelper.a());
            } else {
                l = null;
            }
            a2.b(l).c();
        }
        a3().l.f();
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        v54 v54Var = v54.a;
        IPlayerGuide c3 = c3();
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_AUDIO_FULL_SCREEN_LYRIC;
        cr3.e(playerGuideAdPos, "AD_POS_AUDIO_FULL_SCREEN_LYRIC");
        v54Var.a(c3, playerGuideAdPos, null);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        f3().V();
        LpLyricsDetailView lpLyricsDetailView = a3().r;
        LpLyricsDetailView lpLyricsDetailView2 = a3().r;
        cr3.e(lpLyricsDetailView2, "binding.viewDynamicLyric");
        lpLyricsDetailView.setLrcLyricsPageDelegate(new ee4(lpLyricsDetailView2, 8, 11, 6.0f));
        a3().r.setInternalTouchEnabled(false);
        Bitmap y = f3().y();
        if (y != null) {
            a3().f.setImageBitmap(y);
            a3().g.setImageBitmap(y);
            a3().h.setImageBitmap(y);
        }
        a3().m.setPlayer(f3().t());
        a3().m.requestFocus();
        h3();
        i3();
        o3();
    }

    public final void q3(Drawable drawable) {
        a3().j.setImageDrawable(drawable);
        a3().k.setImageDrawable(drawable);
    }
}
