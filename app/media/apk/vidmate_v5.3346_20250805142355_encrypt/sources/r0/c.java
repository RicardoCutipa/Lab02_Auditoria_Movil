package r0;

import java.util.Set;
import r0.f;
/* compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* loaded from: classes.dex */
public final class c extends f.a {

    /* renamed from: a  reason: collision with root package name */
    public final long f4210a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4211b;

    /* renamed from: c  reason: collision with root package name */
    public final Set<f.b> f4212c;

    /* compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    /* loaded from: classes.dex */
    public static final class a extends f.a.AbstractC0051a {

        /* renamed from: a  reason: collision with root package name */
        public Long f4213a;

        /* renamed from: b  reason: collision with root package name */
        public Long f4214b;

        /* renamed from: c  reason: collision with root package name */
        public Set<f.b> f4215c;

        public final c a() {
            String str;
            if (this.f4213a == null) {
                str = " delta";
            } else {
                str = "";
            }
            if (this.f4214b == null) {
                str = k3.e.e(str, " maxAllowedDelay");
            }
            if (this.f4215c == null) {
                str = k3.e.e(str, " flags");
            }
            if (str.isEmpty()) {
                return new c(this.f4213a.longValue(), this.f4214b.longValue(), this.f4215c);
            }
            throw new IllegalStateException(k3.e.e("Missing required properties:", str));
        }
    }

    public c(long j6, long j7, Set set) {
        this.f4210a = j6;
        this.f4211b = j7;
        this.f4212c = set;
    }

    @Override // r0.f.a
    public final long a() {
        return this.f4210a;
    }

    @Override // r0.f.a
    public final Set<f.b> b() {
        return this.f4212c;
    }

    @Override // r0.f.a
    public final long c() {
        return this.f4211b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f.a)) {
            return false;
        }
        f.a aVar = (f.a) obj;
        if (this.f4210a == aVar.a() && this.f4211b == aVar.c() && this.f4212c.equals(aVar.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f4210a;
        long j7 = this.f4211b;
        return this.f4212c.hashCode() ^ ((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003);
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("ConfigValue{delta=");
        c6.append(this.f4210a);
        c6.append(", maxAllowedDelay=");
        c6.append(this.f4211b);
        c6.append(", flags=");
        c6.append(this.f4212c);
        c6.append("}");
        return c6.toString();
    }
}
