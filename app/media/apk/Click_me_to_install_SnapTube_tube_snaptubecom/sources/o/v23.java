package o;

import com.google.android.exoplayer2.ParserException;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class v23 {
    public final List a;
    public final int b;

    public v23(List list, int i) {
        this.a = list;
        this.b = i;
    }

    public static v23 a(em5 em5Var) {
        List singletonList;
        try {
            em5Var.N(21);
            int z = em5Var.z() & 3;
            int z2 = em5Var.z();
            int c = em5Var.c();
            int i = 0;
            for (int i2 = 0; i2 < z2; i2++) {
                em5Var.N(1);
                int F = em5Var.F();
                for (int i3 = 0; i3 < F; i3++) {
                    int F2 = em5Var.F();
                    i += F2 + 4;
                    em5Var.N(F2);
                }
            }
            em5Var.M(c);
            byte[] bArr = new byte[i];
            int i4 = 0;
            for (int i5 = 0; i5 < z2; i5++) {
                em5Var.N(1);
                int F3 = em5Var.F();
                for (int i6 = 0; i6 < F3; i6++) {
                    int F4 = em5Var.F();
                    byte[] bArr2 = l05.a;
                    System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                    int length = i4 + bArr2.length;
                    System.arraycopy(em5Var.a, em5Var.c(), bArr, length, F4);
                    i4 = length + F4;
                    em5Var.N(F4);
                }
            }
            if (i == 0) {
                singletonList = null;
            } else {
                singletonList = Collections.singletonList(bArr);
            }
            return new v23(singletonList, z + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing HEVC config", e);
        }
    }
}
