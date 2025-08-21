package n1;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class s1<T> extends t1<T> {

    /* renamed from: a  reason: collision with root package name */
    public static final s1<Object> f3055a = new s1<>();

    @Override // n1.t1
    public final boolean a() {
        return false;
    }

    @Override // n1.t1
    public final T b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public final boolean equals(@NullableDecl Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
