package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import o.kv2;
/* loaded from: classes5.dex */
public enum ArrayListSupplier implements Callable<List<Object>>, kv2 {
    INSTANCE;

    public static <T> Callable<List<T>> asCallable() {
        return INSTANCE;
    }

    public static <T, O> kv2 asFunction() {
        return INSTANCE;
    }

    @Override // o.kv2
    public List<Object> apply(Object obj) throws Exception {
        return new ArrayList();
    }

    @Override // java.util.concurrent.Callable
    public List<Object> call() throws Exception {
        return new ArrayList();
    }
}
