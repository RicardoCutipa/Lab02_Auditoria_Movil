package o;

import androidx.navigation.NavDestination;
/* loaded from: classes.dex */
public final class x15 {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public String j;

    /* loaded from: classes.dex */
    public static final class a {
        public boolean a;
        public boolean b;
        public String d;
        public boolean e;
        public boolean f;
        public int c = -1;
        public int g = -1;
        public int h = -1;
        public int i = -1;
        public int j = -1;

        public static /* synthetic */ a i(a aVar, int i, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            return aVar.g(i, z, z2);
        }

        public final x15 a() {
            String str = this.d;
            if (str != null) {
                return new x15(this.a, this.b, str, this.e, this.f, this.g, this.h, this.i, this.j);
            }
            return new x15(this.a, this.b, this.c, this.e, this.f, this.g, this.h, this.i, this.j);
        }

        public final a b(int i) {
            this.g = i;
            return this;
        }

        public final a c(int i) {
            this.h = i;
            return this;
        }

        public final a d(boolean z) {
            this.a = z;
            return this;
        }

        public final a e(int i) {
            this.i = i;
            return this;
        }

        public final a f(int i) {
            this.j = i;
            return this;
        }

        public final a g(int i, boolean z, boolean z2) {
            this.c = i;
            this.d = null;
            this.e = z;
            this.f = z2;
            return this;
        }

        public final a h(String str, boolean z, boolean z2) {
            this.d = str;
            this.c = -1;
            this.e = z;
            this.f = z2;
            return this;
        }

        public final a j(boolean z) {
            this.b = z;
            return this;
        }
    }

    public x15(boolean z, boolean z2, int i, boolean z3, boolean z4, int i2, int i3, int i4, int i5) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = z4;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = i5;
    }

    public final int a() {
        return this.f;
    }

    public final int b() {
        return this.g;
    }

    public final int c() {
        return this.h;
    }

    public final int d() {
        return this.i;
    }

    public final int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !cr3.a(x15.class, obj.getClass())) {
            return false;
        }
        x15 x15Var = (x15) obj;
        if (this.a == x15Var.a && this.b == x15Var.b && this.c == x15Var.c && cr3.a(this.j, x15Var.j) && this.d == x15Var.d && this.e == x15Var.e && this.f == x15Var.f && this.g == x15Var.g && this.h == x15Var.h && this.i == x15Var.i) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.d;
    }

    public final boolean g() {
        return this.a;
    }

    public final boolean h() {
        return this.e;
    }

    public int hashCode() {
        int hashCode;
        int i = (((((g() ? 1 : 0) * 31) + (i() ? 1 : 0)) * 31) + this.c) * 31;
        String str = this.j;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return ((((((((((((i + hashCode) * 31) + (f() ? 1 : 0)) * 31) + (h() ? 1 : 0)) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i;
    }

    public final boolean i() {
        return this.b;
    }

    public x15(boolean z, boolean z2, String str, boolean z3, boolean z4, int i, int i2, int i3, int i4) {
        this(z, z2, NavDestination.j.a(str).hashCode(), z3, z4, i, i2, i3, i4);
        this.j = str;
    }
}
