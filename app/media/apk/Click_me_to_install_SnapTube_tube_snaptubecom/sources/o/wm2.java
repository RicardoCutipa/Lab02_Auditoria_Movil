package o;

import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
/* loaded from: classes2.dex */
public abstract class wm2 {

    /* loaded from: classes2.dex */
    public static final class a {
        public long a;
    }

    public static boolean a(em5 em5Var, an2 an2Var, int i) {
        int j = j(em5Var, i);
        if (j != -1 && j <= an2Var.b) {
            return true;
        }
        return false;
    }

    public static boolean b(em5 em5Var, int i) {
        if (em5Var.z() == ni8.v(em5Var.a, i, em5Var.c() - 1, 0)) {
            return true;
        }
        return false;
    }

    public static boolean c(em5 em5Var, an2 an2Var, boolean z, a aVar) {
        try {
            long G = em5Var.G();
            if (!z) {
                G *= an2Var.b;
            }
            aVar.a = G;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(em5 em5Var, an2 an2Var, int i, a aVar) {
        boolean z;
        boolean z2;
        int c = em5Var.c();
        long B = em5Var.B();
        long j = B >>> 16;
        if (j != i) {
            return false;
        }
        if ((j & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        int i2 = (int) ((B >> 12) & 15);
        int i3 = (int) ((B >> 8) & 15);
        int i4 = (int) (15 & (B >> 4));
        int i5 = (int) ((B >> 1) & 7);
        if ((B & 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!g(i4, an2Var) || !f(i5, an2Var) || z2 || !c(em5Var, an2Var, z, aVar) || !a(em5Var, an2Var, i2) || !e(em5Var, an2Var, i3) || !b(em5Var, c)) {
            return false;
        }
        return true;
    }

    public static boolean e(em5 em5Var, an2 an2Var, int i) {
        int i2 = an2Var.e;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            if (i == an2Var.f) {
                return true;
            }
            return false;
        } else if (i == 12) {
            if (em5Var.z() * 1000 == i2) {
                return true;
            }
            return false;
        } else if (i > 14) {
            return false;
        } else {
            int F = em5Var.F();
            if (i == 14) {
                F *= 10;
            }
            if (F == i2) {
                return true;
            }
            return false;
        }
    }

    public static boolean f(int i, an2 an2Var) {
        if (i == 0 || i == an2Var.i) {
            return true;
        }
        return false;
    }

    public static boolean g(int i, an2 an2Var) {
        if (i <= 7) {
            if (i != an2Var.g - 1) {
                return false;
            }
            return true;
        } else if (i > 10 || an2Var.g != 2) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean h(mb2 mb2Var, an2 an2Var, int i, a aVar) {
        long peekPosition = mb2Var.getPeekPosition();
        byte[] bArr = new byte[2];
        mb2Var.peekFully(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
            mb2Var.resetPeekPosition();
            mb2Var.advancePeekPosition((int) (peekPosition - mb2Var.getPosition()));
            return false;
        }
        em5 em5Var = new em5(16);
        System.arraycopy(bArr, 0, em5Var.a, 0, 2);
        em5Var.L(xb2.a(mb2Var, em5Var.a, 2, 14));
        mb2Var.resetPeekPosition();
        mb2Var.advancePeekPosition((int) (peekPosition - mb2Var.getPosition()));
        return d(em5Var, an2Var, i, aVar);
    }

    public static long i(mb2 mb2Var, an2 an2Var) {
        int i;
        mb2Var.resetPeekPosition();
        boolean z = true;
        mb2Var.advancePeekPosition(1);
        byte[] bArr = new byte[1];
        mb2Var.peekFully(bArr, 0, 1);
        if ((bArr[0] & 1) != 1) {
            z = false;
        }
        mb2Var.advancePeekPosition(2);
        if (z) {
            i = 7;
        } else {
            i = 6;
        }
        em5 em5Var = new em5(i);
        em5Var.L(xb2.a(mb2Var, em5Var.a, 0, i));
        mb2Var.resetPeekPosition();
        a aVar = new a();
        if (c(em5Var, an2Var, z, aVar)) {
            return aVar.a;
        }
        throw new ParserException();
    }

    public static int j(em5 em5Var, int i) {
        switch (i) {
            case 1:
                return PsExtractor.AUDIO_STREAM;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return em5Var.z() + 1;
            case 7:
                return em5Var.F() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }
}
