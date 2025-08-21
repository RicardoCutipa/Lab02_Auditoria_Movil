package n1;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class x1<T> implements w1<T> {

    /* renamed from: a  reason: collision with root package name */
    public volatile w1<T> f3152a;

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f3153b;
    @NullableDecl

    /* renamed from: c  reason: collision with root package name */
    public T f3154c;

    public x1(w1<T> w1Var) {
        w1Var.getClass();
        this.f3152a = w1Var;
    }

    @Override // n1.w1
    public final T a() {
        if (!this.f3153b) {
            synchronized (this) {
                if (!this.f3153b) {
                    T a6 = this.f3152a.a();
                    this.f3154c = a6;
                    this.f3153b = true;
                    this.f3152a = null;
                    return a6;
                }
            }
        }
        return this.f3154c;
    }

    public final String toString() {
        Object obj = this.f3152a;
        if (obj == null) {
            String valueOf = String.valueOf(this.f3154c);
            StringBuilder sb = new StringBuilder(valueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(valueOf);
            sb.append(">");
            obj = sb.toString();
        }
        String valueOf2 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(valueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(valueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
