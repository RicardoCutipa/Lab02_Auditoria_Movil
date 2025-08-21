package com.uber.autodispose.android.lifecycle;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import o.i24;
import o.j24;
import o.lh4;
import o.m90;
import o.pd5;
/* loaded from: classes4.dex */
final class LifecycleEventsObservable$ArchLifecycleObserver extends lh4 implements i24 {
    public final Lifecycle b;
    public final pd5 c;
    public final m90 d;

    @Override // o.lh4
    public void a() {
        this.b.d(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    public void onStateChange(j24 j24Var, Lifecycle.Event event) {
        if (!isDisposed()) {
            if (event != Lifecycle.Event.ON_CREATE || this.d.G() != event) {
                this.d.onNext(event);
            }
            this.c.onNext(event);
        }
    }
}
