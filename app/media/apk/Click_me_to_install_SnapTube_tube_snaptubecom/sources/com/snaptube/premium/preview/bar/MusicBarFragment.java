package com.snaptube.premium.preview.bar;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.base.BaseFragment;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.files.downloaded.DownloadedTaskFragment;
import com.snaptube.premium.files.downloaded.DownloadedTaskViewModel;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.preview.bar.MusicBarFragment;
import com.snaptube.premium.preview.log.PreviewTracker;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
import com.snaptube.util.ProductionEnv;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.d88;
import o.ft8;
import o.hi6;
import o.i14;
import o.k24;
import o.kb0;
import o.mt8;
import o.nf1;
import o.nn1;
import o.nt8;
import o.pn2;
import o.po0;
import o.rj0;
import o.sl4;
import o.ti6;
import o.tu2;
import o.ve6;
import o.xd0;
import o.xy4;
import o.y91;
import o.yb3;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 l2\u00020\u0001:\u0001mB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\"\u001a\u00020\u001cH\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0082@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J#\u0010*\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020%H\u0082@ø\u0001\u0000¢\u0006\u0004\b*\u0010(J\u001b\u0010+\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b/\u0010.J\u0019\u00100\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b0\u0010.J\u0019\u00102\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b2\u00103J=\u0010:\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u001c2\u0006\u00105\u001a\u0002042\b\u00106\u001a\u0004\u0018\u00010\u001c2\u0006\u00108\u001a\u0002072\b\b\u0002\u00109\u001a\u00020%H\u0002¢\u0006\u0004\b:\u0010;J+\u0010<\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u00106\u001a\u0004\u0018\u00010\u001c2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010@\u001a\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0018\u0010T\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010OR\u0018\u0010W\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0018\u0010d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010j\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006n"}, d2 = {"Lcom/snaptube/premium/preview/bar/MusicBarFragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onStart", "onStop", "e3", "n3", "f3", "i3", "h3", "g3", "", "action", "Lcom/snaptube/premium/preview/bar/MusicBarData;", "musicBarData", "s3", "(Ljava/lang/String;Lcom/snaptube/premium/preview/bar/MusicBarData;)V", "filePath", "l3", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "playWhenReady", "w3", "(Lcom/snaptube/premium/preview/bar/MusicBarData;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t3", "v3", "u3", "(Lcom/snaptube/premium/preview/bar/MusicBarData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y3", "(Lcom/snaptube/premium/preview/bar/MusicBarData;)V", "x3", "B3", "title", "C3", "(Ljava/lang/String;)V", "", "mediaType", "thumbnailUrl", "Landroid/widget/ImageView;", "cover", "switchBg", "z3", "(Ljava/lang/String;ILjava/lang/String;Landroid/widget/ImageView;Z)V", "A3", "(Ljava/lang/String;Ljava/lang/String;I)V", "Lo/xy4;", f.c, "Lo/i14;", "j3", "()Lo/xy4;", "binding", "Lcom/snaptube/premium/preview/bar/MusicBarViewModel;", "g", "m3", "()Lcom/snaptube/premium/preview/bar/MusicBarViewModel;", "viewModel", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", h.a, "k3", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "playbackViewModel", "i", "Ljava/lang/String;", "lastTitle", "j", "lastFilePath", CampaignEx.JSON_KEY_AD_K, "lastIconUrl", "l", "Ljava/lang/Integer;", "lastMediaType", "Lcom/snaptube/premium/preview/bar/MusicBarDataFrom;", "m", "Lcom/snaptube/premium/preview/bar/MusicBarDataFrom;", "lastMusicDataFrom", "Landroid/graphics/drawable/Drawable;", "n", "Landroid/graphics/drawable/Drawable;", "pauseDrawable", o.a, "playDrawable", TtmlNode.TAG_P, "Landroid/view/View;", "reBackButton", "q", "Z", "boundMusicService", "Landroid/content/ServiceConnection;", CampaignEx.JSON_KEY_AD_R, "Landroid/content/ServiceConnection;", "musicServiceConn", "s", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMusicBarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusicBarFragment.kt\ncom/snaptube/premium/preview/bar/MusicBarFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 PreviewTracker.kt\ncom/snaptube/premium/preview/log/PreviewTrackerKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,466:1\n24#2:467\n56#3,10:468\n84#3,6:478\n56#3,10:484\n110#4:494\n99#4,13:495\n262#5,2:508\n*S KotlinDebug\n*F\n+ 1 MusicBarFragment.kt\ncom/snaptube/premium/preview/bar/MusicBarFragment\n*L\n60#1:467\n61#1:468,10\n62#1:478,6\n110#1:484,10\n230#1:494\n230#1:495,13\n342#1:508,2\n*E\n"})
/* loaded from: classes4.dex */
public final class MusicBarFragment extends BaseFragment {
    public static final a s = new a(null);
    public static final int t = pn2.a(64.0f);
    public static final int u = pn2.a(28.0f);
    public final i14 f = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.preview.bar.MusicBarFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final xy4 invoke() {
            Object invoke = xy4.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (xy4) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.MusicPlaybackControlBarBinding");
        }
    });
    public final i14 g;
    public final i14 h;
    public String i;
    public String j;
    public String k;
    public Integer l;
    public MusicBarDataFrom m;
    public Drawable n;

    /* renamed from: o  reason: collision with root package name */
    public Drawable f457o;
    public View p;
    public boolean q;
    public final ServiceConnection r;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final int a() {
            return MusicBarFragment.t;
        }

        public final MusicBarFragment b() {
            return new MusicBarFragment();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder instanceof PlayerService.b) {
                MusicBarFragment.this.q = true;
                yb3 j0 = MusicBarFragment.this.m3().b0().j0();
                if (j0 != null) {
                    j0.onServiceConnected(componentName, iBinder);
                    return;
                }
                return;
            }
            ProductionEnv.errorLog("MusicBarViewModel", "service is not instanceof PlayerService.LocalBinder!");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            yb3 j0 = MusicBarFragment.this.m3().b0().j0();
            if (j0 != null) {
                j0.onServiceDisconnected(componentName);
            }
            MusicBarFragment.this.q = false;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends y91 {
        public final /* synthetic */ ImageView d;
        public final /* synthetic */ MusicBarFragment e;
        public final /* synthetic */ String f;
        public final /* synthetic */ int g;
        public final /* synthetic */ String h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ImageView imageView, MusicBarFragment musicBarFragment, String str, int i, String str2, int i2, int i3) {
            super(i2, i3);
            this.d = imageView;
            this.e = musicBarFragment;
            this.f = str;
            this.g = i;
            this.h = str2;
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            this.d.setImageDrawable(drawable);
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            if (FragmentKt.d(this.e) && cr3.a(this.e.k, this.f)) {
                ti6 w = com.bumptech.glide.a.w(this.d);
                cr3.e(w, "with(cover)");
                Context context = this.d.getContext();
                cr3.e(context, "cover.context");
                hi6 p = sl4.p(w, context, this.g, this.h, this.f, false, true, 16, null);
                if (this.g == 2) {
                    p.t0(new rj0(), new po0());
                } else {
                    p.r0(new rj0());
                }
                p.H0(this.d);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class d extends y91 {
        public d() {
        }

        @Override // o.ax7
        /* renamed from: a */
        public void i(Drawable drawable, d88 d88Var) {
            cr3.f(drawable, "resource");
            MusicBarFragment.this.j3().b.setBackground(drawable);
        }

        @Override // o.ax7
        public void p(Drawable drawable) {
        }

        @Override // o.y91, o.ax7
        public void s(Drawable drawable) {
            MusicBarFragment.this.j3().b.setBackground(drawable);
        }
    }

    public MusicBarFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.preview.bar.MusicBarFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(MusicBarViewModel.class), new tu2() { // from class: com.snaptube.premium.preview.bar.MusicBarFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.premium.preview.bar.MusicBarFragment$special$$inlined$viewModels$default$3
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
        this.h = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.preview.bar.MusicBarFragment$special$$inlined$activityViewModels$default$1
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
        }, new tu2() { // from class: com.snaptube.premium.preview.bar.MusicBarFragment$special$$inlined$activityViewModels$default$2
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
        this.r = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C3(String str) {
        if (cr3.a(str, this.i)) {
            return;
        }
        this.i = str;
        j3().j.setText(str);
    }

    private final LocalPlaybackViewModel k3() {
        return (LocalPlaybackViewModel) this.h.getValue();
    }

    public static final void o3(MusicBarFragment musicBarFragment, View view) {
        cr3.f(musicBarFragment, "this$0");
        musicBarFragment.i3();
    }

    public static final void p3(MusicBarFragment musicBarFragment, View view) {
        cr3.f(musicBarFragment, "this$0");
        musicBarFragment.h3();
    }

    public static final void q3(MusicBarFragment musicBarFragment, View view) {
        cr3.f(musicBarFragment, "this$0");
        musicBarFragment.g3();
    }

    public static final void r3(MusicBarFragment musicBarFragment, View view) {
        cr3.f(musicBarFragment, "this$0");
        musicBarFragment.f3();
    }

    public final void A3(String str, String str2, int i) {
        if (!FragmentKt.d(this)) {
            return;
        }
        ti6 x = com.bumptech.glide.a.x(this);
        cr3.e(x, "with(this)");
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        ((hi6) sl4.p(x, requireContext, i, str, str2, true, false, 32, null).r0(new kb0(25, 10))).E0(new d());
    }

    public final void B3(MusicBarData musicBarData) {
        int i;
        View view;
        View view2;
        if (this.p == null) {
            STNavigator sTNavigator = STNavigator.a;
            FragmentManager parentFragmentManager = getParentFragmentManager();
            cr3.e(parentFragmentManager, "parentFragmentManager");
            Fragment l = sTNavigator.l(parentFragmentManager, DownloadedTaskFragment.class);
            if (l != null && (view2 = l.getView()) != null) {
                view = view2.findViewById(R.id.bt_reback_top);
            } else {
                view = null;
            }
            this.p = view;
        }
        View view3 = this.p;
        if (view3 != null) {
            if (musicBarData == null) {
                i = u;
            } else {
                i = u + t;
            }
            ft8.c(view3, i);
        }
    }

    public final void e3() {
        m3().W();
    }

    public final void f3() {
        MusicBarViewModel.f.c();
        PlayerService.a aVar = PlayerService.j;
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        aVar.m(requireContext, PlayerType.LOCAL);
        MusicBarData musicBarData = (MusicBarData) m3().Z().getValue();
        if (musicBarData != null) {
            s3("close_music_play_bar", musicBarData);
        }
    }

    public final void g3() {
        MusicBarData musicBarData = (MusicBarData) m3().Z().getValue();
        if (musicBarData == null) {
            return;
        }
        s3("click_next", musicBarData);
        zd0.d(k24.a(this), null, null, new MusicBarFragment$clickNextView$1(this, musicBarData, null), 3, null);
    }

    public final void h3() {
        zd0.d(k24.a(this), nn1.c(), null, new MusicBarFragment$clickPlayView$1(this, null), 2, null);
    }

    public final void i3() {
        zd0.d(k24.a(this), nn1.c(), null, new MusicBarFragment$clickRootView$1(this, null), 2, null);
    }

    public final xy4 j3() {
        return (xy4) this.f.getValue();
    }

    public final Object l3(String str, Continuation continuation) {
        return xd0.g(nn1.b(), new MusicBarFragment$getPlaylistIdByFilePath$2(str, null), continuation);
    }

    public final MusicBarViewModel m3() {
        return (MusicBarViewModel) this.g.getValue();
    }

    public final void n3() {
        j3().b().setOnClickListener(new View.OnClickListener() { // from class: o.ny4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MusicBarFragment.o3(MusicBarFragment.this, view);
            }
        });
        j3().g.setOnClickListener(new View.OnClickListener() { // from class: o.oy4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MusicBarFragment.p3(MusicBarFragment.this, view);
            }
        });
        j3().f.setOnClickListener(new View.OnClickListener() { // from class: o.py4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MusicBarFragment.q3(MusicBarFragment.this, view);
            }
        });
        j3().d.setOnClickListener(new View.OnClickListener() { // from class: o.qy4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MusicBarFragment.r3(MusicBarFragment.this, view);
            }
        });
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.n = androidx.core.content.res.a.f(getResources(), R.drawable.ic_pause_filled, null);
        this.f457o = androidx.core.content.res.a.f(getResources(), R.drawable.ic_play_filled, null);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        FrameLayout b2 = j3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        MusicBarViewModel.f0(m3(), false, 1, null);
        j3().j.requestFocus();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        requireActivity().bindService(new Intent(requireActivity(), PlayerService.class), this.r, 1);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        if (this.q) {
            requireActivity().unbindService(this.r);
            this.q = false;
        }
        super.onStop();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        DownloadedTaskViewModel downloadedTaskViewModel;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        MusicBarViewModel m3 = m3();
        m3.i0(k3());
        STNavigator sTNavigator = STNavigator.a;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        cr3.e(parentFragmentManager, "parentFragmentManager");
        final Fragment l = sTNavigator.l(parentFragmentManager, DownloadedTaskFragment.class);
        if (l != null) {
            final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.preview.bar.MusicBarFragment$onViewCreated$lambda$0$$inlined$viewModels$default$1
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            i14 createViewModelLazy = FragmentViewModelLazyKt.createViewModelLazy(l, ve6.b(DownloadedTaskViewModel.class), new tu2() { // from class: com.snaptube.premium.preview.bar.MusicBarFragment$onViewCreated$lambda$0$$inlined$viewModels$default$2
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
            }, new tu2() { // from class: com.snaptube.premium.preview.bar.MusicBarFragment$onViewCreated$lambda$0$$inlined$viewModels$default$3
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
                        defaultViewModelProviderFactory = l.getDefaultViewModelProviderFactory();
                    }
                    cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                    return defaultViewModelProviderFactory;
                }
            });
            if (createViewModelLazy != null) {
                downloadedTaskViewModel = (DownloadedTaskViewModel) createViewModelLazy.getValue();
                m3.h0(downloadedTaskViewModel);
                m3.g0(this);
                n3();
                zd0.d(k24.a(this), null, null, new MusicBarFragment$onViewCreated$2(this, null), 3, null);
            }
        }
        downloadedTaskViewModel = null;
        m3.h0(downloadedTaskViewModel);
        m3.g0(this);
        n3();
        zd0.d(k24.a(this), null, null, new MusicBarFragment$onViewCreated$2(this, null), 3, null);
    }

    public final void s3(String str, MusicBarData musicBarData) {
        PreviewTracker previewTracker = new PreviewTracker();
        previewTracker.d().setEventName("Click");
        previewTracker.d().setAction(str);
        previewTracker.g("myfiles_download");
        previewTracker.c("play_bar");
        previewTracker.f(musicBarData);
        previewTracker.i();
    }

    public final void t3() {
        NavigationManager.R(getContext(), 0, null, false, null, null, "myfiles_download", "play_bar");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u3(com.snaptube.premium.preview.bar.MusicBarData r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.snaptube.premium.preview.bar.MusicBarFragment$openPreviewNext$1
            if (r0 == 0) goto L13
            r0 = r10
            com.snaptube.premium.preview.bar.MusicBarFragment$openPreviewNext$1 r0 = (com.snaptube.premium.preview.bar.MusicBarFragment$openPreviewNext$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.snaptube.premium.preview.bar.MusicBarFragment$openPreviewNext$1 r0 = new com.snaptube.premium.preview.bar.MusicBarFragment$openPreviewNext$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r9 = r0.L$0
            com.snaptube.premium.preview.bar.MusicBarFragment r9 = (com.snaptube.premium.preview.bar.MusicBarFragment) r9
            kotlin.c.b(r10)
            goto L48
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            kotlin.c.b(r10)
            java.lang.String r9 = r9.getFilePath()
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r10 = r8.l3(r9, r0)
            if (r10 != r1) goto L47
            return r1
        L47:
            r9 = r8
        L48:
            r2 = r10
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L50
            o.dd8 r9 = o.dd8.a
            return r9
        L50:
            android.content.Context r0 = r9.getContext()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r9 = "position_source"
            java.lang.String r10 = "myfiles_download"
            r4.putString(r9, r10)
            java.lang.String r9 = "trigger_pos"
            java.lang.String r10 = "click_musicbar_next"
            r4.putString(r9, r10)
            o.dd8 r9 = o.dd8.a
            java.lang.String r6 = "myfiles_download"
            java.lang.String r7 = "play_bar"
            r1 = 1
            r3 = 0
            r5 = 0
            com.snaptube.premium.NavigationManager.R(r0, r1, r2, r3, r4, r5, r6, r7)
            o.dd8 r9 = o.dd8.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.preview.bar.MusicBarFragment.u3(com.snaptube.premium.preview.bar.MusicBarData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v3(com.snaptube.premium.preview.bar.MusicBarData r10, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.snaptube.premium.preview.bar.MusicBarFragment$openVideoPreview$1
            if (r0 == 0) goto L13
            r0 = r12
            com.snaptube.premium.preview.bar.MusicBarFragment$openVideoPreview$1 r0 = (com.snaptube.premium.preview.bar.MusicBarFragment$openVideoPreview$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.snaptube.premium.preview.bar.MusicBarFragment$openVideoPreview$1 r0 = new com.snaptube.premium.preview.bar.MusicBarFragment$openVideoPreview$1
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            boolean r11 = r0.Z$0
            java.lang.Object r10 = r0.L$1
            com.snaptube.premium.preview.bar.MusicBarData r10 = (com.snaptube.premium.preview.bar.MusicBarData) r10
            java.lang.Object r0 = r0.L$0
            com.snaptube.premium.preview.bar.MusicBarFragment r0 = (com.snaptube.premium.preview.bar.MusicBarFragment) r0
            kotlin.c.b(r12)
        L32:
            r5 = r11
            goto L54
        L34:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3c:
            kotlin.c.b(r12)
            java.lang.String r12 = r10.getFilePath()
            r0.L$0 = r9
            r0.L$1 = r10
            r0.Z$0 = r11
            r0.label = r3
            java.lang.Object r12 = r9.l3(r12, r0)
            if (r12 != r1) goto L52
            return r1
        L52:
            r0 = r9
            goto L32
        L54:
            r1 = r12
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L5c
            o.dd8 r10 = o.dd8.a
            return r10
        L5c:
            android.content.Context r0 = r0.getContext()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r11 = "position_source"
            java.lang.String r12 = "myfiles_download"
            r3.putString(r11, r12)
            o.dd8 r11 = o.dd8.a
            java.lang.Long r10 = r10.getPos()
            if (r10 == 0) goto L7a
            long r10 = r10.longValue()
        L78:
            r6 = r10
            goto L7d
        L7a:
            r10 = 0
            goto L78
        L7d:
            java.lang.String r8 = "play_bar"
            r2 = 0
            r4 = 0
            com.snaptube.premium.NavigationManager.S0(r0, r1, r2, r3, r4, r5, r6, r8)
            o.dd8 r10 = o.dd8.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.preview.bar.MusicBarFragment.v3(com.snaptube.premium.preview.bar.MusicBarData, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w3(com.snaptube.premium.preview.bar.MusicBarData r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof com.snaptube.premium.preview.bar.MusicBarFragment$playAudio$1
            if (r0 == 0) goto L13
            r0 = r13
            com.snaptube.premium.preview.bar.MusicBarFragment$playAudio$1 r0 = (com.snaptube.premium.preview.bar.MusicBarFragment$playAudio$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.snaptube.premium.preview.bar.MusicBarFragment$playAudio$1 r0 = new com.snaptube.premium.preview.bar.MusicBarFragment$playAudio$1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            boolean r12 = r0.Z$0
            java.lang.Object r11 = r0.L$1
            com.snaptube.premium.preview.bar.MusicBarData r11 = (com.snaptube.premium.preview.bar.MusicBarData) r11
            java.lang.Object r0 = r0.L$0
            com.snaptube.premium.preview.bar.MusicBarFragment r0 = (com.snaptube.premium.preview.bar.MusicBarFragment) r0
            kotlin.c.b(r13)
        L32:
            r5 = r12
            goto L54
        L34:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3c:
            kotlin.c.b(r13)
            java.lang.String r13 = r11.getFilePath()
            r0.L$0 = r10
            r0.L$1 = r11
            r0.Z$0 = r12
            r0.label = r3
            java.lang.Object r13 = r10.l3(r13, r0)
            if (r13 != r1) goto L52
            return r1
        L52:
            r0 = r10
            goto L32
        L54:
            r1 = r13
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L5c
            o.dd8 r11 = o.dd8.a
            return r11
        L5c:
            com.snaptube.premium.preview.bar.MusicBarViewModel r12 = r0.m3()
            com.snaptube.premium.preview.video.LocalPlaybackViewModel r0 = r12.b0()
            com.snaptube.premium.preview.video.LocalPlaybackViewModel$From r3 = com.snaptube.premium.preview.video.LocalPlaybackViewModel.From.AUDIO
            java.lang.Long r11 = r11.getPos()
            if (r11 == 0) goto L72
            long r11 = r11.longValue()
        L70:
            r6 = r11
            goto L75
        L72:
            r11 = 0
            goto L70
        L75:
            java.lang.String r8 = "myfiles_download"
            java.lang.String r9 = "play_bar"
            java.lang.String r2 = "play_bar"
            r4 = 0
            r0.H0(r1, r2, r3, r4, r5, r6, r8, r9)
            o.dd8 r11 = o.dd8.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.preview.bar.MusicBarFragment.w3(com.snaptube.premium.preview.bar.MusicBarData, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void x3(MusicBarData musicBarData) {
        boolean z;
        int mediaType = musicBarData.getMediaType();
        Integer num = this.l;
        if (num != null && mediaType == num.intValue() && musicBarData.getFrom() == this.m) {
            return;
        }
        this.l = Integer.valueOf(musicBarData.getMediaType());
        this.m = musicBarData.getFrom();
        ImageView imageView = j3().f;
        cr3.e(imageView, "binding.ivNext");
        int i = 0;
        if (musicBarData.getMediaType() == 2 && musicBarData.getFrom() == MusicBarDataFrom.PLAY) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public final void y3(MusicBarData musicBarData) {
        Integer state = musicBarData.getState();
        if (state != null && state.intValue() == 3) {
            j3().j.b();
            j3().g.setImageDrawable(this.n);
            return;
        }
        j3().j.c();
        j3().g.setImageDrawable(this.f457o);
    }

    public final void z3(String str, int i, String str2, ImageView imageView, boolean z) {
        if (cr3.a(str, this.j) && cr3.a(str2, this.k)) {
            return;
        }
        this.j = str;
        this.k = str2;
        if (!FragmentKt.d(this)) {
            return;
        }
        ProductionEnv.d("MusicBarViewModel", "加载封面，filepath: " + str + ", iconUrl: " + str2);
        ti6 x = com.bumptech.glide.a.x(this);
        cr3.e(x, "with(this)");
        Context requireContext = requireContext();
        cr3.e(requireContext, "requireContext()");
        hi6 p = sl4.p(x, requireContext, i, str, str2, false, false, 48, null);
        if (i == 2) {
            p.t0(new rj0(), new po0());
        } else {
            p.r0(new rj0());
        }
        p.E0(new c(imageView, this, str2, i, str, sl4.g(), sl4.g()));
        if (z) {
            A3(str, str2, i);
        }
    }
}
