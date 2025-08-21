package com.snaptube.premium.preview.guide;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ktx.FlowKt;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.c;
import com.snaptube.premium.helper.ForegroundTimeTrackHelper;
import com.snaptube.premium.localplay.guide.BaseLocalPlayGuideFragment;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.preview.audio.LocalPlaylistAdapter;
import com.snaptube.premium.preview.guide.PlaylistGuideFragment;
import com.snaptube.premium.preview.guide.view.PlayGuideButton;
import com.snaptube.premium.preview.log.a;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.dn7;
import o.g87;
import o.i14;
import o.io7;
import o.ip4;
import o.j24;
import o.lp3;
import o.m03;
import o.mt8;
import o.nf1;
import o.pn2;
import o.pp3;
import o.tb6;
import o.tu2;
import o.v54;
import o.ve6;
import o.vu2;
import o.wu0;
import o.yl4;
import o.zr2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001ZB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003JQ\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nj\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000b`\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0004*\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020$2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\u0003J\u0019\u0010-\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00101\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u00101\u001a\u0004\bF\u0010GR\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u00101\u001a\u0004\bJ\u0010KR\u001d\u0010\t\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u00101\u001a\u0004\bM\u0010KR\u001d\u0010\b\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u00101\u001a\u0004\bO\u0010KR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001c\u0010X\u001a\n U*\u0004\u0018\u00010T0T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006["}, d2 = {"Lcom/snaptube/premium/preview/guide/PlaylistGuideFragment;", "Lcom/snaptube/premium/localplay/guide/BaseLocalPlayGuideFragment;", "<init>", "()V", "Lo/dd8;", "s3", "", "triggerTag", "from", "triggerPos", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "o3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;", "g3", "(Ljava/lang/String;)V", "x3", "mediaId", "", "Landroid/support/v4/media/MediaDescriptionCompat;", "playlist", "Lo/ip4;", "f3", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "Landroidx/recyclerview/widget/RecyclerView;", "e3", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/snaptube/premium/log/model/DismissReason;", "dismissReason", "H0", "(Lcom/snaptube/premium/log/model/DismissReason;)V", "Lo/zr2;", CampaignEx.JSON_KEY_AD_R, "Lo/i14;", "h3", "()Lo/zr2;", "binding", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "s", "l3", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "playbackViewModel", "Lcom/snaptube/premium/preview/audio/LocalPlaylistAdapter;", "t", "n3", "()Lcom/snaptube/premium/preview/audio/LocalPlaylistAdapter;", "playlistAdapter", "Lcom/snaptube/player_guide/IPlayerGuide;", "u", "m3", "()Lcom/snaptube/player_guide/IPlayerGuide;", "playerGuide", "", "v", "j3", "()Z", "forAudio", "w", "r3", "()Ljava/lang/String;", SnapAdConstants.KEY_X, "q3", SnapAdConstants.KEY_Y, "k3", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "z", "Lcom/snaptube/premium/helper/ForegroundTimeTrackHelper;", "timeTrackHelper", "Lcom/snaptube/player_guide/PlayerGuideAdPos;", "kotlin.jvm.PlatformType", "i3", "()Lcom/snaptube/player_guide/PlayerGuideAdPos;", "curAdPos", "A", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPlaylistGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaylistGuideFragment.kt\ncom/snaptube/premium/preview/guide/PlaylistGuideFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,235:1\n24#2:236\n84#3,6:237\n329#4,4:243\n350#5,7:247\n1549#5:254\n1620#5,3:255\n*S KotlinDebug\n*F\n+ 1 PlaylistGuideFragment.kt\ncom/snaptube/premium/preview/guide/PlaylistGuideFragment\n*L\n40#1:236\n41#1:237,6\n84#1:243,4\n174#1:247,7\n194#1:254\n194#1:255,3\n*E\n"})
/* loaded from: classes4.dex */
public final class PlaylistGuideFragment extends BaseLocalPlayGuideFragment {
    public static final a A = new a(null);
    public final i14 r = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final zr2 invoke() {
            Object invoke = zr2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (zr2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentPlaylistGuideBinding");
        }
    });
    public final i14 s = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 t = b.b(new tu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$playlistAdapter$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final LocalPlaylistAdapter invoke() {
            return new LocalPlaylistAdapter(PlaylistGuideFragment.this);
        }
    });
    public final i14 u = b.b(new tu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$playerGuide$2
        @Override // o.tu2
        public final IPlayerGuide invoke() {
            return m03.b0();
        }
    });
    public final i14 v = b.b(new tu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$forAudio$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            Bundle arguments = PlaylistGuideFragment.this.getArguments();
            return Boolean.valueOf(arguments != null ? arguments.getBoolean("arg_is_audio") : true);
        }
    });
    public final i14 w = b.b(new tu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$triggerTag$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final String invoke() {
            Bundle arguments = PlaylistGuideFragment.this.getArguments();
            if (arguments != null) {
                return arguments.getString("arg_trigger_tag");
            }
            return null;
        }
    });
    public final i14 x = b.b(new tu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$triggerPos$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final String invoke() {
            Bundle arguments = PlaylistGuideFragment.this.getArguments();
            if (arguments != null) {
                return arguments.getString("trigger_pos");
            }
            return null;
        }
    });
    public final i14 y = b.b(new tu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$from$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final String invoke() {
            Bundle arguments = PlaylistGuideFragment.this.getArguments();
            if (arguments != null) {
                return arguments.getString("from");
            }
            return null;
        }
    });
    public ForegroundTimeTrackHelper z;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final PlaylistGuideFragment a(boolean z, String str, int i, String str2, Bundle bundle) {
            PlaylistGuideFragment playlistGuideFragment = new PlaylistGuideFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("arg_is_audio", z);
            bundle2.putInt("exactly_height", i);
            bundle2.putString("arg_trigger_tag", str);
            bundle2.putString("from", str2);
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            playlistGuideFragment.setArguments(bundle2);
            return playlistGuideFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    private final String k3() {
        return (String) this.y.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaybackViewModel l3() {
        return (LocalPlaybackViewModel) this.s.getValue();
    }

    private final IPlayerGuide m3() {
        Object value = this.u.getValue();
        cr3.e(value, "<get-playerGuide>(...)");
        return (IPlayerGuide) value;
    }

    public static /* synthetic */ HashMap p3(PlaylistGuideFragment playlistGuideFragment, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return playlistGuideFragment.o3(str, str2, str3);
    }

    private final void s3() {
        PlayerGuideAdPos playerGuideAdPos;
        RecyclerView recyclerView = h3().c;
        cr3.e(recyclerView, "binding.rvPlaylist");
        e3(recyclerView);
        if (j3()) {
            playerGuideAdPos = PlayerGuideAdPos.AD_POS_MUSIC_DETAIL_CONTINUE_PLAY;
            cr3.e(playerGuideAdPos, "AD_POS_MUSIC_DETAIL_CONTINUE_PLAY");
            m3().t(playerGuideAdPos, getView(), Boolean.TRUE, p3(this, r3(), k3(), null, 4, null));
            RecyclerView recyclerView2 = h3().c;
            cr3.e(recyclerView2, "binding.rvPlaylist");
            ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = pn2.a(27.0f);
                marginLayoutParams.bottomMargin = pn2.a(48.0f);
                recyclerView2.setLayoutParams(marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        } else {
            playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_DETAIL_CONTINUE_PLAY;
            cr3.e(playerGuideAdPos, "AD_POS_VIDEO_DETAIL_CONTINUE_PLAY");
            m3().t(playerGuideAdPos, getView(), Boolean.TRUE, p3(this, r3(), null, null, 6, null));
        }
        h3().b.c(m3(), playerGuideAdPos, this, q3());
        h3().b.setOnClickListener(new View.OnClickListener() { // from class: o.zv5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlaylistGuideFragment.t3(PlaylistGuideFragment.this, view);
            }
        });
        PlayGuideButton playGuideButton = h3().b;
        cr3.e(playGuideButton, "binding.playGuideButton");
        io7.f(playGuideButton, false, true, true, 1, null);
        h3().e.setOnClickListener(new View.OnClickListener() { // from class: o.aw5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlaylistGuideFragment.u3(PlaylistGuideFragment.this, view);
            }
        });
        h3().d.setOnClickListener(new View.OnClickListener() { // from class: o.bw5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlaylistGuideFragment.v3(PlaylistGuideFragment.this, view);
            }
        });
        n3().setOnItemClickListener(new OnItemClickListener() { // from class: o.cw5
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PlaylistGuideFragment.w3(PlaylistGuideFragment.this, baseQuickAdapter, view, i);
            }
        });
        n3().y(new tu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$initView$6
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                zr2 h3;
                h3 = PlaylistGuideFragment.this.h3();
                return Boolean.valueOf(h3.c.isComputingLayout());
            }
        });
    }

    public static final void t3(PlaylistGuideFragment playlistGuideFragment, View view) {
        cr3.f(playlistGuideFragment, "this$0");
        playlistGuideFragment.g3("ad_cta_btn");
    }

    public static final void u3(PlaylistGuideFragment playlistGuideFragment, View view) {
        cr3.f(playlistGuideFragment, "this$0");
        playlistGuideFragment.g3("ad_cta_title");
    }

    public static final void v3(PlaylistGuideFragment playlistGuideFragment, View view) {
        cr3.f(playlistGuideFragment, "this$0");
        playlistGuideFragment.g3("ad_cta_subtitle");
    }

    public static final void w3(PlaylistGuideFragment playlistGuideFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        cr3.f(playlistGuideFragment, "this$0");
        cr3.f(baseQuickAdapter, "<anonymous parameter 0>");
        cr3.f(view, "<anonymous parameter 1>");
        playlistGuideFragment.g3("item");
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.premium.views.CommonPopupView.g
    public void H0(DismissReason dismissReason) {
        String triggerTag;
        Long l;
        super.H0(dismissReason);
        if (dismissReason != null && (triggerTag = dismissReason.toTriggerTag()) != null) {
            a.C0429a c0429a = com.snaptube.premium.preview.log.a.d;
            PlayerGuideAdPos i3 = i3();
            cr3.e(i3, "curAdPos");
            com.snaptube.premium.preview.log.a a2 = c0429a.a(i3, triggerTag).a(l3().Z());
            ForegroundTimeTrackHelper foregroundTimeTrackHelper = this.z;
            if (foregroundTimeTrackHelper != null) {
                l = Long.valueOf(foregroundTimeTrackHelper.a());
            } else {
                l = null;
            }
            a2.b(l).c();
        }
        h3().b.f();
    }

    public final void e3(RecyclerView recyclerView) {
        final Context requireContext = requireContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext) { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$bindAdapter$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        recyclerView.setAdapter(n3());
    }

    public final List f3(String str, List list) {
        Iterator it2 = list.iterator();
        int i = 0;
        while (true) {
            if (it2.hasNext()) {
                if (cr3.a(yl4.c((MediaDescriptionCompat) it2.next()), str)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        pp3 p = tb6.p(i, i + 8);
        if (p.e() >= list.size()) {
            if (list.size() >= 8) {
                list = CollectionsKt___CollectionsKt.r0(list, list);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                arrayList.addAll(list.subList(0, p.d()));
                while (arrayList.size() <= p.e()) {
                    arrayList.add(ip4.b.a());
                }
                list = arrayList;
            }
        }
        ArrayList arrayList2 = new ArrayList(wu0.t(p, 10));
        Iterator it3 = p.iterator();
        while (it3.hasNext()) {
            arrayList2.add(new ip4((MediaDescriptionCompat) list.get(((lp3) it3).a())));
        }
        return arrayList2;
    }

    public final void g3(String str) {
        LocalPlaybackViewModel l3 = l3();
        PlayerGuideAdPos i3 = i3();
        cr3.e(i3, "curAdPos");
        l3.x0(i3, k3(), str, h3().b.e());
    }

    public final zr2 h3() {
        return (zr2) this.r.getValue();
    }

    public final PlayerGuideAdPos i3() {
        if (j3()) {
            return PlayerGuideAdPos.AD_POS_MUSIC_DETAIL_CONTINUE_PLAY;
        }
        return PlayerGuideAdPos.AD_POS_VIDEO_DETAIL_CONTINUE_PLAY;
    }

    public final boolean j3() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    public final LocalPlaylistAdapter n3() {
        return (LocalPlaylistAdapter) this.t.getValue();
    }

    public final HashMap o3(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        com.snaptube.premium.preview.log.b.a.a(hashMap, l3().Z());
        hashMap.put("trigger_tag", str);
        hashMap.put("from", str2);
        hashMap.put("trigger_pos", str3);
        return hashMap;
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.z = new ForegroundTimeTrackHelper(this);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b = h3().b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        PlayerGuideAdPos playerGuideAdPos;
        super.onResume();
        if (j3()) {
            playerGuideAdPos = PlayerGuideAdPos.AD_POS_MUSIC_DETAIL_CONTINUE_PLAY;
        } else {
            playerGuideAdPos = PlayerGuideAdPos.AD_POS_VIDEO_DETAIL_CONTINUE_PLAY;
        }
        v54 v54Var = v54.a;
        IPlayerGuide m3 = m3();
        cr3.e(playerGuideAdPos, AdFbPostKey.AD_POS);
        v54Var.a(m3, playerGuideAdPos, q3());
    }

    @Override // com.snaptube.premium.localplay.guide.BaseLocalPlayGuideFragment, com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        s3();
        x3();
    }

    public final String q3() {
        return (String) this.x.getValue();
    }

    public final String r3() {
        return (String) this.w.getValue();
    }

    public final void x3() {
        dn7 k0 = l3().k0();
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        FlowKt.c(k0, viewLifecycleOwner, null, new vu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$observePlayState$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull String str) {
                LocalPlaybackViewModel l3;
                LocalPlaylistAdapter n3;
                LocalPlaybackViewModel l32;
                List f3;
                LocalPlaylistAdapter n32;
                cr3.f(str, "it");
                l3 = PlaylistGuideFragment.this.l3();
                if (!l3.t0().isEmpty()) {
                    n3 = PlaylistGuideFragment.this.n3();
                    PlaylistGuideFragment playlistGuideFragment = PlaylistGuideFragment.this;
                    l32 = playlistGuideFragment.l3();
                    f3 = playlistGuideFragment.f3(str, l32.t0());
                    n3.setList(f3);
                    n32 = PlaylistGuideFragment.this.n3();
                    n32.z(str);
                }
            }
        }, 2, null);
        g87 m0 = l3().m0();
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        FlowKt.c(m0, viewLifecycleOwner2, null, new vu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$observePlayState$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PlaybackStateCompat) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull PlaybackStateCompat playbackStateCompat) {
                LocalPlaylistAdapter n3;
                cr3.f(playbackStateCompat, "it");
                n3 = PlaylistGuideFragment.this.n3();
                n3.B(playbackStateCompat.getState());
            }
        }, 2, null);
        dn7 p0 = l3().p0();
        j24 viewLifecycleOwner3 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner3, "viewLifecycleOwner");
        FlowKt.c(p0, viewLifecycleOwner3, null, new vu2() { // from class: com.snaptube.premium.preview.guide.PlaylistGuideFragment$observePlayState$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull List<MediaDescriptionCompat> list) {
                LocalPlaybackViewModel l3;
                dd8 dd8Var;
                LocalPlaylistAdapter n3;
                List f3;
                LocalPlaylistAdapter n32;
                List f32;
                LocalPlaylistAdapter n33;
                cr3.f(list, "it");
                if (!list.isEmpty()) {
                    l3 = PlaylistGuideFragment.this.l3();
                    String str = (String) l3.k0().getValue();
                    if (str != null) {
                        PlaylistGuideFragment playlistGuideFragment = PlaylistGuideFragment.this;
                        n32 = playlistGuideFragment.n3();
                        f32 = playlistGuideFragment.f3(str, list);
                        n32.setList(f32);
                        n33 = playlistGuideFragment.n3();
                        n33.z(str);
                        dd8Var = dd8.a;
                    } else {
                        dd8Var = null;
                    }
                    if (dd8Var == null) {
                        n3 = PlaylistGuideFragment.this.n3();
                        f3 = PlaylistGuideFragment.this.f3(null, list);
                        n3.setList(f3);
                    }
                }
            }
        }, 2, null);
    }
}
