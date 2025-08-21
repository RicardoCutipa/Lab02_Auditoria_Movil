package r0;

import java.util.Map;
import r0.f;
/* compiled from: AutoValue_SchedulerConfig.java */
/* loaded from: classes.dex */
public final class b extends f {

    /* renamed from: a  reason: collision with root package name */
    public final u0.a f4208a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<l0.d, f.a> f4209b;

    public b(u0.a aVar, Map<l0.d, f.a> map) {
        if (aVar != null) {
            this.f4208a = aVar;
            if (map != null) {
                this.f4209b = map;
                return;
            }
            throw new NullPointerException("Null values");
        }
        throw new NullPointerException("Null clock");
    }

    @Override // r0.f
    public final u0.a a() {
        return this.f4208a;
    }

    @Override // r0.f
    public final Map<l0.d, f.a> c() {
        return this.f4209b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f4208a.equals(fVar.a()) && this.f4209b.equals(fVar.c())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f4208a.hashCode() ^ 1000003) * 1000003) ^ this.f4209b.hashCode();
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("SchedulerConfig{clock=");
        c6.append(this.f4208a);
        c6.append(", values=");
        c6.append(this.f4209b);
        c6.append("}");
        return c6.toString();
    }
}
