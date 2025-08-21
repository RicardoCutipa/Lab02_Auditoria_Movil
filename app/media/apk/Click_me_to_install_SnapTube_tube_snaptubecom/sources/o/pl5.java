package o;
/* loaded from: classes3.dex */
public final class pl5 {
    public final Object a;
    public final Object b;

    public pl5(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public static pl5 c(Object obj, Object obj2) {
        return new pl5(obj, obj2);
    }

    public Object a() {
        return this.a;
    }

    public Object b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pl5.class != obj.getClass()) {
            return false;
        }
        pl5 pl5Var = (pl5) obj;
        Object obj2 = this.a;
        if (obj2 == null) {
            if (pl5Var.a != null) {
                return false;
            }
        } else if (!obj2.equals(pl5Var.a)) {
            return false;
        }
        Object obj3 = this.b;
        if (obj3 == null) {
            if (pl5Var.b != null) {
                return false;
            }
        } else if (!obj3.equals(pl5Var.b)) {
            return false;
        }
        return true;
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
        int i2 = (hashCode + 31) * 31;
        Object obj2 = this.b;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return i2 + i;
    }
}
