package n0;

import java.util.List;
/* loaded from: classes.dex */
public final class g extends m {

    /* renamed from: a  reason: collision with root package name */
    public final long f2685a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2686b;

    /* renamed from: c  reason: collision with root package name */
    public final k f2687c;

    /* renamed from: d  reason: collision with root package name */
    public final Integer f2688d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final List<l> f2689f;

    /* renamed from: g  reason: collision with root package name */
    public final p f2690g;

    public /* synthetic */ g(long j6, long j7, k kVar, Integer num, String str, List list, p pVar) {
        this.f2685a = j6;
        this.f2686b = j7;
        this.f2687c = kVar;
        this.f2688d = num;
        this.e = str;
        this.f2689f = list;
        this.f2690g = pVar;
    }

    @Override // n0.m
    public final k a() {
        return this.f2687c;
    }

    @Override // n0.m
    public final List<l> b() {
        return this.f2689f;
    }

    @Override // n0.m
    public final Integer c() {
        return this.f2688d;
    }

    @Override // n0.m
    public final String d() {
        return this.e;
    }

    @Override // n0.m
    public final p e() {
        return this.f2690g;
    }

    public final boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List<l> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f2685a == mVar.f() && this.f2686b == mVar.g() && ((kVar = this.f2687c) != null ? kVar.equals(((g) mVar).f2687c) : ((g) mVar).f2687c == null) && ((num = this.f2688d) != null ? num.equals(((g) mVar).f2688d) : ((g) mVar).f2688d == null) && ((str = this.e) != null ? str.equals(((g) mVar).e) : ((g) mVar).e == null) && ((list = this.f2689f) != null ? list.equals(((g) mVar).f2689f) : ((g) mVar).f2689f == null)) {
            p pVar = this.f2690g;
            if (pVar == null) {
                if (((g) mVar).f2690g == null) {
                    return true;
                }
            } else if (pVar.equals(((g) mVar).f2690g)) {
                return true;
            }
        }
        return false;
    }

    @Override // n0.m
    public final long f() {
        return this.f2685a;
    }

    @Override // n0.m
    public final long g() {
        return this.f2686b;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        long j6 = this.f2685a;
        long j7 = this.f2686b;
        int i6 = (((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003;
        k kVar = this.f2687c;
        int i7 = 0;
        if (kVar == null) {
            hashCode = 0;
        } else {
            hashCode = kVar.hashCode();
        }
        int i8 = (i6 ^ hashCode) * 1000003;
        Integer num = this.f2688d;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i9 = (i8 ^ hashCode2) * 1000003;
        String str = this.e;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i10 = (i9 ^ hashCode3) * 1000003;
        List<l> list = this.f2689f;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i11 = (i10 ^ hashCode4) * 1000003;
        p pVar = this.f2690g;
        if (pVar != null) {
            i7 = pVar.hashCode();
        }
        return i11 ^ i7;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("LogRequest{requestTimeMs=");
        c6.append(this.f2685a);
        c6.append(", requestUptimeMs=");
        c6.append(this.f2686b);
        c6.append(", clientInfo=");
        c6.append(this.f2687c);
        c6.append(", logSource=");
        c6.append(this.f2688d);
        c6.append(", logSourceName=");
        c6.append(this.e);
        c6.append(", logEvents=");
        c6.append(this.f2689f);
        c6.append(", qosTier=");
        c6.append(this.f2690g);
        c6.append("}");
        return c6.toString();
    }
}
