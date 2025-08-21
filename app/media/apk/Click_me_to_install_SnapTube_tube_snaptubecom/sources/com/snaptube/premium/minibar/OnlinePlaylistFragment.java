package com.snaptube.premium.minibar;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.minibar.OnlinePlaylistFragment;
import com.snaptube.premium.minibar.d;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.premium.views.PopupFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.as5;
import o.as7;
import o.c54;
import o.co1;
import o.cr3;
import o.dd8;
import o.ef5;
import o.fl5;
import o.g6;
import o.i14;
import o.io7;
import o.is3;
import o.it8;
import o.kl5;
import o.mt8;
import o.mv0;
import o.nf1;
import o.nt8;
import o.q48;
import o.qr7;
import o.qt4;
import o.rd5;
import o.sh5;
import o.tu2;
import o.ur2;
import o.ve6;
import o.vu2;
import o.yv7;
import o.z35;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0007*\u0002RV\u0018\u0000 Z2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001[B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0017¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0018H\u0016¢\u0006\u0004\b'\u0010\u001bJ\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\u0005J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\rJ\u000f\u0010,\u001a\u00020\u000eH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u0010C\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006\\"}, d2 = {"Lcom/snaptube/premium/minibar/OnlinePlaylistFragment;", "Lcom/snaptube/premium/views/PopupFragment;", "Lo/as5;", "Lo/ef5;", "<init>", "()V", "", "j3", "()Ljava/lang/String;", "", Format.Fields.SIZE, "Lo/dd8;", "r3", "(I)V", "", "isEmpty", "s3", "(Z)V", "position", "Lo/sh5;", "onlinePlaylistMedia", "q3", "(ILo/sh5;)V", "m3", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onDestroyView", "onDestroy", RemoteConfigConstants$ResponseFieldKey.STATE, "G1", "M2", "()Z", "onBackPressed", "Lo/ur2;", "q", "Lo/ur2;", "binding", "Lo/qr7;", CampaignEx.JSON_KEY_AD_R, "Lo/qr7;", "subscription", "s", "I", "allOnlineMediaCount", "Lo/co1;", "t", "Lo/co1;", "disposable", "Lcom/snaptube/premium/minibar/OnlineAudioViewModel;", "u", "Lo/i14;", "l3", "()Lcom/snaptube/premium/minibar/OnlineAudioViewModel;", "viewModel", "Lcom/snaptube/premium/minibar/d;", "v", "k3", "()Lcom/snaptube/premium/minibar/d;", "playlistAdapter", "w", "Z", "netConnected", SnapAdConstants.KEY_X, "isRefresh", "Lcom/snaptube/premium/receiver/ReceiverMonitor$c;", SnapAdConstants.KEY_Y, "Lcom/snaptube/premium/receiver/ReceiverMonitor$c;", "netListener", "com/snaptube/premium/minibar/OnlinePlaylistFragment$b", "z", "Lcom/snaptube/premium/minibar/OnlinePlaylistFragment$b;", "onItemChildClickListener", "com/snaptube/premium/minibar/OnlinePlaylistFragment$c", "A", "Lcom/snaptube/premium/minibar/OnlinePlaylistFragment$c;", "onItemClickListener", "B", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nOnlinePlaylistFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlinePlaylistFragment.kt\ncom/snaptube/premium/minibar/OnlinePlaylistFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,342:1\n56#2,10:343\n262#3,2:353\n1#4:355\n*S KotlinDebug\n*F\n+ 1 OnlinePlaylistFragment.kt\ncom/snaptube/premium/minibar/OnlinePlaylistFragment\n*L\n98#1:343,10\n282#1:353,2\n*E\n"})
/* loaded from: classes4.dex */
public final class OnlinePlaylistFragment extends PopupFragment implements as5, ef5 {
    public static final a B = new a(null);
    public final c A;
    public ur2 q;
    public qr7 r;
    public int s;
    public co1 t;
    public final i14 u;
    public final i14 v;
    public boolean w;
    public boolean x;
    public final ReceiverMonitor.c y;
    public b z;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context) {
            OnlinePlaylistFragment onlinePlaylistFragment;
            cr3.f(context, "context");
            FragmentActivity b = b(context);
            if (b != null) {
                FragmentManager supportFragmentManager = b.getSupportFragmentManager();
                cr3.e(supportFragmentManager, "it.supportFragmentManager");
                Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag("OnlinePlaylistFragment");
                if (findFragmentByTag instanceof OnlinePlaylistFragment) {
                    onlinePlaylistFragment = (OnlinePlaylistFragment) findFragmentByTag;
                } else {
                    onlinePlaylistFragment = null;
                }
                if (onlinePlaylistFragment != null && onlinePlaylistFragment.isVisible()) {
                    onlinePlaylistFragment.dismiss();
                }
            }
        }

        public final FragmentActivity b(Context context) {
            FragmentActivity fragmentActivity;
            Activity a = yv7.a(context);
            if (a instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) a;
            } else {
                fragmentActivity = null;
            }
            if (fragmentActivity == null) {
                Activity d = g6.d();
                if (!(d instanceof FragmentActivity)) {
                    return null;
                }
                return (FragmentActivity) d;
            }
            return fragmentActivity;
        }

        public final boolean c(FragmentActivity fragmentActivity) {
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            cr3.e(supportFragmentManager, "fragmentActivity.supportFragmentManager");
            Fragment findFragmentByTag = supportFragmentManager.findFragmentByTag("OnlinePlaylistFragment");
            if (findFragmentByTag != null && findFragmentByTag.isVisible()) {
                return true;
            }
            return false;
        }

        public final boolean d(Context context) {
            cr3.f(context, "context");
            FragmentActivity b = b(context);
            if (b != null) {
                return OnlinePlaylistFragment.B.c(b);
            }
            return false;
        }

        public final void e(Context context) {
            cr3.f(context, "context");
            FragmentActivity b = b(context);
            if (b == null || OnlinePlaylistFragment.B.c(b)) {
                return;
            }
            new OnlinePlaylistFragment().show(b.getSupportFragmentManager(), "OnlinePlaylistFragment");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements d.b {
        public b() {
        }

        @Override // com.snaptube.premium.minibar.d.b
        public void a(View view, int i) {
            sh5 sh5Var;
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            if (i >= 0 && i < OnlinePlaylistFragment.this.k3().n().size() && !OnlinePlaylistFragment.this.k3().n().isEmpty() && (sh5Var = (sh5) OnlinePlaylistFragment.this.k3().n().get(i)) != null) {
                OnlinePlaylistFragment onlinePlaylistFragment = OnlinePlaylistFragment.this;
                int id = view.getId();
                if (id == R.id.iv_delete) {
                    onlinePlaylistFragment.q3(i, sh5Var);
                    onlinePlaylistFragment.s--;
                    onlinePlaylistFragment.r3(onlinePlaylistFragment.s);
                    MiniBarReportUtilsKt.s(sh5Var);
                } else if (id != R.id.iv_download) {
                    if (id == R.id.iv_play_ytb) {
                        qt4.a.g(sh5Var);
                        onlinePlaylistFragment.dismiss();
                        MiniBarReportUtilsKt.h();
                    }
                } else {
                    qt4.b(sh5Var.l(), view.getContext(), "music_background_playlist", "music_background_playlist");
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements d.c {
        public c() {
        }

        @Override // com.snaptube.premium.minibar.d.c
        public void a(View view, int i) {
            Boolean bool;
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            MiniBarReportUtilsKt.t();
            if (i >= 0 && i < OnlinePlaylistFragment.this.k3().n().size()) {
                String str = null;
                if (!z35.B(GlobalConfig.getAppContext())) {
                    sh5 sh5Var = (sh5) OnlinePlaylistFragment.this.k3().n().get(i);
                    if (sh5Var != null) {
                        bool = Boolean.valueOf(sh5Var.o());
                    } else {
                        bool = null;
                    }
                    cr3.c(bool);
                    if (!bool.booleanValue()) {
                        q48.l(GlobalConfig.getAppContext(), R.string.no_network_tips2);
                        return;
                    }
                }
                if (i == OnlinePlaylistFragment.this.k3().t()) {
                    OnlineMusicPlaybackController.a.E();
                } else {
                    sh5 sh5Var2 = (sh5) OnlinePlaylistFragment.this.k3().n().get(i);
                    if (sh5Var2 != null) {
                        str = sh5Var2.j();
                    }
                    if (str != null) {
                        OnlineMusicPlaybackController.a.z(str);
                    }
                }
                OnlinePlaylistFragment.this.k3().notifyDataSetChanged();
            }
        }
    }

    public OnlinePlaylistFragment() {
        final tu2 tu2Var = new tu2() { // from class: com.snaptube.premium.minibar.OnlinePlaylistFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.u = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(OnlineAudioViewModel.class), new tu2() { // from class: com.snaptube.premium.minibar.OnlinePlaylistFragment$special$$inlined$viewModels$default$2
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
        }, new tu2() { // from class: com.snaptube.premium.minibar.OnlinePlaylistFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                Object invoke = tu2.this.invoke();
                androidx.lifecycle.d dVar = invoke instanceof androidx.lifecycle.d ? (androidx.lifecycle.d) invoke : null;
                n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.v = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.minibar.OnlinePlaylistFragment$playlistAdapter$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final d invoke() {
                OnlineAudioViewModel l3;
                l3 = OnlinePlaylistFragment.this.l3();
                return new d(l3);
            }
        });
        this.w = true;
        this.y = new ReceiverMonitor.c() { // from class: o.ph5
            @Override // com.snaptube.premium.receiver.ReceiverMonitor.c
            public final void x(NetworkInfo networkInfo) {
                OnlinePlaylistFragment.n3(OnlinePlaylistFragment.this, networkInfo);
            }
        };
        this.z = new b();
        this.A = new c();
    }

    public static final void n3(OnlinePlaylistFragment onlinePlaylistFragment, NetworkInfo networkInfo) {
        NetworkInfo.State state;
        boolean z;
        cr3.f(onlinePlaylistFragment, "this$0");
        if (networkInfo != null) {
            state = networkInfo.getState();
        } else {
            state = null;
        }
        if (state == NetworkInfo.State.CONNECTED) {
            z = true;
        } else {
            z = false;
        }
        if (onlinePlaylistFragment.w == z) {
            return;
        }
        onlinePlaylistFragment.w = z;
        onlinePlaylistFragment.k3().l();
        onlinePlaylistFragment.x = true;
    }

    public static final void o3(OnlinePlaylistFragment onlinePlaylistFragment, kl5 kl5Var) {
        cr3.f(onlinePlaylistFragment, "this$0");
        d k3 = onlinePlaylistFragment.k3();
        Lifecycle lifecycle = onlinePlaylistFragment.getViewLifecycleOwner().getLifecycle();
        cr3.e(kl5Var, "pagingData");
        k3.o(lifecycle, kl5Var);
    }

    public static final void p3(OnlinePlaylistFragment onlinePlaylistFragment, View view) {
        cr3.f(onlinePlaylistFragment, "this$0");
        zd0.d(it8.a(onlinePlaylistFragment.l3()), null, null, new OnlinePlaylistFragment$onViewCreated$4$1(onlinePlaylistFragment, null), 3, null);
    }

    @Override // o.as5
    public void G1(int i) {
        k3().A(i);
    }

    @Override // com.snaptube.premium.views.PopupFragment
    public boolean M2() {
        return false;
    }

    public final String j3() {
        Object obj;
        String j;
        if (z35.B(GlobalConfig.getAppContext())) {
            sh5 A = OnlineMediaQueueManager.a.A();
            if (A == null) {
                return null;
            }
            return A.j();
        }
        Iterator it2 = OnlineMediaQueueManager.a.w().iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((sh5) obj).o()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        sh5 sh5Var = (sh5) obj;
        if (sh5Var != null && (j = sh5Var.j()) != null) {
            return j;
        }
        sh5 sh5Var2 = (sh5) k3().n().get(0);
        if (sh5Var2 == null) {
            return null;
        }
        return sh5Var2.j();
    }

    public final d k3() {
        return (d) this.v.getValue();
    }

    public final OnlineAudioViewModel l3() {
        return (OnlineAudioViewModel) this.u.getValue();
    }

    public final void m3() {
        com.snaptube.premium.minibar.c.v(com.snaptube.premium.minibar.c.a, false, 1, null);
        RxBus.d().f(1236);
        dismiss();
        OnlineMediaQueueManager.a.q();
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle != null && bundle.getBoolean("IS_RESTORE")) {
            dismiss();
        }
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        return O2();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ur2 c2 = ur2.c(layoutInflater);
        cr3.e(c2, "inflate(inflater)");
        this.q = c2;
        ReceiverMonitor.d().c(this.y);
        ur2 ur2Var = this.q;
        if (ur2Var == null) {
            cr3.w("binding");
            ur2Var = null;
        }
        ConstraintLayout b2 = ur2Var.b();
        cr3.e(b2, "binding.root");
        return b2;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.snaptube.premium.minibar.c.a.w(getActivity());
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        qr7 qr7Var = this.r;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        co1 co1Var = this.t;
        if (co1Var != null) {
            as7.a(co1Var);
        }
        OnlineMusicPlaybackController.a.C(this);
        ReceiverMonitor.d().i(this.y);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        cr3.f(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("IS_RESTORE", true);
    }

    @Override // com.snaptube.premium.views.PopupFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.x = true;
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        ur2 ur2Var = this.q;
        ur2 ur2Var2 = null;
        if (ur2Var == null) {
            cr3.w("binding");
            ur2Var = null;
        }
        ur2Var.c.setLayoutManager(linearLayoutManager);
        ur2 ur2Var3 = this.q;
        if (ur2Var3 == null) {
            cr3.w("binding");
            ur2Var3 = null;
        }
        ur2Var3.c.setHasFixedSize(true);
        ur2 ur2Var4 = this.q;
        if (ur2Var4 == null) {
            cr3.w("binding");
            ur2Var4 = null;
        }
        ur2Var4.c.setAdapter(k3());
        io7.f(view, false, true, false, 1, null);
        l3().y().i(getViewLifecycleOwner(), new rd5() { // from class: o.qh5
            @Override // o.rd5
            public final void onChanged(Object obj) {
                OnlinePlaylistFragment.o3(OnlinePlaylistFragment.this, (kl5) obj);
            }
        });
        zd0.d(it8.a(l3()), null, null, new OnlinePlaylistFragment$onViewCreated$2(this, null), 3, null);
        k3().k(new vu2() { // from class: com.snaptube.premium.minibar.OnlinePlaylistFragment$onViewCreated$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((mv0) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull mv0 mv0Var) {
                boolean z;
                cr3.f(mv0Var, "it");
                is3 n = OnlinePlaylistFragment.this.k3().n();
                if ((mv0Var.c() instanceof c54.c) && (mv0Var.b() instanceof c54.c) && (mv0Var.a() instanceof c54.c) && (!OnlinePlaylistFragment.this.k3().n().isEmpty())) {
                    z = OnlinePlaylistFragment.this.x;
                    if (z) {
                        Iterator it2 = OnlinePlaylistFragment.this.k3().n().iterator();
                        int i = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                i = -1;
                                break;
                            }
                            sh5 sh5Var = (sh5) it2.next();
                            if (cr3.a(sh5Var != null ? sh5Var.j() : null, Config.E0())) {
                                break;
                            }
                            i++;
                        }
                        OnlinePlaylistFragment onlinePlaylistFragment = OnlinePlaylistFragment.this;
                        LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                        d k3 = onlinePlaylistFragment.k3();
                        String E0 = Config.E0();
                        cr3.e(E0, "getLastOnlineAudioMediaId()");
                        k3.C(E0);
                        linearLayoutManager2.scrollToPosition(i);
                        onlinePlaylistFragment.s3(n.isEmpty());
                        onlinePlaylistFragment.x = false;
                    }
                }
                if ((mv0Var.b() instanceof c54.c) || (mv0Var.c() instanceof c54.c) || (mv0Var.a() instanceof c54.c)) {
                    fl5.a.a(OnlinePlaylistFragment.this.k3().n());
                }
            }
        });
        k3().D(this.z);
        k3().E(this.A);
        ur2 ur2Var5 = this.q;
        if (ur2Var5 == null) {
            cr3.w("binding");
        } else {
            ur2Var2 = ur2Var5;
        }
        ur2Var2.b.b().setOnClickListener(new View.OnClickListener() { // from class: o.rh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OnlinePlaylistFragment.p3(OnlinePlaylistFragment.this, view2);
            }
        });
        S2(false);
        OnlineMusicPlaybackController.a.p(this);
    }

    public final void q3(int i, sh5 sh5Var) {
        sh5 sh5Var2;
        OnlineMediaQueueManager.a.s(sh5Var.j());
        is3 n = k3().n();
        if (n.size() > 1) {
            if (i == k3().t() && (sh5Var2 = (sh5) n.get((i + 1) % n.size())) != null) {
                com.snaptube.premium.minibar.c.a.C(sh5Var2);
                k3().C(sh5Var2.j());
                return;
            }
            return;
        }
        m3();
    }

    public final void r3(int i) {
        ur2 ur2Var = this.q;
        if (ur2Var == null) {
            cr3.w("binding");
            ur2Var = null;
        }
        TextView textView = ur2Var.d;
        String string = getResources().getString(R.string.play_queue_title);
        textView.setText(string + "(" + i + ")");
    }

    public final void s3(boolean z) {
        int i;
        ur2 ur2Var = this.q;
        if (ur2Var == null) {
            cr3.w("binding");
            ur2Var = null;
        }
        LinearLayout b2 = ur2Var.b.b();
        cr3.e(b2, "binding.playlistHead.root");
        if (!z) {
            i = 0;
        } else {
            i = 8;
        }
        b2.setVisibility(i);
    }
}
