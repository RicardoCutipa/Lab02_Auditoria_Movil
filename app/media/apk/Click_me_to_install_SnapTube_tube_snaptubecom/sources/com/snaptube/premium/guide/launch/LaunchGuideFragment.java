package com.snaptube.premium.guide.launch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.base.BaseFragment;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.guide.launch.LaunchGuideFragment;
import com.wandoujia.base.utils.RxBus;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.gr2;
import o.i14;
import o.ib8;
import o.mt8;
import o.nf1;
import o.pn2;
import o.tu2;
import o.ve6;
import o.vu2;
import o.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/snaptube/premium/guide/launch/LaunchGuideFragment;", "Lcom/snaptube/base/BaseFragment;", "<init>", "()V", "Lo/dd8;", "S2", "O2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "V2", "R2", "W2", "X2", "Y2", "Lo/gr2;", f.c, "Lo/i14;", "P2", "()Lo/gr2;", "binding", "Lcom/snaptube/premium/guide/launch/LaunchGuideViewModel;", "g", "Q2", "()Lcom/snaptube/premium/guide/launch/LaunchGuideViewModel;", "viewModel", "Lcom/snaptube/premium/guide/launch/GuideInner3Fragment;", h.a, "Lcom/snaptube/premium/guide/launch/GuideInner3Fragment;", "guideInner3Fragment", "i", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLaunchGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchGuideFragment.kt\ncom/snaptube/premium/guide/launch/LaunchGuideFragment\n+ 2 ViewBinding.kt\ncom/snaptube/ktx/ViewBindingKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,108:1\n24#2:109\n84#3,6:110\n262#4,2:116\n*S KotlinDebug\n*F\n+ 1 LaunchGuideFragment.kt\ncom/snaptube/premium/guide/launch/LaunchGuideFragment\n*L\n25#1:109\n26#1:110,6\n94#1:116,2\n*E\n"})
/* loaded from: classes4.dex */
public final class LaunchGuideFragment extends BaseFragment {
    public static final a i = new a(null);
    public final i14 f = b.a(LazyThreadSafetyMode.NONE, new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideFragment$special$$inlined$viewBinding$1
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final gr2 invoke() {
            Object invoke = gr2.class.getDeclaredMethod(c.a, LayoutInflater.class).invoke(null, Fragment.this.getLayoutInflater());
            if (invoke != null) {
                return (gr2) invoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.snaptube.premium.databinding.FragmentLaunchGuideBinding");
        }
    });
    public final i14 g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(LaunchGuideViewModel.class), new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideFragment$special$$inlined$activityViewModels$default$2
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
    public GuideInner3Fragment h;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    private final void O2() {
        if (Q2().X()) {
            P2().b.setPadding(0, 0, 0, pn2.a(90.0f));
        } else if (Q2().W()) {
            P2().b.setPadding(0, 0, 0, pn2.a(106.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LaunchGuideViewModel Q2() {
        return (LaunchGuideViewModel) this.g.getValue();
    }

    private final void S2() {
        rx.c g = RxBus.d().c(1275).g(A2()).g(RxBus.f);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.guide.launch.LaunchGuideFragment$initEvent$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                LaunchGuideViewModel Q2;
                Q2 = LaunchGuideFragment.this.Q2();
                Object obj = dVar.d;
                cr3.e(obj, "it.obj1");
                if (!(obj instanceof int[])) {
                    obj = null;
                }
                Q2.Z((int[]) obj);
            }
        };
        g.s0(new w3() { // from class: o.g04
            @Override // o.w3
            public final void call(Object obj) {
                LaunchGuideFragment.T2(vu2.this, obj);
            }
        }, new w3() { // from class: o.h04
            @Override // o.w3
            public final void call(Object obj) {
                LaunchGuideFragment.U2((Throwable) obj);
            }
        });
    }

    public static final void T2(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void U2(Throwable th) {
    }

    public final gr2 P2() {
        return (gr2) this.f.getValue();
    }

    public final void R2() {
        P2().d.setImageDrawable(null);
        ImageView imageView = P2().e;
        cr3.e(imageView, "binding.ivTopShadow");
        imageView.setVisibility(8);
        GuideInner3Fragment guideInner3Fragment = this.h;
        if (guideInner3Fragment != null) {
            guideInner3Fragment.P2();
        }
    }

    public final void V2() {
        GuideInner3Fragment guideInner3Fragment = this.h;
        if (guideInner3Fragment != null) {
            guideInner3Fragment.Q2();
        }
    }

    public final void W2() {
        P2().d.setImageResource(R.drawable.pic_on_boarding_phone1);
        getChildFragmentManager().beginTransaction().replace(R.id.fragment_inner, new GuideInner1Fragment()).commitAllowingStateLoss();
    }

    public final void X2() {
        P2().d.setImageResource(R.drawable.pic_on_boarding_phone2);
        getChildFragmentManager().beginTransaction().replace(R.id.fragment_inner, new GuideInner2Fragment()).commitAllowingStateLoss();
    }

    public final void Y2() {
        P2().d.setImageResource(R.drawable.pic_on_boarding_phone3);
        if (this.h == null) {
            this.h = new GuideInner3Fragment();
        }
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        GuideInner3Fragment guideInner3Fragment = this.h;
        cr3.c(guideInner3Fragment);
        beginTransaction.replace(R.id.fragment_inner, guideInner3Fragment).commitAllowingStateLoss();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        ConstraintLayout b = P2().b();
        cr3.e(b, "binding.root");
        return b;
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        int i2 = 0;
        if (arguments != null) {
            i2 = arguments.getInt("index", 0);
        }
        if (ib8.g()) {
            P2().d.setScaleX(-1.0f);
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    Y2();
                }
            } else {
                X2();
            }
        } else {
            W2();
        }
        O2();
        S2();
    }
}
