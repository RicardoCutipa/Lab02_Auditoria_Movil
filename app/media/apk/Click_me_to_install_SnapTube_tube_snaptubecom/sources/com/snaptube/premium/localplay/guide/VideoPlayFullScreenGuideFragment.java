package com.snaptube.premium.localplay.guide;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.n;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.mixed_list.widget.FixedAspectRatioFrameLayout;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.c;
import com.snaptube.premium.R;
import com.snaptube.premium.helper.ForegroundTimeTrackHelper;
import com.snaptube.premium.localplay.guide.VideoPlayFullScreenGuideFragment;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.preview.guide.view.PlayGuideButton;
import com.snaptube.premium.preview.log.a;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.views.PopupFragment;
import com.wandoujia.base.utils.RxBus;
import java.util.HashMap;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.at2;
import o.az3;
import o.cr3;
import o.dd8;
import o.i14;
import o.io7;
import o.m03;
import o.mp3;
import o.mt8;
import o.nf1;
import o.rb7;
import o.tu2;
import o.v54;
import o.ve6;
import o.yb3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 A2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ9\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bj\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\f`\r2\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003J\u0019\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010\u0003J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lcom/snaptube/premium/localplay/guide/VideoPlayFullScreenGuideFragment;", "Lcom/snaptube/premium/views/PopupFragment;", "<init>", "()V", "Lo/dd8;", "r3", "", "triggerPos", "o3", "(Ljava/lang/String;)V", "triggerTag", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "j3", "(Ljava/lang/String;)Ljava/util/HashMap;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "M2", "()Z", "onDestroyView", "Lcom/snaptube/premium/log/model/DismissReason;", "dismissReason", "H0", "(Lcom/snaptube/premium/log/model/DismissReason;)V", "Landroid/widget/FrameLayout$LayoutParams;", "P2", "()Landroid/widget/FrameLayout$LayoutParams;", "n3", "m3", "d3", "(Landroid/view/View;)V", "Lo/at2;", "q", "Lo/i14;", "h3", "()Lo/at2;", "binding", "Lcom/snaptube/player_guide/IPlayerGuide;", CampaignEx.JSON_KEY_AD_R, "i3", "()Lcom/snaptube/player_guide/IPlayerGuide;", "playerGuide", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "s", "l3", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "videoPlayViewModel", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "t", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "timeTrackHelper", "u", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoPlayFullScreenGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayFullScreenGuideFragment.kt\ncom/snaptube/premium/localplay/guide/VideoPlayFullScreenGuideFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,245:1\n24#2:246\n84#3,6:247\n*S KotlinDebug\n*F\n+ 1 VideoPlayFullScreenGuideFragment.kt\ncom/snaptube/premium/localplay/guide/VideoPlayFullScreenGuideFragment\n*L\n40#1:246\n42#1:247,6\n*E\n"})
/* loaded from: classes4.dex */
public final class VideoPlayFullScreenGuideFragment extends PopupFragment {
    public static final a u = new a(null);
    public final i14 q = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoPlayFullScreenGuideFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final at2 invoke() {
            Object invoke = at2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (at2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentVideoPlayFullScreenGuideBinding");
        }
    });
    public final i14 r = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoPlayFullScreenGuideFragment$playerGuide$2
        @Override // o.tu2
        public final IPlayerGuide invoke() {
            return m03.b0();
        }
    });
    public final i14 s = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoPlayFullScreenGuideFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoPlayFullScreenGuideFragment$special$$inlined$activityViewModels$default$2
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
    public ForegroundTimeTrackHelper t;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentManager fragmentManager) {
            cr3.f(fragmentManager, "fm");
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag("FullScreenGuide");
            if (findFragmentByTag != null) {
                if (!(findFragmentByTag instanceof VideoPlayFullScreenGuideFragment)) {
                    findFragmentByTag = null;
                }
                VideoPlayFullScreenGuideFragment videoPlayFullScreenGuideFragment = (VideoPlayFullScreenGuideFragment) findFragmentByTag;
                if (videoPlayFullScreenGuideFragment != null) {
                    videoPlayFullScreenGuideFragment.dismiss();
                }
            }
        }

        public final PopupFragment b(boolean z) {
            VideoPlayFullScreenGuideFragment videoPlayFullScreenGuideFragment = new VideoPlayFullScreenGuideFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_short_video", z);
            videoPlayFullScreenGuideFragment.setArguments(bundle);
            return videoPlayFullScreenGuideFragment;
        }

        public final void c(FragmentManager fragmentManager, boolean z) {
            cr3.f(fragmentManager, "fm");
            b(z).show(fragmentManager, "FullScreenGuide");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends rb7 {
        public b() {
        }

        @Override // o.rb7
        /* renamed from: d */
        public void c(RxBus.d dVar) {
            VideoPlayFullScreenGuideFragment.this.r3();
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements CommonPopupView.h {
        public boolean a;

        public c() {
        }

        @Override // com.snaptube.premium.views.CommonPopupView.h
        public void a() {
            yb3 j0;
            if (this.a && (j0 = VideoPlayFullScreenGuideFragment.this.l3().j0()) != null) {
                j0.play();
            }
        }

        @Override // com.snaptube.premium.views.CommonPopupView.h
        public void b() {
            yb3 j0;
            LiveData playbackState;
            PlaybackStateCompat playbackStateCompat;
            yb3 j02 = VideoPlayFullScreenGuideFragment.this.l3().j0();
            boolean z = false;
            if (j02 != null && (playbackState = j02.getPlaybackState()) != null && (playbackStateCompat = (PlaybackStateCompat) playbackState.f()) != null && playbackStateCompat.getState() == 3) {
                z = true;
            }
            this.a = z;
            if (z && (j0 = VideoPlayFullScreenGuideFragment.this.l3().j0()) != null) {
                j0.pause();
            }
            VideoPlayFullScreenGuideFragment.this.r3();
        }
    }

    public static final void e3(VideoPlayFullScreenGuideFragment videoPlayFullScreenGuideFragment, View view) {
        cr3.f(videoPlayFullScreenGuideFragment, "this$0");
        videoPlayFullScreenGuideFragment.o3("ad_cta_title");
    }

    public static final void f3(VideoPlayFullScreenGuideFragment videoPlayFullScreenGuideFragment, View view) {
        cr3.f(videoPlayFullScreenGuideFragment, "this$0");
        videoPlayFullScreenGuideFragment.o3("material_trigger");
    }

    public static final void g3(VideoPlayFullScreenGuideFragment videoPlayFullScreenGuideFragment, View view) {
        cr3.f(videoPlayFullScreenGuideFragment, "this$0");
        videoPlayFullScreenGuideFragment.o3("ad_cta_btn");
    }

    private final IPlayerGuide i3() {
        Object value = this.r.getValue();
        cr3.e(value, "<get-playerGuide>(...)");
        return (IPlayerGuide) value;
    }

    private final HashMap j3(String str) {
        HashMap hashMap = new HashMap();
        com.snaptube.premium.preview.log.b.a.a(hashMap, l3().Z());
        hashMap.put("trigger_tag", str);
        return hashMap;
    }

    public static /* synthetic */ HashMap k3(VideoPlayFullScreenGuideFragment videoPlayFullScreenGuideFragment, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "full_screen";
        }
        return videoPlayFullScreenGuideFragment.j3(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaybackViewModel l3() {
        return (LocalPlaybackViewModel) this.s.getValue();
    }

    private final void o3(String str) {
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_FULL_SCREEN;
        IPlayerGuide i3 = i3();
        az3.a aVar = az3.a;
        cr3.e(playerGuideAdPos, AdFbPostKey.AD_POS);
        Map l = az3.a.l(aVar, playerGuideAdPos, l3().e0(), null, 4, null);
        l.put(SnaptubeAdModel.KEY_HAS_CLICK_NOTIFIED, "true");
        dd8 dd8Var = dd8.a;
        HashMap k3 = k3(this, null, 1, null);
        k3.put("trigger_pos", str);
        k3.putAll(h3().h.e());
        i3.h(playerGuideAdPos, l, k3);
    }

    public static final void p3(VideoPlayFullScreenGuideFragment videoPlayFullScreenGuideFragment, View view) {
        cr3.f(videoPlayFullScreenGuideFragment, "this$0");
        videoPlayFullScreenGuideFragment.N2(DismissReason.CLOSE_BUTTON);
    }

    public static final void q3(VideoPlayFullScreenGuideFragment videoPlayFullScreenGuideFragment, DismissReason dismissReason) {
        Long l;
        cr3.f(videoPlayFullScreenGuideFragment, "this$0");
        if (dismissReason != null) {
            a.C0429a c0429a = com.snaptube.premium.preview.log.a.d;
            PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_FULL_SCREEN;
            cr3.e(playerGuideAdPos, "AD_POS_VIDEO_FULL_SCREEN");
            com.snaptube.premium.preview.log.a a2 = c0429a.a(playerGuideAdPos, dismissReason.toTriggerTag()).a(videoPlayFullScreenGuideFragment.l3().Z());
            ForegroundTimeTrackHelper foregroundTimeTrackHelper = videoPlayFullScreenGuideFragment.t;
            if (foregroundTimeTrackHelper != null) {
                l = Long.valueOf(foregroundTimeTrackHelper.a());
            } else {
                l = null;
            }
            a2.b(l).c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r3() {
        l3().Q0(h3().i.getStaticFrame());
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.premium.views.CommonPopupView.g
    public void H0(DismissReason dismissReason) {
        super.H0(dismissReason);
        h3().h.f();
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public boolean M2() {
        return false;
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public FrameLayout.LayoutParams P2() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final void d3(View view) {
        IPlayerGuide i3 = i3();
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_FULL_SCREEN;
        i3.t(playerGuideAdPos, view, Boolean.TRUE, k3(this, null, 1, null));
        h3().k.setOnClickListener(new View.OnClickListener() { // from class: o.to8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoPlayFullScreenGuideFragment.e3(VideoPlayFullScreenGuideFragment.this, view2);
            }
        });
        h3().j.setOnClickListener(new View.OnClickListener() { // from class: o.uo8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoPlayFullScreenGuideFragment.f3(VideoPlayFullScreenGuideFragment.this, view2);
            }
        });
        h3().h.setOnClickListener(new View.OnClickListener() { // from class: o.vo8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoPlayFullScreenGuideFragment.g3(VideoPlayFullScreenGuideFragment.this, view2);
            }
        });
        PlayGuideButton playGuideButton = h3().h;
        cr3.e(playGuideButton, "binding.playGuideButton");
        IPlayerGuide i32 = i3();
        cr3.e(playerGuideAdPos, "AD_POS_VIDEO_FULL_SCREEN");
        PlayGuideButton.d(playGuideButton, i32, playerGuideAdPos, this, null, 8, null);
        v54 v54Var = v54.a;
        IPlayerGuide i33 = i3();
        cr3.e(playerGuideAdPos, "AD_POS_VIDEO_FULL_SCREEN");
        v54Var.a(i33, playerGuideAdPos, null);
    }

    public final at2 h3() {
        return (at2) this.q.getValue();
    }

    public final void m3() {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("is_short_video");
        } else {
            z = false;
        }
        FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout = h3().c;
        Context requireContext = requireContext();
        if (z) {
            i = R.drawable.pic_mockup_shorts_video;
        } else {
            i = R.drawable.pic_mockup;
        }
        fixedAspectRatioFrameLayout.setBackground(ContextCompat.getDrawable(requireContext, i));
        ViewGroup.LayoutParams layoutParams = h3().c.getLayoutParams();
        if (z) {
            layoutParams.width = (int) mp3.a(Token.ARRAYCOMP);
            layoutParams.height = (int) mp3.a(332);
            h3().c.c(Token.ARRAYCOMP, 332);
            i2 = R.dimen.shorts_video_device_model_top_margin;
            i3 = R.dimen.fullscreen_guide_cta_top_margin_shorts_video;
        } else {
            layoutParams.width = 0;
            layoutParams.height = -2;
            h3().c.c(332, Token.ARRAYCOMP);
            i2 = R.dimen.normal_video_device_model_top_margin;
            i3 = R.dimen.fullscreen_guide_cta_top_margin_normal_video;
        }
        cr3.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getResources().getDimensionPixelSize(i2);
        ViewGroup.LayoutParams layoutParams2 = h3().h.getLayoutParams();
        cr3.d(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = getResources().getDimensionPixelSize(i3);
        h3().c.setLayoutParams(layoutParams);
        FixedAspectRatioFrameLayout fixedAspectRatioFrameLayout2 = h3().b;
        Context requireContext2 = requireContext();
        if (z) {
            i4 = R.drawable.pic_local_video_shadow_shorts_video;
        } else {
            i4 = R.drawable.pic_local_video_shadow;
        }
        fixedAspectRatioFrameLayout2.setBackground(ContextCompat.getDrawable(requireContext2, i4));
        ViewGroup.LayoutParams layoutParams3 = h3().b.getLayoutParams();
        if (z) {
            layoutParams3.width = (int) mp3.a(178);
            h3().b.c(176, 66);
            h3().b.setScaleX(1.0f);
            h3().b.setScaleY(1.0f);
            return;
        }
        layoutParams3.width = -1;
        h3().b.c(360, 66);
        h3().b.setScaleX(1.03f);
        h3().b.setScaleY(1.03f);
    }

    public final void n3() {
        RxBus.d().c(1115).g(A2()).g(RxBus.f).v0(new b());
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.t = new ForegroundTimeTrackHelper(this);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b2 = h3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        r3();
        h3().j.j();
        l3().N0(LocalPlaybackViewModel.VideoMode.NORMAL);
        super.onDestroyView();
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Q2().setFullScreenEnable(true);
        Q2().k();
        n3();
        io7.f(view, true, false, false, 2, null);
        d3(view);
        l3().N0(LocalPlaybackViewModel.VideoMode.FULLSCREEN_GUIDE);
        m3();
        h3().i.setResizeMode(4);
        h3().f.setOnClickListener(new View.OnClickListener() { // from class: o.ro8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoPlayFullScreenGuideFragment.p3(VideoPlayFullScreenGuideFragment.this, view2);
            }
        });
        Q2().setOnDragListener(new c());
        Q2().setOnDismissStartListener(new CommonPopupView.g() { // from class: o.so8
            @Override // com.snaptube.premium.views.CommonPopupView.g
            public final void H0(DismissReason dismissReason) {
                VideoPlayFullScreenGuideFragment.q3(VideoPlayFullScreenGuideFragment.this, dismissReason);
            }
        });
    }
}
