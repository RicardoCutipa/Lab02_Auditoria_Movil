package o;

import java.util.Arrays;
/* loaded from: classes2.dex */
public final class k38 {
    public long[] a;
    public Object[] b;
    public int c;
    public int d;

    public k38() {
        this(10);
    }

    public static Object[] f(int i) {
        return new Object[i];
    }

    public synchronized void a(long j, Object obj) {
        d(j);
        e();
        b(j, obj);
    }

    public final void b(long j, Object obj) {
        int i = this.c;
        int i2 = this.d;
        Object[] objArr = this.b;
        int length = (i + i2) % objArr.length;
        this.a[length] = j;
        objArr[length] = obj;
        this.d = i2 + 1;
    }

    public synchronized void c() {
        this.c = 0;
        this.d = 0;
        Arrays.fill(this.b, (Object) null);
    }

    public final void d(long j) {
        int i = this.d;
        if (i > 0) {
            if (j <= this.a[((this.c + i) - 1) % this.b.length]) {
                c();
            }
        }
    }

    public final void e() {
        int length = this.b.length;
        if (this.d < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        Object[] f = f(i);
        int i2 = this.c;
        int i3 = length - i2;
        System.arraycopy(this.a, i2, jArr, 0, i3);
        System.arraycopy(this.b, this.c, f, 0, i3);
        int i4 = this.c;
        if (i4 > 0) {
            System.arraycopy(this.a, 0, jArr, i3, i4);
            System.arraycopy(this.b, 0, f, i3, this.c);
        }
        this.a = jArr;
        this.b = f;
        this.c = 0;
    }

    public synchronized Object g(long j) {
        return h(j, false);
    }

    public final Object h(long j, boolean z) {
        long j2 = Long.MAX_VALUE;
        Object obj = null;
        while (true) {
            int i = this.d;
            if (i <= 0) {
                break;
            }
            long[] jArr = this.a;
            int i2 = this.c;
            long j3 = j - jArr[i2];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            Object[] objArr = this.b;
            obj = objArr[i2];
            objArr[i2] = null;
            this.c = (i2 + 1) % objArr.length;
            this.d = i - 1;
            j2 = j3;
        }
        return obj;
    }

    public synchronized Object i(long j) {
        return h(j, true);
    }

    public k38(int i) {
        this.a = new long[i];
        this.b = f(i);
    }
}
