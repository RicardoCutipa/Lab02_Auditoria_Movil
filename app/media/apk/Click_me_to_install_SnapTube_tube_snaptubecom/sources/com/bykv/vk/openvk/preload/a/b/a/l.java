package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.a.h;
import com.bykv.vk.openvk.preload.a.q;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l<T> extends q<T> {
    private final com.bykv.vk.openvk.preload.a.d a;
    private final q<T> b;
    private final Type c;

    public l(com.bykv.vk.openvk.preload.a.d dVar, q<T> qVar, Type type) {
        this.a = dVar;
        this.b = qVar;
        this.c = type;
    }

    @Override // com.bykv.vk.openvk.preload.a.q
    public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
        return this.b.a(aVar);
    }

    @Override // com.bykv.vk.openvk.preload.a.q
    public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t) throws IOException {
        q<T> qVar = this.b;
        Type type = this.c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.c) {
            qVar = this.a.a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a(type));
            if (qVar instanceof h.a) {
                q<T> qVar2 = this.b;
                if (!(qVar2 instanceof h.a)) {
                    qVar = qVar2;
                }
            }
        }
        qVar.a(cVar, t);
    }
}
