package o;

import java.io.EOFException;
import java.io.IOException;
import o.h17;
/* loaded from: classes2.dex */
public final class ug1 implements be5 {
    public final ae5 a = new ae5();
    public final long b;
    public final long c;
    public final qp7 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    /* loaded from: classes2.dex */
    public final class b implements h17 {
        public b() {
        }

        @Override // o.h17
        public long getDurationUs() {
            return ug1.this.d.a(ug1.this.f);
        }

        @Override // o.h17
        public h17.a getSeekPoints(long j) {
            return new h17.a(new j17(j, ni8.s((ug1.this.b + ((ug1.this.d.b(j) * (ug1.this.c - ug1.this.b)) / ug1.this.f)) - 30000, ug1.this.b, ug1.this.c - 1)));
        }

        @Override // o.h17
        public boolean isSeekable() {
            return true;
        }
    }

    public ug1(qp7 qp7Var, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        ju.a(z2);
        this.d = qp7Var;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.e = 0;
            return;
        }
        this.f = j4;
        this.e = 4;
    }

    @Override // o.be5
    public long a(mb2 mb2Var) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return -1L;
                        }
                        throw new IllegalStateException();
                    }
                } else {
                    long g = g(mb2Var);
                    if (g != -1) {
                        return g;
                    }
                    this.e = 3;
                }
                k(mb2Var);
                this.e = 4;
                return -(this.k + 2);
            }
        } else {
            long position = mb2Var.getPosition();
            this.g = position;
            this.e = 1;
            long j = this.c - 65307;
            if (j > position) {
                return j;
            }
        }
        this.f = h(mb2Var);
        this.e = 4;
        return this.g;
    }

    @Override // o.be5
    /* renamed from: f */
    public b createSeekMap() {
        if (this.f == 0) {
            return null;
        }
        return new b();
    }

    public final long g(mb2 mb2Var) {
        long j;
        if (this.i == this.j) {
            return -1L;
        }
        long position = mb2Var.getPosition();
        if (!j(mb2Var, this.j)) {
            long j2 = this.i;
            if (j2 != position) {
                return j2;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.a.a(mb2Var, false);
        mb2Var.resetPeekPosition();
        long j3 = this.h;
        ae5 ae5Var = this.a;
        long j4 = ae5Var.c;
        long j5 = j3 - j4;
        int i = ae5Var.h + ae5Var.i;
        if (0 <= j5 && j5 < 72000) {
            return -1L;
        }
        int i2 = (j5 > 0L ? 1 : (j5 == 0L ? 0 : -1));
        if (i2 < 0) {
            this.j = position;
            this.l = j4;
        } else {
            this.i = mb2Var.getPosition() + i;
            this.k = this.a.c;
        }
        long j6 = this.j;
        long j7 = this.i;
        if (j6 - j7 < 100000) {
            this.j = j7;
            return j7;
        }
        long j8 = i;
        if (i2 <= 0) {
            j = 2;
        } else {
            j = 1;
        }
        long j9 = j8 * j;
        long j10 = this.j;
        long j11 = this.i;
        return ni8.s((mb2Var.getPosition() - j9) + ((j5 * (j10 - j11)) / (this.l - this.k)), j11, j10 - 1);
    }

    public long h(mb2 mb2Var) {
        i(mb2Var);
        this.a.b();
        while ((this.a.b & 4) != 4 && mb2Var.getPosition() < this.c) {
            this.a.a(mb2Var, false);
            ae5 ae5Var = this.a;
            mb2Var.skipFully(ae5Var.h + ae5Var.i);
        }
        return this.a.c;
    }

    public void i(mb2 mb2Var) {
        if (j(mb2Var, this.c)) {
            return;
        }
        throw new EOFException();
    }

    public final boolean j(mb2 mb2Var, long j) {
        int i;
        long min = Math.min(j + 3, this.c);
        int i2 = 2048;
        byte[] bArr = new byte[2048];
        while (true) {
            int i3 = 0;
            if (mb2Var.getPosition() + i2 > min && (i2 = (int) (min - mb2Var.getPosition())) < 4) {
                return false;
            }
            mb2Var.peekFully(bArr, 0, i2, false);
            while (true) {
                i = i2 - 3;
                if (i3 < i) {
                    if (bArr[i3] == 79 && bArr[i3 + 1] == 103 && bArr[i3 + 2] == 103 && bArr[i3 + 3] == 83) {
                        mb2Var.skipFully(i3);
                        return true;
                    }
                    i3++;
                }
            }
            mb2Var.skipFully(i);
        }
    }

    public final void k(mb2 mb2Var) {
        this.a.a(mb2Var, false);
        while (true) {
            ae5 ae5Var = this.a;
            if (ae5Var.c <= this.h) {
                mb2Var.skipFully(ae5Var.h + ae5Var.i);
                this.i = mb2Var.getPosition();
                ae5 ae5Var2 = this.a;
                this.k = ae5Var2.c;
                ae5Var2.a(mb2Var, false);
            } else {
                mb2Var.resetPeekPosition();
                return;
            }
        }
    }

    @Override // o.be5
    public void startSeek(long j) {
        this.h = ni8.s(j, 0L, this.f - 1);
        this.e = 2;
        this.i = this.b;
        this.j = this.c;
        this.k = 0L;
        this.l = this.f;
    }
}
