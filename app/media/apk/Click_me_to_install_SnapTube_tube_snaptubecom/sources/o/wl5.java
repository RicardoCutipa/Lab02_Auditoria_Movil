package o;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class wl5 implements Iterable, ix3 {
    public static final b b = new b(null);
    public static final wl5 c = new wl5();
    public final Map a;

    /* loaded from: classes.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        public final Object a;
        public final String b;

        public c(Object obj, String str) {
            this.a = obj;
            this.b = str;
        }

        public final String a() {
            return this.b;
        }

        public final Object b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (cr3.a(this.a, cVar.a) && cr3.a(this.b, cVar.b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int hashCode;
            Object obj = this.a;
            int i = 0;
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            int i2 = hashCode * 31;
            String str = this.b;
            if (str != null) {
                i = str.hashCode();
            }
            return i2 + i;
        }

        public String toString() {
            return "Entry(value=" + this.a + ", cacheKey=" + ((Object) this.b) + ')';
        }
    }

    public /* synthetic */ wl5(Map map, nf1 nf1Var) {
        this(map);
    }

    public final Map b() {
        if (isEmpty()) {
            return kotlin.collections.d.g();
        }
        Map map = this.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String a2 = ((c) entry.getValue()).a();
            if (a2 != null) {
                linkedHashMap.put(entry.getKey(), a2);
            }
        }
        return linkedHashMap;
    }

    public final a d() {
        return new a(this);
    }

    public final Object e(String str) {
        cr3.f(str, "key");
        c cVar = (c) this.a.get(str);
        if (cVar == null) {
            return null;
        }
        return cVar.b();
    }

    public boolean equals(Object obj) {
        if (this != obj && (!(obj instanceof wl5) || !cr3.a(this.a, ((wl5) obj).a))) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Map map = this.a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(ca8.a((String) entry.getKey(), (c) entry.getValue()));
        }
        return arrayList.iterator();
    }

    public String toString() {
        return "Parameters(map=" + this.a + ')';
    }

    /* loaded from: classes.dex */
    public static final class a {
        public final Map a;

        public a() {
            this.a = new LinkedHashMap();
        }

        public final wl5 a() {
            return new wl5(kotlin.collections.d.q(this.a), null);
        }

        public final a b(String str, Object obj, String str2) {
            cr3.f(str, "key");
            this.a.put(str, new c(obj, str2));
            return this;
        }

        public a(wl5 wl5Var) {
            cr3.f(wl5Var, "parameters");
            this.a = kotlin.collections.d.t(wl5Var.a);
        }
    }

    public wl5(Map map) {
        this.a = map;
    }

    public wl5() {
        this(kotlin.collections.d.g());
    }
}
