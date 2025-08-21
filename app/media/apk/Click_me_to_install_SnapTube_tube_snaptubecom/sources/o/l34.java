package o;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
/* loaded from: classes.dex */
public final class l34 {
    public final a a = new a(null);
    public final HashMap b = new HashMap();

    /* loaded from: classes.dex */
    public static final class a {
        public final Object a;
        public List b;
        public a c = this;
        public a d = this;

        public a(Object obj) {
            this.a = obj;
        }

        public final void a(Object obj) {
            List list = this.b;
            if (list == null) {
                list = new ArrayList();
                this.b = list;
            }
            list.add(obj);
        }

        public final Object b() {
            return this.a;
        }

        public final a c() {
            return this.d;
        }

        public final a d() {
            return this.c;
        }

        public final int e() {
            List list = this.b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public final Object f() {
            List list = this.b;
            if (list == null) {
                return null;
            }
            return av0.H(list);
        }

        public final void g(a aVar) {
            cr3.f(aVar, "<set-?>");
            this.d = aVar;
        }

        public final void h(a aVar) {
            cr3.f(aVar, "<set-?>");
            this.c = aVar;
        }
    }

    public final void a(a aVar) {
        aVar.c().h(aVar);
        aVar.d().g(aVar);
    }

    public final void b(a aVar) {
        e(aVar);
        aVar.h(this.a);
        aVar.g(this.a.c());
        a(aVar);
    }

    public final void c(a aVar) {
        e(aVar);
        aVar.h(this.a.d());
        aVar.g(this.a);
        a(aVar);
    }

    public final void d(Object obj, Object obj2) {
        HashMap hashMap = this.b;
        Object obj3 = hashMap.get(obj);
        Object obj4 = obj3;
        if (obj3 == null) {
            a aVar = new a(obj);
            c(aVar);
            hashMap.put(obj, aVar);
            obj4 = aVar;
        }
        ((a) obj4).a(obj2);
    }

    public final void e(a aVar) {
        aVar.d().g(aVar.c());
        aVar.c().h(aVar.d());
    }

    public final Object f() {
        for (a d = this.a.d(); !cr3.a(d, this.a); d = d.d()) {
            Object f = d.f();
            if (f != null) {
                return f;
            }
            e(d);
            HashMap hashMap = this.b;
            Object b = d.b();
            if (hashMap != null) {
                ma8.d(hashMap).remove(b);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
            }
        }
        return null;
    }

    public final Object g(Object obj) {
        HashMap hashMap = this.b;
        Object obj2 = hashMap.get(obj);
        if (obj2 == null) {
            obj2 = new a(obj);
            hashMap.put(obj, obj2);
        }
        a aVar = (a) obj2;
        b(aVar);
        return aVar.f();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LinkedMultimap( ");
        a c = this.a.c();
        while (!cr3.a(c, this.a)) {
            sb.append('{');
            sb.append(c.b());
            sb.append(':');
            sb.append(c.e());
            sb.append('}');
            c = c.c();
            if (!cr3.a(c, this.a)) {
                sb.append(", ");
            }
        }
        sb.append(" )");
        String sb2 = sb.toString();
        cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
