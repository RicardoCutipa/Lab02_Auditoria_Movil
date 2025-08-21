package o;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
/* loaded from: classes2.dex */
public final class ei3 implements gs4 {
    public static final a b = new a() { // from class: o.di3
        @Override // o.ei3.a
        public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
            boolean y;
            y = ei3.y(i, i2, i3, i4, i5);
            return y;
        }
    };
    public final a a;

    /* loaded from: classes2.dex */
    public interface a {
        boolean evaluate(int i, int i2, int i3, int i4, int i5);
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final int a;
        public final boolean b;
        public final int c;

        public b(int i, boolean z, int i2) {
            this.a = i;
            this.b = z;
            this.c = i2;
        }
    }

    public ei3() {
        this(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0079, code lost:
        if ((r10 & 1) != 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0087, code lost:
        if ((r10 & 128) != 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A(o.em5 r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r18.c()
        L8:
            int r3 = r18.a()     // Catch: java.lang.Throwable -> L22
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lac
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L25
            int r7 = r18.k()     // Catch: java.lang.Throwable -> L22
            long r8 = r18.B()     // Catch: java.lang.Throwable -> L22
            int r10 = r18.F()     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r0 = move-exception
            goto Lb0
        L25:
            int r7 = r18.C()     // Catch: java.lang.Throwable -> L22
            int r8 = r18.C()     // Catch: java.lang.Throwable -> L22
            long r8 = (long) r8
            r10 = 0
        L2f:
            r11 = 0
            if (r7 != 0) goto L3d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3d
            if (r10 != 0) goto L3d
            r1.M(r2)
            return r4
        L3d:
            r7 = 4
            if (r0 != r7) goto L6e
            if (r21 != 0) goto L6e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 == 0) goto L4e
            r1.M(r2)
            return r6
        L4e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6e:
            if (r0 != r7) goto L7c
            r3 = r10 & 64
            if (r3 == 0) goto L76
            r3 = 1
            goto L77
        L76:
            r3 = 0
        L77:
            r7 = r10 & 1
            if (r7 == 0) goto L8b
            goto L8c
        L7c:
            if (r0 != r3) goto L8a
            r3 = r10 & 32
            if (r3 == 0) goto L84
            r3 = 1
            goto L85
        L84:
            r3 = 0
        L85:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L8b
            goto L8c
        L8a:
            r3 = 0
        L8b:
            r4 = 0
        L8c:
            if (r4 == 0) goto L90
            int r3 = r3 + 4
        L90:
            long r3 = (long) r3
            int r7 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r7 >= 0) goto L99
            r1.M(r2)
            return r6
        L99:
            int r3 = r18.a()     // Catch: java.lang.Throwable -> L22
            long r3 = (long) r3
            int r7 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r7 >= 0) goto La6
            r1.M(r2)
            return r6
        La6:
            int r3 = (int) r8
            r1.N(r3)     // Catch: java.lang.Throwable -> L22
            goto L8
        Lac:
            r1.M(r2)
            return r4
        Lb0:
            r1.M(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ei3.A(o.em5, int, int, boolean):boolean");
    }

    public static byte[] c(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return ni8.f;
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    public static ApicFrame e(em5 em5Var, int i, int i2) {
        int x;
        String Q0;
        int z = em5Var.z();
        String u = u(z);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        em5Var.h(bArr, 0, i3);
        if (i2 == 2) {
            Q0 = "image/" + ni8.Q0(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(Q0)) {
                Q0 = "image/jpeg";
            }
            x = 2;
        } else {
            x = x(bArr, 0);
            Q0 = ni8.Q0(new String(bArr, 0, x, "ISO-8859-1"));
            if (Q0.indexOf(47) == -1) {
                Q0 = "image/" + Q0;
            }
        }
        int i4 = x + 2;
        int w = w(bArr, i4, z);
        return new ApicFrame(Q0, new String(bArr, i4, w - i4, u), bArr[x + 1] & 255, c(bArr, w + t(z), i3));
    }

    public static BinaryFrame f(em5 em5Var, int i, String str) {
        byte[] bArr = new byte[i];
        em5Var.h(bArr, 0, i);
        return new BinaryFrame(str, bArr);
    }

    public static ChapterFrame g(em5 em5Var, int i, int i2, boolean z, int i3, a aVar) {
        long j;
        long j2;
        int c = em5Var.c();
        int x = x(em5Var.a, c);
        String str = new String(em5Var.a, c, x - c, "ISO-8859-1");
        em5Var.M(x + 1);
        int k = em5Var.k();
        int k2 = em5Var.k();
        long B = em5Var.B();
        if (B == 4294967295L) {
            j = -1;
        } else {
            j = B;
        }
        long B2 = em5Var.B();
        if (B2 == 4294967295L) {
            j2 = -1;
        } else {
            j2 = B2;
        }
        ArrayList arrayList = new ArrayList();
        int i4 = c + i;
        while (em5Var.c() < i4) {
            Id3Frame j3 = j(i2, em5Var, z, i3, aVar);
            if (j3 != null) {
                arrayList.add(j3);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterFrame(str, k, k2, j, j2, id3FrameArr);
    }

    public static ChapterTocFrame h(em5 em5Var, int i, int i2, boolean z, int i3, a aVar) {
        boolean z2;
        boolean z3;
        int c = em5Var.c();
        int x = x(em5Var.a, c);
        String str = new String(em5Var.a, c, x - c, "ISO-8859-1");
        em5Var.M(x + 1);
        int z4 = em5Var.z();
        if ((z4 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((z4 & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int z5 = em5Var.z();
        String[] strArr = new String[z5];
        for (int i4 = 0; i4 < z5; i4++) {
            int c2 = em5Var.c();
            int x2 = x(em5Var.a, c2);
            strArr[i4] = new String(em5Var.a, c2, x2 - c2, "ISO-8859-1");
            em5Var.M(x2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = c + i;
        while (em5Var.c() < i5) {
            Id3Frame j = j(i2, em5Var, z, i3, aVar);
            if (j != null) {
                arrayList.add(j);
            }
        }
        Id3Frame[] id3FrameArr = new Id3Frame[arrayList.size()];
        arrayList.toArray(id3FrameArr);
        return new ChapterTocFrame(str, z2, z3, strArr, id3FrameArr);
    }

    public static CommentFrame i(em5 em5Var, int i) {
        if (i < 4) {
            return null;
        }
        int z = em5Var.z();
        String u = u(z);
        byte[] bArr = new byte[3];
        em5Var.h(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        em5Var.h(bArr2, 0, i2);
        int w = w(bArr2, 0, z);
        String str2 = new String(bArr2, 0, w, u);
        int t = w + t(z);
        return new CommentFrame(str, str2, o(bArr2, t, w(bArr2, t, z), u));
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0190, code lost:
        if (r13 == 67) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.exoplayer2.metadata.id3.Id3Frame j(int r19, o.em5 r20, boolean r21, int r22, o.ei3.a r23) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ei3.j(int, o.em5, boolean, int, o.ei3$a):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    public static GeobFrame k(em5 em5Var, int i) {
        int z = em5Var.z();
        String u = u(z);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        em5Var.h(bArr, 0, i2);
        int x = x(bArr, 0);
        String str = new String(bArr, 0, x, "ISO-8859-1");
        int i3 = x + 1;
        int w = w(bArr, i3, z);
        String o2 = o(bArr, i3, w, u);
        int t = w + t(z);
        int w2 = w(bArr, t, z);
        return new GeobFrame(str, o2, o(bArr, t, w2, u), c(bArr, w2 + t(z), i2));
    }

    public static b l(em5 em5Var) {
        int C;
        boolean z = false;
        if (em5Var.a() < 10) {
            ga4.i("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        if (em5Var.C() != 4801587) {
            ga4.i("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(C)));
            return null;
        }
        int z2 = em5Var.z();
        em5Var.N(1);
        int z3 = em5Var.z();
        int y = em5Var.y();
        if (z2 == 2) {
            if ((z3 & 64) != 0) {
                ga4.i("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (z2 == 3) {
            if ((z3 & 64) != 0) {
                int k = em5Var.k();
                em5Var.N(k);
                y -= k + 4;
            }
        } else if (z2 == 4) {
            if ((z3 & 64) != 0) {
                int y2 = em5Var.y();
                em5Var.N(y2 - 4);
                y -= y2;
            }
            if ((z3 & 16) != 0) {
                y -= 10;
            }
        } else {
            ga4.i("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + z2);
            return null;
        }
        if (z2 < 4 && (z3 & 128) != 0) {
            z = true;
        }
        return new b(z2, z, y);
    }

    public static MlltFrame m(em5 em5Var, int i) {
        int F = em5Var.F();
        int C = em5Var.C();
        int C2 = em5Var.C();
        int z = em5Var.z();
        int z2 = em5Var.z();
        dm5 dm5Var = new dm5();
        dm5Var.l(em5Var);
        int i2 = ((i - 10) * 8) / (z + z2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int h = dm5Var.h(z);
            int h2 = dm5Var.h(z2);
            iArr[i3] = h;
            iArr2[i3] = h2;
        }
        return new MlltFrame(F, C, C2, iArr, iArr2);
    }

    public static PrivFrame n(em5 em5Var, int i) {
        byte[] bArr = new byte[i];
        em5Var.h(bArr, 0, i);
        int x = x(bArr, 0);
        return new PrivFrame(new String(bArr, 0, x, "ISO-8859-1"), c(bArr, x + 1, i));
    }

    public static String o(byte[] bArr, int i, int i2, String str) {
        if (i2 > i && i2 <= bArr.length) {
            return new String(bArr, i, i2 - i, str);
        }
        return "";
    }

    public static TextInformationFrame p(em5 em5Var, int i, String str) {
        if (i < 1) {
            return null;
        }
        int z = em5Var.z();
        String u = u(z);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        em5Var.h(bArr, 0, i2);
        return new TextInformationFrame(str, null, new String(bArr, 0, w(bArr, 0, z), u));
    }

    public static TextInformationFrame q(em5 em5Var, int i) {
        if (i < 1) {
            return null;
        }
        int z = em5Var.z();
        String u = u(z);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        em5Var.h(bArr, 0, i2);
        int w = w(bArr, 0, z);
        String str = new String(bArr, 0, w, u);
        int t = w + t(z);
        return new TextInformationFrame("TXXX", str, o(bArr, t, w(bArr, t, z), u));
    }

    public static UrlLinkFrame r(em5 em5Var, int i, String str) {
        byte[] bArr = new byte[i];
        em5Var.h(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, x(bArr, 0), "ISO-8859-1"));
    }

    public static UrlLinkFrame s(em5 em5Var, int i) {
        if (i < 1) {
            return null;
        }
        int z = em5Var.z();
        String u = u(z);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        em5Var.h(bArr, 0, i2);
        int w = w(bArr, 0, z);
        String str = new String(bArr, 0, w, u);
        int t = w + t(z);
        return new UrlLinkFrame("WXXX", str, o(bArr, t, x(bArr, t), "ISO-8859-1"));
    }

    public static int t(int i) {
        if (i != 0 && i != 3) {
            return 2;
        }
        return 1;
    }

    public static String u(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "ISO-8859-1";
                }
                return "UTF-8";
            }
            return "UTF-16BE";
        }
        return C.UTF16_NAME;
    }

    public static String v(int i, int i2, int i3, int i4, int i5) {
        if (i == 2) {
            return String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int w(byte[] bArr, int i, int i2) {
        int x = x(bArr, i);
        if (i2 != 0 && i2 != 3) {
            while (x < bArr.length - 1) {
                if (x % 2 == 0 && bArr[x + 1] == 0) {
                    return x;
                }
                x = x(bArr, x + 1);
            }
            return bArr.length;
        }
        return x;
    }

    public static int x(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static /* synthetic */ boolean y(int i, int i2, int i3, int i4, int i5) {
        return false;
    }

    public static int z(em5 em5Var, int i) {
        byte[] bArr = em5Var.a;
        int c = em5Var.c();
        int i2 = c;
        while (true) {
            int i3 = i2 + 1;
            if (i3 < c + i) {
                if ((bArr[i2] & 255) == 255 && bArr[i3] == 0) {
                    System.arraycopy(bArr, i2 + 2, bArr, i3, (i - (i2 - c)) - 2);
                    i--;
                }
                i2 = i3;
            } else {
                return i;
            }
        }
    }

    @Override // o.gs4
    public Metadata a(is4 is4Var) {
        ByteBuffer byteBuffer = (ByteBuffer) ju.e(is4Var.c);
        return d(byteBuffer.array(), byteBuffer.limit());
    }

    public Metadata d(byte[] bArr, int i) {
        int i2;
        ArrayList arrayList = new ArrayList();
        em5 em5Var = new em5(bArr, i);
        b l = l(em5Var);
        if (l == null) {
            return null;
        }
        int c = em5Var.c();
        if (l.a == 2) {
            i2 = 6;
        } else {
            i2 = 10;
        }
        int i3 = l.c;
        if (l.b) {
            i3 = z(em5Var, l.c);
        }
        em5Var.L(c + i3);
        boolean z = false;
        if (!A(em5Var, l.a, i2, false)) {
            if (l.a == 4 && A(em5Var, 4, i2, true)) {
                z = true;
            } else {
                ga4.i("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + l.a);
                return null;
            }
        }
        while (em5Var.a() >= i2) {
            Id3Frame j = j(l.a, em5Var, z, i2, this.a);
            if (j != null) {
                arrayList.add(j);
            }
        }
        return new Metadata(arrayList);
    }

    public ei3(a aVar) {
        this.a = aVar;
    }
}
