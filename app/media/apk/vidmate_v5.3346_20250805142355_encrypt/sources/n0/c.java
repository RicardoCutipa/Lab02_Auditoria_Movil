package n0;
/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f2663a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2664b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2665c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2666d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2667f;

    /* renamed from: g  reason: collision with root package name */
    public final String f2668g;

    /* renamed from: h  reason: collision with root package name */
    public final String f2669h;

    public /* synthetic */ c(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f2663a = num;
        this.f2664b = str;
        this.f2665c = str2;
        this.f2666d = str3;
        this.e = str4;
        this.f2667f = str5;
        this.f2668g = str6;
        this.f2669h = str7;
    }

    @Override // n0.a
    public final String a() {
        return this.f2666d;
    }

    @Override // n0.a
    public final String b() {
        return this.f2669h;
    }

    @Override // n0.a
    public final String c() {
        return this.f2665c;
    }

    @Override // n0.a
    public final String d() {
        return this.f2668g;
    }

    @Override // n0.a
    public final String e() {
        return this.f2664b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        Integer num = this.f2663a;
        if (num != null ? num.equals(((c) obj).f2663a) : ((c) obj).f2663a == null) {
            String str = this.f2664b;
            if (str != null ? str.equals(((c) obj).f2664b) : ((c) obj).f2664b == null) {
                String str2 = this.f2665c;
                if (str2 != null ? str2.equals(((c) obj).f2665c) : ((c) obj).f2665c == null) {
                    String str3 = this.f2666d;
                    if (str3 != null ? str3.equals(((c) obj).f2666d) : ((c) obj).f2666d == null) {
                        String str4 = this.e;
                        if (str4 != null ? str4.equals(((c) obj).e) : ((c) obj).e == null) {
                            String str5 = this.f2667f;
                            if (str5 != null ? str5.equals(((c) obj).f2667f) : ((c) obj).f2667f == null) {
                                String str6 = this.f2668g;
                                if (str6 != null ? str6.equals(((c) obj).f2668g) : ((c) obj).f2668g == null) {
                                    String str7 = this.f2669h;
                                    if (str7 == null) {
                                        if (((c) obj).f2669h == null) {
                                            return true;
                                        }
                                    } else if (str7.equals(((c) obj).f2669h)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // n0.a
    public final String f() {
        return this.f2667f;
    }

    @Override // n0.a
    public final String g() {
        return this.e;
    }

    @Override // n0.a
    public final Integer h() {
        return this.f2663a;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        Integer num = this.f2663a;
        int i6 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        String str = this.f2664b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        String str2 = this.f2665c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i9 = (i8 ^ hashCode3) * 1000003;
        String str3 = this.f2666d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i10 = (i9 ^ hashCode4) * 1000003;
        String str4 = this.e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i11 = (i10 ^ hashCode5) * 1000003;
        String str5 = this.f2667f;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int i12 = (i11 ^ hashCode6) * 1000003;
        String str6 = this.f2668g;
        if (str6 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str6.hashCode();
        }
        int i13 = (i12 ^ hashCode7) * 1000003;
        String str7 = this.f2669h;
        if (str7 != null) {
            i6 = str7.hashCode();
        }
        return i13 ^ i6;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("AndroidClientInfo{sdkVersion=");
        c6.append(this.f2663a);
        c6.append(", model=");
        c6.append(this.f2664b);
        c6.append(", hardware=");
        c6.append(this.f2665c);
        c6.append(", device=");
        c6.append(this.f2666d);
        c6.append(", product=");
        c6.append(this.e);
        c6.append(", osBuild=");
        c6.append(this.f2667f);
        c6.append(", manufacturer=");
        c6.append(this.f2668g);
        c6.append(", fingerprint=");
        return k3.e.f(c6, this.f2669h, "}");
    }
}
