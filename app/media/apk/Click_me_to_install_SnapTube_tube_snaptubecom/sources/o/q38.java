package o;
/* loaded from: classes5.dex */
public final class q38 {
    public final long a;
    public final Object b;

    public q38(long j, Object obj) {
        this.b = obj;
        this.a = j;
    }

    public long a() {
        return this.a;
    }

    public Object b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof q38)) {
            return false;
        }
        q38 q38Var = (q38) obj;
        if (this.a == q38Var.a) {
            Object obj2 = this.b;
            Object obj3 = q38Var.b;
            if (obj2 == obj3) {
                return true;
            }
            if (obj2 != null && obj2.equals(obj3)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) + 31) * 31;
        Object obj = this.b;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return i + hashCode;
    }

    public String toString() {
        return String.format("Timestamped(timestampMillis = %d, value = %s)", Long.valueOf(this.a), this.b.toString());
    }
}
