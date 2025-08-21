package n0;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class d extends j {

    /* renamed from: a  reason: collision with root package name */
    public final List<m> f2670a;

    public d(ArrayList arrayList) {
        this.f2670a = arrayList;
    }

    @Override // n0.j
    public final List<m> a() {
        return this.f2670a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return this.f2670a.equals(((j) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f2670a.hashCode() ^ 1000003;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("BatchedLogRequest{logRequests=");
        c6.append(this.f2670a);
        c6.append("}");
        return c6.toString();
    }
}
