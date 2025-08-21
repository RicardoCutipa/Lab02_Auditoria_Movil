package q5;

import java.nio.charset.Charset;
import java.util.Arrays;
/* compiled from: SegmentedByteString.java */
/* loaded from: classes.dex */
public final class u extends g {

    /* renamed from: f  reason: collision with root package name */
    public final transient byte[][] f4175f;

    /* renamed from: g  reason: collision with root package name */
    public final transient int[] f4176g;

    public u(d dVar, int i6) {
        super(null);
        y.a(dVar.f4140b, 0L, i6);
        s sVar = dVar.f4139a;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            int i10 = sVar.f4169c;
            int i11 = sVar.f4168b;
            if (i10 != i11) {
                i8 += i10 - i11;
                i9++;
                sVar = sVar.f4171f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.f4175f = new byte[i9];
        this.f4176g = new int[i9 * 2];
        s sVar2 = dVar.f4139a;
        int i12 = 0;
        while (i7 < i6) {
            byte[][] bArr = this.f4175f;
            bArr[i12] = sVar2.f4167a;
            int i13 = sVar2.f4169c;
            int i14 = sVar2.f4168b;
            int i15 = (i13 - i14) + i7;
            if (i15 > i6) {
                i7 = i6;
            } else {
                i7 = i15;
            }
            int[] iArr = this.f4176g;
            iArr[i12] = i7;
            iArr[bArr.length + i12] = i14;
            sVar2.f4170d = true;
            i12++;
            sVar2 = sVar2.f4171f;
        }
    }

    @Override // q5.g
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (gVar.o() == o() && m(gVar, o())) {
                return true;
            }
        }
        return false;
    }

    @Override // q5.g
    public final String f() {
        return u().f();
    }

    @Override // q5.g
    public final int hashCode() {
        int i6 = this.f4143b;
        if (i6 != 0) {
            return i6;
        }
        int length = this.f4175f.length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 1;
        while (i7 < length) {
            byte[] bArr = this.f4175f[i7];
            int[] iArr = this.f4176g;
            int i10 = iArr[length + i7];
            int i11 = iArr[i7];
            int i12 = (i11 - i8) + i10;
            while (i10 < i12) {
                i9 = (i9 * 31) + bArr[i10];
                i10++;
            }
            i7++;
            i8 = i11;
        }
        this.f4143b = i9;
        return i9;
    }

    @Override // q5.g
    public final byte j(int i6) {
        int i7;
        y.a(this.f4176g[this.f4175f.length - 1], i6, 1L);
        int t6 = t(i6);
        if (t6 == 0) {
            i7 = 0;
        } else {
            i7 = this.f4176g[t6 - 1];
        }
        int[] iArr = this.f4176g;
        byte[][] bArr = this.f4175f;
        return bArr[t6][(i6 - i7) + iArr[bArr.length + t6]];
    }

    @Override // q5.g
    public final String k() {
        return u().k();
    }

    @Override // q5.g
    public final boolean m(g gVar, int i6) {
        int i7;
        if (o() - i6 < 0) {
            return false;
        }
        int t6 = t(0);
        int i8 = 0;
        int i9 = 0;
        while (i6 > 0) {
            if (t6 == 0) {
                i7 = 0;
            } else {
                i7 = this.f4176g[t6 - 1];
            }
            int min = Math.min(i6, ((this.f4176g[t6] - i7) + i7) - i8);
            int[] iArr = this.f4176g;
            byte[][] bArr = this.f4175f;
            if (!gVar.n(bArr[t6], i9, (i8 - i7) + iArr[bArr.length + t6], min)) {
                return false;
            }
            i8 += min;
            i9 += min;
            i6 -= min;
            t6++;
        }
        return true;
    }

    @Override // q5.g
    public final boolean n(byte[] bArr, int i6, int i7, int i8) {
        int i9;
        if (i6 < 0 || i6 > o() - i8 || i7 < 0 || i7 > bArr.length - i8) {
            return false;
        }
        int t6 = t(i6);
        while (true) {
            boolean z5 = true;
            if (i8 <= 0) {
                return true;
            }
            if (t6 == 0) {
                i9 = 0;
            } else {
                i9 = this.f4176g[t6 - 1];
            }
            int min = Math.min(i8, ((this.f4176g[t6] - i9) + i9) - i6);
            int[] iArr = this.f4176g;
            byte[][] bArr2 = this.f4175f;
            int i10 = (i6 - i9) + iArr[bArr2.length + t6];
            byte[] bArr3 = bArr2[t6];
            Charset charset = y.f4181a;
            int i11 = 0;
            while (true) {
                if (i11 >= min) {
                    break;
                } else if (bArr3[i11 + i10] != bArr[i11 + i7]) {
                    z5 = false;
                    break;
                } else {
                    i11++;
                }
            }
            if (!z5) {
                return false;
            }
            i6 += min;
            i7 += min;
            i8 -= min;
            t6++;
        }
    }

    @Override // q5.g
    public final int o() {
        return this.f4176g[this.f4175f.length - 1];
    }

    @Override // q5.g
    public final g p() {
        return u().p();
    }

    @Override // q5.g
    public final g q() {
        return u().q();
    }

    @Override // q5.g
    public final String r() {
        return u().r();
    }

    @Override // q5.g
    public final void s(d dVar) {
        int length = this.f4175f.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int[] iArr = this.f4176g;
            int i8 = iArr[length + i6];
            int i9 = iArr[i6];
            s sVar = new s(this.f4175f[i6], i8, (i8 + i9) - i7);
            s sVar2 = dVar.f4139a;
            if (sVar2 == null) {
                sVar.f4172g = sVar;
                sVar.f4171f = sVar;
                dVar.f4139a = sVar;
            } else {
                sVar2.f4172g.b(sVar);
            }
            i6++;
            i7 = i9;
        }
        dVar.f4140b += i7;
    }

    public final int t(int i6) {
        int binarySearch = Arrays.binarySearch(this.f4176g, 0, this.f4175f.length, i6 + 1);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        return binarySearch;
    }

    @Override // q5.g
    public final String toString() {
        return u().toString();
    }

    public final g u() {
        int[] iArr = this.f4176g;
        byte[][] bArr = this.f4175f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int[] iArr2 = this.f4176g;
            int i8 = iArr2[length + i6];
            int i9 = iArr2[i6];
            System.arraycopy(this.f4175f[i6], i8, bArr2, i7, i9 - i7);
            i6++;
            i7 = i9;
        }
        return new g(bArr2);
    }
}
