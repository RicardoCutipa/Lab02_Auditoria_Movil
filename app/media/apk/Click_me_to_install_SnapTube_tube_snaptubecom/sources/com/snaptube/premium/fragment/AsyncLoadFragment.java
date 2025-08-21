package com.snaptube.premium.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.base.BaseFragment;
/* loaded from: classes4.dex */
public abstract class AsyncLoadFragment extends BaseFragment {
    public boolean f = true;
    public boolean g = false;
    public View h;
    public boolean i;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!AsyncLoadFragment.this.isAdded()) {
                return;
            }
            if (!AsyncLoadFragment.this.f) {
                AsyncLoadFragment.this.g = true;
            } else {
                AsyncLoadFragment.this.R2();
            }
        }
    }

    public abstract int N2();

    public boolean O2() {
        return true;
    }

    public abstract void P2(View view, Bundle bundle);

    public abstract void Q2();

    public abstract void R2();

    public final void S2() {
        if (this.i && O2()) {
            Q2();
            if (this.f) {
                R2();
            } else {
                this.g = true;
            }
        }
    }

    public final void T2(boolean z) {
        this.f = z;
        if (z && this.g) {
            this.g = false;
            S2();
        }
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = this.h;
        if (view != null) {
            P2(view, bundle);
            this.i = true;
        }
        if (!O2()) {
            return;
        }
        Q2();
        this.h.post(new a());
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view = this.h;
        if (view == null) {
            this.h = layoutInflater.inflate(N2(), viewGroup, false);
        } else {
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.h);
            }
        }
        return this.h;
    }
}
