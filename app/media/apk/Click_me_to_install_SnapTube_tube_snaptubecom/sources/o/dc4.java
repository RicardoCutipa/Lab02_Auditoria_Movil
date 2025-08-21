package o;

import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public final class dc4 extends ac4 {
    public final long a;
    public final long b;
    public boolean c;
    public long d;

    public dc4(long j, long j2, long j3) {
        this.a = j3;
        this.b = j2;
        boolean z = false;
        int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i <= 0 ? i2 >= 0 : i2 <= 0) {
            z = true;
        }
        this.c = z;
        this.d = z ? j : j2;
    }

    @Override // o.ac4
    public long a() {
        long j = this.d;
        if (j == this.b) {
            if (this.c) {
                this.c = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.d = this.a + j;
        }
        return j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }
}
