package n2;

import k3.e;
import n2.d;
import p.i;
/* compiled from: AutoValue_PersistedInstallationEntry.java */
/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: b  reason: collision with root package name */
    public final String f3186b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3187c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3188d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final long f3189f;

    /* renamed from: g  reason: collision with root package name */
    public final long f3190g;

    /* renamed from: h  reason: collision with root package name */
    public final String f3191h;

    /* compiled from: AutoValue_PersistedInstallationEntry.java */
    /* renamed from: n2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0041a extends d.a {

        /* renamed from: a  reason: collision with root package name */
        public String f3192a;

        /* renamed from: b  reason: collision with root package name */
        public int f3193b;

        /* renamed from: c  reason: collision with root package name */
        public String f3194c;

        /* renamed from: d  reason: collision with root package name */
        public String f3195d;
        public Long e;

        /* renamed from: f  reason: collision with root package name */
        public Long f3196f;

        /* renamed from: g  reason: collision with root package name */
        public String f3197g;

        public C0041a() {
        }

        public final a a() {
            String str;
            if (this.f3193b == 0) {
                str = " registrationStatus";
            } else {
                str = "";
            }
            if (this.e == null) {
                str = e.e(str, " expiresInSecs");
            }
            if (this.f3196f == null) {
                str = e.e(str, " tokenCreationEpochInSecs");
            }
            if (str.isEmpty()) {
                return new a(this.f3192a, this.f3193b, this.f3194c, this.f3195d, this.e.longValue(), this.f3196f.longValue(), this.f3197g);
            }
            throw new IllegalStateException(e.e("Missing required properties:", str));
        }

        public final C0041a b(int i6) {
            if (i6 != 0) {
                this.f3193b = i6;
                return this;
            }
            throw new NullPointerException("Null registrationStatus");
        }

        public C0041a(d dVar) {
            this.f3192a = dVar.c();
            this.f3193b = dVar.f();
            this.f3194c = dVar.a();
            this.f3195d = dVar.e();
            this.e = Long.valueOf(dVar.b());
            this.f3196f = Long.valueOf(dVar.g());
            this.f3197g = dVar.d();
        }
    }

    public a(String str, int i6, String str2, String str3, long j6, long j7, String str4) {
        this.f3186b = str;
        this.f3187c = i6;
        this.f3188d = str2;
        this.e = str3;
        this.f3189f = j6;
        this.f3190g = j7;
        this.f3191h = str4;
    }

    @Override // n2.d
    public final String a() {
        return this.f3188d;
    }

    @Override // n2.d
    public final long b() {
        return this.f3189f;
    }

    @Override // n2.d
    public final String c() {
        return this.f3186b;
    }

    @Override // n2.d
    public final String d() {
        return this.f3191h;
    }

    @Override // n2.d
    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.f3186b;
        if (str3 != null ? str3.equals(dVar.c()) : dVar.c() == null) {
            if (i.a(this.f3187c, dVar.f()) && ((str = this.f3188d) != null ? str.equals(dVar.a()) : dVar.a() == null) && ((str2 = this.e) != null ? str2.equals(dVar.e()) : dVar.e() == null) && this.f3189f == dVar.b() && this.f3190g == dVar.g()) {
                String str4 = this.f3191h;
                if (str4 == null) {
                    if (dVar.d() == null) {
                        return true;
                    }
                } else if (str4.equals(dVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // n2.d
    public final int f() {
        return this.f3187c;
    }

    @Override // n2.d
    public final long g() {
        return this.f3190g;
    }

    public final C0041a h() {
        return new C0041a(this);
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String str = this.f3186b;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int b6 = (((hashCode ^ 1000003) * 1000003) ^ i.b(this.f3187c)) * 1000003;
        String str2 = this.f3188d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i7 = (b6 ^ hashCode2) * 1000003;
        String str3 = this.e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        long j6 = this.f3189f;
        long j7 = this.f3190g;
        int i8 = (((((i7 ^ hashCode3) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        String str4 = this.f3191h;
        if (str4 != null) {
            i6 = str4.hashCode();
        }
        return i8 ^ i6;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("PersistedInstallationEntry{firebaseInstallationId=");
        c6.append(this.f3186b);
        c6.append(", registrationStatus=");
        c6.append(e.i(this.f3187c));
        c6.append(", authToken=");
        c6.append(this.f3188d);
        c6.append(", refreshToken=");
        c6.append(this.e);
        c6.append(", expiresInSecs=");
        c6.append(this.f3189f);
        c6.append(", tokenCreationEpochInSecs=");
        c6.append(this.f3190g);
        c6.append(", fisError=");
        return e.f(c6, this.f3191h, "}");
    }
}
