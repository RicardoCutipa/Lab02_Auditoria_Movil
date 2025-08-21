package com.uber.autodispose.android.lifecycle;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c;
import o.j24;
import o.os4;
/* loaded from: classes4.dex */
public class LifecycleEventsObservable_ArchLifecycleObserver_LifecycleAdapter implements c {
    public final LifecycleEventsObservable$ArchLifecycleObserver a;

    public LifecycleEventsObservable_ArchLifecycleObserver_LifecycleAdapter(LifecycleEventsObservable$ArchLifecycleObserver lifecycleEventsObservable$ArchLifecycleObserver) {
        this.a = lifecycleEventsObservable$ArchLifecycleObserver;
    }

    @Override // androidx.lifecycle.c
    public void a(j24 j24Var, Lifecycle.Event event, boolean z, os4 os4Var) {
        boolean z2;
        if (os4Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (!z2 || os4Var.a("onStateChange", 4)) {
                this.a.onStateChange(j24Var, event);
            }
        }
    }
}
