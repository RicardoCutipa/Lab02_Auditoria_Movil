package n1;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class u1<T> extends t1<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T f3084a;

    public u1(T t6) {
        this.f3084a = t6;
    }

    @Override // n1.t1
    public final boolean a() {
        return true;
    }

    @Override // n1.t1
    public final T b() {
        return this.f3084a;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj instanceof u1) {
            return this.f3084a.equals(((u1) obj).f3084a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3084a.hashCode() + 1502476572;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f3084a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 13);
        sb.append("Optional.of(");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
