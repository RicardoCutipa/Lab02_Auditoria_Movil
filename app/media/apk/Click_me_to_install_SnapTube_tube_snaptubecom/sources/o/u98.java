package o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public abstract class u98 {
    public static int a(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    public static long b(em5 em5Var, int i, int i2) {
        em5Var.M(i);
        if (em5Var.a() < 5) {
            return C.TIME_UNSET;
        }
        int k = em5Var.k();
        if ((8388608 & k) != 0 || ((2096896 & k) >> 8) != i2 || (k & 32) == 0 || em5Var.z() < 7 || em5Var.a() < 7 || (em5Var.z() & 16) != 16) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        em5Var.h(bArr, 0, 6);
        return c(bArr);
    }

    public static long c(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
