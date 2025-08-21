package o;
/* loaded from: classes.dex */
public class ql5 {
    public final Object a;
    public final Object b;

    public ql5(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public static ql5 a(Object obj, Object obj2) {
        return new ql5(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ql5)) {
            return false;
        }
        ql5 ql5Var = (ql5) obj;
        if (!uc5.a(ql5Var.a, this.a) || !uc5.a(ql5Var.b, this.b)) {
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
        Object obj2 = this.b;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "Pair{" + this.a + " " + this.b + "}";
    }
}
