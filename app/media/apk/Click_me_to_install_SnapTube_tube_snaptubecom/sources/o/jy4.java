package o;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import o.b23;
import o.fi6;
import o.fp4;
import okio.ByteString;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes5.dex */
public final class jy4 extends fi6 {
    public static final b f = new b(null);
    public static final fp4 g;
    public static final fp4 h;
    public static final fp4 i;
    public static final fp4 j;
    public static final fp4 k;
    public static final byte[] l;
    public static final byte[] m;
    public static final byte[] n;
    public final ByteString a;
    public final fp4 b;
    public final List c;
    public final fp4 d;
    public long e;

    /* loaded from: classes5.dex */
    public static final class a {
        public final ByteString a;
        public fp4 b;
        public final List c;

        @JvmOverloads
        public a() {
            this(null, 1, null);
        }

        public final a a(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            d(c.c.b(str, str2));
            return this;
        }

        public final a b(String str, String str2, fi6 fi6Var) {
            cr3.f(str, "name");
            cr3.f(fi6Var, "body");
            d(c.c.c(str, str2, fi6Var));
            return this;
        }

        public final a c(b23 b23Var, fi6 fi6Var) {
            cr3.f(fi6Var, "body");
            d(c.c.a(b23Var, fi6Var));
            return this;
        }

        public final a d(c cVar) {
            cr3.f(cVar, "part");
            this.c.add(cVar);
            return this;
        }

        public final jy4 e() {
            if (!this.c.isEmpty()) {
                return new jy4(this.a, this.b, si8.V(this.c));
            }
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }

        public final a f(fp4 fp4Var) {
            cr3.f(fp4Var, "type");
            if (cr3.a(fp4Var.j(), "multipart")) {
                this.b = fp4Var;
                return this;
            }
            throw new IllegalArgumentException(cr3.o("multipart != ", fp4Var).toString());
        }

        public a(String str) {
            cr3.f(str, "boundary");
            this.a = ByteString.Companion.d(str);
            this.b = jy4.g;
            this.c = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ a(java.lang.String r1, int r2, o.nf1 r3) {
            /*
                r0 = this;
                r2 = r2 & 1
                if (r2 == 0) goto L11
                java.util.UUID r1 = java.util.UUID.randomUUID()
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = "randomUUID().toString()"
                o.cr3.e(r1, r2)
            L11:
                r0.<init>(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: o.jy4.a.<init>(java.lang.String, int, o.nf1):void");
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final void a(StringBuilder sb, String str) {
            cr3.f(sb, "<this>");
            cr3.f(str, "key");
            sb.append('\"');
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char charAt = str.charAt(i);
                if (charAt == '\n') {
                    sb.append("%0A");
                } else if (charAt == '\r') {
                    sb.append("%0D");
                } else if (charAt == '\"') {
                    sb.append("%22");
                } else {
                    sb.append(charAt);
                }
                i = i2;
            }
            sb.append('\"');
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class c {
        public static final a c = new a(null);
        public final b23 a;
        public final fi6 b;

        /* loaded from: classes5.dex */
        public static final class a {
            public a() {
            }

            public final c a(b23 b23Var, fi6 fi6Var) {
                String a;
                String a2;
                cr3.f(fi6Var, "body");
                if (b23Var == null) {
                    a = null;
                } else {
                    a = b23Var.a("Content-Type");
                }
                if (a == null) {
                    if (b23Var == null) {
                        a2 = null;
                    } else {
                        a2 = b23Var.a("Content-Length");
                    }
                    if (a2 == null) {
                        return new c(b23Var, fi6Var, null);
                    }
                    throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
                }
                throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
            }

            public final c b(String str, String str2) {
                cr3.f(str, "name");
                cr3.f(str2, "value");
                return c(str, null, fi6.a.n(fi6.Companion, str2, null, 1, null));
            }

            public final c c(String str, String str2, fi6 fi6Var) {
                cr3.f(str, "name");
                cr3.f(fi6Var, "body");
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                b bVar = jy4.f;
                bVar.a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    bVar.a(sb, str2);
                }
                String sb2 = sb.toString();
                cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
                return a(new b23.a().e("Content-Disposition", sb2).f(), fi6Var);
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        public /* synthetic */ c(b23 b23Var, fi6 fi6Var, nf1 nf1Var) {
            this(b23Var, fi6Var);
        }

        public final fi6 a() {
            return this.b;
        }

        public final b23 b() {
            return this.a;
        }

        public c(b23 b23Var, fi6 fi6Var) {
            this.a = b23Var;
            this.b = fi6Var;
        }
    }

    static {
        fp4.a aVar = fp4.e;
        g = aVar.a("multipart/mixed");
        h = aVar.a("multipart/alternative");
        i = aVar.a("multipart/digest");
        j = aVar.a("multipart/parallel");
        k = aVar.a(HttpConnection.MULTIPART_FORM_DATA);
        l = new byte[]{58, 32};
        m = new byte[]{13, 10};
        n = new byte[]{45, 45};
    }

    public jy4(ByteString byteString, fp4 fp4Var, List list) {
        cr3.f(byteString, "boundaryByteString");
        cr3.f(fp4Var, "type");
        cr3.f(list, "parts");
        this.a = byteString;
        this.b = fp4Var;
        this.c = list;
        fp4.a aVar = fp4.e;
        this.d = aVar.a(fp4Var + "; boundary=" + a());
        this.e = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long c(td0 td0Var, boolean z) {
        qd0 qd0Var;
        if (z) {
            td0Var = new qd0();
            qd0Var = td0Var;
        } else {
            qd0Var = 0;
        }
        int size = this.c.size();
        long j2 = 0;
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            c cVar = (c) this.c.get(i2);
            b23 b2 = cVar.b();
            fi6 a2 = cVar.a();
            cr3.c(td0Var);
            td0Var.write(n);
            td0Var.p0(this.a);
            td0Var.write(m);
            if (b2 != null) {
                int size2 = b2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    td0Var.writeUtf8(b2.b(i4)).write(l).writeUtf8(b2.g(i4)).write(m);
                }
            }
            fp4 contentType = a2.contentType();
            if (contentType != null) {
                td0Var.writeUtf8("Content-Type: ").writeUtf8(contentType.toString()).write(m);
            }
            long contentLength = a2.contentLength();
            if (contentLength != -1) {
                td0Var.writeUtf8("Content-Length: ").writeDecimalLong(contentLength).write(m);
            } else if (z) {
                cr3.c(qd0Var);
                qd0Var.a();
                return -1L;
            }
            byte[] bArr = m;
            td0Var.write(bArr);
            if (z) {
                j2 += contentLength;
            } else {
                a2.writeTo(td0Var);
            }
            td0Var.write(bArr);
            i2 = i3;
        }
        cr3.c(td0Var);
        byte[] bArr2 = n;
        td0Var.write(bArr2);
        td0Var.p0(this.a);
        td0Var.write(bArr2);
        td0Var.write(m);
        if (z) {
            cr3.c(qd0Var);
            long x = j2 + qd0Var.x();
            qd0Var.a();
            return x;
        }
        return j2;
    }

    public final String a() {
        return this.a.utf8();
    }

    public final List b() {
        return this.c;
    }

    @Override // o.fi6
    public long contentLength() {
        long j2 = this.e;
        if (j2 == -1) {
            long c2 = c(null, true);
            this.e = c2;
            return c2;
        }
        return j2;
    }

    @Override // o.fi6
    public fp4 contentType() {
        return this.d;
    }

    @Override // o.fi6
    public void writeTo(td0 td0Var) {
        cr3.f(td0Var, "sink");
        c(td0Var, false);
    }
}
