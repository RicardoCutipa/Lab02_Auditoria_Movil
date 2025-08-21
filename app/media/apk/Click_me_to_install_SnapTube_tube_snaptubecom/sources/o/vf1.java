package o;

import java.io.EOFException;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class vf1 implements mb2 {
    public final com.google.android.exoplayer2.upstream.a b;
    public final long c;
    public long d;
    public int f;
    public int g;
    public byte[] e = new byte[65536];
    public final byte[] a = new byte[4096];

    public vf1(com.google.android.exoplayer2.upstream.a aVar, long j, long j2) {
        this.b = aVar;
        this.d = j;
        this.c = j2;
    }

    @Override // o.mb2
    public int a(byte[] bArr, int i, int i2) {
        int min;
        c(i2);
        int i3 = this.g;
        int i4 = this.f;
        int i5 = i3 - i4;
        if (i5 == 0) {
            min = d(this.e, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            this.g += min;
        } else {
            min = Math.min(i2, i5);
        }
        System.arraycopy(this.e, this.f, bArr, i, min);
        this.f += min;
        return min;
    }

    @Override // o.mb2
    public boolean advancePeekPosition(int i, boolean z) {
        c(i);
        int i2 = this.g - this.f;
        while (i2 < i) {
            i2 = d(this.e, this.f, i, i2, z);
            if (i2 == -1) {
                return false;
            }
            this.g = this.f + i2;
        }
        this.f += i;
        return true;
    }

    public final void b(int i) {
        if (i != -1) {
            this.d += i;
        }
    }

    public final void c(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, ni8.r(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    public final int d(byte[] bArr, int i, int i2, int i3, boolean z) {
        if (!Thread.interrupted()) {
            int read = this.b.read(bArr, i + i3, i2 - i3);
            if (read == -1) {
                if (i3 == 0 && z) {
                    return -1;
                }
                throw new EOFException();
            }
            return i3 + read;
        }
        throw new InterruptedException();
    }

    public final int e(byte[] bArr, int i, int i2) {
        int i3 = this.g;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.e, 0, bArr, i, min);
        h(min);
        return min;
    }

    public final int f(int i) {
        int min = Math.min(this.g, i);
        h(min);
        return min;
    }

    public boolean g(int i, boolean z) {
        int f = f(i);
        while (f < i && f != -1) {
            f = d(this.a, -f, Math.min(i, this.a.length + f), f, z);
        }
        b(f);
        if (f != -1) {
            return true;
        }
        return false;
    }

    @Override // o.mb2
    public long getLength() {
        return this.c;
    }

    @Override // o.mb2
    public long getPeekPosition() {
        return this.d + this.f;
    }

    @Override // o.mb2
    public long getPosition() {
        return this.d;
    }

    public final void h(int i) {
        byte[] bArr;
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr2 = this.e;
        if (i2 < bArr2.length - 524288) {
            bArr = new byte[65536 + i2];
        } else {
            bArr = bArr2;
        }
        System.arraycopy(bArr2, i, bArr, 0, i2);
        this.e = bArr;
    }

    @Override // o.mb2
    public boolean peekFully(byte[] bArr, int i, int i2, boolean z) {
        if (advancePeekPosition(i2, z)) {
            System.arraycopy(this.e, this.f - i2, bArr, i, i2);
            return true;
        }
        return false;
    }

    @Override // o.mb2
    public int read(byte[] bArr, int i, int i2) {
        int e = e(bArr, i, i2);
        if (e == 0) {
            e = d(bArr, i, i2, 0, true);
        }
        b(e);
        return e;
    }

    @Override // o.mb2
    public boolean readFully(byte[] bArr, int i, int i2, boolean z) {
        int e = e(bArr, i, i2);
        while (e < i2 && e != -1) {
            e = d(bArr, i, i2, e, z);
        }
        b(e);
        return e != -1;
    }

    @Override // o.mb2
    public void resetPeekPosition() {
        this.f = 0;
    }

    @Override // o.mb2
    public int skip(int i) {
        int f = f(i);
        if (f == 0) {
            byte[] bArr = this.a;
            f = d(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        b(f);
        return f;
    }

    @Override // o.mb2
    public void skipFully(int i) {
        g(i, false);
    }

    @Override // o.mb2
    public void peekFully(byte[] bArr, int i, int i2) {
        peekFully(bArr, i, i2, false);
    }

    @Override // o.mb2
    public void readFully(byte[] bArr, int i, int i2) {
        readFully(bArr, i, i2, false);
    }

    @Override // o.mb2
    public void advancePeekPosition(int i) {
        advancePeekPosition(i, false);
    }
}
