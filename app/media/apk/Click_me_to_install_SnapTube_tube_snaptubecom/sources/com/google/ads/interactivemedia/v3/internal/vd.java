package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;
/* loaded from: classes2.dex */
public final class vd<V> {
    private long[] a;
    private V[] b;
    private int c;
    private int d;

    public vd() {
        this(10);
    }

    public final synchronized void a(long j, V v) {
        try {
            int i = this.d;
            if (i > 0) {
                if (j <= this.a[((this.c + i) - 1) % this.b.length]) {
                    a();
                }
            }
            int length = this.b.length;
            if (this.d >= length) {
                int i2 = length << 1;
                long[] jArr = new long[i2];
                V[] vArr = (V[]) new Object[i2];
                int i3 = this.c;
                int i4 = length - i3;
                System.arraycopy(this.a, i3, jArr, 0, i4);
                System.arraycopy(this.b, this.c, vArr, 0, i4);
                int i5 = this.c;
                if (i5 > 0) {
                    System.arraycopy(this.a, 0, jArr, i4, i5);
                    System.arraycopy(this.b, 0, vArr, i4, this.c);
                }
                this.a = jArr;
                this.b = vArr;
                this.c = 0;
            }
            int i6 = this.c;
            int i7 = this.d;
            V[] vArr2 = this.b;
            int length2 = (i6 + i7) % vArr2.length;
            this.a[length2] = j;
            vArr2[length2] = v;
            this.d = i7 + 1;
        } catch (Throwable th) {
            throw th;
        }
    }

    private vd(int i) {
        this.a = new long[10];
        this.b = (V[]) new Object[10];
    }

    public final synchronized void a() {
        this.c = 0;
        this.d = 0;
        Arrays.fill(this.b, (Object) null);
    }

    public final synchronized V a(long j) {
        V v;
        v = null;
        while (true) {
            int i = this.d;
            if (i <= 0) {
                break;
            }
            long[] jArr = this.a;
            int i2 = this.c;
            if (j - jArr[i2] < 0) {
                break;
            }
            V[] vArr = this.b;
            V v2 = vArr[i2];
            vArr[i2] = null;
            this.c = (i2 + 1) % vArr.length;
            this.d = i - 1;
            v = v2;
        }
        return v;
    }
}
