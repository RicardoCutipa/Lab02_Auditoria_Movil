package o;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.List;
import o.l05;
/* loaded from: classes2.dex */
public final class kz {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public kz(List list, int i, int i2, int i3, float f) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
    }

    public static byte[] a(em5 em5Var) {
        int F = em5Var.F();
        int c = em5Var.c();
        em5Var.N(F);
        return eu0.d(em5Var.a, c, F);
    }

    public static kz b(em5 em5Var) {
        int i;
        int i2;
        float f;
        try {
            em5Var.N(4);
            int z = (em5Var.z() & 3) + 1;
            if (z != 3) {
                ArrayList arrayList = new ArrayList();
                int z2 = em5Var.z() & 31;
                for (int i3 = 0; i3 < z2; i3++) {
                    arrayList.add(a(em5Var));
                }
                int z3 = em5Var.z();
                for (int i4 = 0; i4 < z3; i4++) {
                    arrayList.add(a(em5Var));
                }
                if (z2 > 0) {
                    l05.b i5 = l05.i((byte[]) arrayList.get(0), z, ((byte[]) arrayList.get(0)).length);
                    int i6 = i5.e;
                    int i7 = i5.f;
                    f = i5.g;
                    i = i6;
                    i2 = i7;
                } else {
                    i = -1;
                    i2 = -1;
                    f = 1.0f;
                }
                return new kz(arrayList, z, i, i2, f);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing AVC config", e);
        }
    }
}
