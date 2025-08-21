package n1;

import java.nio.charset.Charset;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public class r2 extends o2 {

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f3020d;

    public r2(byte[] bArr) {
        bArr.getClass();
        this.f3020d = bArr;
    }

    @Override // n1.o2
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o2) || n() != ((o2) obj).n()) {
            return false;
        }
        if (n() == 0) {
            return true;
        }
        if (obj instanceof r2) {
            r2 r2Var = (r2) obj;
            int i6 = this.f2980a;
            int i7 = r2Var.f2980a;
            if (i6 != 0 && i7 != 0 && i6 != i7) {
                return false;
            }
            int n6 = n();
            if (n6 <= r2Var.n()) {
                if (n6 <= r2Var.n()) {
                    byte[] bArr = this.f3020d;
                    byte[] bArr2 = r2Var.f3020d;
                    int r6 = r() + n6;
                    int r7 = r();
                    int r8 = r2Var.r();
                    while (r7 < r6) {
                        if (bArr[r7] != bArr2[r8]) {
                            return false;
                        }
                        r7++;
                        r8++;
                    }
                    return true;
                }
                int n7 = r2Var.n();
                StringBuilder sb = new StringBuilder(59);
                sb.append("Ran off end of other: 0, ");
                sb.append(n6);
                sb.append(", ");
                sb.append(n7);
                throw new IllegalArgumentException(sb.toString());
            }
            int n8 = n();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(n6);
            sb2.append(n8);
            throw new IllegalArgumentException(sb2.toString());
        }
        return obj.equals(this);
    }

    @Override // n1.o2
    public byte h(int i6) {
        return this.f3020d[i6];
    }

    @Override // n1.o2
    public final int i(int i6, int i7) {
        byte[] bArr = this.f3020d;
        int r6 = r();
        Charset charset = l3.f2928a;
        for (int i8 = r6; i8 < r6 + i7; i8++) {
            i6 = (i6 * 31) + bArr[i8];
        }
        return i6;
    }

    @Override // n1.o2
    public final String j(Charset charset) {
        return new String(this.f3020d, r(), n(), charset);
    }

    @Override // n1.o2
    public final r2 k() {
        int p2 = o2.p(0, 47, n());
        if (p2 == 0) {
            return o2.f2978b;
        }
        return new p2(this.f3020d, r(), p2);
    }

    @Override // n1.o2
    public final void m(a2.a aVar) {
        aVar.v(this.f3020d, r(), n());
    }

    @Override // n1.o2
    public int n() {
        return this.f3020d.length;
    }

    @Override // n1.o2
    public byte o(int i6) {
        return this.f3020d[i6];
    }

    @Override // n1.o2
    public final boolean q() {
        int r6 = r();
        return w5.b(this.f3020d, r6, n() + r6);
    }

    public int r() {
        return 0;
    }
}
