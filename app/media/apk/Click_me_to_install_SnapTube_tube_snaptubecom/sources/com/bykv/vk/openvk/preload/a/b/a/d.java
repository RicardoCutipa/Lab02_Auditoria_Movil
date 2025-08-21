package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.n;
import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.r;
/* loaded from: classes.dex */
public final class d implements r {
    private final com.bykv.vk.openvk.preload.a.b.b a;

    public d(com.bykv.vk.openvk.preload.a.b.b bVar) {
        this.a = bVar;
    }

    @Override // com.bykv.vk.openvk.preload.a.r
    public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        com.bykv.vk.openvk.preload.a.a.a aVar2 = (com.bykv.vk.openvk.preload.a.a.a) aVar.a().getAnnotation(com.bykv.vk.openvk.preload.a.a.a.class);
        if (aVar2 == null) {
            return null;
        }
        return (q<T>) a(this.a, dVar, aVar, aVar2);
    }

    public static q<?> a(com.bykv.vk.openvk.preload.a.b.b bVar, com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<?> aVar, com.bykv.vk.openvk.preload.a.a.a aVar2) {
        q<?> kVar;
        Object a = bVar.a(com.bykv.vk.openvk.preload.a.c.a.a((Class) aVar2.a())).a();
        if (a instanceof q) {
            kVar = (q) a;
        } else if (a instanceof r) {
            kVar = ((r) a).a(dVar, aVar);
        } else {
            boolean z = a instanceof n;
            if (!z && !(a instanceof com.bykv.vk.openvk.preload.a.g)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + a.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            kVar = new k<>(z ? (n) a : null, a instanceof com.bykv.vk.openvk.preload.a.g ? (com.bykv.vk.openvk.preload.a.g) a : null, dVar, aVar);
        }
        return (kVar == null || !aVar2.b()) ? kVar : kVar.a();
    }
}
