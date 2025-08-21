package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import o.b6;
import o.ti6;
import o.wi6;
/* loaded from: classes.dex */
public class SupportRequestManagerFragment extends Fragment {
    public final b6 b;
    public final wi6 c;
    public final Set d;
    public SupportRequestManagerFragment e;
    public ti6 f;
    public Fragment g;

    /* loaded from: classes.dex */
    public class a implements wi6 {
        public a() {
        }

        @Override // o.wi6
        public Set a() {
            Set<SupportRequestManagerFragment> B2 = SupportRequestManagerFragment.this.B2();
            HashSet hashSet = new HashSet(B2.size());
            for (SupportRequestManagerFragment supportRequestManagerFragment : B2) {
                if (supportRequestManagerFragment.E2() != null) {
                    hashSet.add(supportRequestManagerFragment.E2());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + "}";
        }
    }

    public SupportRequestManagerFragment() {
        this(new b6());
    }

    public static FragmentManager G2(Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    public final void A2(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.d.add(supportRequestManagerFragment);
    }

    public Set B2() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.e;
        if (supportRequestManagerFragment == null) {
            return Collections.emptySet();
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.d);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment supportRequestManagerFragment2 : this.e.B2()) {
            if (H2(supportRequestManagerFragment2.D2())) {
                hashSet.add(supportRequestManagerFragment2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public b6 C2() {
        return this.b;
    }

    public final Fragment D2() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            return this.g;
        }
        return parentFragment;
    }

    public ti6 E2() {
        return this.f;
    }

    public wi6 F2() {
        return this.c;
    }

    public final boolean H2(Fragment fragment) {
        Fragment D2 = D2();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment != null) {
                if (parentFragment.equals(D2)) {
                    return true;
                }
                fragment = fragment.getParentFragment();
            } else {
                return false;
            }
        }
    }

    public final void I2(Context context, FragmentManager fragmentManager) {
        M2();
        SupportRequestManagerFragment s = com.bumptech.glide.a.c(context).k().s(fragmentManager);
        this.e = s;
        if (!equals(s)) {
            this.e.A2(this);
        }
    }

    public final void J2(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.d.remove(supportRequestManagerFragment);
    }

    public void K2(Fragment fragment) {
        FragmentManager G2;
        this.g = fragment;
        if (fragment == null || fragment.getContext() == null || (G2 = G2(fragment)) == null) {
            return;
        }
        I2(fragment.getContext(), G2);
    }

    public void L2(ti6 ti6Var) {
        this.f = ti6Var;
    }

    public final void M2() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.e;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.J2(this);
            this.e = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager G2 = G2(this);
        if (G2 == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
                return;
            }
            return;
        }
        try {
            I2(getContext(), G2);
        } catch (IllegalStateException e) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root", e);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.b.b();
        M2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.g = null;
        M2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.b.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.b.e();
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + D2() + "}";
    }

    public SupportRequestManagerFragment(b6 b6Var) {
        this.c = new a();
        this.d = new HashSet();
        this.b = b6Var;
    }
}
