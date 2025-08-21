package g5;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
/* compiled from: MultipartBody.java */
/* loaded from: classes.dex */
public final class t extends a0 {
    public static final s e = s.a("multipart/mixed");

    /* renamed from: f  reason: collision with root package name */
    public static final s f1681f;

    /* renamed from: g  reason: collision with root package name */
    public static final byte[] f1682g;

    /* renamed from: h  reason: collision with root package name */
    public static final byte[] f1683h;

    /* renamed from: i  reason: collision with root package name */
    public static final byte[] f1684i;

    /* renamed from: a  reason: collision with root package name */
    public final q5.g f1685a;

    /* renamed from: b  reason: collision with root package name */
    public final s f1686b;

    /* renamed from: c  reason: collision with root package name */
    public final List<b> f1687c;

    /* renamed from: d  reason: collision with root package name */
    public long f1688d = -1;

    /* compiled from: MultipartBody.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final q5.g f1689a;

        /* renamed from: b  reason: collision with root package name */
        public s f1690b;

        /* renamed from: c  reason: collision with root package name */
        public final ArrayList f1691c;

        public a() {
            String uuid = UUID.randomUUID().toString();
            this.f1690b = t.e;
            this.f1691c = new ArrayList();
            this.f1689a = q5.g.i(uuid);
        }
    }

    /* compiled from: MultipartBody.java */
    /* loaded from: classes.dex */
    public static final class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public final p f1692a;

        /* renamed from: b  reason: collision with root package name */
        public final a0 f1693b;

        public b(@Nullable p pVar, a0 a0Var) {
            this.f1692a = pVar;
            this.f1693b = a0Var;
        }

        public static b a(String str, @Nullable String str2, a0 a0Var) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                t.d(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    t.d(sb, str2);
                }
                String[] strArr = (String[]) new String[]{"Content-Disposition", sb.toString()}.clone();
                for (int i6 = 0; i6 < strArr.length; i6++) {
                    String str3 = strArr[i6];
                    if (str3 != null) {
                        strArr[i6] = str3.trim();
                    } else {
                        throw new IllegalArgumentException("Headers cannot be null");
                    }
                }
                for (int i7 = 0; i7 < strArr.length; i7 += 2) {
                    String str4 = strArr[i7];
                    String str5 = strArr[i7 + 1];
                    p.a(str4);
                    p.b(str5, str4);
                }
                p pVar = new p(strArr);
                if (pVar.c("Content-Type") == null) {
                    if (pVar.c("Content-Length") == null) {
                        return new b(pVar, a0Var);
                    }
                    throw new IllegalArgumentException("Unexpected header: Content-Length");
                }
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            throw new NullPointerException("name == null");
        }
    }

    static {
        s.a("multipart/alternative");
        s.a("multipart/digest");
        s.a("multipart/parallel");
        f1681f = s.a("multipart/form-data");
        f1682g = new byte[]{58, 32};
        f1683h = new byte[]{13, 10};
        f1684i = new byte[]{45, 45};
    }

    public t(q5.g gVar, s sVar, ArrayList arrayList) {
        this.f1685a = gVar;
        this.f1686b = s.a(sVar + "; boundary=" + gVar.r());
        this.f1687c = h5.c.m(arrayList);
    }

    public static void d(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            if (charAt != '\n') {
                if (charAt != '\r') {
                    if (charAt != '\"') {
                        sb.append(charAt);
                    } else {
                        sb.append("%22");
                    }
                } else {
                    sb.append("%0D");
                }
            } else {
                sb.append("%0A");
            }
        }
        sb.append('\"');
    }

    @Override // g5.a0
    public final long a() {
        long j6 = this.f1688d;
        if (j6 != -1) {
            return j6;
        }
        long e6 = e(null, true);
        this.f1688d = e6;
        return e6;
    }

    @Override // g5.a0
    public final s b() {
        return this.f1686b;
    }

    @Override // g5.a0
    public final void c(q5.e eVar) {
        e(eVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long e(@Nullable q5.e eVar, boolean z5) {
        q5.d dVar;
        if (z5) {
            eVar = new q5.d();
            dVar = eVar;
        } else {
            dVar = 0;
        }
        int size = this.f1687c.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = this.f1687c.get(i6);
            p pVar = bVar.f1692a;
            a0 a0Var = bVar.f1693b;
            eVar.write(f1684i);
            eVar.r(this.f1685a);
            eVar.write(f1683h);
            if (pVar != null) {
                int length = pVar.f1659a.length / 2;
                for (int i7 = 0; i7 < length; i7++) {
                    eVar.z(pVar.d(i7)).write(f1682g).z(pVar.f(i7)).write(f1683h);
                }
            }
            s b6 = a0Var.b();
            if (b6 != null) {
                eVar.z("Content-Type: ").z(b6.f1678a).write(f1683h);
            }
            long a6 = a0Var.a();
            if (a6 != -1) {
                eVar.z("Content-Length: ").A(a6).write(f1683h);
            } else if (z5) {
                dVar.m();
                return -1L;
            }
            byte[] bArr = f1683h;
            eVar.write(bArr);
            if (z5) {
                j6 += a6;
            } else {
                a0Var.c(eVar);
            }
            eVar.write(bArr);
        }
        byte[] bArr2 = f1684i;
        eVar.write(bArr2);
        eVar.r(this.f1685a);
        eVar.write(bArr2);
        eVar.write(f1683h);
        if (z5) {
            long j7 = j6 + dVar.f4140b;
            dVar.m();
            return j7;
        }
        return j6;
    }
}
