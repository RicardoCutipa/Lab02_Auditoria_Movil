package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
/* loaded from: classes2.dex */
final class zf<E> extends xj<Collection<E>> {
    private final xj<E> a;
    private final ys<? extends Collection<E>> b;

    public zf(wo woVar, Type type, xj<E> xjVar, ys<? extends Collection<E>> ysVar) {
        this.a = new aab(woVar, xjVar, type);
        this.b = ysVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ Object read(abu abuVar) throws IOException {
        if (abuVar.f() == abw.NULL) {
            abuVar.j();
            return null;
        }
        Collection<E> a = this.b.a();
        abuVar.a();
        while (abuVar.e()) {
            a.add(this.a.read(abuVar));
        }
        abuVar.b();
        return a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.xj
    public final /* synthetic */ void write(abx abxVar, Object obj) throws IOException {
        Collection<E> collection = (Collection) obj;
        if (collection == null) {
            abxVar.f();
            return;
        }
        abxVar.b();
        for (E e : collection) {
            this.a.write(abxVar, e);
        }
        abxVar.c();
    }
}
