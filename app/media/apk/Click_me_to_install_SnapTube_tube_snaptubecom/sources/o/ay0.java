package o;
/* loaded from: classes5.dex */
public final class ay0 {
    public final Object a;
    public final vu2 b;

    public ay0(Object obj, vu2 vu2Var) {
        this.a = obj;
        this.b = vu2Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay0)) {
            return false;
        }
        ay0 ay0Var = (ay0) obj;
        if (cr3.a(this.a, ay0Var.a) && cr3.a(this.b, ay0Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Object obj = this.a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return (hashCode * 31) + this.b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.a + ", onCancellation=" + this.b + ')';
    }
}
