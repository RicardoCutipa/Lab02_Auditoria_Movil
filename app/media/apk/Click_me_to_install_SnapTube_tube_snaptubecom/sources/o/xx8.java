package o;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
/* loaded from: classes2.dex */
public abstract class xx8 {

    /* loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public final long b;

        public a(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public static a a(mb2 mb2Var, em5 em5Var) {
            mb2Var.peekFully(em5Var.a, 0, 8);
            em5Var.M(0);
            return new a(em5Var.k(), em5Var.p());
        }
    }

    public static wx8 a(mb2 mb2Var) {
        boolean z;
        byte[] bArr;
        ju.e(mb2Var);
        em5 em5Var = new em5(16);
        if (a.a(mb2Var, em5Var).a != 1380533830) {
            return null;
        }
        mb2Var.peekFully(em5Var.a, 0, 4);
        em5Var.M(0);
        int k = em5Var.k();
        if (k != 1463899717) {
            ga4.c("WavHeaderReader", "Unsupported RIFF format: " + k);
            return null;
        }
        a a2 = a.a(mb2Var, em5Var);
        while (a2.a != 1718449184) {
            mb2Var.advancePeekPosition((int) a2.b);
            a2 = a.a(mb2Var, em5Var);
        }
        if (a2.b >= 16) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        mb2Var.peekFully(em5Var.a, 0, 16);
        em5Var.M(0);
        int r = em5Var.r();
        int r2 = em5Var.r();
        int q = em5Var.q();
        int q2 = em5Var.q();
        int r3 = em5Var.r();
        int r4 = em5Var.r();
        int i = ((int) a2.b) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            mb2Var.peekFully(bArr2, 0, i);
            bArr = bArr2;
        } else {
            bArr = ni8.f;
        }
        return new wx8(r, r2, q, q2, r3, r4, bArr);
    }

    public static Pair b(mb2 mb2Var) {
        ju.e(mb2Var);
        mb2Var.resetPeekPosition();
        em5 em5Var = new em5(8);
        a a2 = a.a(mb2Var, em5Var);
        while (true) {
            int i = a2.a;
            if (i != 1684108385) {
                if (i != 1380533830 && i != 1718449184) {
                    ga4.i("WavHeaderReader", "Ignoring unknown WAV chunk: " + a2.a);
                }
                long j = a2.b + 8;
                if (a2.a == 1380533830) {
                    j = 12;
                }
                if (j <= 2147483647L) {
                    mb2Var.skipFully((int) j);
                    a2 = a.a(mb2Var, em5Var);
                } else {
                    throw new ParserException("Chunk is too large (~2GB+) to skip; id: " + a2.a);
                }
            } else {
                mb2Var.skipFully(8);
                long position = mb2Var.getPosition();
                long j2 = a2.b + position;
                long length = mb2Var.getLength();
                if (length != -1 && j2 > length) {
                    ga4.i("WavHeaderReader", "Data exceeds input length: " + j2 + ", " + length);
                    j2 = length;
                }
                return Pair.create(Long.valueOf(position), Long.valueOf(j2));
            }
        }
    }
}
