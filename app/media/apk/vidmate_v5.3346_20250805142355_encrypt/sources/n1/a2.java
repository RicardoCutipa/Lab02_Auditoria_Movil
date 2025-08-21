package n1;

import java.io.Serializable;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class a2<T> implements w1<T>, Serializable {
    @NullableDecl

    /* renamed from: a  reason: collision with root package name */
    public final T f2713a;

    public a2(@NullableDecl T t6) {
        this.f2713a = t6;
    }

    @Override // n1.w1
    public final T a() {
        return this.f2713a;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (!(obj instanceof a2)) {
            return false;
        }
        T t6 = this.f2713a;
        T t7 = ((a2) obj).f2713a;
        if (t6 != t7) {
            if (t6 == null || !t6.equals(t7)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2713a});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f2713a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 22);
        sb.append("Suppliers.ofInstance(");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
