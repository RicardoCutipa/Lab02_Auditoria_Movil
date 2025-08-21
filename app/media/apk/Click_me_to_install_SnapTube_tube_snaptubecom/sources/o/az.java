package o;
/* loaded from: classes2.dex */
public final class az extends qo5 {
    public final long a;
    public final p88 b;
    public final x42 c;

    public az(long j, p88 p88Var, x42 x42Var) {
        this.a = j;
        if (p88Var != null) {
            this.b = p88Var;
            if (x42Var != null) {
                this.c = x42Var;
                return;
            }
            throw new NullPointerException("Null event");
        }
        throw new NullPointerException("Null transportContext");
    }

    @Override // o.qo5
    public x42 b() {
        return this.c;
    }

    @Override // o.qo5
    public long c() {
        return this.a;
    }

    @Override // o.qo5
    public p88 d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qo5)) {
            return false;
        }
        qo5 qo5Var = (qo5) obj;
        if (this.a == qo5Var.c() && this.b.equals(qo5Var.d()) && this.c.equals(qo5Var.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
