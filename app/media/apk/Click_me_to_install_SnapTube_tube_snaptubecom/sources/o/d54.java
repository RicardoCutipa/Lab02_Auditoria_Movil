package o;

import androidx.paging.LoadType;
import kotlin.NoWhenBranchMatchedException;
import o.c54;
/* loaded from: classes.dex */
public final class d54 {
    public static final a d = new a(null);
    public static final d54 e;
    public final c54 a;
    public final c54 b;
    public final c54 c;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final d54 a() {
            return d54.e;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.APPEND.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.REFRESH.ordinal()] = 3;
            a = iArr;
        }
    }

    static {
        c54.c.a aVar = c54.c.b;
        e = new d54(aVar.b(), aVar.b(), aVar.b());
    }

    public d54(c54 c54Var, c54 c54Var2, c54 c54Var3) {
        cr3.f(c54Var, "refresh");
        cr3.f(c54Var2, "prepend");
        cr3.f(c54Var3, "append");
        this.a = c54Var;
        this.b = c54Var2;
        this.c = c54Var3;
    }

    public static /* synthetic */ d54 c(d54 d54Var, c54 c54Var, c54 c54Var2, c54 c54Var3, int i, Object obj) {
        if ((i & 1) != 0) {
            c54Var = d54Var.a;
        }
        if ((i & 2) != 0) {
            c54Var2 = d54Var.b;
        }
        if ((i & 4) != 0) {
            c54Var3 = d54Var.c;
        }
        return d54Var.b(c54Var, c54Var2, c54Var3);
    }

    public final d54 b(c54 c54Var, c54 c54Var2, c54 c54Var3) {
        cr3.f(c54Var, "refresh");
        cr3.f(c54Var2, "prepend");
        cr3.f(c54Var3, "append");
        return new d54(c54Var, c54Var2, c54Var3);
    }

    public final c54 d(LoadType loadType) {
        cr3.f(loadType, "loadType");
        int i = b.a[loadType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return this.a;
                }
                throw new NoWhenBranchMatchedException();
            }
            return this.b;
        }
        return this.c;
    }

    public final c54 e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d54)) {
            return false;
        }
        d54 d54Var = (d54) obj;
        if (cr3.a(this.a, d54Var.a) && cr3.a(this.b, d54Var.b) && cr3.a(this.c, d54Var.c)) {
            return true;
        }
        return false;
    }

    public final c54 f() {
        return this.b;
    }

    public final c54 g() {
        return this.a;
    }

    public final d54 h(LoadType loadType, c54 c54Var) {
        cr3.f(loadType, "loadType");
        cr3.f(c54Var, "newState");
        int i = b.a[loadType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return c(this, c54Var, null, null, 6, null);
                }
                throw new NoWhenBranchMatchedException();
            }
            return c(this, null, c54Var, null, 5, null);
        }
        return c(this, null, null, c54Var, 3, null);
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "LoadStates(refresh=" + this.a + ", prepend=" + this.b + ", append=" + this.c + ')';
    }
}
