package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.HashSet;
import java.util.Set;
import o.c24;
import o.h24;
import o.i24;
import o.j24;
import o.oi8;
/* loaded from: classes.dex */
final class LifecycleLifecycle implements c24, i24 {
    public final Set a = new HashSet();
    public final Lifecycle b;

    public LifecycleLifecycle(Lifecycle lifecycle) {
        this.b = lifecycle;
        lifecycle.a(this);
    }

    @Override // o.c24
    public void a(h24 h24Var) {
        this.a.add(h24Var);
        if (this.b.b() == Lifecycle.State.DESTROYED) {
            h24Var.onDestroy();
        } else if (this.b.b().isAtLeast(Lifecycle.State.STARTED)) {
            h24Var.onStart();
        } else {
            h24Var.onStop();
        }
    }

    @Override // o.c24
    public void c(h24 h24Var) {
        this.a.remove(h24Var);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(@NonNull j24 j24Var) {
        for (h24 h24Var : oi8.j(this.a)) {
            h24Var.onDestroy();
        }
        j24Var.getLifecycle().d(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart(@NonNull j24 j24Var) {
        for (h24 h24Var : oi8.j(this.a)) {
            h24Var.onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop(@NonNull j24 j24Var) {
        for (h24 h24Var : oi8.j(this.a)) {
            h24Var.onStop();
        }
    }
}
