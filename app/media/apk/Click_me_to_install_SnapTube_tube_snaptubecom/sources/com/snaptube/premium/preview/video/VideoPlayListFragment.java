package com.snaptube.premium.preview.video;

import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.base.BaseFragment;
import com.snaptube.ktx.FlowKt;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.localplay.guide.VideoAsAudioGuideFragment;
import com.snaptube.premium.preview.audio.LocalPlaylistAdapter;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.preview.video.VideoPlayListFragment;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import o.aa2;
import o.az3;
import o.cr3;
import o.dc6;
import o.dd8;
import o.dn7;
import o.g87;
import o.i14;
import o.io7;
import o.ip4;
import o.j24;
import o.m03;
import o.mt8;
import o.nf1;
import o.pn2;
import o.rx3;
import o.tu2;
import o.ve6;
import o.vu2;
import o.wu0;
import o.yb3;
import o.zs2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u0000 R2\u00020\u0001:\u0001SB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R#\u00103\u001a\n /*\u0004\u0018\u00010.0.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u0018\u001a\u0004\b1\u00102R*\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00106\u001a\u0004\b=\u00108\"\u0004\b>\u0010:R0\u0010H\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010L\u001a\n\u0012\u0004\u0012\u00020A\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u00106\u001a\u0004\bJ\u00108\"\u0004\bK\u0010:R\u001b\u0010Q\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lcom/snaptube/premium/preview/video/VideoPlayListFragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Lo/dd8;", "i3", "Landroidx/recyclerview/widget/RecyclerView;", "U2", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "T2", "Lo/zs2;", f.c, "Lo/i14;", "W2", "()Lo/zs2;", "binding", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "g", "Y2", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "playbackViewModel", "Lcom/snaptube/premium/preview/audio/LocalPlaylistAdapter;", h.a, "a3", "()Lcom/snaptube/premium/preview/audio/LocalPlaylistAdapter;", "playlistAdapter", "", "i", "Ljava/lang/String;", "playMediaId", "", "j", "Z", "scrolled", "Lcom/snaptube/player_guide/IPlayerGuide;", "kotlin.jvm.PlatformType", CampaignEx.JSON_KEY_AD_K, "Z2", "()Lcom/snaptube/player_guide/IPlayerGuide;", "playerGuide", "Lkotlin/Function0;", "l", "Lo/tu2;", "getListenerAllAction", "()Lo/tu2;", "g3", "(Lo/tu2;)V", "listenerAllAction", "m", "getItemClickAction", "f3", "itemClickAction", "Lkotlin/Function1;", "", "n", "Lo/vu2;", "X2", "()Lo/vu2;", "h3", "(Lo/vu2;)V", "onContentHeightChange", o.a, "getGetMaxHeight", "e3", "getMaxHeight", TtmlNode.TAG_P, "Lo/dc6;", "b3", "()Z", "secretMedia", "q", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoPlayListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayListFragment.kt\ncom/snaptube/premium/preview/video/VideoPlayListFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,167:1\n24#2:168\n84#3,6:169\n262#4,2:175\n8#5:177\n*S KotlinDebug\n*F\n+ 1 VideoPlayListFragment.kt\ncom/snaptube/premium/preview/video/VideoPlayListFragment\n*L\n35#1:168\n36#1:169,6\n104#1:175,2\n114#1:177\n*E\n"})
/* loaded from: classes4.dex */
public final class VideoPlayListFragment extends BaseFragment {
    public String i;
    public boolean j;
    public tu2 l;
    public tu2 m;
    public vu2 n;

    /* renamed from: o  reason: collision with root package name */
    public tu2 f459o;
    public static final /* synthetic */ rx3[] r = {ve6.i(new PropertyReference1Impl(VideoPlayListFragment.class, "secretMedia", "getSecretMedia()Z", 0))};
    public static final a q = new a(null);
    public static final int s = pn2.a(66.0f);
    public final i14 f = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.preview.video.VideoPlayListFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final zs2 invoke() {
            Object invoke = zs2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (zs2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentVideoListBinding");
        }
    });
    public final i14 g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.preview.video.VideoPlayListFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.preview.video.VideoPlayListFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 h = b.b(new tu2() { // from class: com.snaptube.premium.preview.video.VideoPlayListFragment$playlistAdapter$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final LocalPlaylistAdapter invoke() {
            return new LocalPlaylistAdapter(VideoPlayListFragment.this);
        }
    });
    public final i14 k = b.b(new tu2() { // from class: com.snaptube.premium.preview.video.VideoPlayListFragment$playerGuide$2
        @Override // o.tu2
        public final IPlayerGuide invoke() {
            return m03.b0();
        }
    });
    public final dc6 p = aa2.b(this, "args_secret_media", null, 2, null).a(this, r[0]);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final int a() {
            return VideoPlayListFragment.s;
        }

        public final VideoPlayListFragment b(boolean z) {
            VideoPlayListFragment videoPlayListFragment = new VideoPlayListFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("args_secret_media", z);
            videoPlayListFragment.setArguments(bundle);
            return videoPlayListFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    private final void U2(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(a3());
        a3().setOnItemClickListener(new OnItemClickListener() { // from class: o.yo8
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                VideoPlayListFragment.V2(VideoPlayListFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    public static final void V2(VideoPlayListFragment videoPlayListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        yb3 j0;
        String str;
        cr3.f(videoPlayListFragment, "this$0");
        cr3.f(baseQuickAdapter, "<anonymous parameter 0>");
        cr3.f(view, "<anonymous parameter 1>");
        String mediaId = ((ip4) videoPlayListFragment.a3().getItem(i)).b().getMediaId();
        if (mediaId != null) {
            if (cr3.a(videoPlayListFragment.i, mediaId)) {
                yb3 j02 = videoPlayListFragment.Y2().j0();
                if (j02 != null) {
                    j02.g();
                }
            } else {
                LocalPlaybackViewModel.P0(videoPlayListFragment.Y2(), "click_list_item", null, 2, null);
                LocalPlaybackViewModel Y2 = videoPlayListFragment.Y2();
                LocalPlaybackViewModel.From from = LocalPlaybackViewModel.From.VIDEO;
                if (videoPlayListFragment.b3()) {
                    str = "vault_video_detail";
                } else {
                    str = "video_detail";
                }
                LocalPlaybackViewModel.I0(Y2, mediaId, "local_playback.play_video", from, true, false, 0L, str, null, 48, null);
                tu2 tu2Var = videoPlayListFragment.m;
                if (tu2Var != null) {
                    tu2Var.invoke();
                }
            }
        }
        if (((ip4) videoPlayListFragment.a3().getItem(i)).b().getMediaUri() != null && (j0 = videoPlayListFragment.Y2().j0()) != null) {
            j0.g();
        }
    }

    private final LocalPlaybackViewModel Y2() {
        return (LocalPlaybackViewModel) this.g.getValue();
    }

    private final IPlayerGuide Z2() {
        return (IPlayerGuide) this.k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaylistAdapter a3() {
        return (LocalPlaylistAdapter) this.h.getValue();
    }

    private final boolean b3() {
        return ((Boolean) this.p.a(this, r[0])).booleanValue();
    }

    public static final void c3(VideoPlayListFragment videoPlayListFragment, View view) {
        int i;
        Long l;
        cr3.f(videoPlayListFragment, "this$0");
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_PLAY_AS_AUDIO;
        if (videoPlayListFragment.Z2().b(playerGuideAdPos)) {
            IPlayerGuide Z2 = videoPlayListFragment.Z2();
            az3.a aVar = az3.a;
            cr3.e(playerGuideAdPos, AdFbPostKey.AD_POS);
            String e0 = videoPlayListFragment.Y2().e0();
            PlaybackStateCompat d0 = videoPlayListFragment.Y2().d0();
            if (d0 != null) {
                l = Long.valueOf(d0.getPosition());
            } else {
                l = null;
            }
            Z2.w(playerGuideAdPos, aVar.k(playerGuideAdPos, e0, l));
            return;
        }
        VideoAsAudioGuideFragment.a aVar2 = VideoAsAudioGuideFragment.w;
        FragmentManager childFragmentManager = videoPlayListFragment.getChildFragmentManager();
        cr3.e(childFragmentManager, "childFragmentManager");
        tu2 tu2Var = videoPlayListFragment.f459o;
        if (tu2Var != null) {
            i = ((Number) tu2Var.invoke()).intValue();
        } else {
            i = -1;
        }
        aVar2.c(childFragmentManager, i);
    }

    public static final void d3(VideoPlayListFragment videoPlayListFragment, View view) {
        cr3.f(videoPlayListFragment, "this$0");
        videoPlayListFragment.Y2().O0("click_play_all", "local_playback.play_video");
        videoPlayListFragment.T2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i3() {
        int t = a3().t();
        if (!this.j && a3().getItemCount() > 1 && t != -1) {
            RecyclerView.LayoutManager layoutManager = W2().f.getLayoutManager();
            if (layoutManager != null) {
                if (!(layoutManager instanceof LinearLayoutManager)) {
                    layoutManager = null;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                if (linearLayoutManager != null) {
                    linearLayoutManager.scrollToPositionWithOffset(t, 0);
                }
            }
            this.j = true;
        }
    }

    public final void T2() {
        tu2 tu2Var = this.l;
        if (tu2Var != null) {
            tu2Var.invoke();
        }
    }

    public final zs2 W2() {
        return (zs2) this.f.getValue();
    }

    public final vu2 X2() {
        return this.n;
    }

    public final void e3(tu2 tu2Var) {
        this.f459o = tu2Var;
    }

    public final void f3(tu2 tu2Var) {
        this.m = tu2Var;
    }

    public final void g3(tu2 tu2Var) {
        this.l = tu2Var;
    }

    public final void h3(vu2 vu2Var) {
        this.n = vu2Var;
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        LinearLayout b = W2().b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        int i;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = W2().f;
        cr3.e(recyclerView, "onViewCreated$lambda$0");
        U2(recyclerView);
        io7.f(recyclerView, false, true, true, 1, null);
        dn7 p0 = Y2().p0();
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        FlowKt.c(p0, viewLifecycleOwner, null, new vu2() { // from class: com.snaptube.premium.preview.video.VideoPlayListFragment$onViewCreated$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull List<MediaDescriptionCompat> list) {
                LocalPlaylistAdapter a3;
                LocalPlaylistAdapter a32;
                cr3.f(list, "list");
                int size = list.size();
                ProductionEnv.d("VideoLocalPlay", "get playlist size : " + size);
                a3 = VideoPlayListFragment.this.a3();
                ArrayList arrayList = new ArrayList(wu0.t(list, 10));
                for (MediaDescriptionCompat mediaDescriptionCompat : list) {
                    arrayList.add(new ip4(mediaDescriptionCompat));
                }
                a3.setList(arrayList);
                vu2 X2 = VideoPlayListFragment.this.X2();
                if (X2 != null) {
                    int a2 = VideoPlayListFragment.q.a();
                    a32 = VideoPlayListFragment.this.a3();
                    X2.invoke(Integer.valueOf(a2 + a32.u()));
                }
                VideoPlayListFragment.this.i3();
            }
        }, 2, null);
        dn7 k0 = Y2().k0();
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        FlowKt.c(k0, viewLifecycleOwner2, null, new vu2() { // from class: com.snaptube.premium.preview.video.VideoPlayListFragment$onViewCreated$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull String str) {
                LocalPlaylistAdapter a3;
                cr3.f(str, "it");
                VideoPlayListFragment.this.i = str;
                a3 = VideoPlayListFragment.this.a3();
                a3.z(str);
                VideoPlayListFragment.this.i3();
            }
        }, 2, null);
        g87 m0 = Y2().m0();
        j24 viewLifecycleOwner3 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner3, "viewLifecycleOwner");
        FlowKt.c(m0, viewLifecycleOwner3, null, new vu2() { // from class: com.snaptube.premium.preview.video.VideoPlayListFragment$onViewCreated$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PlaybackStateCompat) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull PlaybackStateCompat playbackStateCompat) {
                LocalPlaylistAdapter a3;
                cr3.f(playbackStateCompat, "it");
                int state = playbackStateCompat.getState();
                if (state != 6) {
                    a3 = VideoPlayListFragment.this.a3();
                    a3.B(state);
                }
            }
        }, 2, null);
        W2().d.setOnClickListener(new View.OnClickListener() { // from class: o.wo8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoPlayListFragment.c3(VideoPlayListFragment.this, view2);
            }
        });
        W2().g.setOnClickListener(new View.OnClickListener() { // from class: o.xo8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoPlayListFragment.d3(VideoPlayListFragment.this, view2);
            }
        });
        LinearLayout linearLayout = W2().d;
        cr3.e(linearLayout, "binding.llPlayAll");
        if (!b3()) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        a3().y(new tu2() { // from class: com.snaptube.premium.preview.video.VideoPlayListFragment$onViewCreated$7
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                zs2 W2;
                W2 = VideoPlayListFragment.this.W2();
                return Boolean.valueOf(W2.f.isComputingLayout());
            }
        });
    }
}
