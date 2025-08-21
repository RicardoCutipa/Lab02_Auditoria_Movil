package o;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes2.dex */
public final class gy0 {
    public final String a;
    public final Set b;
    public final Set c;
    public final int d;
    public final int e;
    public final sy0 f;
    public final Set g;

    /* loaded from: classes2.dex */
    public static class b {
        public String a;
        public final Set b;
        public final Set c;
        public int d;
        public int e;
        public sy0 f;
        public Set g;

        public b b(mk1 mk1Var) {
            z16.c(mk1Var, "Null dependency");
            j(mk1Var.c());
            this.c.add(mk1Var);
            return this;
        }

        public b c() {
            return i(1);
        }

        public gy0 d() {
            boolean z;
            if (this.f != null) {
                z = true;
            } else {
                z = false;
            }
            z16.d(z, "Missing required property: factory.");
            return new gy0(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }

        public b e() {
            return i(2);
        }

        public b f(sy0 sy0Var) {
            this.f = (sy0) z16.c(sy0Var, "Null factory");
            return this;
        }

        public final b g() {
            this.e = 1;
            return this;
        }

        public b h(String str) {
            this.a = str;
            return this;
        }

        public final b i(int i) {
            boolean z;
            if (this.d == 0) {
                z = true;
            } else {
                z = false;
            }
            z16.d(z, "Instantiation type has already been set.");
            this.d = i;
            return this;
        }

        public final void j(Class cls) {
            z16.a(!this.b.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b(Class cls, Class... clsArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            z16.c(cls, "Null interface");
            hashSet.add(cls);
            for (Class cls2 : clsArr) {
                z16.c(cls2, "Null interface");
            }
            Collections.addAll(this.b, clsArr);
        }
    }

    public static b c(Class cls) {
        return new b(cls, new Class[0]);
    }

    public static b d(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    public static gy0 j(final Object obj, Class cls) {
        return k(cls).f(new sy0() { // from class: o.ey0
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                Object o2;
                o2 = gy0.o(obj, my0Var);
                return o2;
            }
        }).d();
    }

    public static b k(Class cls) {
        return c(cls).g();
    }

    public static gy0 q(final Object obj, Class cls, Class... clsArr) {
        return d(cls, clsArr).f(new sy0() { // from class: o.fy0
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                Object p;
                p = gy0.p(obj, my0Var);
                return p;
            }
        }).d();
    }

    public Set e() {
        return this.c;
    }

    public sy0 f() {
        return this.f;
    }

    public String g() {
        return this.a;
    }

    public Set h() {
        return this.b;
    }

    public Set i() {
        return this.g;
    }

    public boolean l() {
        if (this.d == 1) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.d == 2) {
            return true;
        }
        return false;
    }

    public boolean n() {
        if (this.e == 0) {
            return true;
        }
        return false;
    }

    public gy0 r(sy0 sy0Var) {
        return new gy0(this.a, this.b, this.c, this.d, this.e, sy0Var, this.g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }

    public gy0(String str, Set set, Set set2, int i, int i2, sy0 sy0Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = sy0Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static /* synthetic */ Object o(Object obj, my0 my0Var) {
        return obj;
    }

    public static /* synthetic */ Object p(Object obj, my0 my0Var) {
        return obj;
    }
}
