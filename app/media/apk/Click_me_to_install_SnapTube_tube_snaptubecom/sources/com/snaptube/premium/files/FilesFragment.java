package com.snaptube.premium.files;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.o;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.base.BaseFragment;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.ktx.FlowKt;
import com.snaptube.media.MediaFileScanner;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.files.FilesFragment;
import com.snaptube.premium.files.FilesViewModel;
import com.snaptube.premium.files.downloaded.DownloadedTaskFragment;
import com.snaptube.premium.files.downloading.view.DownloadingHeaderView;
import com.snaptube.premium.localplay.LocalPlayController;
import com.snaptube.premium.preview.bar.MusicBarFragment;
import com.snaptube.premium.preview.bar.MusicBarMode;
import com.snaptube.premium.preview.bar.MusicBarViewModel;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.views.DownloadEmptyView;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.video.VideoMetaInfoHelper;
import com.snaptube.util.ViewExtKt;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.wandoujia.base.utils.RxBus;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.g87;
import o.i14;
import o.io7;
import o.it3;
import o.j24;
import o.jj5;
import o.k24;
import o.k93;
import o.mt8;
import o.mv2;
import o.nf1;
import o.no5;
import o.nt8;
import o.rd5;
import o.tu2;
import o.uv2;
import o.ve6;
import o.vi2;
import o.vu1;
import o.vu2;
import o.yb3;
import o.zd0;
import o.zq2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 r2\u00020\u00012\u00020\u0002:\u0001sB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0019\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001dH\u0002¢\u0006\u0004\b&\u0010 J\u0019\u0010)\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+H\u0014¢\u0006\u0004\b-\u0010.J+\u00103\u001a\u00020+2\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001012\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\u0004J\u000f\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b7\u00108R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010;\u001a\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010WR\u0018\u0010c\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010WR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010^R\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006t"}, d2 = {"Lcom/snaptube/premium/files/FilesFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/k93;", "<init>", "()V", "Lo/dd8;", "q3", "k3", "m3", "c3", "p3", "j3", "A3", "Lo/vu1;", "changeModel", "C3", "(Lo/vu1;)V", "l3", "r3", "w3", "", "delay", "t3", "(J)V", "d3", "Lcom/snaptube/premium/files/FilesViewModel$a;", "emptyValue", "E3", "(Lcom/snaptube/premium/files/FilesViewModel$a;)V", "", "isEmpty", "D3", "(Z)V", "B3", "v3", "z3", "y3", "enable", "x3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "I2", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "Lcom/snaptube/taskManager/datasets/TaskInfo;", "i3", "()Lcom/snaptube/taskManager/datasets/TaskInfo;", "Lcom/snaptube/premium/files/FilesViewModel;", f.c, "Lo/i14;", "h3", "()Lcom/snaptube/premium/files/FilesViewModel;", "viewModel", "Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "g", "g3", "()Lcom/snaptube/premium/preview/video/LocalPlaybackViewModel;", "playbackViewModel", "Lo/zq2;", h.a, "f3", "()Lo/zq2;", "binding", "Lcom/snaptube/premium/files/downloaded/DownloadedTaskFragment;", "i", "Lcom/snaptube/premium/files/downloaded/DownloadedTaskFragment;", "downloadedFragment", "Lcom/snaptube/premium/preview/bar/MusicBarFragment;", "j", "Lcom/snaptube/premium/preview/bar/MusicBarFragment;", "musicBarFragment", "Lcom/snaptube/premium/files/FilesDialogHelper;", CampaignEx.JSON_KEY_AD_K, "Lcom/snaptube/premium/files/FilesDialogHelper;", "filesDialogHelper", "Lo/it3;", "l", "Lo/it3;", "updateDownloadingJob", "", "m", "I", "appbarOffset", "n", "Z", "firstUpdate", o.a, "emptyValueJob", TtmlNode.TAG_P, "downloadedReportJob", "Ljava/lang/Runnable;", "q", "Ljava/lang/Runnable;", "checkScrollRunnable", CampaignEx.JSON_KEY_AD_R, "appbarScrollEnable", "Lcom/google/android/material/appbar/AppBarLayout$d;", "s", "Lcom/google/android/material/appbar/AppBarLayout$d;", "offsetChangeListener", "Landroid/content/ServiceConnection;", "t", "Landroid/content/ServiceConnection;", "playServiceConn", "u", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nFilesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilesFragment.kt\ncom/snaptube/premium/files/FilesFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n*L\n1#1,408:1\n56#2,10:409\n84#2,6:419\n24#3:425\n*S KotlinDebug\n*F\n+ 1 FilesFragment.kt\ncom/snaptube/premium/files/FilesFragment\n*L\n59#1:409,10\n60#1:419,6\n61#1:425\n*E\n"})
/* loaded from: classes4.dex */
public final class FilesFragment extends BaseFragment implements k93 {
    public static final a u = new a(null);
    public final i14 f;
    public final i14 g;
    public final i14 h;
    public DownloadedTaskFragment i;
    public MusicBarFragment j;
    public final FilesDialogHelper k;
    public it3 l;
    public int m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public it3 f430o;
    public it3 p;
    public final Runnable q;
    public boolean r;
    public final AppBarLayout.d s;
    public final ServiceConnection t;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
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
            yb3 j0;
            if ((iBinder instanceof PlayerService.b) && (j0 = FilesFragment.this.g3().j0()) != null) {
                j0.onServiceConnected(componentName, iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            yb3 j0 = FilesFragment.this.g3().j0();
            if (j0 != null) {
                j0.onServiceDisconnected(componentName);
            }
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

    public FilesFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.files.FilesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.f = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(FilesViewModel.class), new tu2() { // from class: com.snaptube.premium.files.FilesFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.premium.files.FilesFragment$special$$inlined$viewModels$default$3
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
        this.g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LocalPlaybackViewModel.class), new tu2() { // from class: com.snaptube.premium.files.FilesFragment$special$$inlined$activityViewModels$default$1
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
        }, new tu2() { // from class: com.snaptube.premium.files.FilesFragment$special$$inlined$activityViewModels$default$2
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
        this.h = kotlin.b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.files.FilesFragment$special$$inlined$viewBinding$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final zq2 invoke() {
                Object invoke = zq2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
                if (invoke != null) {
                    return (zq2) invoke;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentFilesBinding");
            }
        });
        this.k = new FilesDialogHelper(this);
        this.n = true;
        this.q = new Runnable() { // from class: o.ni2
            @Override // java.lang.Runnable
            public final void run() {
                FilesFragment.e3(FilesFragment.this);
            }
        };
        this.r = true;
        this.s = new AppBarLayout.d() { // from class: o.oi2
            @Override // com.google.android.material.appbar.AppBarLayout.d, com.google.android.material.appbar.AppBarLayout.c
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                FilesFragment.s3(FilesFragment.this, appBarLayout, i);
            }
        };
        this.t = new b();
    }

    public static final void e3(FilesFragment filesFragment) {
        cr3.f(filesFragment, "this$0");
        filesFragment.d3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocalPlaybackViewModel g3() {
        return (LocalPlaybackViewModel) this.g.getValue();
    }

    public static final void n3(FilesFragment filesFragment, View view) {
        cr3.f(filesFragment, "this$0");
        filesFragment.f3().c.p0();
        vi2.c("click_myfiles_download_blank_search");
    }

    public static final void o3(FilesFragment filesFragment, View view) {
        cr3.f(filesFragment, "this$0");
        filesFragment.c3();
        filesFragment.h3().Z();
    }

    private final void p3() {
        h3().d0().i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.premium.files.FilesFragment$initObserver$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((vu1) obj);
                return dd8.a;
            }

            public final void invoke(vu1 vu1Var) {
                FilesFragment filesFragment = FilesFragment.this;
                cr3.e(vu1Var, "it");
                filesFragment.C3(vu1Var);
            }
        }));
        h3().b0().i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.premium.files.FilesFragment$initObserver$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Set) obj);
                return dd8.a;
            }

            public final void invoke(Set<Long> set) {
                zq2 f3;
                FilesViewModel h3;
                zq2 f32;
                f3 = FilesFragment.this.f3();
                DownloadingHeaderView downloadingHeaderView = f3.f;
                cr3.e(set, "it");
                final FilesFragment filesFragment = FilesFragment.this;
                downloadingHeaderView.D(set, new tu2() { // from class: com.snaptube.premium.files.FilesFragment$initObserver$2.1
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m134invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m134invoke() {
                        FilesViewModel h32;
                        h32 = FilesFragment.this.h3();
                        h32.m0();
                    }
                });
                h3 = FilesFragment.this.h3();
                f32 = FilesFragment.this.f3();
                h3.t0(f32.f.u());
            }
        }));
        h3().e0().i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.premium.files.FilesFragment$initObserver$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((FilesViewModel.a) obj);
                return dd8.a;
            }

            public final void invoke(FilesViewModel.a aVar) {
                FilesFragment filesFragment = FilesFragment.this;
                cr3.e(aVar, "it");
                filesFragment.E3(aVar);
            }
        }));
        MusicBarViewModel.f.b().i(getViewLifecycleOwner(), new c(new vu2() { // from class: com.snaptube.premium.files.FilesFragment$initObserver$4

            /* loaded from: classes4.dex */
            public /* synthetic */ class a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[MusicBarMode.values().length];
                    try {
                        iArr[MusicBarMode.SHOW.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[MusicBarMode.HIDE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    a = iArr;
                }
            }

            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((MusicBarMode) obj);
                return dd8.a;
            }

            public final void invoke(MusicBarMode musicBarMode) {
                int i = musicBarMode == null ? -1 : a.a[musicBarMode.ordinal()];
                if (i == 1) {
                    FilesFragment.this.A3();
                } else if (i != 2) {
                } else {
                    FilesFragment.this.j3();
                }
            }
        }));
    }

    private final void r3() {
        rx.c g = RxBus.d().c(1249, 1260, 1267).g(RxBus.f).g(B2(FragmentEvent.DESTROY_VIEW));
        cr3.e(g, "getInstance()\n      .fil…gmentEvent.DESTROY_VIEW))");
        ObservableKt.i(g, new vu2() { // from class: com.snaptube.premium.files.FilesFragment$initRxBus$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
                r5 = r4.this$0.j;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(com.wandoujia.base.utils.RxBus.d r5) {
                /*
                    r4 = this;
                    int r0 = r5.a
                    r1 = 1249(0x4e1, float:1.75E-42)
                    if (r0 == r1) goto L34
                    r1 = 1260(0x4ec, float:1.766E-42)
                    if (r0 == r1) goto L1b
                    r5 = 1267(0x4f3, float:1.775E-42)
                    if (r0 == r5) goto Lf
                    goto L3d
                Lf:
                    com.snaptube.premium.files.FilesFragment r5 = com.snaptube.premium.files.FilesFragment.this
                    com.snaptube.premium.preview.bar.MusicBarFragment r5 = com.snaptube.premium.files.FilesFragment.S2(r5)
                    if (r5 == 0) goto L3d
                    r5.e3()
                    goto L3d
                L1b:
                    com.snaptube.premium.files.FilesFragment r0 = com.snaptube.premium.files.FilesFragment.this
                    com.snaptube.premium.files.FilesDialogHelper r0 = com.snaptube.premium.files.FilesFragment.Q2(r0)
                    java.lang.Object r5 = r5.d
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    boolean r5 = o.cr3.a(r5, r1)
                    if (r5 == 0) goto L2e
                    java.lang.String r5 = "batch_delete"
                    goto L30
                L2e:
                    java.lang.String r5 = "single_delete"
                L30:
                    r0.x0(r5)
                    goto L3d
                L34:
                    com.snaptube.premium.files.FilesFragment r5 = com.snaptube.premium.files.FilesFragment.this
                    r0 = 1
                    r1 = 0
                    r2 = 0
                    com.snaptube.premium.files.FilesFragment.u3(r5, r2, r0, r1)
                L3d:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.files.FilesFragment$initRxBus$1.invoke(com.wandoujia.base.utils.RxBus$d):void");
            }
        });
    }

    public static final void s3(FilesFragment filesFragment, AppBarLayout appBarLayout, int i) {
        cr3.f(filesFragment, "this$0");
        if (filesFragment.m != i) {
            filesFragment.m = i;
            if (i == 0) {
                u3(filesFragment, 0L, 1, null);
            }
        }
    }

    public static /* synthetic */ void u3(FilesFragment filesFragment, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 50;
        }
        filesFragment.t3(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z3() {
        LinearLayout linearLayout = f3().j;
        cr3.e(linearLayout, "binding.statusLayout");
        ViewExtKt.g(linearLayout, true);
        DownloadEmptyView downloadEmptyView = f3().c;
        cr3.e(downloadEmptyView, "binding.downloadEmptyView");
        ViewExtKt.g(downloadEmptyView, true);
        CoordinatorLayout coordinatorLayout = f3().g;
        cr3.e(coordinatorLayout, "binding.filesCoordinatorLayout");
        ViewExtKt.g(coordinatorLayout, false);
        ProgressBar progressBar = f3().e;
        cr3.e(progressBar, "binding.downloadedPbLoading");
        ViewExtKt.g(progressBar, false);
        m3();
    }

    public final void A3() {
        if (this.j == null) {
            MusicBarFragment b2 = MusicBarFragment.s.b();
            getChildFragmentManager().beginTransaction().replace(R.id.music_bar_container, b2).commitAllowingStateLoss();
            this.j = b2;
        }
    }

    public final void B3(boolean z) {
        y3();
        FrameLayout frameLayout = f3().d;
        cr3.e(frameLayout, "binding.downloadedContainer");
        ViewExtKt.g(frameLayout, !z);
        if (!z) {
            v3();
        }
    }

    public final void C3(vu1 vu1Var) {
        dd8 dd8Var;
        it3 d;
        it3 it3Var;
        jj5 b2 = vu1Var.b();
        if (b2 != null) {
            f3().f.l(vu1Var.a(), b2);
            h3().t0(vu1Var.a().isEmpty());
            dd8Var = dd8.a;
        } else {
            dd8Var = null;
        }
        if (dd8Var == null) {
            it3 it3Var2 = this.l;
            if (it3Var2 != null && it3Var2.isActive() && (it3Var = this.l) != null) {
                it3.a.a(it3Var, null, 1, null);
            }
            d = zd0.d(k24.a(this), null, null, new FilesFragment$updateDownloading$2$1(this, vu1Var, null), 3, null);
            this.l = d;
        }
    }

    public final void D3(boolean z) {
        y3();
        f3().f.z(!z);
        t3(300L);
    }

    public final void E3(FilesViewModel.a aVar) {
        it3 d;
        it3 it3Var = this.f430o;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        if (aVar.f()) {
            j24 viewLifecycleOwner = getViewLifecycleOwner();
            cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
            d = zd0.d(k24.a(viewLifecycleOwner), null, null, new FilesFragment$updateEmptyState$1(this, null), 3, null);
            this.f430o = d;
            return;
        }
        D3(aVar.e());
        B3(aVar.d());
        if (!aVar.e() && aVar.d()) {
            f3().b.setExpanded(true);
        }
    }

    @Override // com.snaptube.base.BaseFragment
    public void I2(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.I2(view);
        io7.f(view, true, false, false, 2, null);
        k3();
        l3();
        p3();
        r3();
        q3();
    }

    public final void c3() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            h3().W(activity, new tu2() { // from class: com.snaptube.premium.files.FilesFragment$checkAndRequestWriteStoragePermission$1$1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m133invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m133invoke() {
                    zq2 f3;
                    FilesFragment.this.y3();
                    f3 = FilesFragment.this.f3();
                    ProgressBar progressBar = f3.e;
                    cr3.e(progressBar, "binding.downloadedPbLoading");
                    ViewExtKt.g(progressBar, true);
                }
            });
        }
    }

    public final void d3() {
        int i;
        boolean z = false;
        if (h3().h0()) {
            x3(false);
        } else if (this.m != 0) {
            x3(true);
        } else {
            DownloadedTaskFragment downloadedTaskFragment = this.i;
            if (downloadedTaskFragment != null) {
                i = downloadedTaskFragment.B3();
            } else {
                i = 0;
            }
            if (i >= 5) {
                x3(true);
                return;
            }
            DownloadedTaskFragment downloadedTaskFragment2 = this.i;
            if (downloadedTaskFragment2 != null && downloadedTaskFragment2.p3(f3().b.getHeight())) {
                z = true;
            }
            x3(z);
        }
    }

    public final zq2 f3() {
        return (zq2) this.h.getValue();
    }

    public final FilesViewModel h3() {
        return (FilesViewModel) this.f.getValue();
    }

    public final TaskInfo i3() {
        return h3().f0();
    }

    public final void j3() {
        MusicBarFragment musicBarFragment = this.j;
        if (musicBarFragment != null) {
            getChildFragmentManager().beginTransaction().remove(musicBarFragment).commitAllowingStateLoss();
            this.j = null;
        }
    }

    public final void k3() {
        f3().b.b(this.s);
    }

    public final void l3() {
        Intent intent;
        if (this.i == null) {
            Bundle arguments = getArguments();
            Bundle bundle = null;
            if (arguments != null) {
                intent = (Intent) arguments.getParcelable("extra_intent_wrap");
            } else {
                intent = null;
            }
            DownloadedTaskFragment downloadedTaskFragment = new DownloadedTaskFragment();
            if (intent != null) {
                bundle = intent.getExtras();
            }
            downloadedTaskFragment.setArguments(bundle);
            getChildFragmentManager().beginTransaction().replace(R.id.downloaded_container, downloadedTaskFragment).commit();
            downloadedTaskFragment.d3(h3().e0());
            this.i = downloadedTaskFragment;
        }
    }

    public final void m3() {
        DownloadEmptyView.b bVar = new DownloadEmptyView.b();
        if (no5.c()) {
            bVar.i(Integer.valueOf((int) R.drawable.pic_download));
            bVar.j(Integer.valueOf((int) R.string.file_page_empty));
            bVar.g(Integer.valueOf((int) R.drawable.ic_search));
            bVar.h(Integer.valueOf((int) R.string.search));
            bVar.f(new View.OnClickListener() { // from class: o.pi2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FilesFragment.n3(FilesFragment.this, view);
                }
            });
        } else {
            bVar.i(Integer.valueOf((int) R.drawable.pic_history));
            bVar.j(Integer.valueOf((int) R.string.allow_storage_permission));
            bVar.g(Integer.valueOf((int) R.drawable.ic_file));
            bVar.h(Integer.valueOf((int) R.string.allow));
            bVar.f(new View.OnClickListener() { // from class: o.qi2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FilesFragment.o3(FilesFragment.this, view);
                }
            });
        }
        f3().c.r0(bVar).o0(true);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getLifecycle().a(this.k);
        h3().i0();
        w3();
        VideoMetaInfoHelper.i.n(k24.a(this));
        LocalPlaybackViewModel g3 = g3();
        FragmentActivity requireActivity = requireActivity();
        cr3.e(requireActivity, "requireActivity()");
        g3.V(new LocalPlayController(requireActivity));
        requireActivity().bindService(new Intent(requireActivity(), PlayerService.class), this.t, 1);
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        LinearLayout b2 = f3().b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (h3().X()) {
            h3().i0();
        }
        f3().f.y();
        v3();
    }

    public final void q3() {
        g87 m0 = g3().m0();
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        FlowKt.c(m0, viewLifecycleOwner, null, new vu2() { // from class: com.snaptube.premium.files.FilesFragment$initPlayingState$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PlaybackStateCompat) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull PlaybackStateCompat playbackStateCompat) {
                cr3.f(playbackStateCompat, RemoteConfigConstants$ResponseFieldKey.STATE);
                if (playbackStateCompat.getState() == 3) {
                    MusicBarViewModel.f.f();
                }
            }
        }, 2, null);
    }

    public final void t3(long j) {
        f3().b.removeCallbacks(this.q);
        f3().b.postDelayed(this.q, j);
    }

    public final void v3() {
        it3 d;
        it3 it3Var = this.p;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        j24 viewLifecycleOwner = getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "viewLifecycleOwner");
        d = zd0.d(k24.a(viewLifecycleOwner), null, null, new FilesFragment$reportFilesDownloadedExpose$1(this, null), 3, null);
        this.p = d;
    }

    public final void w3() {
        if (no5.c()) {
            PhoenixApplication.D().B(MediaFileScanner.From.FILES_ACTIVITY_START);
        }
    }

    public final void x3(boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        int i = 0;
        View childAt = f3().b.getChildAt(0);
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        cr3.d(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        if (z) {
            i = 3;
        }
        layoutParams2.d(i);
        childAt.setLayoutParams(layoutParams2);
    }

    public final void y3() {
        LinearLayout linearLayout = f3().j;
        cr3.e(linearLayout, "binding.statusLayout");
        ViewExtKt.g(linearLayout, false);
        DownloadEmptyView downloadEmptyView = f3().c;
        cr3.e(downloadEmptyView, "binding.downloadEmptyView");
        ViewExtKt.g(downloadEmptyView, false);
        CoordinatorLayout coordinatorLayout = f3().g;
        cr3.e(coordinatorLayout, "binding.filesCoordinatorLayout");
        ViewExtKt.g(coordinatorLayout, true);
        ProgressBar progressBar = f3().e;
        cr3.e(progressBar, "binding.downloadedPbLoading");
        ViewExtKt.g(progressBar, false);
    }
}
