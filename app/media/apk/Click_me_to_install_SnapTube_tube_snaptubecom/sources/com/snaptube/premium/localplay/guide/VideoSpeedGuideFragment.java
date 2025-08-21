package com.snaptube.premium.localplay.guide;

import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.n;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.player.speed.PlaySpeed;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.c;
import com.snaptube.premium.helper.ForegroundTimeTrackHelper;
import com.snaptube.premium.localplay.guide.VideoSpeedGuideFragment;
import com.snaptube.premium.localplay.view.SpeedItemView;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.preview.guide.view.PlayGuideButton;
import com.snaptube.premium.preview.log.PreviewTracker;
import com.snaptube.premium.preview.log.a;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.util.ProductionEnv;
import java.util.HashMap;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.az3;
import o.cr3;
import o.dd8;
import o.dt2;
import o.i14;
import o.io7;
import o.m03;
import o.mt8;
import o.mv2;
import o.nf1;
import o.rd5;
import o.tu2;
import o.uv2;
import o.v54;
import o.ve6;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 A2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J9\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t`\n2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0019\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J!\u0010*\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00105R#\u0010<\u001a\n 8*\u0004\u0018\u000107078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010.\u001a\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006C"}, d2 = {"Lcom/snaptube/premium/localplay/guide/VideoSpeedGuideFragment;", "Lcom/snaptube/premium/localplay/guide/BaseLocalPlayGuideFragment;", "<init>", "()V", "Lo/dd8;", "d3", "", "triggerTag", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "h3", "(Ljava/lang/String;)Ljava/util/HashMap;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "k3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "Lcom/snaptube/premium/log/model/DismissReason;", "dismissReason", "H0", "(Lcom/snaptube/premium/log/model/DismissReason;)V", "", "currentSpeed", "s3", "(F)V", "Lcom/snaptube/player/speed/PlaySpeed;", "speed", "", "fromUser", "q3", "(Lcom/snaptube/player/speed/PlaySpeed;Z)V", "Lo/dt2;", CampaignEx.JSON_KEY_AD_R, "Lo/i14;", "f3", "()Lo/dt2;", "binding", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "s", "j3", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "videoPlayViewModel", "Lcom/snaptube/player_guide/IPlayerGuide;", "kotlin.jvm.PlatformType", "t", "g3", "()Lcom/snaptube/player_guide/IPlayerGuide;", "playerGuide", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "u", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "timeTrackHelper", "v", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoSpeedGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoSpeedGuideFragment.kt\ncom/snaptube/premium/localplay/guide/VideoSpeedGuideFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,169:1\n24#2:170\n84#3,6:171\n*S KotlinDebug\n*F\n+ 1 VideoSpeedGuideFragment.kt\ncom/snaptube/premium/localplay/guide/VideoSpeedGuideFragment\n*L\n32#1:170\n33#1:171,6\n*E\n"})
/* loaded from: classes4.dex */
public final class VideoSpeedGuideFragment extends BaseLocalPlayGuideFragment {
    public static final a v = new a(null);
    public final i14 r = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoSpeedGuideFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final dt2 invoke() {
            Object invoke = dt2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (dt2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentVideoSpeedGuideBinding");
        }
    });
    public final i14 s = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoSpeedGuideFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoSpeedGuideFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 t = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoSpeedGuideFragment$playerGuide$2
        @Override // o.tu2
        public final IPlayerGuide invoke() {
            return m03.b0();
        }
    });
    public ForegroundTimeTrackHelper u;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentManager fragmentManager) {
            cr3.f(fragmentManager, "fm");
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag("VideoSpeedGuide");
            if (findFragmentByTag != null) {
                if (!(findFragmentByTag instanceof VideoSpeedGuideFragment)) {
                    findFragmentByTag = null;
                }
                VideoSpeedGuideFragment videoSpeedGuideFragment = (VideoSpeedGuideFragment) findFragmentByTag;
                if (videoSpeedGuideFragment != null) {
                    videoSpeedGuideFragment.dismiss();
                }
            }
        }

        public final VideoSpeedGuideFragment b(int i) {
            VideoSpeedGuideFragment videoSpeedGuideFragment = new VideoSpeedGuideFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("exactly_height", i);
            videoSpeedGuideFragment.setArguments(bundle);
            return videoSpeedGuideFragment;
        }

        public final void c(FragmentManager fragmentManager, int i) {
            cr3.f(fragmentManager, "fm");
            b(i).show(fragmentManager, "VideoSpeedGuide");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PlaySpeed.values().length];
            try {
                iArr[PlaySpeed.SLOW_HALF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaySpeed.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlaySpeed.FAST_HALF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlaySpeed.FAST_DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public c(vu2 vu2Var) {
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

    private final void d3() {
        final PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_PLAYBACK_SPEED;
        g3().t(playerGuideAdPos, f3().b(), Boolean.TRUE, i3(this, null, 1, null));
        PlayGuideButton playGuideButton = f3().c;
        cr3.e(playGuideButton, "binding.playGuideButton");
        IPlayerGuide g3 = g3();
        cr3.e(g3, "playerGuide");
        cr3.e(playerGuideAdPos, AdFbPostKey.AD_POS);
        PlayGuideButton.d(playGuideButton, g3, playerGuideAdPos, this, null, 8, null);
        f3().c.setOnClickListener(new View.OnClickListener() { // from class: o.dr8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoSpeedGuideFragment.e3(VideoSpeedGuideFragment.this, playerGuideAdPos, view);
            }
        });
    }

    public static final void e3(VideoSpeedGuideFragment videoSpeedGuideFragment, PlayerGuideAdPos playerGuideAdPos, View view) {
        cr3.f(videoSpeedGuideFragment, "this$0");
        IPlayerGuide g3 = videoSpeedGuideFragment.g3();
        az3.a aVar = az3.a;
        cr3.e(playerGuideAdPos, AdFbPostKey.AD_POS);
        Map l = az3.a.l(aVar, playerGuideAdPos, videoSpeedGuideFragment.j3().e0(), null, 4, null);
        l.put(SnaptubeAdModel.KEY_HAS_CLICK_NOTIFIED, "true");
        dd8 dd8Var = dd8.a;
        HashMap i3 = i3(videoSpeedGuideFragment, null, 1, null);
        i3.putAll(videoSpeedGuideFragment.f3().c.e());
        g3.h(playerGuideAdPos, l, i3);
    }

    private final IPlayerGuide g3() {
        return (IPlayerGuide) this.t.getValue();
    }

    private final HashMap h3(String str) {
        HashMap hashMap = new HashMap();
        com.snaptube.premium.preview.log.b.a.a(hashMap, j3().Z());
        hashMap.put("trigger_tag", str);
        hashMap.put("trigger_pos", "ad_cta_btn");
        return hashMap;
    }

    public static /* synthetic */ HashMap i3(VideoSpeedGuideFragment videoSpeedGuideFragment, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "video_detail_speed_play";
        }
        return videoSpeedGuideFragment.h3(str);
    }

    private final LocalPlaybackViewModel j3() {
        return (LocalPlaybackViewModel) this.s.getValue();
    }

    public static final void l3(VideoSpeedGuideFragment videoSpeedGuideFragment, View view) {
        cr3.f(videoSpeedGuideFragment, "this$0");
        r3(videoSpeedGuideFragment, PlaySpeed.SLOW_HALF, false, 2, null);
    }

    public static final void m3(VideoSpeedGuideFragment videoSpeedGuideFragment, View view) {
        cr3.f(videoSpeedGuideFragment, "this$0");
        r3(videoSpeedGuideFragment, PlaySpeed.NORMAL, false, 2, null);
    }

    public static final void n3(VideoSpeedGuideFragment videoSpeedGuideFragment, View view) {
        cr3.f(videoSpeedGuideFragment, "this$0");
        r3(videoSpeedGuideFragment, PlaySpeed.FAST_HALF, false, 2, null);
    }

    public static final void o3(VideoSpeedGuideFragment videoSpeedGuideFragment, View view) {
        cr3.f(videoSpeedGuideFragment, "this$0");
        r3(videoSpeedGuideFragment, PlaySpeed.FAST_DOUBLE, false, 2, null);
    }

    public static final void p3(VideoSpeedGuideFragment videoSpeedGuideFragment, DismissReason dismissReason) {
        Long l;
        cr3.f(videoSpeedGuideFragment, "this$0");
        if (dismissReason != null) {
            a.C0429a c0429a = com.snaptube.premium.preview.log.a.d;
            PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_PLAYBACK_SPEED;
            cr3.e(playerGuideAdPos, "AD_POS_VIDEO_PLAYBACK_SPEED");
            com.snaptube.premium.preview.log.a a2 = c0429a.a(playerGuideAdPos, dismissReason.toTriggerTag()).a(videoSpeedGuideFragment.j3().Z());
            ForegroundTimeTrackHelper foregroundTimeTrackHelper = videoSpeedGuideFragment.u;
            if (foregroundTimeTrackHelper != null) {
                l = Long.valueOf(foregroundTimeTrackHelper.a());
            } else {
                l = null;
            }
            a2.b(l).c();
        }
    }

    public static /* synthetic */ void r3(VideoSpeedGuideFragment videoSpeedGuideFragment, PlaySpeed playSpeed, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        videoSpeedGuideFragment.q3(playSpeed, z);
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.premium.views.CommonPopupView.g
    public void H0(DismissReason dismissReason) {
        super.H0(dismissReason);
        f3().c.f();
    }

    public final dt2 f3() {
        return (dt2) this.r.getValue();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: k3 */
    public ConstraintLayout onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b2 = f3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.u = new ForegroundTimeTrackHelper(this);
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        q3(PlaySpeed.NORMAL, false);
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        v54 v54Var = v54.a;
        IPlayerGuide g3 = g3();
        cr3.e(g3, "playerGuide");
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_PLAYBACK_SPEED;
        cr3.e(playerGuideAdPos, "AD_POS_VIDEO_PLAYBACK_SPEED");
        v54Var.a(g3, playerGuideAdPos, null);
    }

    @Override // com.snaptube.premium.localplay.guide.BaseLocalPlayGuideFragment, com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        CommonPopupView Q2 = Q2();
        cr3.e(Q2, "popupView");
        io7.f(Q2, false, true, true, 1, null);
        LiveData l0 = j3().l0();
        if (l0 != null) {
            l0.i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.premium.localplay.guide.VideoSpeedGuideFragment$onViewCreated$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((PlaybackStateCompat) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable PlaybackStateCompat playbackStateCompat) {
                    if (playbackStateCompat == null) {
                        return;
                    }
                    VideoSpeedGuideFragment.this.s3(playbackStateCompat.getPlaybackSpeed());
                }
            }));
        }
        f3().h.setOnClickListener(new View.OnClickListener() { // from class: o.yq8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoSpeedGuideFragment.l3(VideoSpeedGuideFragment.this, view2);
            }
        });
        f3().e.setOnClickListener(new View.OnClickListener() { // from class: o.zq8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoSpeedGuideFragment.m3(VideoSpeedGuideFragment.this, view2);
            }
        });
        f3().f.setOnClickListener(new View.OnClickListener() { // from class: o.ar8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoSpeedGuideFragment.n3(VideoSpeedGuideFragment.this, view2);
            }
        });
        f3().g.setOnClickListener(new View.OnClickListener() { // from class: o.br8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoSpeedGuideFragment.o3(VideoSpeedGuideFragment.this, view2);
            }
        });
        d3();
        U2(new CommonPopupView.g() { // from class: o.cr8
            @Override // com.snaptube.premium.views.CommonPopupView.g
            public final void H0(DismissReason dismissReason) {
                VideoSpeedGuideFragment.p3(VideoSpeedGuideFragment.this, dismissReason);
            }
        });
    }

    public final void q3(PlaySpeed playSpeed, boolean z) {
        j3().M0(playSpeed);
        if (z) {
            PreviewTracker.b.a("click_video_switch_speed").g("video_detail").h("speed", Float.valueOf(playSpeed.getSpeed())).i();
        }
    }

    public final void s3(float f) {
        SpeedItemView speedItemView;
        PlaySpeed a2 = PlaySpeed.Companion.a(f);
        f3().h.setChecked(false);
        f3().e.setChecked(false);
        f3().f.setChecked(false);
        f3().g.setChecked(false);
        int i = b.a[a2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        ProductionEnv.throwExceptForDebugging("UnExpectedException", new IllegalArgumentException("current speed is unexpected:" + f));
                        speedItemView = f3().h;
                    } else {
                        speedItemView = f3().g;
                    }
                } else {
                    speedItemView = f3().f;
                }
            } else {
                speedItemView = f3().e;
            }
        } else {
            speedItemView = f3().h;
        }
        cr3.e(speedItemView, "when (playSpeed) {\n     …ewPercent50\n      }\n    }");
        speedItemView.setChecked(true);
    }
}
