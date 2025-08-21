package n0;

import java.util.Arrays;
import n0.l;
/* loaded from: classes.dex */
public final class f extends l {

    /* renamed from: a  reason: collision with root package name */
    public final long f2673a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f2674b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2675c;

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f2676d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final long f2677f;

    /* renamed from: g  reason: collision with root package name */
    public final o f2678g;

    /* loaded from: classes.dex */
    public static final class a extends l.a {

        /* renamed from: a  reason: collision with root package name */
        public Long f2679a;

        /* renamed from: b  reason: collision with root package name */
        public Integer f2680b;

        /* renamed from: c  reason: collision with root package name */
        public Long f2681c;

        /* renamed from: d  reason: collision with root package name */
        public byte[] f2682d;
        public String e;

        /* renamed from: f  reason: collision with root package name */
        public Long f2683f;

        /* renamed from: g  reason: collision with root package name */
        public o f2684g;
    }

    public /* synthetic */ f(long j6, Integer num, long j7, byte[] bArr, String str, long j8, o oVar) {
        this.f2673a = j6;
        this.f2674b = num;
        this.f2675c = j7;
        this.f2676d = bArr;
        this.e = str;
        this.f2677f = j8;
        this.f2678g = oVar;
    }

    @Override // n0.l
    public final Integer a() {
        return this.f2674b;
    }

    @Override // n0.l
    public final long b() {
        return this.f2673a;
    }

    @Override // n0.l
    public final long c() {
        return this.f2675c;
    }

    @Override // n0.l
    public final o d() {
        return this.f2678g;
    }

    @Override // n0.l
    public final byte[] e() {
        return this.f2676d;
    }

    public final boolean equals(Object obj) {
        Integer num;
        byte[] e;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f2673a == lVar.b() && ((num = this.f2674b) != null ? num.equals(((f) lVar).f2674b) : ((f) lVar).f2674b == null) && this.f2675c == lVar.c()) {
            byte[] bArr = this.f2676d;
            if (lVar instanceof f) {
                e = ((f) lVar).f2676d;
            } else {
                e = lVar.e();
            }
            if (Arrays.equals(bArr, e) && ((str = this.e) != null ? str.equals(((f) lVar).e) : ((f) lVar).e == null) && this.f2677f == lVar.g()) {
                o oVar = this.f2678g;
                if (oVar == null) {
                    if (((f) lVar).f2678g == null) {
                        return true;
                    }
                } else if (oVar.equals(((f) lVar).f2678g)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // n0.l
    public final String f() {
        return this.e;
    }

    @Override // n0.l
    public final long g() {
        return this.f2677f;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        long j6 = this.f2673a;
        int i6 = (((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f2674b;
        int i7 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        long j7 = this.f2675c;
        int hashCode3 = (((((i6 ^ hashCode) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f2676d)) * 1000003;
        String str = this.e;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        long j8 = this.f2677f;
        int i8 = (((hashCode3 ^ hashCode2) * 1000003) ^ ((int) ((j8 >>> 32) ^ j8))) * 1000003;
        o oVar = this.f2678g;
        if (oVar != null) {
            i7 = oVar.hashCode();
        }
        return i8 ^ i7;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("LogEvent{eventTimeMs=");
        c6.append(this.f2673a);
        c6.append(", eventCode=");
        c6.append(this.f2674b);
        c6.append(", eventUptimeMs=");
        c6.append(this.f2675c);
        c6.append(", sourceExtension=");
        c6.append(Arrays.toString(this.f2676d));
        c6.append(", sourceExtensionJsonProto3=");
        c6.append(this.e);
        c6.append(", timezoneOffsetSeconds=");
        c6.append(this.f2677f);
        c6.append(", networkConnectionInfo=");
        c6.append(this.f2678g);
        c6.append("}");
        return c6.toString();
    }
}
