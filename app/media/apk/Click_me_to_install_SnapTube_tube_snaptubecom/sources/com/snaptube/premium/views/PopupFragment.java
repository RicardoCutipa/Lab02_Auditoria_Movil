package com.snaptube.premium.views;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.snaptube.base.BaseFragment;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.view.a;
import o.k31;
/* loaded from: classes4.dex */
public abstract class PopupFragment extends BaseFragment implements CommonPopupView.f, CommonPopupView.g, CommonPopupView.i, a.c, CommonPopupView.e {
    public boolean f = true;
    public int g = -1;
    public boolean h;
    public boolean i;
    public boolean j;
    public CommonPopupView k;
    public CommonPopupView.f l;
    public CommonPopupView.g m;
    public CommonPopupView.e n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f478o;
    public com.wandoujia.base.view.a p;

    public void H0(DismissReason dismissReason) {
        CommonPopupView commonPopupView = this.k;
        if (commonPopupView != null) {
            commonPopupView.setOnDismissStartListener(null);
        }
        CommonPopupView.g gVar = this.m;
        if (gVar != null) {
            gVar.H0(dismissReason);
        }
    }

    public void L2(boolean z) {
        if (getActivity() == null || getActivity().isFinishing() || getFragmentManager() == null || this.i) {
            return;
        }
        this.i = true;
        this.j = false;
        CommonPopupView commonPopupView = this.k;
        if (commonPopupView != null) {
            commonPopupView.t();
        }
        this.h = true;
        if (this.g >= 0) {
            try {
                getFragmentManager().popBackStack(this.g, 1);
                this.g = -1;
                return;
            } catch (IllegalStateException e) {
                e.printStackTrace();
                return;
            }
        }
        FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
        beginTransaction.remove(this);
        if (z) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }

    public boolean M2() {
        return true;
    }

    public void N2(DismissReason dismissReason) {
        CommonPopupView commonPopupView = this.k;
        if (commonPopupView != null) {
            commonPopupView.setDismissReason(dismissReason);
        }
        dismiss();
    }

    public boolean O2() {
        try {
            if (Q2() != null && !Q2().m()) {
                Q2().t();
                return true;
            }
            return true;
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
            return true;
        }
    }

    public FrameLayout.LayoutParams P2() {
        return null;
    }

    public CommonPopupView Q2() {
        return this.k;
    }

    public CommonPopupView R2() {
        return CommonPopupView.p(getActivity());
    }

    public void S2(boolean z) {
        this.k.setIsContentViewNeedBackground(z);
    }

    public Fragment T2(boolean z) {
        this.f478o = z;
        return this;
    }

    public void U2(CommonPopupView.g gVar) {
        this.m = gVar;
    }

    public final void V2() {
        CommonPopupView commonPopupView = this.k;
        if (commonPopupView != null) {
            commonPopupView.setOnDismissListener(null);
            this.k.setOnShowListener(null);
            this.k.setOnBackgroundClickListener(null);
        }
    }

    public void close() {
        if (this.f478o) {
            dismissAllowingStateLoss();
        }
    }

    public void dismiss() {
        L2(true);
    }

    public void dismissAllowingStateLoss() {
        L2(true);
    }

    @Override // com.snaptube.premium.views.CommonPopupView.i
    public void g() {
        if (this.f478o) {
            this.p = com.wandoujia.base.view.a.c(this.p, this);
        }
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = getView();
        if (view != null) {
            if (view.getParent() == null) {
                CommonPopupView commonPopupView = this.k;
                if (commonPopupView != null) {
                    commonPopupView.setContentView(view, P2());
                }
            } else {
                throw new IllegalStateException("PopupFragment can not be attached to a container view");
            }
        }
        CommonPopupView commonPopupView2 = this.k;
        if (commonPopupView2 != null) {
            commonPopupView2.setCancelable(this.f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!this.j) {
            this.i = false;
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.k == null) {
            this.k = R2();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        V2();
        if (this.k != null) {
            this.h = true;
            this.k = null;
        }
        com.wandoujia.base.view.a.f(this.p);
        super.onDestroyView();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (!this.j && !this.i) {
            this.i = true;
        }
    }

    public void onDismiss() {
        V2();
        if (!this.h) {
            L2(true);
        }
        CommonPopupView.f fVar = this.l;
        if (fVar != null) {
            fVar.onDismiss();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (k31.l() && this.k != null && M2()) {
            k31.A(true);
            this.k.t();
        }
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        CommonPopupView commonPopupView = this.k;
        if (commonPopupView != null) {
            this.h = false;
            commonPopupView.setOnDismissListener(this);
            this.k.setOnDismissStartListener(this);
            this.k.setOnShowListener(this);
            this.k.setOnBackgroundClickListener(this);
            this.k.w();
        }
    }

    @Override // com.snaptube.premium.views.CommonPopupView.e
    public void q(boolean z) {
        CommonPopupView.e eVar = this.n;
        if (eVar != null) {
            eVar.q(z);
        }
    }

    public void show(FragmentManager fragmentManager, String str) {
        this.i = false;
        this.j = true;
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        beginTransaction.add(this, str);
        beginTransaction.commitAllowingStateLoss();
    }

    public int show(FragmentTransaction fragmentTransaction, String str) {
        this.i = false;
        this.j = true;
        fragmentTransaction.add(this, str);
        fragmentTransaction.addToBackStack(str);
        this.h = false;
        int commitAllowingStateLoss = fragmentTransaction.commitAllowingStateLoss();
        this.g = commitAllowingStateLoss;
        return commitAllowingStateLoss;
    }
}
