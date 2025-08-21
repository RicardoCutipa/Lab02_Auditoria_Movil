package o;

import android.util.Pair;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import org.mozilla.javascript.Token;
/* loaded from: classes2.dex */
public final class vx8 implements Extractor {
    public static final ac2 f = new ac2() { // from class: o.ux8
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] f2;
            f2 = vx8.f();
            return f2;
        }
    };
    public tb2 a;
    public x68 b;
    public b c;
    public int d = -1;
    public long e = -1;

    /* loaded from: classes2.dex */
    public static final class a implements b {
        public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, Token.SET_REF_OP, Token.SETCONSTVAR, 173, 190, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 230, 253, 279, 307, 337, 371, TTAdConstant.DOWNLOAD_URL_CODE, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
        public final tb2 a;
        public final x68 b;
        public final wx8 c;
        public final int d;
        public final byte[] e;
        public final em5 f;
        public final int g;
        public final Format h;
        public int i;
        public long j;
        public int k;
        public long l;

        public a(tb2 tb2Var, x68 x68Var, wx8 wx8Var) {
            this.a = tb2Var;
            this.b = x68Var;
            this.c = wx8Var;
            int max = Math.max(1, wx8Var.c / 10);
            this.g = max;
            em5 em5Var = new em5(wx8Var.g);
            em5Var.r();
            int r = em5Var.r();
            this.d = r;
            int i = wx8Var.b;
            int i2 = (((wx8Var.e - (i * 4)) * 8) / (wx8Var.f * i)) + 1;
            if (r == i2) {
                int l = ni8.l(max, r);
                this.e = new byte[wx8Var.e * l];
                this.f = new em5(l * h(r, i));
                this.h = Format.A(null, MimeTypes.AUDIO_RAW, null, ((wx8Var.c * wx8Var.e) * 8) / r, h(max, i), wx8Var.b, wx8Var.c, 2, null, null, 0, null);
                return;
            }
            throw new ParserException("Expected frames per block: " + i2 + "; got: " + r);
        }

        public static int h(int i, int i2) {
            return i * 2 * i2;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0036 -> B:4:0x001c). Please submit an issue!!! */
        @Override // o.vx8.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean a(o.mb2 r7, long r8) {
            /*
                r6 = this;
                int r0 = r6.g
                int r1 = r6.k
                int r1 = r6.f(r1)
                int r0 = r0 - r1
                int r1 = r6.d
                int r0 = o.ni8.l(r0, r1)
                o.wx8 r1 = r6.c
                int r1 = r1.e
                int r0 = r0 * r1
                r1 = 0
                r3 = 1
                int r4 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r4 != 0) goto L1e
            L1c:
                r1 = 1
                goto L1f
            L1e:
                r1 = 0
            L1f:
                if (r1 != 0) goto L3f
                int r2 = r6.i
                if (r2 >= r0) goto L3f
                int r2 = r0 - r2
                long r4 = (long) r2
                long r4 = java.lang.Math.min(r4, r8)
                int r2 = (int) r4
                byte[] r4 = r6.e
                int r5 = r6.i
                int r2 = r7.read(r4, r5, r2)
                r4 = -1
                if (r2 != r4) goto L39
                goto L1c
            L39:
                int r4 = r6.i
                int r4 = r4 + r2
                r6.i = r4
                goto L1f
            L3f:
                int r7 = r6.i
                o.wx8 r8 = r6.c
                int r8 = r8.e
                int r7 = r7 / r8
                if (r7 <= 0) goto L77
                byte[] r8 = r6.e
                o.em5 r9 = r6.f
                r6.d(r8, r7, r9)
                int r8 = r6.i
                o.wx8 r9 = r6.c
                int r9 = r9.e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.i = r8
                o.em5 r7 = r6.f
                int r7 = r7.d()
                o.x68 r8 = r6.b
                o.em5 r9 = r6.f
                r8.d(r9, r7)
                int r8 = r6.k
                int r8 = r8 + r7
                r6.k = r8
                int r7 = r6.f(r8)
                int r8 = r6.g
                if (r7 < r8) goto L77
                r6.i(r8)
            L77:
                if (r1 == 0) goto L84
                int r7 = r6.k
                int r7 = r6.f(r7)
                if (r7 <= 0) goto L84
                r6.i(r7)
            L84:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: o.vx8.a.a(o.mb2, long):boolean");
        }

        @Override // o.vx8.b
        public void b(int i, long j) {
            this.a.h(new yx8(this.c, this.d, i, j));
            this.b.c(this.h);
        }

        @Override // o.vx8.b
        public void c(long j) {
            this.i = 0;
            this.j = j;
            this.k = 0;
            this.l = 0L;
        }

        public final void d(byte[] bArr, int i, em5 em5Var) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.c.b; i3++) {
                    e(bArr, i2, i3, em5Var.a);
                }
            }
            em5Var.I(g(this.d * i));
        }

        public final void e(byte[] bArr, int i, int i2, byte[] bArr2) {
            int i3;
            wx8 wx8Var = this.c;
            int i4 = wx8Var.e;
            int i5 = wx8Var.b;
            int i6 = (i * i4) + (i2 * 4);
            int i7 = (i5 * 4) + i6;
            int i8 = (i4 / i5) - 4;
            int i9 = (short) (((bArr[i6 + 1] & 255) << 8) | (bArr[i6] & 255));
            int min = Math.min(bArr[i6 + 2] & 255, 88);
            int i10 = n[min];
            int i11 = ((i * this.d * i5) + i2) * 2;
            bArr2[i11] = (byte) (i9 & 255);
            bArr2[i11 + 1] = (byte) (i9 >> 8);
            for (int i12 = 0; i12 < i8 * 2; i12++) {
                byte b = bArr[((i12 / 8) * i5 * 4) + i7 + ((i12 / 2) % 4)];
                int i13 = b & 255;
                if (i12 % 2 == 0) {
                    i3 = b & 15;
                } else {
                    i3 = i13 >> 4;
                }
                int i14 = ((((i3 & 7) * 2) + 1) * i10) >> 3;
                if ((i3 & 8) != 0) {
                    i14 = -i14;
                }
                i9 = ni8.r(i9 + i14, -32768, 32767);
                i11 += i5 * 2;
                bArr2[i11] = (byte) (i9 & 255);
                bArr2[i11 + 1] = (byte) (i9 >> 8);
                int i15 = min + m[i3];
                int[] iArr = n;
                min = ni8.r(i15, 0, iArr.length - 1);
                i10 = iArr[min];
            }
        }

        public final int f(int i) {
            return i / (this.c.b * 2);
        }

        public final int g(int i) {
            return h(i, this.c.b);
        }

        public final void i(int i) {
            long E0 = this.j + ni8.E0(this.l, 1000000L, this.c.c);
            int g = g(i);
            this.b.a(E0, 1, g, this.k - g, null);
            this.l += i;
            this.k -= g;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        boolean a(mb2 mb2Var, long j);

        void b(int i, long j);

        void c(long j);
    }

    /* loaded from: classes2.dex */
    public static final class c implements b {
        public final tb2 a;
        public final x68 b;
        public final wx8 c;
        public final Format d;
        public final int e;
        public long f;
        public int g;
        public long h;

        public c(tb2 tb2Var, x68 x68Var, wx8 wx8Var, String str, int i) {
            this.a = tb2Var;
            this.b = x68Var;
            this.c = wx8Var;
            int i2 = (wx8Var.b * wx8Var.f) / 8;
            if (wx8Var.e == i2) {
                int max = Math.max(i2, (wx8Var.c * i2) / 10);
                this.e = max;
                int i3 = wx8Var.c;
                this.d = Format.A(null, str, null, i2 * i3 * 8, max, wx8Var.b, i3, i, null, null, 0, null);
                return;
            }
            throw new ParserException("Expected block size: " + i2 + "; got: " + wx8Var.e);
        }

        @Override // o.vx8.b
        public boolean a(mb2 mb2Var, long j) {
            int i;
            wx8 wx8Var;
            int i2;
            int i3;
            long j2 = j;
            while (true) {
                i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (i <= 0 || (i2 = this.g) >= (i3 = this.e)) {
                    break;
                }
                int b = this.b.b(mb2Var, (int) Math.min(i3 - i2, j2), true);
                if (b == -1) {
                    j2 = 0;
                } else {
                    this.g += b;
                    j2 -= b;
                }
            }
            int i4 = this.c.e;
            int i5 = this.g / i4;
            if (i5 > 0) {
                int i6 = i5 * i4;
                int i7 = this.g - i6;
                this.b.a(this.f + ni8.E0(this.h, 1000000L, wx8Var.c), 1, i6, i7, null);
                this.h += i5;
                this.g = i7;
            }
            if (i <= 0) {
                return true;
            }
            return false;
        }

        @Override // o.vx8.b
        public void b(int i, long j) {
            this.a.h(new yx8(this.c, 1, i, j));
            this.b.c(this.d);
        }

        @Override // o.vx8.b
        public void c(long j) {
            this.f = j;
            this.g = 0;
            this.h = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] f() {
        return new Extractor[]{new vx8()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        if (xx8.a(mb2Var) != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.a = tb2Var;
        this.b = tb2Var.track(0, 1);
        tb2Var.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        boolean z;
        e();
        if (this.c == null) {
            wx8 a2 = xx8.a(mb2Var);
            if (a2 != null) {
                int i = a2.a;
                if (i == 17) {
                    this.c = new a(this.a, this.b, a2);
                } else if (i == 6) {
                    this.c = new c(this.a, this.b, a2, MimeTypes.AUDIO_ALAW, -1);
                } else if (i == 7) {
                    this.c = new c(this.a, this.b, a2, MimeTypes.AUDIO_MLAW, -1);
                } else {
                    int a3 = zx8.a(i, a2.f);
                    if (a3 != 0) {
                        this.c = new c(this.a, this.b, a2, MimeTypes.AUDIO_RAW, a3);
                    } else {
                        throw new ParserException("Unsupported WAV format type: " + a2.a);
                    }
                }
            } else {
                throw new ParserException("Unsupported or unrecognized wav header.");
            }
        }
        if (this.d == -1) {
            Pair b2 = xx8.b(mb2Var);
            this.d = ((Long) b2.first).intValue();
            long longValue = ((Long) b2.second).longValue();
            this.e = longValue;
            this.c.b(this.d, longValue);
        } else if (mb2Var.getPosition() == 0) {
            mb2Var.skipFully(this.d);
        }
        if (this.e != -1) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        if (this.c.a(mb2Var, this.e - mb2Var.getPosition())) {
            return -1;
        }
        return 0;
    }

    public final void e() {
        ju.i(this.b);
        ni8.j(this.a);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        b bVar = this.c;
        if (bVar != null) {
            bVar.c(j2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }
}
