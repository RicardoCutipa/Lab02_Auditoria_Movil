package g5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
/* compiled from: ConnectionSpec.java */
/* loaded from: classes.dex */
public final class h {
    public static final h e;

    /* renamed from: f  reason: collision with root package name */
    public static final h f1625f;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1626a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1627b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final String[] f1628c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final String[] f1629d;

    static {
        f fVar = f.f1606q;
        f fVar2 = f.f1607r;
        f fVar3 = f.f1608s;
        f fVar4 = f.f1609t;
        f fVar5 = f.f1610u;
        f fVar6 = f.f1600k;
        f fVar7 = f.f1602m;
        f fVar8 = f.f1601l;
        f fVar9 = f.f1603n;
        f fVar10 = f.f1605p;
        f fVar11 = f.f1604o;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11};
        f[] fVarArr2 = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11, f.f1598i, f.f1599j, f.f1596g, f.f1597h, f.e, f.f1595f, f.f1594d};
        a aVar = new a(true);
        aVar.a(fVarArr);
        f0 f0Var = f0.f1612b;
        f0 f0Var2 = f0.f1613c;
        aVar.c(f0Var, f0Var2);
        if (aVar.f1630a) {
            aVar.f1633d = true;
            new h(aVar);
            a aVar2 = new a(true);
            aVar2.a(fVarArr2);
            f0 f0Var3 = f0.e;
            aVar2.c(f0Var, f0Var2, f0.f1614d, f0Var3);
            if (aVar2.f1630a) {
                aVar2.f1633d = true;
                e = new h(aVar2);
                a aVar3 = new a(true);
                aVar3.a(fVarArr2);
                aVar3.c(f0Var3);
                if (aVar3.f1630a) {
                    aVar3.f1633d = true;
                    new h(aVar3);
                    f1625f = new h(new a(false));
                    return;
                }
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public h(a aVar) {
        this.f1626a = aVar.f1630a;
        this.f1628c = aVar.f1631b;
        this.f1629d = aVar.f1632c;
        this.f1627b = aVar.f1633d;
    }

    public final boolean a(SSLSocket sSLSocket) {
        if (!this.f1626a) {
            return false;
        }
        String[] strArr = this.f1629d;
        if (strArr != null && !h5.c.q(h5.c.f1860o, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f1628c;
        if (strArr2 != null && !h5.c.q(f.f1592b, strArr2, sSLSocket.getEnabledCipherSuites())) {
            return false;
        }
        return true;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        h hVar = (h) obj;
        boolean z5 = this.f1626a;
        if (z5 != hVar.f1626a) {
            return false;
        }
        if (z5 && (!Arrays.equals(this.f1628c, hVar.f1628c) || !Arrays.equals(this.f1629d, hVar.f1629d) || this.f1627b != hVar.f1627b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f1626a) {
            return ((((527 + Arrays.hashCode(this.f1628c)) * 31) + Arrays.hashCode(this.f1629d)) * 31) + (!this.f1627b ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        String str;
        List list;
        if (!this.f1626a) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.f1628c;
        List list2 = null;
        String str2 = "[all enabled]";
        if (strArr == null) {
            str = "[all enabled]";
        } else {
            if (strArr != null) {
                ArrayList arrayList = new ArrayList(strArr.length);
                for (String str3 : strArr) {
                    arrayList.add(f.a(str3));
                }
                list = Collections.unmodifiableList(arrayList);
            } else {
                list = null;
            }
            str = list.toString();
        }
        String[] strArr2 = this.f1629d;
        if (strArr2 != null) {
            if (strArr2 != null) {
                ArrayList arrayList2 = new ArrayList(strArr2.length);
                for (String str4 : strArr2) {
                    arrayList2.add(f0.f(str4));
                }
                list2 = Collections.unmodifiableList(arrayList2);
            }
            str2 = list2.toString();
        }
        return "ConnectionSpec(cipherSuites=" + str + ", tlsVersions=" + str2 + ", supportsTlsExtensions=" + this.f1627b + ")";
    }

    /* compiled from: ConnectionSpec.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1630a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public String[] f1631b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public String[] f1632c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f1633d;

        public a(boolean z5) {
            this.f1630a = z5;
        }

        public final void a(f... fVarArr) {
            if (this.f1630a) {
                String[] strArr = new String[fVarArr.length];
                for (int i6 = 0; i6 < fVarArr.length; i6++) {
                    strArr[i6] = fVarArr[i6].f1611a;
                }
                b(strArr);
                return;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public final void b(String... strArr) {
            if (this.f1630a) {
                if (strArr.length != 0) {
                    this.f1631b = (String[]) strArr.clone();
                    return;
                }
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public final void c(f0... f0VarArr) {
            if (this.f1630a) {
                String[] strArr = new String[f0VarArr.length];
                for (int i6 = 0; i6 < f0VarArr.length; i6++) {
                    strArr[i6] = f0VarArr[i6].f1617a;
                }
                d(strArr);
                return;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public final void d(String... strArr) {
            if (this.f1630a) {
                if (strArr.length != 0) {
                    this.f1632c = (String[]) strArr.clone();
                    return;
                }
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public a(h hVar) {
            this.f1630a = hVar.f1626a;
            this.f1631b = hVar.f1628c;
            this.f1632c = hVar.f1629d;
            this.f1633d = hVar.f1627b;
        }
    }
}
