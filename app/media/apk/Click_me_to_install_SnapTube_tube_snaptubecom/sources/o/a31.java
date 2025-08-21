package o;

import org.mozilla.classfile.ClassFileWriter;
import org.mozilla.javascript.ObjToIntMap;
import org.mozilla.javascript.UintMap;
/* loaded from: classes5.dex */
public final class a31 {
    public ClassFileWriter a;
    public UintMap b = new UintMap();
    public ObjToIntMap c = new ObjToIntMap();
    public ObjToIntMap d = new ObjToIntMap();
    public ObjToIntMap e = new ObjToIntMap();
    public ObjToIntMap f = new ObjToIntMap();
    public ObjToIntMap g = new ObjToIntMap();
    public UintMap j = new UintMap();
    public UintMap k = new UintMap();
    public int i = 1;
    public byte[] l = new byte[256];
    public int h = 0;

    public a31(ClassFileWriter classFileWriter) {
        this.a = classFileWriter;
    }

    public short a(String str) {
        String str2;
        int i = this.f.get(str, -1);
        if (i == -1) {
            if (str.indexOf(46) > 0) {
                String m0 = ClassFileWriter.m0(str);
                int i2 = this.f.get(m0, -1);
                if (i2 != -1) {
                    this.f.put(str, i2);
                }
                str2 = m0;
                i = i2;
            } else {
                str2 = str;
            }
            if (i == -1) {
                short j = j(str2);
                k(3);
                byte[] bArr = this.l;
                int i3 = this.h;
                int i4 = i3 + 1;
                this.h = i4;
                bArr[i3] = 7;
                this.h = ClassFileWriter.x0(j, bArr, i4);
                i = this.i;
                this.i = i + 1;
                this.f.put(str2, i);
                if (!str.equals(str2)) {
                    this.f.put(str, i);
                }
            }
        }
        p(i, str);
        this.k.put(i, 7);
        return (short) i;
    }

    public int b(double d) {
        k(9);
        byte[] bArr = this.l;
        int i = this.h;
        this.h = i + 1;
        bArr[i] = 6;
        this.h = ClassFileWriter.z0(Double.doubleToLongBits(d), this.l, this.h);
        int i2 = this.i;
        this.i = i2 + 2;
        this.k.put(i2, 6);
        return i2;
    }

    public int c(int i) {
        k(5);
        byte[] bArr = this.l;
        int i2 = this.h;
        int i3 = i2 + 1;
        this.h = i3;
        bArr[i2] = 3;
        this.h = ClassFileWriter.y0(i, bArr, i3);
        this.k.put(this.i, 3);
        int i4 = this.i;
        this.i = i4 + 1;
        return (short) i4;
    }

    public int d(long j) {
        k(9);
        byte[] bArr = this.l;
        int i = this.h;
        int i2 = i + 1;
        this.h = i2;
        bArr[i] = 5;
        this.h = ClassFileWriter.z0(j, bArr, i2);
        int i3 = this.i;
        this.i = i3 + 2;
        this.k.put(i3, 5);
        return i3;
    }

    public int e(String str) {
        int j = j(str) & 65535;
        int i = this.b.getInt(j, -1);
        if (i == -1) {
            i = this.i;
            this.i = i + 1;
            k(3);
            byte[] bArr = this.l;
            int i2 = this.h;
            int i3 = i2 + 1;
            this.h = i3;
            bArr[i2] = 8;
            this.h = ClassFileWriter.x0(j, bArr, i3);
            this.b.put(j, i);
        }
        this.k.put(i, 8);
        return i;
    }

    public short f(String str, String str2, String str3) {
        bh2 bh2Var = new bh2(str, str2, str3);
        int i = this.d.get(bh2Var, -1);
        if (i == -1) {
            short i2 = i(str2, str3);
            short a = a(str);
            k(5);
            byte[] bArr = this.l;
            int i3 = this.h;
            int i4 = i3 + 1;
            this.h = i4;
            bArr[i3] = 9;
            int x0 = ClassFileWriter.x0(a, bArr, i4);
            this.h = x0;
            this.h = ClassFileWriter.x0(i2, this.l, x0);
            i = this.i;
            this.i = i + 1;
            this.d.put(bh2Var, i);
        }
        p(i, bh2Var);
        this.k.put(i, 9);
        return (short) i;
    }

    public short g(String str, String str2, String str3) {
        short i = i(str2, str3);
        short a = a(str);
        k(5);
        byte[] bArr = this.l;
        int i2 = this.h;
        int i3 = i2 + 1;
        this.h = i3;
        bArr[i2] = 11;
        int x0 = ClassFileWriter.x0(a, bArr, i3);
        this.h = x0;
        this.h = ClassFileWriter.x0(i, this.l, x0);
        p(this.i, new bh2(str, str2, str3));
        this.k.put(this.i, 11);
        int i4 = this.i;
        this.i = i4 + 1;
        return (short) i4;
    }

    public short h(String str, String str2, String str3) {
        bh2 bh2Var = new bh2(str, str2, str3);
        int i = this.e.get(bh2Var, -1);
        if (i == -1) {
            short i2 = i(str2, str3);
            short a = a(str);
            k(5);
            byte[] bArr = this.l;
            int i3 = this.h;
            int i4 = i3 + 1;
            this.h = i4;
            bArr[i3] = 10;
            int x0 = ClassFileWriter.x0(a, bArr, i4);
            this.h = x0;
            this.h = ClassFileWriter.x0(i2, this.l, x0);
            i = this.i;
            this.i = i + 1;
            this.e.put(bh2Var, i);
        }
        p(i, bh2Var);
        this.k.put(i, 10);
        return (short) i;
    }

    public final short i(String str, String str2) {
        short j = j(str);
        short j2 = j(str2);
        k(5);
        byte[] bArr = this.l;
        int i = this.h;
        int i2 = i + 1;
        this.h = i2;
        bArr[i] = 12;
        int x0 = ClassFileWriter.x0(j, bArr, i2);
        this.h = x0;
        this.h = ClassFileWriter.x0(j2, this.l, x0);
        this.k.put(this.i, 12);
        int i3 = this.i;
        this.i = i3 + 1;
        return (short) i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public short j(java.lang.String r14) {
        /*
            r13 = this;
            org.mozilla.javascript.ObjToIntMap r0 = r13.c
            r1 = -1
            int r0 = r0.get(r14, r1)
            r2 = 1
            if (r0 != r1) goto Lad
            int r1 = r14.length()
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r1 <= r3) goto L16
        L13:
            r6 = 1
            goto La2
        L16:
            int r4 = r1 * 3
            int r4 = r4 + 3
            r13.k(r4)
            int r4 = r13.h
            byte[] r5 = r13.l
            r5[r4] = r2
            int r4 = r4 + 3
            org.mozilla.classfile.ClassFileWriter r5 = r13.a
            char[] r5 = r5.i0(r1)
            r6 = 0
            r14.getChars(r6, r1, r5, r6)
            r7 = 0
        L30:
            if (r7 == r1) goto L7e
            char r8 = r5[r7]
            if (r8 == 0) goto L43
            r9 = 127(0x7f, float:1.78E-43)
            if (r8 > r9) goto L43
            byte[] r9 = r13.l
            int r10 = r4 + 1
            byte r8 = (byte) r8
            r9[r4] = r8
            r4 = r10
            goto L7b
        L43:
            r9 = 2047(0x7ff, float:2.868E-42)
            if (r8 <= r9) goto L67
            byte[] r9 = r13.l
            int r10 = r4 + 1
            int r11 = r8 >> 12
            r11 = r11 | 224(0xe0, float:3.14E-43)
            byte r11 = (byte) r11
            r9[r4] = r11
            int r11 = r4 + 2
            int r12 = r8 >> 6
            r12 = r12 & 63
            r12 = r12 | 128(0x80, float:1.794E-43)
            byte r12 = (byte) r12
            r9[r10] = r12
            int r4 = r4 + 3
            r8 = r8 & 63
            r8 = r8 | 128(0x80, float:1.794E-43)
            byte r8 = (byte) r8
            r9[r11] = r8
            goto L7b
        L67:
            byte[] r9 = r13.l
            int r10 = r4 + 1
            int r11 = r8 >> 6
            r11 = r11 | 192(0xc0, float:2.69E-43)
            byte r11 = (byte) r11
            r9[r4] = r11
            int r4 = r4 + 2
            r8 = r8 & 63
            r8 = r8 | 128(0x80, float:1.794E-43)
            byte r8 = (byte) r8
            r9[r10] = r8
        L7b:
            int r7 = r7 + 1
            goto L30
        L7e:
            int r1 = r13.h
            int r5 = r1 + 3
            int r5 = r4 - r5
            if (r5 <= r3) goto L87
            goto L13
        L87:
            byte[] r0 = r13.l
            int r3 = r1 + 1
            int r7 = r5 >>> 8
            byte r7 = (byte) r7
            r0[r3] = r7
            int r1 = r1 + 2
            byte r3 = (byte) r5
            r0[r1] = r3
            r13.h = r4
            int r0 = r13.i
            int r1 = r0 + 1
            r13.i = r1
            org.mozilla.javascript.ObjToIntMap r1 = r13.c
            r1.put(r14, r0)
        La2:
            if (r6 != 0) goto La5
            goto Lad
        La5:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Too big string"
            r14.<init>(r0)
            throw r14
        Lad:
            r13.p(r0, r14)
            org.mozilla.javascript.UintMap r14 = r13.k
            r14.put(r0, r2)
            short r14 = (short) r0
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: o.a31.j(java.lang.String):short");
    }

    public final void k(int i) {
        int i2 = this.h;
        int i3 = i2 + i;
        byte[] bArr = this.l;
        if (i3 > bArr.length) {
            int length = bArr.length * 2;
            if (i2 + i > length) {
                length = i2 + i;
            }
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            this.l = bArr2;
        }
    }

    public Object l(int i) {
        return this.j.getObject(i);
    }

    public byte m(int i) {
        return (byte) this.k.getInt(i, 0);
    }

    public int n(String str, int i, int i2) {
        int i3 = 65535;
        if ((i2 - i) * 3 <= 65535) {
            return i2;
        }
        while (i != i2) {
            char charAt = str.charAt(i);
            if (charAt != 0 && charAt <= 127) {
                i3--;
            } else if (charAt < 2047) {
                i3 -= 2;
            } else {
                i3 -= 3;
            }
            if (i3 < 0) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public int o() {
        return this.h + 2;
    }

    public void p(int i, Object obj) {
        this.j.put(i, obj);
    }

    public int q(byte[] bArr, int i) {
        int x0 = ClassFileWriter.x0((short) this.i, bArr, i);
        System.arraycopy(this.l, 0, bArr, x0, this.h);
        return x0 + this.h;
    }
}
