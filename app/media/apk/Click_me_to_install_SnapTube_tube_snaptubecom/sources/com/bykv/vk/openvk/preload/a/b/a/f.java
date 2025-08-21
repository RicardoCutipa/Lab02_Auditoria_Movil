package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.q;
import com.bykv.vk.openvk.preload.a.r;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;
/* loaded from: classes.dex */
public final class f implements r {
    private final com.bykv.vk.openvk.preload.a.b.b a;
    private boolean b = false;

    public f(com.bykv.vk.openvk.preload.a.b.b bVar) {
        this.a = bVar;
    }

    @Override // com.bykv.vk.openvk.preload.a.r
    public final <T> q<T> a(com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        q<Boolean> qVar;
        Type b = aVar.b();
        if (!Map.class.isAssignableFrom(aVar.a())) {
            return null;
        }
        Type[] b2 = com.bykv.vk.openvk.preload.a.b.a.b(b, com.bykv.vk.openvk.preload.a.b.a.b(b));
        Type type = b2[0];
        if (type != Boolean.TYPE && type != Boolean.class) {
            qVar = dVar.a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a(type));
        } else {
            qVar = m.c;
        }
        return new a(dVar, b2[0], qVar, b2[1], dVar.a((com.bykv.vk.openvk.preload.a.c.a) com.bykv.vk.openvk.preload.a.c.a.a(b2[1])), this.a.a(aVar));
    }

    /* loaded from: classes.dex */
    public final class a<K, V> extends q<Map<K, V>> {
        private final q<K> a;
        private final q<V> b;
        private final com.bykv.vk.openvk.preload.a.b.h<? extends Map<K, V>> c;

        public a(com.bykv.vk.openvk.preload.a.d dVar, Type type, q<K> qVar, Type type2, q<V> qVar2, com.bykv.vk.openvk.preload.a.b.h<? extends Map<K, V>> hVar) {
            this.a = new l(dVar, qVar, type);
            this.b = new l(dVar, qVar2, type2);
            this.c = hVar;
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final /* synthetic */ void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException {
            Map map = (Map) obj;
            if (map == null) {
                cVar.h();
                return;
            }
            cVar.f();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                cVar.a(String.valueOf(entry.getKey()));
                this.b.a(cVar, entry.getValue());
            }
            cVar.g();
        }

        @Override // com.bykv.vk.openvk.preload.a.q
        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            com.bykv.vk.openvk.preload.a.d.b f = aVar.f();
            if (f == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            Map<K, V> a = this.c.a();
            if (f == com.bykv.vk.openvk.preload.a.d.b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.e()) {
                    aVar.a();
                    K a2 = this.a.a(aVar);
                    if (a.put(a2, this.b.a(aVar)) == null) {
                        aVar.b();
                    } else {
                        throw new o("duplicate key: ".concat(String.valueOf(a2)));
                    }
                }
                aVar.b();
            } else {
                aVar.c();
                while (aVar.e()) {
                    com.bykv.vk.openvk.preload.a.b.e.a.a(aVar);
                    K a3 = this.a.a(aVar);
                    if (a.put(a3, this.b.a(aVar)) != null) {
                        throw new o("duplicate key: ".concat(String.valueOf(a3)));
                    }
                }
                aVar.d();
            }
            return a;
        }
    }
}
