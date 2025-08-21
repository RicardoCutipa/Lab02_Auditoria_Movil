package q4;

import java.io.Serializable;
/* compiled from: Result.kt */
/* loaded from: classes.dex */
public final class e implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f4124a;

    public e(Throwable th) {
        this.f4124a = th;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof e) && y4.f.a(this.f4124a, ((e) obj).f4124a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4124a.hashCode();
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("Failure(");
        c6.append(this.f4124a);
        c6.append(')');
        return c6.toString();
    }
}
