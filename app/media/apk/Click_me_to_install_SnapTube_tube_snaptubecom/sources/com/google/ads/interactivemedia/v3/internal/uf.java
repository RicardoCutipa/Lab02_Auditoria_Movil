package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes2.dex */
public final class uf<T> {
    private final CopyOnWriteArrayList<uh<T>> a = new CopyOnWriteArrayList<>();

    public final void a(Handler handler, T t) {
        qi.b((handler == null || t == null) ? false : true);
        a((uf<T>) t);
        this.a.add(new uh<>(handler, t));
    }

    public final void a(T t) {
        Object obj;
        Iterator<uh<T>> it2 = this.a.iterator();
        while (it2.hasNext()) {
            uh<T> next = it2.next();
            obj = ((uh) next).b;
            if (obj == t) {
                next.a();
                this.a.remove(next);
            }
        }
    }

    public final void a(ug<T> ugVar) {
        Iterator<uh<T>> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().a(ugVar);
        }
    }
}
