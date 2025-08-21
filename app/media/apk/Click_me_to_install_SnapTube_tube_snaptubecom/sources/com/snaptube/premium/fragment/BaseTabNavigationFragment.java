package com.snaptube.premium.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.n;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.fragment.NavHostFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.base.BaseFragment;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.ef5;
import o.i14;
import o.mt8;
import o.n92;
import o.of5;
import o.tu2;
import o.ve6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/snaptube/premium/fragment/BaseTabNavigationFragment;", "Lcom/snaptube/base/BaseFragment;", "Lo/ef5;", "Lo/of5;", "<init>", "()V", "Lo/dd8;", "N2", "", "L2", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "onBackPressed", "()Z", "P", "Landroidx/navigation/NavController;", f.c, "Landroidx/navigation/NavController;", "navController", "Lo/n92;", "g", "Lo/i14;", "M2", "()Lo/n92;", "viewModel", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nBaseTabNavigationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTabNavigationFragment.kt\ncom/snaptube/premium/fragment/BaseTabNavigationFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,77:1\n84#2,6:78\n*S KotlinDebug\n*F\n+ 1 BaseTabNavigationFragment.kt\ncom/snaptube/premium/fragment/BaseTabNavigationFragment\n*L\n30#1:78,6\n*E\n"})
/* loaded from: classes4.dex */
public abstract class BaseTabNavigationFragment extends BaseFragment implements ef5, of5 {
    public NavController f;
    public final i14 g = FragmentViewModelLazyKt.createViewModelLazy(this, ve6.b(n92.class), new tu2() { // from class: com.snaptube.premium.fragment.BaseTabNavigationFragment$special$$inlined$activityViewModels$default$1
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
    }, new tu2() { // from class: com.snaptube.premium.fragment.BaseTabNavigationFragment$special$$inlined$activityViewModels$default$2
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

    public abstract int L2();

    public final n92 M2() {
        return (n92) this.g.getValue();
    }

    public abstract void N2();

    @Override // o.of5
    public boolean P() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        cr3.e(childFragmentManager, "childFragmentManager");
        Fragment c = FragmentKt.c(childFragmentManager);
        if (c == null) {
            return false;
        }
        NavController navController = this.f;
        NavController navController2 = null;
        if (navController == null) {
            cr3.w("navController");
            navController = null;
        }
        NavDestination A = navController.A();
        if (A != null) {
            int k = A.k();
            NavController navController3 = this.f;
            if (navController3 == null) {
                cr3.w("navController");
            } else {
                navController2 = navController3;
            }
            if (k != navController2.C().D()) {
                N2();
            }
            if (c instanceof of5) {
                return ((of5) c).P();
            }
        }
        return false;
    }

    @Override // o.ef5
    public boolean onBackPressed() {
        if (!FragmentKt.d(this)) {
            return false;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        cr3.e(childFragmentManager, "childFragmentManager");
        Fragment c = FragmentKt.c(childFragmentManager);
        NavController navController = null;
        if (c == null) {
            NavController navController2 = this.f;
            if (navController2 == null) {
                cr3.w("navController");
            } else {
                navController = navController2;
            }
            return navController.O();
        } else if ((c instanceof ef5) && ((ef5) c).onBackPressed()) {
            return true;
        } else {
            NavController navController3 = this.f;
            if (navController3 == null) {
                cr3.w("navController");
            } else {
                navController = navController3;
            }
            return navController.O();
        }
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cr3.f(layoutInflater, "inflater");
        return layoutInflater.inflate(F2(), viewGroup, false);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        NavController D2 = ((NavHostFragment) ((FragmentContainerView) view.findViewById(R.id.nav_container)).getFragment()).D2();
        this.f = D2;
        if (D2 == null) {
            cr3.w("navController");
            D2 = null;
        }
        D2.e0(L2(), getArguments());
        if (bundle == null) {
            M2().y(getClass());
            dd8 dd8Var = dd8.a;
        }
    }
}
