package org.mozilla.classfile;

import androidx.core.view.ViewCompat;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import o.a31;
import o.bh2;
import o.dp0;
import o.ep0;
import o.j58;
import o.la8;
import o.z52;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.UintMap;
/* loaded from: classes5.dex */
public class ClassFileWriter {
    public static final int E;
    public static final int F;
    public static final boolean G;
    public ObjArray A;
    public ObjArray B;
    public String d;
    public z52[] e;
    public int f;
    public int[] g;
    public int h;
    public int j;
    public a31 k;
    public ep0 l;
    public short m;
    public short n;

    /* renamed from: o  reason: collision with root package name */
    public short f705o;
    public short s;
    public short t;
    public short u;
    public short v;
    public int[] w;
    public int x;
    public long[] y;
    public int z;
    public int[] a = null;
    public int b = 0;
    public UintMap c = null;
    public byte[] i = new byte[256];
    public ObjArray p = new ObjArray();
    public ObjArray q = new ObjArray();
    public ObjArray r = new ObjArray();
    public int C = 0;
    public char[] D = new char[64];

    /* loaded from: classes5.dex */
    public static class ClassFileFormatException extends RuntimeException {
        private static final long serialVersionUID = 1263998431033790599L;

        public ClassFileFormatException(String str) {
            super(str);
        }
    }

    /* loaded from: classes5.dex */
    public final class a {
        public org.mozilla.classfile.a[] g = null;
        public int[] c = null;
        public int[] a = null;
        public org.mozilla.classfile.a[] e = null;
        public byte[] h = null;
        public int b = 0;
        public int d = 0;
        public int f = 0;
        public int i = 0;
        public boolean j = false;

        public a() {
        }

        public final void A(long j) {
            z((int) (j & 16777215));
            long j2 = j >>> 32;
            if (j2 != 0) {
                z((int) (j2 & 16777215));
            }
        }

        public final void B(int i, int i2) {
            int i3 = this.b;
            if (i >= i3) {
                int i4 = i + 1;
                int[] iArr = new int[i4];
                System.arraycopy(this.a, 0, iArr, 0, i3);
                this.a = iArr;
                this.b = i4;
            }
            this.a[i] = i2;
        }

        public final void C() {
            int[] e0 = ClassFileWriter.this.e0();
            int i = 0;
            this.g[0].i(e0, e0.length, new int[0], 0, ClassFileWriter.this.k);
            this.e = new org.mozilla.classfile.a[]{this.g[0]};
            this.f = 1;
            j();
            while (true) {
                org.mozilla.classfile.a[] aVarArr = this.g;
                if (i < aVarArr.length) {
                    org.mozilla.classfile.a aVar = aVarArr[i];
                    if (!aVar.h()) {
                        w(aVar);
                    }
                    i++;
                } else {
                    j();
                    return;
                }
            }
        }

        public int D(byte[] bArr, int i) {
            int x0 = ClassFileWriter.x0(this.g.length - 1, bArr, ClassFileWriter.y0(this.i + 2, bArr, i));
            System.arraycopy(this.h, 0, bArr, x0, this.i);
            return x0 + this.i;
        }

        public final void E(int[] iArr, int i, int i2) {
            int length = iArr.length - i;
            byte[] bArr = this.h;
            int i3 = this.i;
            int i4 = i3 + 1;
            this.i = i4;
            bArr[i3] = (byte) (i + 251);
            this.i = ClassFileWriter.x0(i2, bArr, i4);
            this.i = L(iArr, length);
        }

        public final void F(int i, int i2) {
            byte[] bArr = this.h;
            int i3 = this.i;
            int i4 = i3 + 1;
            this.i = i4;
            bArr[i3] = (byte) (251 - i);
            this.i = ClassFileWriter.x0(i2, bArr, i4);
        }

        public final void G(int[] iArr, int[] iArr2, int i) {
            byte[] bArr = this.h;
            int i2 = this.i;
            int i3 = i2 + 1;
            this.i = i3;
            bArr[i2] = -1;
            int x0 = ClassFileWriter.x0(i, bArr, i3);
            this.i = x0;
            this.i = ClassFileWriter.x0(iArr.length, this.h, x0);
            int K = K(iArr);
            this.i = K;
            this.i = ClassFileWriter.x0(iArr2.length, this.h, K);
            this.i = K(iArr2);
        }

        public final void H(int i) {
            if (i <= 63) {
                byte[] bArr = this.h;
                int i2 = this.i;
                this.i = i2 + 1;
                bArr[i2] = (byte) i;
                return;
            }
            byte[] bArr2 = this.h;
            int i3 = this.i;
            int i4 = i3 + 1;
            this.i = i4;
            bArr2[i3] = -5;
            this.i = ClassFileWriter.x0(i, bArr2, i4);
        }

        public final void I(int[] iArr, int i) {
            if (i <= 63) {
                byte[] bArr = this.h;
                int i2 = this.i;
                this.i = i2 + 1;
                bArr[i2] = (byte) (i + 64);
            } else {
                byte[] bArr2 = this.h;
                int i3 = this.i;
                int i4 = i3 + 1;
                this.i = i4;
                bArr2[i3] = -9;
                this.i = ClassFileWriter.x0(i, bArr2, i4);
            }
            J(iArr[0]);
        }

        public final int J(int i) {
            int i2 = i & 255;
            byte[] bArr = this.h;
            int i3 = this.i;
            int i4 = i3 + 1;
            this.i = i4;
            bArr[i3] = (byte) i2;
            if (i2 == 7 || i2 == 8) {
                this.i = ClassFileWriter.x0(i >>> 8, bArr, i4);
            }
            return this.i;
        }

        public final int K(int[] iArr) {
            return L(iArr, 0);
        }

        public final int L(int[] iArr, int i) {
            while (i < iArr.length) {
                this.i = J(iArr[i]);
                i++;
            }
            return this.i;
        }

        public final void a(org.mozilla.classfile.a aVar) {
            if (!aVar.g()) {
                aVar.k(true);
                aVar.l(true);
                int i = this.f;
                org.mozilla.classfile.a[] aVarArr = this.e;
                if (i == aVarArr.length) {
                    org.mozilla.classfile.a[] aVarArr2 = new org.mozilla.classfile.a[i * 2];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, i);
                    this.e = aVarArr2;
                }
                org.mozilla.classfile.a[] aVarArr3 = this.e;
                int i2 = this.f;
                this.f = i2 + 1;
                aVarArr3[i2] = aVar;
            }
        }

        public final void b() {
            this.d = 0;
        }

        public final void c() {
            int length;
            int[] f = this.g[0].f();
            int i = -1;
            int i2 = 1;
            while (true) {
                org.mozilla.classfile.a[] aVarArr = this.g;
                if (i2 < aVarArr.length) {
                    org.mozilla.classfile.a aVar = aVarArr[i2];
                    int[] f2 = aVar.f();
                    int[] d = aVar.d();
                    int e = (aVar.e() - i) - 1;
                    if (d.length == 0) {
                        if (f.length > f2.length) {
                            length = f2.length;
                        } else {
                            length = f.length;
                        }
                        int abs = Math.abs(f.length - f2.length);
                        int i3 = 0;
                        while (i3 < length && f[i3] == f2[i3]) {
                            i3++;
                        }
                        if (i3 == f2.length && abs == 0) {
                            H(e);
                        } else if (i3 == f2.length && abs <= 3) {
                            F(abs, e);
                        } else if (i3 == f.length && abs <= 3) {
                            E(f2, abs, e);
                        } else {
                            G(f2, d, e);
                        }
                    } else if (d.length == 1) {
                        if (Arrays.equals(f, f2)) {
                            I(d, e);
                        } else {
                            G(f2, d, e);
                        }
                    } else {
                        G(f2, d, e);
                    }
                    i = aVar.e();
                    i2++;
                    f = f2;
                } else {
                    return;
                }
            }
        }

        public int d() {
            this.h = new byte[r()];
            c();
            return this.i + 2;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public final int e(int i) {
            int i2;
            int p;
            int x;
            int h;
            int i3 = ClassFileWriter.this.i[i] & 255;
            int i4 = 2;
            int i5 = 1;
            switch (i3) {
                case 0:
                case 132:
                case Token.LAST_TOKEN /* 167 */:
                case 200:
                    i2 = 0;
                    break;
                case 1:
                    z(5);
                    i2 = 0;
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 16:
                case 17:
                case 21:
                case 26:
                case 27:
                case 28:
                case 29:
                    z(1);
                    i2 = 0;
                    break;
                case 9:
                case 10:
                case 22:
                case 30:
                case 31:
                case 32:
                case 33:
                    z(4);
                    i2 = 0;
                    break;
                case 11:
                case 12:
                case 13:
                case 23:
                case 34:
                case 35:
                case 36:
                case 37:
                    z(2);
                    i2 = 0;
                    break;
                case 14:
                case 15:
                case 24:
                case 38:
                case 39:
                case 40:
                case 41:
                    z(3);
                    i2 = 0;
                    break;
                case 18:
                case 19:
                case 20:
                    if (i3 == 18) {
                        p = o(i + 1);
                    } else {
                        p = p(i + 1, 2);
                    }
                    byte m = ClassFileWriter.this.k.m(p);
                    if (m != 3) {
                        if (m != 4) {
                            if (m != 5) {
                                if (m != 6) {
                                    if (m == 8) {
                                        z(la8.b("java/lang/String", ClassFileWriter.this.k));
                                    } else {
                                        throw new IllegalArgumentException("bad const type " + ((int) m));
                                    }
                                } else {
                                    z(3);
                                }
                            } else {
                                z(4);
                            }
                        } else {
                            z(2);
                        }
                    } else {
                        z(1);
                    }
                    i2 = 0;
                    break;
                case 25:
                    int i6 = i + 1;
                    if (!this.j) {
                        i4 = 1;
                    }
                    f(p(i6, i4));
                    i2 = 0;
                    break;
                case 42:
                case 43:
                case 44:
                case 45:
                    f(i3 - 42);
                    i2 = 0;
                    break;
                case 46:
                case 51:
                case 52:
                case 53:
                case 96:
                case 100:
                case 104:
                case 108:
                case 112:
                case 120:
                case 122:
                case 124:
                case 126:
                case 128:
                case 130:
                case Token.XMLATTR /* 148 */:
                case Token.XMLEND /* 149 */:
                case 150:
                case Token.TO_DOUBLE /* 151 */:
                case Token.GET /* 152 */:
                    x();
                    x();
                    z(1);
                    i2 = 0;
                    break;
                case 47:
                case 97:
                case 101:
                case 105:
                case 109:
                case 113:
                case 121:
                case 123:
                case 125:
                case 127:
                case 129:
                case 131:
                    x();
                    x();
                    z(4);
                    i2 = 0;
                    break;
                case 48:
                case 98:
                case 102:
                case 106:
                case 110:
                case 114:
                    x();
                    x();
                    z(2);
                    i2 = 0;
                    break;
                case 49:
                case 99:
                case 103:
                case 107:
                case 111:
                case 115:
                    x();
                    x();
                    z(3);
                    i2 = 0;
                    break;
                case 50:
                    x();
                    String str = (String) ClassFileWriter.this.k.l(x() >>> 8);
                    if (str.charAt(0) == '[') {
                        z(la8.a(ClassFileWriter.this.k.a(ClassFileWriter.f0(str.substring(1)))));
                        i2 = 0;
                        break;
                    } else {
                        throw new IllegalStateException("bad array type");
                    }
                case 54:
                    int i7 = i + 1;
                    if (!this.j) {
                        i4 = 1;
                    }
                    i(p(i7, i4), 1);
                    i2 = 0;
                    break;
                case 55:
                    int i8 = i + 1;
                    if (!this.j) {
                        i4 = 1;
                    }
                    i(p(i8, i4), 4);
                    i2 = 0;
                    break;
                case 56:
                    int i9 = i + 1;
                    if (this.j) {
                        i5 = 2;
                    }
                    i(p(i9, i5), 2);
                    i2 = 0;
                    break;
                case 57:
                    int i10 = i + 1;
                    if (!this.j) {
                        i4 = 1;
                    }
                    i(p(i10, i4), 3);
                    i2 = 0;
                    break;
                case 58:
                    int i11 = i + 1;
                    if (!this.j) {
                        i4 = 1;
                    }
                    g(p(i11, i4));
                    i2 = 0;
                    break;
                case 59:
                case 60:
                case 61:
                case 62:
                    i(i3 - 59, 1);
                    i2 = 0;
                    break;
                case 63:
                case 64:
                case 65:
                case 66:
                    i(i3 - 63, 4);
                    i2 = 0;
                    break;
                case 67:
                case 68:
                case 69:
                case 70:
                    i(i3 - 67, 2);
                    i2 = 0;
                    break;
                case 71:
                case 72:
                case 73:
                case 74:
                    i(i3 - 71, 3);
                    i2 = 0;
                    break;
                case 75:
                case 76:
                case 77:
                case 78:
                    g(i3 - 75);
                    i2 = 0;
                    break;
                case 79:
                case 80:
                case 81:
                case 82:
                case 83:
                case 84:
                case 85:
                case 86:
                    x();
                    x();
                    x();
                    i2 = 0;
                    break;
                case 87:
                case Token.SET /* 153 */:
                case Token.LET /* 154 */:
                case Token.CONST /* 155 */:
                case Token.SETCONST /* 156 */:
                case Token.SETCONSTVAR /* 157 */:
                case Token.ARRAYCOMP /* 158 */:
                case 179:
                case 194:
                case 195:
                case 198:
                case ExtractException.ERR_LOGIN_REQUIRED_UPPER /* 199 */:
                    x();
                    i2 = 0;
                    break;
                case 88:
                    y();
                    i2 = 0;
                    break;
                case 89:
                    int x2 = x();
                    z(x2);
                    z(x2);
                    i2 = 0;
                    break;
                case 90:
                    int x3 = x();
                    int x4 = x();
                    z(x3);
                    z(x4);
                    z(x3);
                    i2 = 0;
                    break;
                case 91:
                    int x5 = x();
                    long y = y();
                    z(x5);
                    A(y);
                    z(x5);
                    i2 = 0;
                    break;
                case 92:
                    long y2 = y();
                    A(y2);
                    A(y2);
                    i2 = 0;
                    break;
                case 93:
                    long y3 = y();
                    int x6 = x();
                    A(y3);
                    z(x6);
                    A(y3);
                    i2 = 0;
                    break;
                case 94:
                    long y4 = y();
                    long y5 = y();
                    A(y4);
                    A(y5);
                    A(y4);
                    i2 = 0;
                    break;
                case 95:
                    int x7 = x();
                    int x8 = x();
                    z(x7);
                    z(x8);
                    i2 = 0;
                    break;
                case 116:
                case 136:
                case Token.USE_STACK /* 139 */:
                case Token.LOCAL_BLOCK /* 142 */:
                case Token.COLONCOLON /* 145 */:
                case Token.XML /* 146 */:
                case Token.DOTQUERY /* 147 */:
                case 190:
                case 193:
                    x();
                    z(1);
                    i2 = 0;
                    break;
                case 117:
                case 133:
                case 140:
                case Token.SET_REF_OP /* 143 */:
                    x();
                    z(4);
                    i2 = 0;
                    break;
                case 118:
                case 134:
                case 137:
                case Token.DOTDOT /* 144 */:
                    x();
                    z(2);
                    i2 = 0;
                    break;
                case 119:
                case 135:
                case 138:
                case Token.SETELEM_OP /* 141 */:
                    x();
                    z(3);
                    i2 = 0;
                    break;
                case Token.LETEXPR /* 159 */:
                case 160:
                case Token.DEBUGGER /* 161 */:
                case Token.COMMENT /* 162 */:
                case Token.GENEXPR /* 163 */:
                case Token.METHOD /* 164 */:
                case Token.ARROW /* 165 */:
                case Token.YIELD_STAR /* 166 */:
                case 181:
                    x();
                    x();
                    i2 = 0;
                    break;
                case 168:
                case 169:
                case 171:
                case 197:
                default:
                    throw new IllegalArgumentException("bad opcode: " + i3);
                case Context.VERSION_1_7 /* 170 */:
                    int i12 = i + 1 + ((~i) & 3);
                    i2 = ((((p(i12 + 8, 4) - p(i12 + 4, 4)) + 4) * 4) + i12) - i;
                    x();
                    break;
                case 172:
                case 173:
                case 174:
                case 175:
                case 176:
                case 177:
                    b();
                    i2 = 0;
                    break;
                case 178:
                    z(la8.d(ClassFileWriter.f0(((bh2) ClassFileWriter.this.k.l(p(i + 1, 2))).b()), ClassFileWriter.this.k));
                    i2 = 0;
                    break;
                case Context.VERSION_1_8 /* 180 */:
                    x();
                    z(la8.d(ClassFileWriter.f0(((bh2) ClassFileWriter.this.k.l(p(i + 1, 2))).b()), ClassFileWriter.this.k));
                    i2 = 0;
                    break;
                case 182:
                case 183:
                case 184:
                case 185:
                    bh2 bh2Var = (bh2) ClassFileWriter.this.k.l(p(i + 1, 2));
                    String b = bh2Var.b();
                    String a = bh2Var.a();
                    int C0 = ClassFileWriter.C0(b) >>> 16;
                    for (int i13 = 0; i13 < C0; i13++) {
                        x();
                    }
                    if (i3 != 184 && ((h = la8.h((x = x()))) == la8.c(0) || h == 6)) {
                        if ("<init>".equals(a)) {
                            s(x, la8.a(ClassFileWriter.this.t));
                        } else {
                            throw new IllegalStateException("bad instance");
                        }
                    }
                    String f0 = ClassFileWriter.f0(b.substring(b.indexOf(41) + 1));
                    if (!f0.equals("V")) {
                        z(la8.d(f0, ClassFileWriter.this.k));
                    }
                    i2 = 0;
                    break;
                case 186:
                    String str2 = (String) ClassFileWriter.this.k.l(p(i + 1, 2));
                    int C02 = ClassFileWriter.C0(str2) >>> 16;
                    for (int i14 = 0; i14 < C02; i14++) {
                        x();
                    }
                    String f02 = ClassFileWriter.f0(str2.substring(str2.indexOf(41) + 1));
                    if (!f02.equals("V")) {
                        z(la8.d(f02, ClassFileWriter.this.k));
                    }
                    i2 = 0;
                    break;
                case 187:
                    z(la8.c(i));
                    i2 = 0;
                    break;
                case 188:
                    x();
                    char a0 = ClassFileWriter.a0(ClassFileWriter.this.i[i + 1]);
                    a31 a31Var = ClassFileWriter.this.k;
                    z(la8.a(a31Var.a("[" + a0)));
                    i2 = 0;
                    break;
                case PsExtractor.PRIVATE_STREAM_1 /* 189 */:
                    int p2 = p(i + 1, 2);
                    x();
                    z(la8.b("[L" + ((String) ClassFileWriter.this.k.l(p2)) + ';', ClassFileWriter.this.k));
                    i2 = 0;
                    break;
                case 191:
                    int x9 = x();
                    b();
                    z(x9);
                    i2 = 0;
                    break;
                case PsExtractor.AUDIO_STREAM /* 192 */:
                    x();
                    z(la8.a(p(i + 1, 2)));
                    i2 = 0;
                    break;
                case 196:
                    this.j = true;
                    i2 = 0;
                    break;
            }
            if (i2 == 0) {
                i2 = ClassFileWriter.w0(i3, this.j);
            }
            if (this.j && i3 != 196) {
                this.j = false;
            }
            return i2;
        }

        public final void f(int i) {
            int n = n(i);
            int h = la8.h(n);
            if (h != 7 && h != 6 && h != 8 && h != 5) {
                throw new IllegalStateException("bad local variable type: " + n + " at index: " + i);
            }
            z(n);
        }

        public final void g(int i) {
            B(i, x());
        }

        public final void h(org.mozilla.classfile.a aVar) {
            int a;
            int e = aVar.e();
            int i = 0;
            while (e < aVar.a()) {
                i = ClassFileWriter.this.i[e] & 255;
                int e2 = e(e);
                if (u(i)) {
                    k(m(e));
                } else if (i == 170) {
                    int i2 = e + 1 + ((~e) & 3);
                    k(q(p(i2, 4) + e));
                    int p = (p(i2 + 8, 4) - p(i2 + 4, 4)) + 1;
                    int i3 = i2 + 12;
                    for (int i4 = 0; i4 < p; i4++) {
                        k(q(p((i4 * 4) + i3, 4) + e));
                    }
                }
                for (int i5 = 0; i5 < ClassFileWriter.this.f; i5++) {
                    z52 z52Var = ClassFileWriter.this.e[i5];
                    int l0 = ClassFileWriter.this.l0(z52Var.a);
                    int l02 = ClassFileWriter.this.l0(z52Var.b);
                    if (e >= l0 && e < l02) {
                        org.mozilla.classfile.a q = q(ClassFileWriter.this.l0(z52Var.c));
                        short s = z52Var.d;
                        if (s == 0) {
                            a = la8.a(ClassFileWriter.this.k.a("java/lang/Throwable"));
                        } else {
                            a = la8.a(s);
                        }
                        q.i(this.a, this.b, new int[]{a}, 1, ClassFileWriter.this.k);
                        a(q);
                    }
                }
                e += e2;
            }
            if (!v(i)) {
                int b = aVar.b() + 1;
                org.mozilla.classfile.a[] aVarArr = this.g;
                if (b < aVarArr.length) {
                    k(aVarArr[b]);
                }
            }
        }

        public final void i(int i, int i2) {
            x();
            B(i, i2);
        }

        public final void j() {
            while (true) {
                int i = this.f;
                if (i > 0) {
                    org.mozilla.classfile.a[] aVarArr = this.e;
                    int i2 = i - 1;
                    this.f = i2;
                    org.mozilla.classfile.a aVar = aVarArr[i2];
                    aVar.k(false);
                    this.a = aVar.c();
                    int[] d = aVar.d();
                    this.c = d;
                    this.b = this.a.length;
                    this.d = d.length;
                    h(aVar);
                } else {
                    return;
                }
            }
        }

        public final void k(org.mozilla.classfile.a aVar) {
            if (aVar.i(this.a, this.b, this.c, this.d, ClassFileWriter.this.k)) {
                a(aVar);
            }
        }

        public void l() {
            int i;
            this.g = new org.mozilla.classfile.a[ClassFileWriter.this.b];
            int[] e0 = ClassFileWriter.this.e0();
            for (int i2 = 0; i2 < ClassFileWriter.this.b; i2++) {
                int i3 = ClassFileWriter.this.a[i2];
                if (i2 == ClassFileWriter.this.b - 1) {
                    i = ClassFileWriter.this.j;
                } else {
                    i = ClassFileWriter.this.a[i2 + 1];
                }
                this.g[i2] = new org.mozilla.classfile.a(i2, i3, i, e0);
            }
            C();
        }

        public final org.mozilla.classfile.a m(int i) {
            int p;
            if ((ClassFileWriter.this.i[i] & 255) == 200) {
                p = p(i + 1, 4);
            } else {
                p = (short) p(i + 1, 2);
            }
            return q(i + p);
        }

        public final int n(int i) {
            if (i < this.b) {
                return this.a[i];
            }
            return 0;
        }

        public final int o(int i) {
            return p(i, 1);
        }

        public final int p(int i, int i2) {
            if (i2 <= 4) {
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    i3 = (i3 << 8) | (ClassFileWriter.this.i[i + i4] & 255);
                }
                return i3;
            }
            throw new IllegalArgumentException("bad operand size");
        }

        public final org.mozilla.classfile.a q(int i) {
            org.mozilla.classfile.a aVar;
            int i2 = 0;
            while (true) {
                org.mozilla.classfile.a[] aVarArr = this.g;
                if (i2 >= aVarArr.length || (aVar = aVarArr[i2]) == null) {
                    break;
                } else if (i >= aVar.e() && i < aVar.a()) {
                    return aVar;
                } else {
                    i2++;
                }
            }
            throw new IllegalArgumentException("bad offset: " + i);
        }

        public final int r() {
            return (this.g.length - 1) * ((ClassFileWriter.this.f705o * 3) + 7 + (ClassFileWriter.this.n * 3));
        }

        public final void s(int i, int i2) {
            t(i, i2, this.a, this.b);
            t(i, i2, this.c, this.d);
        }

        public final void t(int i, int i2, int[] iArr, int i3) {
            for (int i4 = 0; i4 < i3; i4++) {
                if (iArr[i4] == i) {
                    iArr[i4] = i2;
                }
            }
        }

        public final boolean u(int i) {
            switch (i) {
                case Token.SET /* 153 */:
                case Token.LET /* 154 */:
                case Token.CONST /* 155 */:
                case Token.SETCONST /* 156 */:
                case Token.SETCONSTVAR /* 157 */:
                case Token.ARRAYCOMP /* 158 */:
                case Token.LETEXPR /* 159 */:
                case 160:
                case Token.DEBUGGER /* 161 */:
                case Token.COMMENT /* 162 */:
                case Token.GENEXPR /* 163 */:
                case Token.METHOD /* 164 */:
                case Token.ARROW /* 165 */:
                case Token.YIELD_STAR /* 166 */:
                case Token.LAST_TOKEN /* 167 */:
                    return true;
                default:
                    switch (i) {
                        case 198:
                        case ExtractException.ERR_LOGIN_REQUIRED_UPPER /* 199 */:
                        case 200:
                            return true;
                        default:
                            return false;
                    }
            }
        }

        public final boolean v(int i) {
            if (i == 167 || i == 191 || i == 200 || i == 176 || i == 177) {
                return true;
            }
            switch (i) {
                case Context.VERSION_1_7 /* 170 */:
                case 171:
                case 172:
                case 173:
                case 174:
                    return true;
                default:
                    return false;
            }
        }

        public final void w(org.mozilla.classfile.a aVar) {
            int[] iArr = new int[0];
            int[] iArr2 = {la8.b("java/lang/Throwable", ClassFileWriter.this.k)};
            for (int i = 0; i < ClassFileWriter.this.f; i++) {
                z52 z52Var = ClassFileWriter.this.e[i];
                int l0 = ClassFileWriter.this.l0(z52Var.a);
                int l02 = ClassFileWriter.this.l0(z52Var.b);
                org.mozilla.classfile.a q = q(ClassFileWriter.this.l0(z52Var.c));
                if ((aVar.e() > l0 && aVar.e() < l02) || (l0 > aVar.e() && l0 < aVar.a() && q.h())) {
                    iArr = q.c();
                    break;
                }
            }
            int[] iArr3 = iArr;
            int i2 = 0;
            while (i2 < ClassFileWriter.this.f) {
                if (ClassFileWriter.this.l0(ClassFileWriter.this.e[i2].a) == aVar.e()) {
                    for (int i3 = i2 + 1; i3 < ClassFileWriter.this.f; i3++) {
                        ClassFileWriter.this.e[i3 - 1] = ClassFileWriter.this.e[i3];
                    }
                    ClassFileWriter.l(ClassFileWriter.this);
                    i2--;
                }
                i2++;
            }
            aVar.i(iArr3, iArr3.length, iArr2, 1, ClassFileWriter.this.k);
            int a = aVar.a() - 1;
            ClassFileWriter.this.i[a] = -65;
            for (int e = aVar.e(); e < a; e++) {
                ClassFileWriter.this.i[e] = 0;
            }
        }

        public final int x() {
            int[] iArr = this.c;
            int i = this.d - 1;
            this.d = i;
            return iArr[i];
        }

        public final long y() {
            long x = x();
            if (la8.i((int) x)) {
                return x;
            }
            return (x << 32) | (x() & ViewCompat.MEASURED_SIZE_MASK);
        }

        public final void z(int i) {
            int i2 = this.d;
            if (i2 == this.c.length) {
                int[] iArr = new int[Math.max(i2 * 2, 4)];
                System.arraycopy(this.c, 0, iArr, 0, this.d);
                this.c = iArr;
            }
            int[] iArr2 = this.c;
            int i3 = this.d;
            this.d = i3 + 1;
            iArr2[i3] = i;
        }
    }

    static {
        int i;
        byte[] bArr;
        InputStream inputStream = null;
        boolean z = false;
        try {
            inputStream = ClassFileWriter.class.getResourceAsStream("ClassFileWriter.class");
            if (inputStream == null) {
                inputStream = ClassLoader.getSystemResourceAsStream("org/mozilla/classfile/ClassFileWriter.class");
            }
            bArr = new byte[8];
            int i2 = 0;
            while (i2 < 8) {
                int read = inputStream.read(bArr, i2, 8 - i2);
                if (read >= 0) {
                    i2 += read;
                } else {
                    throw new IOException();
                }
            }
            i = (bArr[4] << 8) | (bArr[5] & 255);
        } catch (Exception unused) {
            i = 0;
        } catch (Throwable th) {
            th = th;
            i = 0;
        }
        try {
            try {
                int i3 = (bArr[7] & 255) | (bArr[6] << 8);
                F = i;
                E = i3;
                if (i3 >= 50) {
                    z = true;
                }
                G = z;
                if (inputStream == null) {
                    return;
                }
            } catch (Exception unused2) {
                F = i;
                E = 48;
                G = false;
                if (inputStream == null) {
                    return;
                }
                inputStream.close();
            } catch (Throwable th2) {
                th = th2;
                F = i;
                E = 48;
                G = false;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
            inputStream.close();
        } catch (IOException unused4) {
        }
    }

    public ClassFileWriter(String str, String str2, String str3) {
        this.d = str;
        a31 a31Var = new a31(this);
        this.k = a31Var;
        this.t = a31Var.a(str);
        this.u = this.k.a(str2);
        if (str3 != null) {
            this.v = this.k.j(str3);
        }
        this.s = (short) 33;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int C0(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.classfile.ClassFileWriter.C0(java.lang.String):int");
    }

    public static int D0(int i) {
        if (i == 254 || i == 255) {
            return 0;
        }
        switch (i) {
            case 0:
            case 47:
            case 49:
            case 95:
            case 116:
            case 117:
            case 118:
            case 119:
            case 132:
            case 134:
            case 138:
            case Token.USE_STACK /* 139 */:
            case Token.SET_REF_OP /* 143 */:
            case Token.COLONCOLON /* 145 */:
            case Token.XML /* 146 */:
            case Token.DOTQUERY /* 147 */:
            case Token.LAST_TOKEN /* 167 */:
            case 169:
            case 177:
            case 178:
            case 179:
            case 184:
            case 186:
            case 188:
            case PsExtractor.PRIVATE_STREAM_1 /* 189 */:
            case 190:
            case PsExtractor.AUDIO_STREAM /* 192 */:
            case 193:
            case 196:
            case 200:
            case AD_CONSUMED_VALUE:
                return 0;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 12:
            case 13:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 23:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 44:
            case 45:
            case 89:
            case 90:
            case 91:
            case 133:
            case 135:
            case 140:
            case Token.SETELEM_OP /* 141 */:
            case 168:
            case 187:
            case 197:
            case 201:
                return 1;
            case 9:
            case 10:
            case 14:
            case 15:
            case 20:
            case 22:
            case 24:
            case 30:
            case 31:
            case 32:
            case 33:
            case 38:
            case 39:
            case 40:
            case 41:
            case 92:
            case 93:
            case 94:
                return 2;
            case 46:
            case 48:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 56:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 67:
            case 68:
            case 69:
            case 70:
            case 75:
            case 76:
            case 77:
            case 78:
            case 87:
            case 96:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case 108:
            case 110:
            case 112:
            case 114:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 128:
            case 130:
            case 136:
            case 137:
            case Token.LOCAL_BLOCK /* 142 */:
            case Token.DOTDOT /* 144 */:
            case Token.XMLEND /* 149 */:
            case 150:
            case Token.SET /* 153 */:
            case Token.LET /* 154 */:
            case Token.CONST /* 155 */:
            case Token.SETCONST /* 156 */:
            case Token.SETCONSTVAR /* 157 */:
            case Token.ARRAYCOMP /* 158 */:
            case Context.VERSION_1_7 /* 170 */:
            case 171:
            case 172:
            case 174:
            case 176:
            case Context.VERSION_1_8 /* 180 */:
            case 181:
            case 182:
            case 183:
            case 185:
            case 191:
            case 194:
            case 195:
            case 198:
            case ExtractException.ERR_LOGIN_REQUIRED_UPPER /* 199 */:
                return -1;
            case 55:
            case 57:
            case 63:
            case 64:
            case 65:
            case 66:
            case 71:
            case 72:
            case 73:
            case 74:
            case 88:
            case 97:
            case 99:
            case 101:
            case 103:
            case 105:
            case 107:
            case 109:
            case 111:
            case 113:
            case 115:
            case 127:
            case 129:
            case 131:
            case Token.LETEXPR /* 159 */:
            case 160:
            case Token.DEBUGGER /* 161 */:
            case Token.COMMENT /* 162 */:
            case Token.GENEXPR /* 163 */:
            case Token.METHOD /* 164 */:
            case Token.ARROW /* 165 */:
            case Token.YIELD_STAR /* 166 */:
            case 173:
            case 175:
                return -2;
            case 79:
            case 81:
            case 83:
            case 84:
            case 85:
            case 86:
            case Token.XMLATTR /* 148 */:
            case Token.TO_DOUBLE /* 151 */:
            case Token.GET /* 152 */:
                return -3;
            case 80:
            case 82:
                return -4;
            default:
                throw new IllegalArgumentException("Bad opcode: " + i);
        }
    }

    public static char a0(int i) {
        switch (i) {
            case 4:
                return 'Z';
            case 5:
                return 'C';
            case 6:
                return 'F';
            case 7:
                return 'D';
            case 8:
                return 'B';
            case 9:
                return 'S';
            case 10:
                return 'I';
            case 11:
                return 'J';
            default:
                throw new IllegalArgumentException("bad operand");
        }
    }

    public static void b0(int i) {
        String str;
        if (i < 0) {
            str = "Stack underflow: " + i;
        } else {
            str = "Too big stack: " + i;
        }
        throw new IllegalStateException(str);
    }

    public static String c0(String str) {
        return str.substring(1, str.length() - 1);
    }

    public static String d0(String str) {
        int length = str.length();
        int i = length + 1;
        int i2 = length + 2;
        char[] cArr = new char[i2];
        cArr[0] = 'L';
        cArr[i] = ';';
        str.getChars(0, length, cArr, 1);
        for (int i3 = 1; i3 != i; i3++) {
            if (cArr[i3] == '.') {
                cArr[i3] = '/';
            }
        }
        return new String(cArr, 0, i2);
    }

    public static String f0(String str) {
        char charAt = str.charAt(0);
        if (charAt != 'F') {
            if (charAt != 'L') {
                if (charAt == 'S' || charAt == 'V' || charAt == 'I' || charAt == 'J' || charAt == 'Z' || charAt == '[') {
                    return str;
                }
                switch (charAt) {
                    case 'B':
                    case 'C':
                    case 'D':
                        return str;
                    default:
                        throw new IllegalArgumentException("bad descriptor:" + str);
                }
            }
            return c0(str);
        }
        return str;
    }

    public static /* synthetic */ int l(ClassFileWriter classFileWriter) {
        int i = classFileWriter.f;
        classFileWriter.f = i - 1;
        return i;
    }

    public static String m0(String str) {
        return str.replace('.', '/');
    }

    public static int v0(int i) {
        if (i == 254 || i == 255) {
            return 0;
        }
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 133:
            case 134:
            case 135:
            case 136:
            case 137:
            case 138:
            case Token.USE_STACK /* 139 */:
            case 140:
            case Token.SETELEM_OP /* 141 */:
            case Token.LOCAL_BLOCK /* 142 */:
            case Token.SET_REF_OP /* 143 */:
            case Token.DOTDOT /* 144 */:
            case Token.COLONCOLON /* 145 */:
            case Token.XML /* 146 */:
            case Token.DOTQUERY /* 147 */:
            case Token.XMLATTR /* 148 */:
            case Token.XMLEND /* 149 */:
            case 150:
            case Token.TO_DOUBLE /* 151 */:
            case Token.GET /* 152 */:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
                return 0;
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case Token.SET /* 153 */:
            case Token.LET /* 154 */:
            case Token.CONST /* 155 */:
            case Token.SETCONST /* 156 */:
            case Token.SETCONSTVAR /* 157 */:
            case Token.ARRAYCOMP /* 158 */:
            case Token.LETEXPR /* 159 */:
            case 160:
            case Token.DEBUGGER /* 161 */:
            case Token.COMMENT /* 162 */:
            case Token.GENEXPR /* 163 */:
            case Token.METHOD /* 164 */:
            case Token.ARROW /* 165 */:
            case Token.YIELD_STAR /* 166 */:
            case Token.LAST_TOKEN /* 167 */:
            case 168:
            case 169:
            case 178:
            case 179:
            case Context.VERSION_1_8 /* 180 */:
            case 181:
            case 182:
            case 183:
            case 184:
            case 185:
                return 1;
            case 132:
                return 2;
            case Context.VERSION_1_7 /* 170 */:
            case 171:
                return -1;
            default:
                switch (i) {
                    case 187:
                    case 188:
                    case PsExtractor.PRIVATE_STREAM_1 /* 189 */:
                    case PsExtractor.AUDIO_STREAM /* 192 */:
                    case 193:
                    case 198:
                    case ExtractException.ERR_LOGIN_REQUIRED_UPPER /* 199 */:
                    case 200:
                    case 201:
                        return 1;
                    case 190:
                    case 191:
                    case 194:
                    case 195:
                    case 196:
                    case AD_CONSUMED_VALUE:
                        return 0;
                    case 197:
                        return 2;
                    default:
                        throw new IllegalArgumentException("Bad opcode: " + i);
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0035 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int w0(int r3, boolean r4) {
        /*
            r0 = 254(0xfe, float:3.56E-43)
            if (r3 == r0) goto L36
            r0 = 255(0xff, float:3.57E-43)
            if (r3 == r0) goto L36
            r0 = 2
            r1 = 5
            r2 = 3
            switch(r3) {
                case 0: goto L36;
                case 1: goto L36;
                case 2: goto L36;
                case 3: goto L36;
                case 4: goto L36;
                case 5: goto L36;
                case 6: goto L36;
                case 7: goto L36;
                case 8: goto L36;
                case 9: goto L36;
                case 10: goto L36;
                case 11: goto L36;
                case 12: goto L36;
                case 13: goto L36;
                case 14: goto L36;
                case 15: goto L36;
                case 16: goto L35;
                case 17: goto L34;
                case 18: goto L35;
                case 19: goto L34;
                case 20: goto L34;
                case 21: goto L30;
                case 22: goto L30;
                case 23: goto L30;
                case 24: goto L30;
                case 25: goto L30;
                case 26: goto L36;
                case 27: goto L36;
                case 28: goto L36;
                case 29: goto L36;
                case 30: goto L36;
                case 31: goto L36;
                case 32: goto L36;
                case 33: goto L36;
                case 34: goto L36;
                case 35: goto L36;
                case 36: goto L36;
                case 37: goto L36;
                case 38: goto L36;
                case 39: goto L36;
                case 40: goto L36;
                case 41: goto L36;
                case 42: goto L36;
                case 43: goto L36;
                case 44: goto L36;
                case 45: goto L36;
                case 46: goto L36;
                case 47: goto L36;
                case 48: goto L36;
                case 49: goto L36;
                case 50: goto L36;
                case 51: goto L36;
                case 52: goto L36;
                case 53: goto L36;
                case 54: goto L30;
                case 55: goto L30;
                case 56: goto L30;
                case 57: goto L30;
                case 58: goto L30;
                case 59: goto L36;
                case 60: goto L36;
                case 61: goto L36;
                case 62: goto L36;
                case 63: goto L36;
                case 64: goto L36;
                case 65: goto L36;
                case 66: goto L36;
                case 67: goto L36;
                case 68: goto L36;
                case 69: goto L36;
                case 70: goto L36;
                case 71: goto L36;
                case 72: goto L36;
                case 73: goto L36;
                case 74: goto L36;
                case 75: goto L36;
                case 76: goto L36;
                case 77: goto L36;
                case 78: goto L36;
                case 79: goto L36;
                case 80: goto L36;
                case 81: goto L36;
                case 82: goto L36;
                case 83: goto L36;
                case 84: goto L36;
                case 85: goto L36;
                case 86: goto L36;
                case 87: goto L36;
                case 88: goto L36;
                case 89: goto L36;
                case 90: goto L36;
                case 91: goto L36;
                case 92: goto L36;
                case 93: goto L36;
                case 94: goto L36;
                case 95: goto L36;
                case 96: goto L36;
                case 97: goto L36;
                case 98: goto L36;
                case 99: goto L36;
                case 100: goto L36;
                case 101: goto L36;
                case 102: goto L36;
                case 103: goto L36;
                case 104: goto L36;
                case 105: goto L36;
                case 106: goto L36;
                case 107: goto L36;
                case 108: goto L36;
                case 109: goto L36;
                case 110: goto L36;
                case 111: goto L36;
                case 112: goto L36;
                case 113: goto L36;
                case 114: goto L36;
                case 115: goto L36;
                case 116: goto L36;
                case 117: goto L36;
                case 118: goto L36;
                case 119: goto L36;
                case 120: goto L36;
                case 121: goto L36;
                case 122: goto L36;
                case 123: goto L36;
                case 124: goto L36;
                case 125: goto L36;
                case 126: goto L36;
                case 127: goto L36;
                case 128: goto L36;
                case 129: goto L36;
                case 130: goto L36;
                case 131: goto L36;
                case 132: goto L2b;
                case 133: goto L36;
                case 134: goto L36;
                case 135: goto L36;
                case 136: goto L36;
                case 137: goto L36;
                case 138: goto L36;
                case 139: goto L36;
                case 140: goto L36;
                case 141: goto L36;
                case 142: goto L36;
                case 143: goto L36;
                case 144: goto L36;
                case 145: goto L36;
                case 146: goto L36;
                case 147: goto L36;
                case 148: goto L36;
                case 149: goto L36;
                case 150: goto L36;
                case 151: goto L36;
                case 152: goto L36;
                case 153: goto L34;
                case 154: goto L34;
                case 155: goto L34;
                case 156: goto L34;
                case 157: goto L34;
                case 158: goto L34;
                case 159: goto L34;
                case 160: goto L34;
                case 161: goto L34;
                case 162: goto L34;
                case 163: goto L34;
                case 164: goto L34;
                case 165: goto L34;
                case 166: goto L34;
                case 167: goto L34;
                case 168: goto L34;
                case 169: goto L30;
                default: goto Le;
            }
        Le:
            switch(r3) {
                case 172: goto L36;
                case 173: goto L36;
                case 174: goto L36;
                case 175: goto L36;
                case 176: goto L36;
                case 177: goto L36;
                case 178: goto L34;
                case 179: goto L34;
                case 180: goto L34;
                case 181: goto L34;
                case 182: goto L34;
                case 183: goto L34;
                case 184: goto L34;
                case 185: goto L2a;
                case 186: goto L2a;
                case 187: goto L34;
                case 188: goto L35;
                case 189: goto L34;
                case 190: goto L36;
                case 191: goto L36;
                case 192: goto L34;
                case 193: goto L34;
                case 194: goto L36;
                case 195: goto L36;
                case 196: goto L36;
                case 197: goto L28;
                case 198: goto L34;
                case 199: goto L34;
                case 200: goto L2a;
                case 201: goto L2a;
                case 202: goto L36;
                default: goto L11;
            }
        L11:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Bad opcode: "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            throw r4
        L28:
            r3 = 4
            return r3
        L2a:
            return r1
        L2b:
            if (r4 == 0) goto L2e
            goto L2f
        L2e:
            r1 = 3
        L2f:
            return r1
        L30:
            if (r4 == 0) goto L33
            r0 = 3
        L33:
            return r0
        L34:
            return r2
        L35:
            return r0
        L36:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.classfile.ClassFileWriter.w0(int, boolean):int");
    }

    public static int x0(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >>> 8);
        bArr[i2 + 1] = (byte) i;
        return i2 + 2;
    }

    public static int y0(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
        return i2 + 4;
    }

    public static int z0(long j, byte[] bArr, int i) {
        return y0((int) j, bArr, y0((int) (j >>> 32), bArr, i));
    }

    public void A(int i) {
        H0(34, 23, i);
    }

    public void A0(short s) {
        this.m = s;
    }

    public void B(String str, String str2, short s) {
        this.q.add(new dp0(this.k.j(str), this.k.j(str2), s));
    }

    public void B0(int i, int i2, int i3) {
        int i4;
        int i5;
        if (i3 >= 0 && (i4 = this.j) >= i3) {
            if (i2 >= -1) {
                int i6 = (~i) & 3;
                if (i2 < 0) {
                    i5 = i + 1 + i6;
                } else {
                    i5 = i + 1 + i6 + ((i2 + 3) * 4);
                }
                if (i >= 0 && ((i4 - 16) - i6) - 1 >= i) {
                    byte[] bArr = this.i;
                    if ((bArr[i] & 255) == 170) {
                        if (i5 >= 0 && i4 >= i5 + 4) {
                            y0(i3 - i, bArr, i5);
                            return;
                        }
                        throw new ClassFileFormatException("Too big case index: " + i2);
                    }
                    throw new IllegalArgumentException(i + " is not offset of tableswitch statement");
                }
                throw new IllegalArgumentException(i + " is outside a possible range of tableswitch in already generated code");
            }
            throw new IllegalArgumentException("Bad case index: " + i2);
        }
        throw new IllegalArgumentException("Bad jump target: " + i3);
    }

    public void C(int i) {
        H0(26, 21, i);
    }

    public void D(int i) {
        H0(59, 54, i);
    }

    public void E(String str) {
        this.r.add(Short.valueOf(this.k.a(str)));
    }

    public void E0(String str, String str2, short s) {
        this.l = new ep0(str, this.k.j(str), str2, this.k.j(str2), s);
        this.c = new UintMap();
        this.p.add(this.l);
        U(0);
    }

    public void F(int i, String str, String str2, String str3) {
        int C0 = C0(str3);
        int i2 = C0 >>> 16;
        int D0 = this.m + ((short) C0) + D0(i);
        if (D0 < 0 || 32767 < D0) {
            b0(D0);
        }
        switch (i) {
            case 182:
            case 183:
            case 184:
            case 185:
                W(i);
                if (i == 185) {
                    X(this.k.g(str, str2, str3));
                    W(i2 + 1);
                    W(0);
                } else {
                    X(this.k.h(str, str2, str3));
                }
                short s = (short) D0;
                this.m = s;
                if (D0 > this.n) {
                    this.n = s;
                    return;
                }
                return;
            default:
                throw new IllegalArgumentException("bad opcode for method reference");
        }
    }

    public void F0(short s) {
        a aVar;
        int i;
        int i2;
        int i3;
        int x0;
        int i4;
        int d;
        if (this.l != null) {
            h0();
            this.f705o = s;
            if (G) {
                g0();
                aVar = new a();
                aVar.l();
            } else {
                aVar = null;
            }
            if (this.g != null) {
                i = (this.h * 4) + 8;
            } else {
                i = 0;
            }
            ObjArray objArray = this.A;
            if (objArray != null) {
                i2 = (objArray.size() * 10) + 8;
            } else {
                i2 = 0;
            }
            if (aVar != null && (d = aVar.d()) > 0) {
                i3 = d + 6;
            } else {
                i3 = 0;
            }
            int i5 = this.j + 16 + (this.f * 8) + 2 + i + i2 + i3;
            if (i5 <= 65536) {
                byte[] bArr = new byte[i5];
                int y0 = y0(this.j, bArr, x0(this.f705o, bArr, x0(this.n, bArr, y0(i5 - 6, bArr, x0(this.k.j("Code"), bArr, 0)))));
                System.arraycopy(this.i, 0, bArr, y0, this.j);
                int i6 = y0 + this.j;
                int i7 = this.f;
                if (i7 > 0) {
                    x0 = x0(i7, bArr, i6);
                    for (int i8 = 0; i8 < this.f; i8++) {
                        z52 z52Var = this.e[i8];
                        int l0 = l0(z52Var.a);
                        int l02 = l0(z52Var.b);
                        int l03 = l0(z52Var.c);
                        short s2 = z52Var.d;
                        if (l0 != -1) {
                            if (l02 != -1) {
                                if (l03 != -1) {
                                    x0 = x0(s2, bArr, x0(l03, bArr, x0(l02, bArr, x0(l0, bArr, x0))));
                                } else {
                                    throw new IllegalStateException("handler label not defined");
                                }
                            } else {
                                throw new IllegalStateException("end label not defined");
                            }
                        } else {
                            throw new IllegalStateException("start label not defined");
                        }
                    }
                } else {
                    x0 = x0(0, bArr, i6);
                }
                if (this.g != null) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                if (this.A != null) {
                    i4++;
                }
                if (i3 > 0) {
                    i4++;
                }
                int x02 = x0(i4, bArr, x0);
                if (this.g != null) {
                    x02 = x0(this.h, bArr, y0((this.h * 4) + 2, bArr, x0(this.k.j("LineNumberTable"), bArr, x02)));
                    for (int i9 = 0; i9 < this.h; i9++) {
                        x02 = y0(this.g[i9], bArr, x02);
                    }
                }
                if (this.A != null) {
                    int x03 = x0(this.k.j("LocalVariableTable"), bArr, x02);
                    int size = this.A.size();
                    x02 = x0(size, bArr, y0((size * 10) + 2, bArr, x03));
                    for (int i10 = 0; i10 < size; i10++) {
                        int[] iArr = (int[]) this.A.get(i10);
                        int i11 = iArr[0];
                        int i12 = iArr[1];
                        int i13 = iArr[2];
                        x02 = x0(iArr[3], bArr, x0(i12, bArr, x0(i11, bArr, x0(this.j - i13, bArr, x0(i13, bArr, x02)))));
                    }
                }
                if (i3 > 0) {
                    aVar.D(bArr, x0(this.k.j("StackMapTable"), bArr, x02));
                }
                this.l.e(bArr);
                this.e = null;
                this.f = 0;
                this.h = 0;
                this.j = 0;
                this.l = null;
                this.n = (short) 0;
                this.m = (short) 0;
                this.x = 0;
                this.z = 0;
                this.A = null;
                this.a = null;
                this.b = 0;
                this.c = null;
                return;
            }
            throw new ClassFileFormatException("generated bytecode for method exceeds 64K limit.");
        }
        throw new IllegalStateException("No method to stop");
    }

    public void G(int i) {
        H0(30, 22, i);
    }

    public byte[] G0() {
        short s;
        int i;
        short s2;
        if (this.B != null) {
            s = this.k.j("BootstrapMethods");
            i = 1;
        } else {
            s = 0;
            i = 0;
        }
        if (this.v != 0) {
            i++;
            s2 = this.k.j("SourceFile");
        } else {
            s2 = 0;
        }
        int o0 = o0();
        byte[] bArr = new byte[o0];
        int x0 = x0(this.r.size(), bArr, x0(this.u, bArr, x0(this.t, bArr, x0(this.s, bArr, this.k.q(bArr, x0(E, bArr, x0(F, bArr, y0(-889275714, bArr, 0))))))));
        for (int i2 = 0; i2 < this.r.size(); i2++) {
            x0 = x0(((Short) this.r.get(i2)).shortValue(), bArr, x0);
        }
        int x02 = x0(this.q.size(), bArr, x0);
        for (int i3 = 0; i3 < this.q.size(); i3++) {
            x02 = ((dp0) this.q.get(i3)).b(bArr, x02);
        }
        int x03 = x0(this.p.size(), bArr, x02);
        for (int i4 = 0; i4 < this.p.size(); i4++) {
            x03 = ((ep0) this.p.get(i4)).f(bArr, x03);
        }
        int x04 = x0(i, bArr, x03);
        if (this.B != null) {
            x04 = x0(this.B.size(), bArr, y0(this.C + 2, bArr, x0(s, bArr, x04)));
            if (this.B.size() > 0) {
                j58.a(this.B.get(0));
                throw null;
            }
        }
        if (this.v != 0) {
            x04 = x0(this.v, bArr, y0(2, bArr, x0(s2, bArr, x04)));
        }
        if (x04 == o0) {
            return bArr;
        }
        throw new RuntimeException();
    }

    public final void H(int i, int i2) {
        if (i < 0) {
            int i3 = i & Integer.MAX_VALUE;
            if (i3 < this.x) {
                int i4 = this.z;
                long[] jArr = this.y;
                if (jArr == null || i4 == jArr.length) {
                    if (jArr == null) {
                        this.y = new long[40];
                    } else {
                        long[] jArr2 = new long[jArr.length * 2];
                        System.arraycopy(jArr, 0, jArr2, 0, i4);
                        this.y = jArr2;
                    }
                }
                this.z = i4 + 1;
                this.y[i4] = i2 | (i3 << 32);
                return;
            }
            throw new IllegalArgumentException("Bad label");
        }
        throw new IllegalArgumentException("Bad label, no biscuit");
    }

    public final void H0(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        s(i2, i3);
                        return;
                    } else {
                        r(i + 3);
                        return;
                    }
                }
                r(i + 2);
                return;
            }
            r(i + 1);
            return;
        }
        r(i);
    }

    public void I(short s) {
        if (this.l != null) {
            int i = this.h;
            if (i == 0) {
                this.g = new int[16];
            } else {
                int[] iArr = this.g;
                if (i == iArr.length) {
                    int[] iArr2 = new int[i * 2];
                    System.arraycopy(iArr, 0, iArr2, 0, i);
                    this.g = iArr2;
                }
            }
            this.g[i] = (this.j << 16) + s;
            this.h = i + 1;
            return;
        }
        throw new IllegalArgumentException("No method to stop");
    }

    public void J(double d) {
        s(20, this.k.b(d));
    }

    public void K(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                s(18, this.k.c(i));
                                return;
                            } else {
                                r(8);
                                return;
                            }
                        }
                        r(7);
                        return;
                    }
                    r(6);
                    return;
                }
                r(5);
                return;
            }
            r(4);
            return;
        }
        r(3);
    }

    public void L(long j) {
        s(20, this.k.d(j));
    }

    public void M(String str) {
        s(18, this.k.e(str));
    }

    public void N() {
        r(42);
    }

    public void O(double d) {
        if (d == 0.0d) {
            r(14);
            if (1.0d / d < 0.0d) {
                r(119);
            }
        } else if (d != 1.0d && d != -1.0d) {
            J(d);
        } else {
            r(15);
            if (d < 0.0d) {
                r(119);
            }
        }
    }

    public void P(int i) {
        byte b = (byte) i;
        if (b == i) {
            if (i == -1) {
                r(2);
                return;
            } else if (i >= 0 && i <= 5) {
                r((byte) (i + 3));
                return;
            } else {
                s(16, b);
                return;
            }
        }
        short s = (short) i;
        if (s == i) {
            s(17, s);
        } else {
            K(i);
        }
    }

    public void Q(long j) {
        int i = (int) j;
        if (i == j) {
            P(i);
            r(133);
            return;
        }
        L(j);
    }

    public void R(String str) {
        int length = str.length();
        int i = 0;
        int n = this.k.n(str, 0, length);
        if (n == length) {
            M(str);
            return;
        }
        t(187, "java/lang/StringBuilder");
        r(89);
        P(length);
        F(183, "java/lang/StringBuilder", "<init>", "(I)V");
        while (true) {
            r(89);
            M(str.substring(i, n));
            F(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
            r(87);
            if (n == length) {
                F(182, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;");
                return;
            }
            i = n;
            n = this.k.n(str, n, length);
        }
    }

    public void S(boolean z) {
        int i;
        if (z) {
            i = 4;
        } else {
            i = 3;
        }
        r(i);
    }

    public final int T(int i) {
        if (this.l != null) {
            int i2 = this.j;
            int i3 = i + i2;
            byte[] bArr = this.i;
            if (i3 > bArr.length) {
                int length = bArr.length * 2;
                if (i3 > length) {
                    length = i3;
                }
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 0, bArr2, 0, i2);
                this.i = bArr2;
            }
            this.j = i3;
            return i2;
        }
        throw new IllegalArgumentException("No method to add to");
    }

    public final void U(int i) {
        if (G) {
            int[] iArr = this.a;
            if (iArr == null) {
                this.a = new int[4];
            } else {
                int length = iArr.length;
                int i2 = this.b;
                if (length == i2) {
                    int[] iArr2 = new int[i2 * 2];
                    System.arraycopy(iArr, 0, iArr2, 0, i2);
                    this.a = iArr2;
                }
            }
            int[] iArr3 = this.a;
            int i3 = this.b;
            this.b = i3 + 1;
            iArr3[i3] = i;
        }
    }

    public int V(int i, int i2) {
        if (i <= i2) {
            int D0 = this.m + D0(Context.VERSION_1_7);
            if (D0 < 0 || 32767 < D0) {
                b0(D0);
            }
            int i3 = (~this.j) & 3;
            int T = T(i3 + 1 + (((i2 - i) + 4) * 4));
            int i4 = T + 1;
            this.i[T] = -86;
            while (i3 != 0) {
                this.i[i4] = 0;
                i3--;
                i4++;
            }
            y0(i2, this.i, y0(i, this.i, i4 + 4));
            short s = (short) D0;
            this.m = s;
            if (D0 > this.n) {
                this.n = s;
            }
            return T;
        }
        throw new ClassFileFormatException("Bad bounds: " + i + ' ' + i2);
    }

    public final void W(int i) {
        this.i[T(1)] = (byte) i;
    }

    public final void X(int i) {
        x0(i, this.i, T(2));
    }

    public void Y(String str, String str2, int i, int i2) {
        int[] iArr = {this.k.j(str), this.k.j(str2), i, i2};
        if (this.A == null) {
            this.A = new ObjArray();
        }
        this.A.add(iArr);
    }

    public void Z(int i) {
        int i2 = this.m + i;
        if (i2 < 0 || 32767 < i2) {
            b0(i2);
        }
        short s = (short) i2;
        this.m = s;
        if (i2 > this.n) {
            this.n = s;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] e0() {
        /*
            r10 = this;
            short r0 = r10.f705o
            int[] r0 = new int[r0]
            o.ep0 r1 = r10.l
            short r1 = r1.a()
            r1 = r1 & 8
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L2c
            o.ep0 r1 = r10.l
            java.lang.String r1 = r1.b()
            java.lang.String r4 = "<init>"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L23
            r1 = 6
            r0[r3] = r1
        L21:
            r1 = 1
            goto L2d
        L23:
            short r1 = r10.t
            int r1 = o.la8.a(r1)
            r0[r3] = r1
            goto L21
        L2c:
            r1 = 0
        L2d:
            o.ep0 r4 = r10.l
            java.lang.String r4 = r4.c()
            r5 = 40
            int r5 = r4.indexOf(r5)
            r6 = 41
            int r6 = r4.indexOf(r6)
            if (r5 != 0) goto Laf
            if (r6 < 0) goto Laf
            int r5 = r5 + r2
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
        L49:
            if (r5 >= r6) goto Lae
            char r8 = r4.charAt(r5)
            r9 = 70
            if (r8 == r9) goto L85
            r9 = 76
            if (r8 == r9) goto L75
            r9 = 83
            if (r8 == r9) goto L85
            r9 = 73
            if (r8 == r9) goto L85
            r9 = 74
            if (r8 == r9) goto L85
            r9 = 90
            if (r8 == r9) goto L85
            r9 = 91
            if (r8 == r9) goto L6f
            switch(r8) {
                case 66: goto L85;
                case 67: goto L85;
                case 68: goto L85;
                default: goto L6e;
            }
        L6e:
            goto L8e
        L6f:
            r7.append(r9)
            int r5 = r5 + 1
            goto L49
        L75:
            r8 = 59
            int r8 = r4.indexOf(r8, r5)
            int r8 = r8 + r2
            java.lang.String r5 = r4.substring(r5, r8)
            r7.append(r5)
            r5 = r8
            goto L8e
        L85:
            char r8 = r4.charAt(r5)
            r7.append(r8)
            int r5 = r5 + 1
        L8e:
            java.lang.String r8 = r7.toString()
            java.lang.String r8 = f0(r8)
            o.a31 r9 = r10.k
            int r8 = o.la8.d(r8, r9)
            int r9 = r1 + 1
            r0[r1] = r8
            boolean r8 = o.la8.i(r8)
            if (r8 == 0) goto La9
            int r1 = r1 + 2
            goto Laa
        La9:
            r1 = r9
        Laa:
            r7.setLength(r3)
            goto L49
        Lae:
            return r0
        Laf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "bad method type"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.classfile.ClassFileWriter.e0():int[]");
    }

    public final void g0() {
        if (G) {
            for (int i = 0; i < this.f; i++) {
                U(l0(this.e[i].c));
            }
            Arrays.sort(this.a, 0, this.b);
            int i2 = this.a[0];
            int i3 = 1;
            for (int i4 = 1; i4 < this.b; i4++) {
                int[] iArr = this.a;
                int i5 = iArr[i4];
                if (i2 != i5) {
                    if (i3 != i4) {
                        iArr[i3] = i5;
                    }
                    i3++;
                    i2 = i5;
                }
            }
            this.b = i3;
            if (this.a[i3 - 1] == this.j) {
                this.b = i3 - 1;
            }
        }
    }

    public final void h0() {
        byte[] bArr = this.i;
        for (int i = 0; i < this.z; i++) {
            long j = this.y[i];
            int i2 = (int) j;
            int i3 = this.w[(int) (j >> 32)];
            if (i3 != -1) {
                U(i3);
                int i4 = i2 - 1;
                this.c.put(i3, i4);
                int i5 = i3 - i4;
                if (((short) i5) == i5) {
                    bArr[i2] = (byte) (i5 >> 8);
                    bArr[i2 + 1] = (byte) i5;
                } else {
                    throw new ClassFileFormatException("Program too complex: too big jump offset");
                }
            } else {
                throw new RuntimeException("unlocated label");
            }
        }
        this.z = 0;
    }

    public final char[] i0(int i) {
        char[] cArr = this.D;
        if (i > cArr.length) {
            int length = cArr.length * 2;
            if (i <= length) {
                i = length;
            }
            this.D = new char[i];
        }
        return this.D;
    }

    public final String j0() {
        return this.d;
    }

    public int k0() {
        return this.j;
    }

    public int l0(int i) {
        if (i < 0) {
            int i2 = i & Integer.MAX_VALUE;
            if (i2 < this.x) {
                return this.w[i2];
            }
            throw new IllegalArgumentException("Bad label");
        }
        throw new IllegalArgumentException("Bad label, no biscuit");
    }

    public short n0() {
        return this.m;
    }

    public final int o0() {
        if (this.v != 0) {
            this.k.j("SourceFile");
        }
        int o2 = this.k.o() + 16 + (this.r.size() * 2) + 2;
        for (int i = 0; i < this.q.size(); i++) {
            o2 += ((dp0) this.q.get(i)).a();
        }
        int i2 = o2 + 2;
        for (int i3 = 0; i3 < this.p.size(); i3++) {
            i2 += ((ep0) this.p.get(i3)).d();
        }
        int i4 = i2 + 2;
        if (this.v != 0) {
            i4 = i2 + 10;
        }
        if (this.B != null) {
            return i4 + 8 + this.C;
        }
        return i4;
    }

    public void p0(int i) {
        this.m = (short) 1;
        q0(i);
    }

    public int q() {
        int i = this.x;
        int[] iArr = this.w;
        if (iArr == null || i == iArr.length) {
            if (iArr == null) {
                this.w = new int[32];
            } else {
                int[] iArr2 = new int[iArr.length * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                this.w = iArr2;
            }
        }
        this.x = i + 1;
        this.w[i] = -1;
        return i | Integer.MIN_VALUE;
    }

    public void q0(int i) {
        if (i < 0) {
            int i2 = i & Integer.MAX_VALUE;
            if (i2 <= this.x) {
                int[] iArr = this.w;
                if (iArr[i2] == -1) {
                    iArr[i2] = this.j;
                    return;
                }
                throw new IllegalStateException("Can only mark label once");
            }
            throw new IllegalArgumentException("Bad label");
        }
        throw new IllegalArgumentException("Bad label, no biscuit");
    }

    public void r(int i) {
        if (v0(i) == 0) {
            int D0 = this.m + D0(i);
            if (D0 < 0 || 32767 < D0) {
                b0(D0);
            }
            W(i);
            short s = (short) D0;
            this.m = s;
            if (D0 > this.n) {
                this.n = s;
            }
            if (i == 191) {
                U(this.j);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Unexpected operands");
    }

    public void r0(int i, short s) {
        q0(i);
        this.m = s;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s(int r6, int r7) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.classfile.ClassFileWriter.s(int, int):void");
    }

    public final void s0(int i, int i2) {
        U(this.j);
        this.c.put(this.j, i);
        B0(i, i2, this.j);
    }

    public void t(int i, String str) {
        int D0 = this.m + D0(i);
        if (D0 < 0 || 32767 < D0) {
            b0(D0);
        }
        if (i != 187 && i != 189 && i != 192 && i != 193) {
            throw new IllegalArgumentException("bad opcode for class reference");
        }
        short a2 = this.k.a(str);
        W(i);
        X(a2);
        short s = (short) D0;
        this.m = s;
        if (D0 > this.n) {
            this.n = s;
        }
    }

    public final void t0(int i, int i2, int i3) {
        if (i3 >= 0 && i3 <= this.n) {
            this.m = (short) i3;
            U(this.j);
            this.c.put(this.j, i);
            B0(i, i2, this.j);
            return;
        }
        throw new IllegalArgumentException("Bad stack index: " + i3);
    }

    public void u(int i, String str, String str2, String str3) {
        int i2;
        int i3;
        int D0 = this.m + D0(i);
        char charAt = str3.charAt(0);
        if (charAt != 'J' && charAt != 'D') {
            i2 = 1;
        } else {
            i2 = 2;
        }
        switch (i) {
            case 178:
            case Context.VERSION_1_8 /* 180 */:
                i3 = D0 + i2;
                break;
            case 179:
            case 181:
                i3 = D0 - i2;
                break;
            default:
                throw new IllegalArgumentException("bad opcode for field reference");
        }
        if (i3 < 0 || 32767 < i3) {
            b0(i3);
        }
        short f = this.k.f(str, str2, str3);
        W(i);
        X(f);
        short s = (short) i3;
        this.m = s;
        if (i3 > this.n) {
            this.n = s;
        }
    }

    public final void u0(int i) {
        U(this.j);
        this.c.put(this.j, i);
        B0(i, -1, this.j);
    }

    public void v(int i) {
        H0(42, 25, i);
    }

    public void w(int i) {
        H0(75, 58, i);
    }

    public void x(int i) {
        H0(38, 24, i);
    }

    public void y(int i) {
        H0(71, 57, i);
    }

    public void z(int i, int i2, int i3, String str) {
        short a2;
        if ((i & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            if ((i2 & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                if ((i3 & Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                    if (str == null) {
                        a2 = 0;
                    } else {
                        a2 = this.k.a(str);
                    }
                    z52 z52Var = new z52(i, i2, i3, a2);
                    int i4 = this.f;
                    if (i4 == 0) {
                        this.e = new z52[4];
                    } else {
                        z52[] z52VarArr = this.e;
                        if (i4 == z52VarArr.length) {
                            z52[] z52VarArr2 = new z52[i4 * 2];
                            System.arraycopy(z52VarArr, 0, z52VarArr2, 0, i4);
                            this.e = z52VarArr2;
                        }
                    }
                    this.e[i4] = z52Var;
                    this.f = i4 + 1;
                    return;
                }
                throw new IllegalArgumentException("Bad handlerLabel");
            }
            throw new IllegalArgumentException("Bad endLabel");
        }
        throw new IllegalArgumentException("Bad startLabel");
    }
}
