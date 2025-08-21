package o;
/* loaded from: classes2.dex */
public final class zy extends va4 {
    public final long a;

    public zy(long j) {
        this.a = j;
    }

    @Override // o.va4
    public long c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof va4) && this.a == ((va4) obj).c()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.a + "}";
    }
}
