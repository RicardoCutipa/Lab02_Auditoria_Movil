package com.snaptube.ktx.fragment;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.j24;
import o.tu2;
/* loaded from: classes3.dex */
public abstract class FragmentKt {

    /* loaded from: classes3.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.State.DESTROYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final void a(Fragment fragment, final tu2 tu2Var) {
        cr3.f(fragment, "<this>");
        cr3.f(tu2Var, "action");
        int i = a.a[fragment.getLifecycle().b().ordinal()];
        if (i != 1) {
            if (i != 2) {
                fragment.getLifecycle().a(new g() { // from class: com.snaptube.ktx.fragment.FragmentKt$doOnResume$1
                    @Override // androidx.lifecycle.g
                    public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                        cr3.f(j24Var, "source");
                        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
                        if (event == Lifecycle.Event.ON_RESUME) {
                            tu2.this.invoke();
                            j24Var.getLifecycle().d(this);
                        }
                    }
                });
                return;
            }
            return;
        }
        tu2Var.invoke();
    }

    public static final Bundle b(Fragment fragment) {
        cr3.f(fragment, "<this>");
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            Bundle bundle = new Bundle();
            fragment.setArguments(bundle);
            return bundle;
        }
        return arguments;
    }

    public static final Fragment c(FragmentManager fragmentManager) {
        FragmentManager childFragmentManager;
        List<Fragment> fragments;
        cr3.f(fragmentManager, "<this>");
        Fragment primaryNavigationFragment = fragmentManager.getPrimaryNavigationFragment();
        if (primaryNavigationFragment != null && (childFragmentManager = primaryNavigationFragment.getChildFragmentManager()) != null && (fragments = childFragmentManager.getFragments()) != null) {
            return (Fragment) CollectionsKt___CollectionsKt.X(fragments);
        }
        return null;
    }

    public static final boolean d(Fragment fragment) {
        cr3.f(fragment, "<this>");
        if (fragment.isAdded() && !fragment.isDetached() && !fragment.isRemoving()) {
            return true;
        }
        return false;
    }
}
