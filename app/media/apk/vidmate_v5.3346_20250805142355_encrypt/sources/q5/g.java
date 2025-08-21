package q5;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Arrays;
/* compiled from: ByteString.java */
/* loaded from: classes.dex */
public class g implements Serializable, Comparable<g> {

    /* renamed from: d  reason: collision with root package name */
    public static final char[] f4141d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final g e = l(new byte[0]);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f4142a;

    /* renamed from: b  reason: collision with root package name */
    public transient int f4143b;

    /* renamed from: c  reason: collision with root package name */
    public transient String f4144c;

    public g(byte[] bArr) {
        this.f4142a = bArr;
    }

    public static g g(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = i6 * 2;
                bArr[i6] = (byte) (h(str.charAt(i7 + 1)) + (h(str.charAt(i7)) << 4));
            }
            return l(bArr);
        }
        throw new IllegalArgumentException(k3.e.e("Unexpected hex string: ", str));
    }

    public static int h(char c6) {
        if (c6 >= '0' && c6 <= '9') {
            return c6 - '0';
        }
        char c7 = 'a';
        if (c6 < 'a' || c6 > 'f') {
            c7 = 'A';
            if (c6 < 'A' || c6 > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c6);
            }
        }
        return (c6 - c7) + 10;
    }

    public static g i(String str) {
        if (str != null) {
            g gVar = new g(str.getBytes(y.f4181a));
            gVar.f4144c = str;
            return gVar;
        }
        throw new IllegalArgumentException("s == null");
    }

    public static g l(byte... bArr) {
        if (bArr != null) {
            return new g((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(q5.g r10) {
        /*
            r9 = this;
            q5.g r10 = (q5.g) r10
            int r0 = r9.o()
            int r1 = r10.o()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = 0
        L10:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2b
            byte r7 = r9.j(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.j(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L25
            int r4 = r4 + 1
            goto L10
        L25:
            if (r7 >= r8) goto L29
        L27:
            r3 = -1
            goto L31
        L29:
            r3 = 1
            goto L31
        L2b:
            if (r0 != r1) goto L2e
            goto L31
        L2e:
            if (r0 >= r1) goto L29
            goto L27
        L31:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.g.compareTo(java.lang.Object):int");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            int o6 = gVar.o();
            byte[] bArr = this.f4142a;
            if (o6 == bArr.length && gVar.n(bArr, 0, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        byte[] bArr = this.f4142a;
        byte[] bArr2 = u1.a.f4476n;
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7 += 3) {
            int i8 = i6 + 1;
            bArr3[i6] = bArr2[(bArr[i7] & 255) >> 2];
            int i9 = i8 + 1;
            int i10 = i7 + 1;
            bArr3[i8] = bArr2[((bArr[i7] & 3) << 4) | ((bArr[i10] & 255) >> 4)];
            int i11 = i9 + 1;
            int i12 = i7 + 2;
            bArr3[i9] = bArr2[((bArr[i10] & 15) << 2) | ((bArr[i12] & 255) >> 6)];
            i6 = i11 + 1;
            bArr3[i11] = bArr2[bArr[i12] & 63];
        }
        int length2 = bArr.length % 3;
        if (length2 != 1) {
            if (length2 == 2) {
                int i13 = i6 + 1;
                bArr3[i6] = bArr2[(bArr[length] & 255) >> 2];
                int i14 = i13 + 1;
                int i15 = length + 1;
                bArr3[i13] = bArr2[((bArr[i15] & 255) >> 4) | ((bArr[length] & 3) << 4)];
                bArr3[i14] = bArr2[(bArr[i15] & 15) << 2];
                bArr3[i14 + 1] = 61;
            }
        } else {
            int i16 = i6 + 1;
            bArr3[i6] = bArr2[(bArr[length] & 255) >> 2];
            int i17 = i16 + 1;
            bArr3[i16] = bArr2[(bArr[length] & 3) << 4];
            bArr3[i17] = 61;
            bArr3[i17 + 1] = 61;
        }
        try {
            return new String(bArr3, "US-ASCII");
        } catch (UnsupportedEncodingException e6) {
            throw new AssertionError(e6);
        }
    }

    public int hashCode() {
        int i6 = this.f4143b;
        if (i6 == 0) {
            int hashCode = Arrays.hashCode(this.f4142a);
            this.f4143b = hashCode;
            return hashCode;
        }
        return i6;
    }

    public byte j(int i6) {
        return this.f4142a[i6];
    }

    public String k() {
        byte[] bArr = this.f4142a;
        char[] cArr = new char[bArr.length * 2];
        int i6 = 0;
        for (byte b6 : bArr) {
            int i7 = i6 + 1;
            char[] cArr2 = f4141d;
            cArr[i6] = cArr2[(b6 >> 4) & 15];
            i6 = i7 + 1;
            cArr[i7] = cArr2[b6 & 15];
        }
        return new String(cArr);
    }

    public boolean m(g gVar, int i6) {
        return gVar.n(this.f4142a, 0, 0, i6);
    }

    public boolean n(byte[] bArr, int i6, int i7, int i8) {
        boolean z5;
        if (i6 >= 0) {
            byte[] bArr2 = this.f4142a;
            if (i6 <= bArr2.length - i8 && i7 >= 0 && i7 <= bArr.length - i8) {
                Charset charset = y.f4181a;
                int i9 = 0;
                while (true) {
                    if (i9 < i8) {
                        if (bArr2[i9 + i6] != bArr[i9 + i7]) {
                            z5 = false;
                            break;
                        }
                        i9++;
                    } else {
                        z5 = true;
                        break;
                    }
                }
                if (z5) {
                    return true;
                }
            }
        }
        return false;
    }

    public int o() {
        return this.f4142a.length;
    }

    public g p() {
        byte[] bArr = this.f4142a;
        if (64 <= bArr.length) {
            if (64 == bArr.length) {
                return this;
            }
            byte[] bArr2 = new byte[64];
            System.arraycopy(bArr, 0, bArr2, 0, 64);
            return new g(bArr2);
        }
        StringBuilder c6 = c.b.c("endIndex > length(");
        c6.append(this.f4142a.length);
        c6.append(")");
        throw new IllegalArgumentException(c6.toString());
    }

    public g q() {
        int i6 = 0;
        while (true) {
            byte[] bArr = this.f4142a;
            if (i6 < bArr.length) {
                byte b6 = bArr[i6];
                if (b6 >= 65 && b6 <= 90) {
                    byte[] bArr2 = (byte[]) bArr.clone();
                    bArr2[i6] = (byte) (b6 + 32);
                    for (int i7 = i6 + 1; i7 < bArr2.length; i7++) {
                        byte b7 = bArr2[i7];
                        if (b7 >= 65 && b7 <= 90) {
                            bArr2[i7] = (byte) (b7 + 32);
                        }
                    }
                    return new g(bArr2);
                }
                i6++;
            } else {
                return this;
            }
        }
    }

    public String r() {
        String str = this.f4144c;
        if (str == null) {
            String str2 = new String(this.f4142a, y.f4181a);
            this.f4144c = str2;
            return str2;
        }
        return str;
    }

    public void s(d dVar) {
        byte[] bArr = this.f4142a;
        dVar.m3write(bArr, 0, bArr.length);
    }

    public String toString() {
        if (this.f4142a.length == 0) {
            return "[size=0]";
        }
        String r6 = r();
        int length = r6.length();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 < length) {
                if (i7 == 64) {
                    break;
                }
                int codePointAt = r6.codePointAt(i6);
                if ((!Character.isISOControl(codePointAt) || codePointAt == 10 || codePointAt == 13) && codePointAt != 65533) {
                    i7++;
                    i6 += Character.charCount(codePointAt);
                }
            } else {
                i6 = r6.length();
                break;
            }
        }
        i6 = -1;
        if (i6 == -1) {
            if (this.f4142a.length <= 64) {
                StringBuilder c6 = c.b.c("[hex=");
                c6.append(k());
                c6.append("]");
                return c6.toString();
            }
            StringBuilder c7 = c.b.c("[size=");
            c7.append(this.f4142a.length);
            c7.append(" hex=");
            c7.append(p().k());
            c7.append("…]");
            return c7.toString();
        }
        String replace = r6.substring(0, i6).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (i6 < r6.length()) {
            StringBuilder c8 = c.b.c("[size=");
            c8.append(this.f4142a.length);
            c8.append(" text=");
            c8.append(replace);
            c8.append("…]");
            return c8.toString();
        }
        return c.b.b("[text=", replace, "]");
    }
}
