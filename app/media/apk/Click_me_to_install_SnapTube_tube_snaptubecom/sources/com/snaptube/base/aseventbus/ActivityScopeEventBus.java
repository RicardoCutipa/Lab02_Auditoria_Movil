package com.snaptube.base.aseventbus;

import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import androidx.lifecycle.n;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import o.cr3;
import o.gv6;
import o.hv6;
import o.j24;
/* loaded from: classes3.dex */
public final class ActivityScopeEventBus {
    public static final ActivityScopeEventBus a = new ActivityScopeEventBus();

    public static final void a(Fragment fragment, int i) {
        cr3.f(fragment, "fragment");
        b(fragment, new gv6(i, null, null, null, 14, null));
    }

    public static final void b(Fragment fragment, gv6 gv6Var) {
        cr3.f(fragment, "fragment");
        cr3.f(gv6Var, NotificationCompat.CATEGORY_EVENT);
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        c(activity, gv6Var);
    }

    public static final void c(FragmentActivity fragmentActivity, gv6 gv6Var) {
        cr3.f(fragmentActivity, "activity");
        cr3.f(gv6Var, NotificationCompat.CATEGORY_EVENT);
        ((ScopeEventBusViewModel) new n(fragmentActivity).a(ScopeEventBusViewModel.class)).t(gv6Var);
    }

    public static final void d(Fragment fragment, hv6 hv6Var) {
        cr3.f(fragment, "fragment");
        cr3.f(hv6Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (fragment.isAdded() && !fragment.isDetached() && fragment.getActivity() != null) {
            FragmentActivity requireActivity = fragment.requireActivity();
            cr3.e(requireActivity, "fragment.requireActivity()");
            Lifecycle lifecycle = fragment.getLifecycle();
            cr3.e(lifecycle, "fragment.lifecycle");
            e(requireActivity, lifecycle, hv6Var);
        }
    }

    public static final void e(FragmentActivity fragmentActivity, final Lifecycle lifecycle, final hv6 hv6Var) {
        final ScopeEventBusViewModel scopeEventBusViewModel = (ScopeEventBusViewModel) new n(fragmentActivity).a(ScopeEventBusViewModel.class);
        lifecycle.a(new g() { // from class: com.snaptube.base.aseventbus.ActivityScopeEventBus$register$1
            @Override // androidx.lifecycle.g
            public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                cr3.f(j24Var, "source");
                cr3.f(event, NotificationCompat.CATEGORY_EVENT);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    Lifecycle.this.d(this);
                    scopeEventBusViewModel.C(hv6Var);
                }
            }
        });
        scopeEventBusViewModel.y(hv6Var);
    }
}
