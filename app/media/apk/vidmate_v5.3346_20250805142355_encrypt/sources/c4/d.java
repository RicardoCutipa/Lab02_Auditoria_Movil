package c4;

import java.util.concurrent.Callable;
/* compiled from: ScalarCallable.java */
/* loaded from: classes.dex */
public interface d<T> extends Callable<T> {
    @Override // java.util.concurrent.Callable
    T call();
}
