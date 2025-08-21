package o;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class xd4 {
    public final Object a;
    public final Throwable b;

    public xd4(Object obj) {
        this.a = obj;
        this.b = null;
    }

    public Throwable a() {
        return this.b;
    }

    public Object b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xd4)) {
            return false;
        }
        xd4 xd4Var = (xd4) obj;
        if (b() != null && b().equals(xd4Var.b())) {
            return true;
        }
        if (a() == null || xd4Var.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public xd4(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
