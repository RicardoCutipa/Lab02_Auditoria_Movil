package n1;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class y1<T> implements w1<T>, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final w1<T> f3163a;

    /* renamed from: b  reason: collision with root package name */
    public volatile transient boolean f3164b;
    @NullableDecl

    /* renamed from: c  reason: collision with root package name */
    public transient T f3165c;

    public y1(w1<T> w1Var) {
        w1Var.getClass();
        this.f3163a = w1Var;
    }

    @Override // n1.w1
    public final T a() {
        if (!this.f3164b) {
            synchronized (this) {
                if (!this.f3164b) {
                    T a6 = this.f3163a.a();
                    this.f3165c = a6;
                    this.f3164b = true;
                    return a6;
                }
            }
        }
        return this.f3165c;
    }

    public final String toString() {
        Object obj;
        if (this.f3164b) {
            String valueOf = String.valueOf(this.f3165c);
            StringBuilder sb = new StringBuilder(valueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(valueOf);
            sb.append(">");
            obj = sb.toString();
        } else {
            obj = this.f3163a;
        }
        String valueOf2 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(valueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(valueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
