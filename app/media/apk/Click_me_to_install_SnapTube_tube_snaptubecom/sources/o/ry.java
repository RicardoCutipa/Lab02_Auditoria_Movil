package o;

import com.google.android.datatransport.Priority;
/* loaded from: classes2.dex */
public final class ry extends o42 {
    public final Integer a;
    public final Object b;
    public final Priority c;

    public ry(Integer num, Object obj, Priority priority) {
        this.a = num;
        if (obj != null) {
            this.b = obj;
            if (priority != null) {
                this.c = priority;
                return;
            }
            throw new NullPointerException("Null priority");
        }
        throw new NullPointerException("Null payload");
    }

    @Override // o.o42
    public Integer a() {
        return this.a;
    }

    @Override // o.o42
    public Object b() {
        return this.b;
    }

    @Override // o.o42
    public Priority c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o42)) {
            return false;
        }
        o42 o42Var = (o42) obj;
        Integer num = this.a;
        if (num != null ? num.equals(o42Var.a()) : o42Var.a() == null) {
            if (this.b.equals(o42Var.b()) && this.c.equals(o42Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Integer num = this.a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return ((((hashCode ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + "}";
    }
}
