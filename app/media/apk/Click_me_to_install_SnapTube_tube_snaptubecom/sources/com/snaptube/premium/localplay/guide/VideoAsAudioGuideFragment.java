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
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.c;
import com.snaptube.premium.helper.ForegroundTimeTrackHelper;
import com.snaptube.premium.localplay.guide.VideoAsAudioGuideFragment;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.preview.guide.view.PlayGuideButton;
import com.snaptube.premium.preview.log.a;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.views.CommonPopupView;
import java.util.HashMap;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.az3;
import o.cr3;
import o.dd8;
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
import o.yb3;
import o.ys2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J9\u0010!\u001a\"\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001ej\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001f` 2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R#\u00101\u001a\n -*\u0004\u0018\u00010,0,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/snaptube/premium/localplay/guide/VideoAsAudioGuideFragment;", "Lcom/snaptube/premium/localplay/guide/BaseLocalPlayGuideFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "p3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "Lcom/snaptube/premium/log/model/DismissReason;", "dismissReason", "H0", "(Lcom/snaptube/premium/log/model/DismissReason;)V", "n3", "d3", "", "triggerTag", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "k3", "(Ljava/lang/String;)Ljava/util/HashMap;", "triggerPos", "o3", "(Ljava/lang/String;)V", "Lo/ys2;", CampaignEx.JSON_KEY_AD_R, "Lo/i14;", "i3", "()Lo/ys2;", "binding", "Lcom/snaptube/player_guide/IPlayerGuide;", "kotlin.jvm.PlatformType", "s", "j3", "()Lcom/snaptube/player_guide/IPlayerGuide;", "playerGuide", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "t", "m3", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "videoPlayViewModel", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "u", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "timeTrackHelper", "", "v", "Z", "isDirty", "w", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoAsAudioGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoAsAudioGuideFragment.kt\ncom/snaptube/premium/localplay/guide/VideoAsAudioGuideFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,152:1\n24#2:153\n84#3,6:154\n*S KotlinDebug\n*F\n+ 1 VideoAsAudioGuideFragment.kt\ncom/snaptube/premium/localplay/guide/VideoAsAudioGuideFragment\n*L\n28#1:153\n30#1:154,6\n*E\n"})
/* loaded from: classes4.dex */
public final class VideoAsAudioGuideFragment extends BaseLocalPlayGuideFragment {
    public static final a w = new a(null);
    public final i14 r = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoAsAudioGuideFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final ys2 invoke() {
            Object invoke = ys2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (ys2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentVideoAsAudioGuideBinding");
        }
    });
    public final i14 s = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoAsAudioGuideFragment$playerGuide$2
        @Override // o.tu2
        public final IPlayerGuide invoke() {
            return m03.b0();
        }
    });
    public final i14 t = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoAsAudioGuideFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.localplay.guide.VideoAsAudioGuideFragment$special$$inlined$activityViewModels$default$2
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
    public ForegroundTimeTrackHelper u;
    public boolean v;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(FragmentManager fragmentManager) {
            Fragment findFragmentByTag;
            if (fragmentManager != null && (findFragmentByTag = fragmentManager.findFragmentByTag("VideoAsAudioGuide")) != null) {
                if (!(findFragmentByTag instanceof VideoAsAudioGuideFragment)) {
                    findFragmentByTag = null;
                }
                VideoAsAudioGuideFragment videoAsAudioGuideFragment = (VideoAsAudioGuideFragment) findFragmentByTag;
                if (videoAsAudioGuideFragment != null) {
                    videoAsAudioGuideFragment.dismiss();
                }
            }
        }

        public final VideoAsAudioGuideFragment b(int i) {
            VideoAsAudioGuideFragment videoAsAudioGuideFragment = new VideoAsAudioGuideFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("exactly_height", i);
            videoAsAudioGuideFragment.setArguments(bundle);
            return videoAsAudioGuideFragment;
        }

        public final void c(FragmentManager fragmentManager, int i) {
            cr3.f(fragmentManager, "fm");
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag("VideoAsAudioGuide");
            if (findFragmentByTag != null) {
                ((VideoAsAudioGuideFragment) findFragmentByTag).n3();
            }
            b(i).show(fragmentManager, "VideoAsAudioGuide");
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

    public static final void e3(VideoAsAudioGuideFragment videoAsAudioGuideFragment, View view) {
        cr3.f(videoAsAudioGuideFragment, "this$0");
        videoAsAudioGuideFragment.o3("ad_cta_title");
    }

    public static final void f3(VideoAsAudioGuideFragment videoAsAudioGuideFragment, View view) {
        cr3.f(videoAsAudioGuideFragment, "this$0");
        videoAsAudioGuideFragment.o3("ad_cta_btn");
    }

    public static final void g3(VideoAsAudioGuideFragment videoAsAudioGuideFragment, View view) {
        cr3.f(videoAsAudioGuideFragment, "this$0");
        videoAsAudioGuideFragment.o3("play_track");
    }

    public static final void h3(VideoAsAudioGuideFragment videoAsAudioGuideFragment, View view) {
        cr3.f(videoAsAudioGuideFragment, "this$0");
        videoAsAudioGuideFragment.o3("blank");
    }

    private final IPlayerGuide j3() {
        return (IPlayerGuide) this.s.getValue();
    }

    public static /* synthetic */ HashMap l3(VideoAsAudioGuideFragment videoAsAudioGuideFragment, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "video_detail_listen_play";
        }
        return videoAsAudioGuideFragment.k3(str);
    }

    public static final void q3(VideoAsAudioGuideFragment videoAsAudioGuideFragment, DismissReason dismissReason) {
        Long l;
        cr3.f(videoAsAudioGuideFragment, "this$0");
        if (dismissReason != null) {
            a.C0429a c0429a = com.snaptube.premium.preview.log.a.d;
            PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_PLAY_AS_AUDIO;
            cr3.e(playerGuideAdPos, "AD_POS_VIDEO_PLAY_AS_AUDIO");
            com.snaptube.premium.preview.log.a a2 = c0429a.a(playerGuideAdPos, dismissReason.toTriggerTag()).a(videoAsAudioGuideFragment.m3().Z());
            ForegroundTimeTrackHelper foregroundTimeTrackHelper = videoAsAudioGuideFragment.u;
            if (foregroundTimeTrackHelper != null) {
                l = Long.valueOf(foregroundTimeTrackHelper.a());
            } else {
                l = null;
            }
            a2.b(l).c();
        }
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.premium.views.CommonPopupView.g
    public void H0(DismissReason dismissReason) {
        super.H0(dismissReason);
        i3().c.f();
    }

    public final void d3() {
        IPlayerGuide j3 = j3();
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_PLAY_AS_AUDIO;
        j3.t(playerGuideAdPos, i3().b(), Boolean.TRUE, l3(this, null, 1, null));
        PlayGuideButton playGuideButton = i3().c;
        cr3.e(playGuideButton, "binding.playGuideButton");
        IPlayerGuide j32 = j3();
        cr3.e(j32, "playerGuide");
        cr3.e(playerGuideAdPos, "AD_POS_VIDEO_PLAY_AS_AUDIO");
        PlayGuideButton.d(playGuideButton, j32, playerGuideAdPos, this, null, 8, null);
        i3().d.setOnClickListener(new View.OnClickListener() { // from class: o.wl8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoAsAudioGuideFragment.e3(VideoAsAudioGuideFragment.this, view);
            }
        });
        i3().c.setOnClickListener(new View.OnClickListener() { // from class: o.xl8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoAsAudioGuideFragment.f3(VideoAsAudioGuideFragment.this, view);
            }
        });
        i3().e.setOnClickListener(new View.OnClickListener() { // from class: o.yl8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoAsAudioGuideFragment.g3(VideoAsAudioGuideFragment.this, view);
            }
        });
        i3().b().setOnClickListener(new View.OnClickListener() { // from class: o.zl8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoAsAudioGuideFragment.h3(VideoAsAudioGuideFragment.this, view);
            }
        });
    }

    public final ys2 i3() {
        return (ys2) this.r.getValue();
    }

    public final HashMap k3(String str) {
        HashMap hashMap = new HashMap();
        com.snaptube.premium.preview.log.b.a.a(hashMap, m3().Z());
        hashMap.put("trigger_tag", str);
        return hashMap;
    }

    public final LocalPlaybackViewModel m3() {
        return (LocalPlaybackViewModel) this.t.getValue();
    }

    public final void n3() {
        this.v = true;
    }

    public final void o3(String str) {
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_PLAY_AS_AUDIO;
        IPlayerGuide j3 = j3();
        az3.a aVar = az3.a;
        cr3.e(playerGuideAdPos, AdFbPostKey.AD_POS);
        Map l = az3.a.l(aVar, playerGuideAdPos, m3().e0(), null, 4, null);
        l.put(SnaptubeAdModel.KEY_HAS_CLICK_NOTIFIED, "true");
        dd8 dd8Var = dd8.a;
        HashMap l3 = l3(this, null, 1, null);
        l3.put("trigger_pos", str);
        l3.putAll(i3().c.e());
        j3.h(playerGuideAdPos, l, l3);
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.u = new ForegroundTimeTrackHelper(this);
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (!this.v) {
            m3().N0(LocalPlaybackViewModel.VideoMode.NORMAL);
        }
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        v54 v54Var = v54.a;
        IPlayerGuide j3 = j3();
        cr3.e(j3, "playerGuide");
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_PLAY_AS_AUDIO;
        cr3.e(playerGuideAdPos, "AD_POS_VIDEO_PLAY_AS_AUDIO");
        v54Var.a(j3, playerGuideAdPos, null);
    }

    @Override // com.snaptube.premium.localplay.guide.BaseLocalPlayGuideFragment, com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        LiveData playbackState;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        CommonPopupView Q2 = Q2();
        cr3.e(Q2, "popupView");
        io7.f(Q2, false, true, true, 1, null);
        d3();
        m3().N0(LocalPlaybackViewModel.VideoMode.AUDIO);
        yb3 j0 = m3().j0();
        if (j0 != null && (playbackState = j0.getPlaybackState()) != null) {
            playbackState.i(this, new b(new vu2() { // from class: com.snaptube.premium.localplay.guide.VideoAsAudioGuideFragment$onViewCreated$1
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((PlaybackStateCompat) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable PlaybackStateCompat playbackStateCompat) {
                    ys2 i3;
                    ys2 i32;
                    if (playbackStateCompat == null) {
                        return;
                    }
                    if (playbackStateCompat.getState() == 3) {
                        i32 = VideoAsAudioGuideFragment.this.i3();
                        i32.e.h();
                        return;
                    }
                    i3 = VideoAsAudioGuideFragment.this.i3();
                    i3.e.f();
                }
            }));
        }
        U2(new CommonPopupView.g() { // from class: o.vl8
            @Override // com.snaptube.premium.views.CommonPopupView.g
            public final void H0(DismissReason dismissReason) {
                VideoAsAudioGuideFragment.q3(VideoAsAudioGuideFragment.this, dismissReason);
            }
        });
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: p3 */
    public ConstraintLayout onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b2 = i3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }
}
