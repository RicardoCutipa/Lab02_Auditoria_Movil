package o;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import o.an2;
import o.ei3;
/* loaded from: classes2.dex */
public abstract class xm2 {

    /* loaded from: classes2.dex */
    public static final class a {
        public an2 a;

        public a(an2 an2Var) {
            this.a = an2Var;
        }
    }

    public static boolean a(mb2 mb2Var) {
        em5 em5Var = new em5(4);
        mb2Var.peekFully(em5Var.a, 0, 4);
        if (em5Var.B() != 1716281667) {
            return false;
        }
        return true;
    }

    public static int b(mb2 mb2Var) {
        mb2Var.resetPeekPosition();
        em5 em5Var = new em5(2);
        mb2Var.peekFully(em5Var.a, 0, 2);
        int F = em5Var.F();
        if ((F >> 2) == 16382) {
            mb2Var.resetPeekPosition();
            return F;
        }
        mb2Var.resetPeekPosition();
        throw new ParserException("First frame does not start with sync code.");
    }

    public static Metadata c(mb2 mb2Var, boolean z) {
        ei3.a aVar;
        if (z) {
            aVar = null;
        } else {
            aVar = ei3.b;
        }
        Metadata a2 = new fi3().a(mb2Var, aVar);
        if (a2 == null || a2.d() == 0) {
            return null;
        }
        return a2;
    }

    public static Metadata d(mb2 mb2Var, boolean z) {
        mb2Var.resetPeekPosition();
        long peekPosition = mb2Var.getPeekPosition();
        Metadata c = c(mb2Var, z);
        mb2Var.skipFully((int) (mb2Var.getPeekPosition() - peekPosition));
        return c;
    }

    public static boolean e(mb2 mb2Var, a aVar) {
        mb2Var.resetPeekPosition();
        dm5 dm5Var = new dm5(new byte[4]);
        mb2Var.peekFully(dm5Var.a, 0, 4);
        boolean g = dm5Var.g();
        int h = dm5Var.h(7);
        int h2 = dm5Var.h(24) + 4;
        if (h == 0) {
            aVar.a = i(mb2Var);
        } else {
            an2 an2Var = aVar.a;
            if (an2Var != null) {
                if (h == 3) {
                    aVar.a = an2Var.c(g(mb2Var, h2));
                } else if (h == 4) {
                    aVar.a = an2Var.d(k(mb2Var, h2));
                } else if (h == 6) {
                    aVar.a = an2Var.b(Collections.singletonList(f(mb2Var, h2)));
                } else {
                    mb2Var.skipFully(h2);
                }
            } else {
                throw new IllegalArgumentException();
            }
        }
        return g;
    }

    public static PictureFrame f(mb2 mb2Var, int i) {
        em5 em5Var = new em5(i);
        mb2Var.readFully(em5Var.a, 0, i);
        em5Var.N(4);
        int k = em5Var.k();
        String x = em5Var.x(em5Var.k(), Charset.forName(C.ASCII_NAME));
        String w = em5Var.w(em5Var.k());
        int k2 = em5Var.k();
        int k3 = em5Var.k();
        int k4 = em5Var.k();
        int k5 = em5Var.k();
        int k6 = em5Var.k();
        byte[] bArr = new byte[k6];
        em5Var.h(bArr, 0, k6);
        return new PictureFrame(k, x, w, k2, k3, k4, k5, bArr);
    }

    public static an2.a g(mb2 mb2Var, int i) {
        em5 em5Var = new em5(i);
        mb2Var.readFully(em5Var.a, 0, i);
        return h(em5Var);
    }

    public static an2.a h(em5 em5Var) {
        em5Var.N(1);
        int C = em5Var.C();
        long c = em5Var.c() + C;
        int i = C / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long s = em5Var.s();
            if (s == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = s;
            jArr2[i2] = em5Var.s();
            em5Var.N(2);
            i2++;
        }
        em5Var.N((int) (c - em5Var.c()));
        return new an2.a(jArr, jArr2);
    }

    public static an2 i(mb2 mb2Var) {
        byte[] bArr = new byte[38];
        mb2Var.readFully(bArr, 0, 38);
        return new an2(bArr, 4);
    }

    public static void j(mb2 mb2Var) {
        em5 em5Var = new em5(4);
        mb2Var.readFully(em5Var.a, 0, 4);
        if (em5Var.B() == 1716281667) {
            return;
        }
        throw new ParserException("Failed to read FLAC stream marker.");
    }

    public static List k(mb2 mb2Var, int i) {
        em5 em5Var = new em5(i);
        mb2Var.readFully(em5Var.a, 0, i);
        em5Var.N(4);
        return Arrays.asList(zv8.i(em5Var, false, false).b);
    }
}
