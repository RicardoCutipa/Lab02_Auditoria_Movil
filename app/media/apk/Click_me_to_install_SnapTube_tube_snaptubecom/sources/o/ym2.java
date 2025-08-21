package o;

import java.util.Arrays;
import o.qp7;
/* loaded from: classes2.dex */
public final class ym2 extends qp7 {
    public an2 n;

    /* renamed from: o  reason: collision with root package name */
    public a f686o;

    /* loaded from: classes2.dex */
    public class a implements be5 {
        public long a = -1;
        public long b = -1;

        public a() {
        }

        @Override // o.be5
        public long a(mb2 mb2Var) {
            long j = this.b;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.b = -1L;
            return j2;
        }

        public void b(long j) {
            this.a = j;
        }

        @Override // o.be5
        public h17 createSeekMap() {
            boolean z;
            if (this.a != -1) {
                z = true;
            } else {
                z = false;
            }
            ju.g(z);
            return new zm2(ym2.this.n, this.a);
        }

        @Override // o.be5
        public void startSeek(long j) {
            ju.e(ym2.this.n.k);
            long[] jArr = ym2.this.n.k.a;
            this.b = jArr[ni8.i(jArr, j, true, true)];
        }
    }

    public static boolean n(byte[] bArr) {
        if (bArr[0] != -1) {
            return false;
        }
        return true;
    }

    public static boolean o(em5 em5Var) {
        if (em5Var.a() >= 5 && em5Var.z() == 127 && em5Var.B() == 1179402563) {
            return true;
        }
        return false;
    }

    @Override // o.qp7
    public long e(em5 em5Var) {
        if (!n(em5Var.a)) {
            return -1L;
        }
        return m(em5Var);
    }

    @Override // o.qp7
    public boolean h(em5 em5Var, long j, qp7.b bVar) {
        byte[] bArr = em5Var.a;
        if (this.n == null) {
            this.n = new an2(bArr, 17);
            bVar.a = this.n.i(Arrays.copyOfRange(bArr, 9, em5Var.d()), null);
            return true;
        } else if ((bArr[0] & Byte.MAX_VALUE) == 3) {
            this.f686o = new a();
            this.n = this.n.c(xm2.h(em5Var));
            return true;
        } else if (n(bArr)) {
            a aVar = this.f686o;
            if (aVar != null) {
                aVar.b(j);
                bVar.b = this.f686o;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override // o.qp7
    public void j(boolean z) {
        super.j(z);
        if (z) {
            this.n = null;
            this.f686o = null;
        }
    }

    public final int m(em5 em5Var) {
        int i = (em5Var.a[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            em5Var.N(4);
            em5Var.G();
        }
        int j = wm2.j(em5Var, i);
        em5Var.M(0);
        return j;
    }
}
