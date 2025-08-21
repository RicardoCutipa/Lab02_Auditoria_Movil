package o0;

import java.util.Map;
import o0.g;
/* compiled from: AutoValue_EventInternal.java */
/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: a  reason: collision with root package name */
    public final String f3248a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f3249b;

    /* renamed from: c  reason: collision with root package name */
    public final f f3250c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3251d;
    public final long e;

    /* renamed from: f  reason: collision with root package name */
    public final Map<String, String> f3252f;

    /* compiled from: AutoValue_EventInternal.java */
    /* renamed from: o0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0047a extends g.a {

        /* renamed from: a  reason: collision with root package name */
        public String f3253a;

        /* renamed from: b  reason: collision with root package name */
        public Integer f3254b;

        /* renamed from: c  reason: collision with root package name */
        public f f3255c;

        /* renamed from: d  reason: collision with root package name */
        public Long f3256d;
        public Long e;

        /* renamed from: f  reason: collision with root package name */
        public Map<String, String> f3257f;

        public final a b() {
            String str;
            if (this.f3253a == null) {
                str = " transportName";
            } else {
                str = "";
            }
            if (this.f3255c == null) {
                str = k3.e.e(str, " encodedPayload");
            }
            if (this.f3256d == null) {
                str = k3.e.e(str, " eventMillis");
            }
            if (this.e == null) {
                str = k3.e.e(str, " uptimeMillis");
            }
            if (this.f3257f == null) {
                str = k3.e.e(str, " autoMetadata");
            }
            if (str.isEmpty()) {
                return new a(this.f3253a, this.f3254b, this.f3255c, this.f3256d.longValue(), this.e.longValue(), this.f3257f);
            }
            throw new IllegalStateException(k3.e.e("Missing required properties:", str));
        }

        public final C0047a c(f fVar) {
            if (fVar != null) {
                this.f3255c = fVar;
                return this;
            }
            throw new NullPointerException("Null encodedPayload");
        }
    }

    public a(String str, Integer num, f fVar, long j6, long j7, Map map) {
        this.f3248a = str;
        this.f3249b = num;
        this.f3250c = fVar;
        this.f3251d = j6;
        this.e = j7;
        this.f3252f = map;
    }

    @Override // o0.g
    public final Map<String, String> b() {
        return this.f3252f;
    }

    @Override // o0.g
    public final Integer c() {
        return this.f3249b;
    }

    @Override // o0.g
    public final f d() {
        return this.f3250c;
    }

    @Override // o0.g
    public final long e() {
        return this.f3251d;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f3248a.equals(gVar.g()) && ((num = this.f3249b) != null ? num.equals(gVar.c()) : gVar.c() == null) && this.f3250c.equals(gVar.d()) && this.f3251d == gVar.e() && this.e == gVar.h() && this.f3252f.equals(gVar.b())) {
            return true;
        }
        return false;
    }

    @Override // o0.g
    public final String g() {
        return this.f3248a;
    }

    @Override // o0.g
    public final long h() {
        return this.e;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f3248a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f3249b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        long j6 = this.f3251d;
        long j7 = this.e;
        return ((((((((hashCode2 ^ hashCode) * 1000003) ^ this.f3250c.hashCode()) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ this.f3252f.hashCode();
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("EventInternal{transportName=");
        c6.append(this.f3248a);
        c6.append(", code=");
        c6.append(this.f3249b);
        c6.append(", encodedPayload=");
        c6.append(this.f3250c);
        c6.append(", eventMillis=");
        c6.append(this.f3251d);
        c6.append(", uptimeMillis=");
        c6.append(this.e);
        c6.append(", autoMetadata=");
        c6.append(this.f3252f);
        c6.append("}");
        return c6.toString();
    }
}
