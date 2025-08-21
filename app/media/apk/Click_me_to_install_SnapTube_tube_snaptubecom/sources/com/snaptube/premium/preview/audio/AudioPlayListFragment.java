package com.snaptube.premium.preview.audio;

import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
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
import com.snaptube.base.BaseFragment;
import com.snaptube.ktx.FlowKt;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.preview.audio.AudioPlayListFragment;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import o.aa2;
import o.cr3;
import o.dc6;
import o.dd8;
import o.dn7;
import o.g87;
import o.i14;
import o.io7;
import o.ip4;
import o.j24;
import o.mt8;
import o.nf1;
import o.qq2;
import o.rx3;
import o.tu2;
import o.ve6;
import o.vu2;
import o.wu0;
import o.yb3;
import o.yl4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 H2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0003R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R*\u00101\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00105\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R0\u0010>\u001a\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u0005\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/snaptube/premium/preview/audio/AudioPlayListFragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "Lo/dd8;", "U2", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "g3", "T2", "Lo/qq2;", f.c, "Lo/i14;", "W2", "()Lo/qq2;", "binding", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "g", "Y2", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "playbackViewModel", "Lcom/snaptube/premium/preview/audio/LocalPlaylistAdapter;", h.a, "Z2", "()Lcom/snaptube/premium/preview/audio/LocalPlaylistAdapter;", "playlistAdapter", "", "i", "Ljava/lang/String;", "playMediaId", "Lkotlin/Function0;", "j", "Lo/tu2;", "getPlayAllAction", "()Lo/tu2;", "f3", "(Lo/tu2;)V", "playAllAction", CampaignEx.JSON_KEY_AD_K, "getItemClickAction", "d3", "itemClickAction", "Lkotlin/Function1;", "", "l", "Lo/vu2;", "X2", "()Lo/vu2;", "e3", "(Lo/vu2;)V", "onContentHeightChange", "", "m", "Lo/dc6;", "a3", "()Z", "secretMedia", "n", "Z", "scrolled", o.a, "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAudioPlayListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioPlayListFragment.kt\ncom/snaptube/premium/preview/audio/AudioPlayListFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 Any.kt\ncom/snaptube/ktx/AnyKt\n*L\n1#1,159:1\n24#2:160\n84#3,6:161\n262#4,2:167\n8#5:169\n*S KotlinDebug\n*F\n+ 1 AudioPlayListFragment.kt\ncom/snaptube/premium/preview/audio/AudioPlayListFragment\n*L\n31#1:160\n32#1:161,6\n92#1:167,2\n102#1:169\n*E\n"})
/* loaded from: classes4.dex */
public final class AudioPlayListFragment extends BaseFragment {
    public String i;
    public tu2 j;
    public tu2 k;
    public vu2 l;
    public boolean n;
    public static final /* synthetic */ rx3[] p = {ve6.i(new PropertyReference1Impl(AudioPlayListFragment.class, "secretMedia", "getSecretMedia()Z", 0))};

    /* renamed from: o  reason: collision with root package name */
    public static final a f455o = new a(null);
    public final i14 f = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPlayListFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final qq2 invoke() {
            Object invoke = qq2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (qq2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentAudioListBinding");
        }
    });
    public final i14 g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPlayListFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPlayListFragment$special$$inlined$activityViewModels$default$2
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
    public final i14 h = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPlayListFragment$playlistAdapter$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final LocalPlaylistAdapter invoke() {
            return new LocalPlaylistAdapter(AudioPlayListFragment.this);
        }
    });
    public final dc6 m = aa2.b(this, "args_secret_media", null, 2, null).a(this, p[0]);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final AudioPlayListFragment a(boolean z) {
            AudioPlayListFragment audioPlayListFragment = new AudioPlayListFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("args_secret_media", z);
            audioPlayListFragment.setArguments(bundle);
            return audioPlayListFragment;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends RecyclerView.q {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            cr3.f(recyclerView, "recyclerView");
            if (i == 0) {
                AudioPlayListFragment.this.Z2().B(AudioPlayListFragment.this.Y2().b0());
            }
        }
    }

    private final void U2(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(Z2());
        Z2().setOnItemClickListener(new OnItemClickListener() { // from class: o.gw
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AudioPlayListFragment.V2(AudioPlayListFragment.this, baseQuickAdapter, view, i);
            }
        });
        recyclerView.addOnScrollListener(new b());
    }

    public static final void V2(AudioPlayListFragment audioPlayListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        String str;
        cr3.f(audioPlayListFragment, "this$0");
        cr3.f(baseQuickAdapter, "<anonymous parameter 0>");
        cr3.f(view, "<anonymous parameter 1>");
        String c = yl4.c(((ip4) audioPlayListFragment.Z2().getItem(i)).b());
        if (c == null) {
            return;
        }
        if (cr3.a(audioPlayListFragment.i, c)) {
            yb3 j0 = audioPlayListFragment.Y2().j0();
            if (j0 != null) {
                j0.g();
                return;
            }
            return;
        }
        LocalPlaybackViewModel.P0(audioPlayListFragment.Y2(), "click_list_item", null, 2, null);
        LocalPlaybackViewModel Y2 = audioPlayListFragment.Y2();
        LocalPlaybackViewModel.From from = LocalPlaybackViewModel.From.AUDIO;
        if (audioPlayListFragment.a3()) {
            str = "vault_music_detail";
        } else {
            str = "music_detail";
        }
        LocalPlaybackViewModel.I0(Y2, c, "local_playback.play_audio", from, true, false, 0L, str, null, 48, null);
        tu2 tu2Var = audioPlayListFragment.k;
        if (tu2Var != null) {
            tu2Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaybackViewModel Y2() {
        return (LocalPlaybackViewModel) this.g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaylistAdapter Z2() {
        return (LocalPlaylistAdapter) this.h.getValue();
    }

    private final boolean a3() {
        return ((Boolean) this.m.a(this, p[0])).booleanValue();
    }

    public static final void b3(AudioPlayListFragment audioPlayListFragment, View view) {
        String str;
        cr3.f(audioPlayListFragment, "this$0");
        audioPlayListFragment.Y2().O0("click_play_all", "click_list_title");
        String s = audioPlayListFragment.Z2().s();
        if (s != null) {
            LocalPlaybackViewModel Y2 = audioPlayListFragment.Y2();
            LocalPlaybackViewModel.From from = LocalPlaybackViewModel.From.AUDIO;
            if (audioPlayListFragment.a3()) {
                str = "vault_music_detail";
            } else {
                str = "music_detail";
            }
            LocalPlaybackViewModel.I0(Y2, s, "click_play_all", from, true, false, 0L, str, null, 48, null);
        }
        audioPlayListFragment.T2();
    }

    public static final void c3(AudioPlayListFragment audioPlayListFragment, View view) {
        cr3.f(audioPlayListFragment, "this$0");
        audioPlayListFragment.Y2().O0("click_play_all", "click_list_title");
        audioPlayListFragment.T2();
    }

    public final void T2() {
        tu2 tu2Var;
        if (!a3() && (tu2Var = this.j) != null) {
            tu2Var.invoke();
        }
    }

    public final qq2 W2() {
        return (qq2) this.f.getValue();
    }

    public final vu2 X2() {
        return this.l;
    }

    public final void d3(tu2 tu2Var) {
        this.k = tu2Var;
    }

    public final void e3(vu2 vu2Var) {
        this.l = vu2Var;
    }

    public final void f3(tu2 tu2Var) {
        this.j = tu2Var;
    }

    public final void g3() {
        int t = Z2().t();
        if (!this.n && Z2().getItemCount() > 1 && t != -1) {
            RecyclerView.LayoutManager layoutManager = W2().e.getLayoutManager();
            if (layoutManager != null) {
                if (!(layoutManager instanceof LinearLayoutManager)) {
                    layoutManager = null;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                if (linearLayoutManager != null) {
                    linearLayoutManager.scrollToPositionWithOffset(t, 0);
                }
            }
            this.n = true;
        }
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        LinearLayout b2 = W2().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        int i;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = W2().e;
        cr3.e(recyclerView, "onViewCreated$lambda$0");
        U2(recyclerView);
        io7.f(recyclerView, false, true, true, 1, null);
        dn7 p0 = Y2().p0();
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        FlowKt.c(p0, viewLifecycleOwner, null, new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPlayListFragment$onViewCreated$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull List<MediaDescriptionCompat> list) {
                cr3.f(list, "list");
                LocalPlaylistAdapter Z2 = AudioPlayListFragment.this.Z2();
                ArrayList arrayList = new ArrayList(wu0.t(list, 10));
                for (MediaDescriptionCompat mediaDescriptionCompat : list) {
                    arrayList.add(new ip4(mediaDescriptionCompat));
                }
                Z2.setList(arrayList);
                vu2 X2 = AudioPlayListFragment.this.X2();
                if (X2 != null) {
                    X2.invoke(Integer.valueOf(AudioPlayListFragment.this.Z2().u()));
                }
                AudioPlayListFragment.this.g3();
            }
        }, 2, null);
        dn7 k0 = Y2().k0();
        j24 viewLifecycleOwner2 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner2, "viewLifecycleOwner");
        FlowKt.c(k0, viewLifecycleOwner2, null, new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPlayListFragment$onViewCreated$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull String str) {
                cr3.f(str, "it");
                AudioPlayListFragment.this.i = str;
                AudioPlayListFragment.this.Z2().z(str);
                AudioPlayListFragment.this.g3();
            }
        }, 2, null);
        g87 m0 = Y2().m0();
        j24 viewLifecycleOwner3 = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner3, "viewLifecycleOwner");
        FlowKt.c(m0, viewLifecycleOwner3, null, new vu2() { // from class: com.snaptube.premium.preview.audio.AudioPlayListFragment$onViewCreated$4
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PlaybackStateCompat) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull PlaybackStateCompat playbackStateCompat) {
                cr3.f(playbackStateCompat, "it");
                AudioPlayListFragment.this.Z2().B(playbackStateCompat.getState());
            }
        }, 2, null);
        W2().d.setOnClickListener(new View.OnClickListener() { // from class: o.ew
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AudioPlayListFragment.b3(AudioPlayListFragment.this, view2);
            }
        });
        W2().f.setOnClickListener(new View.OnClickListener() { // from class: o.fw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AudioPlayListFragment.c3(AudioPlayListFragment.this, view2);
            }
        });
        LinearLayout linearLayout = W2().d;
        cr3.e(linearLayout, "binding.llPlayAll");
        if (!a3()) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        Z2().y(new tu2() { // from class: com.snaptube.premium.preview.audio.AudioPlayListFragment$onViewCreated$7
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                qq2 W2;
                W2 = AudioPlayListFragment.this.W2();
                return Boolean.valueOf(W2.e.isComputingLayout());
            }
        });
    }
}
