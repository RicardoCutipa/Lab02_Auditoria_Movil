package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class c<IN> implements b<IN> {
    private b<IN> a;

    public c(b<IN> bVar) {
        this.a = bVar;
    }

    public static <IN> b<IN> a(List<h> list, e eVar, d dVar) {
        if (list != null) {
            if (eVar == null) {
                eVar = new e.a();
            }
            return new i(Collections.unmodifiableList(new ArrayList(list)), 0, eVar, dVar);
        }
        throw new IllegalArgumentException("interceptors == null !");
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final <O> O b(Class<? extends d<?, O>> cls) {
        return (O) this.a.b(cls);
    }

    public static <IN> b<IN> a(List<h> list) {
        return a(list, null, null);
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object a(IN in) throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final <I> I a(Class<? extends d<I, ?>> cls) {
        return (I) this.a.a((Class<? extends d<Object, ?>>) cls);
    }
}
