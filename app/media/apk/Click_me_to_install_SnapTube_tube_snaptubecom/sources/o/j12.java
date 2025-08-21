package o;

import kotlin.collections.ArraysKt___ArraysKt;
/* loaded from: classes5.dex */
public final class j12 {
    public static final a e = new a(null);
    public static final long[] f = new long[0];
    public final j37 a;
    public final jv2 b;
    public long c;
    public final long[] d;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public j12(j37 j37Var, jv2 jv2Var) {
        cr3.f(j37Var, "descriptor");
        cr3.f(jv2Var, "readIfAbsent");
        this.a = j37Var;
        this.b = jv2Var;
        int e2 = j37Var.e();
        if (e2 <= 64) {
            this.c = e2 != 64 ? (-1) << e2 : 0L;
            this.d = f;
            return;
        }
        this.c = 0L;
        this.d = e(e2);
    }

    public final void a(int i) {
        if (i < 64) {
            this.c |= 1 << i;
        } else {
            b(i);
        }
    }

    public final void b(int i) {
        int i2 = (i >>> 6) - 1;
        long[] jArr = this.d;
        jArr[i2] = jArr[i2] | (1 << (i & 63));
    }

    public final int c() {
        int length = this.d.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int i3 = i2 * 64;
            long j = this.d[i];
            while (j != -1) {
                int numberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                j |= 1 << numberOfTrailingZeros;
                int i4 = numberOfTrailingZeros + i3;
                if (((Boolean) this.b.invoke(this.a, Integer.valueOf(i4))).booleanValue()) {
                    this.d[i] = j;
                    return i4;
                }
            }
            this.d[i] = j;
            i = i2;
        }
        return -1;
    }

    public final int d() {
        int numberOfTrailingZeros;
        int e2 = this.a.e();
        do {
            long j = this.c;
            if (j != -1) {
                numberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                this.c |= 1 << numberOfTrailingZeros;
            } else if (e2 > 64) {
                return c();
            } else {
                return -1;
            }
        } while (!((Boolean) this.b.invoke(this.a, Integer.valueOf(numberOfTrailingZeros))).booleanValue());
        return numberOfTrailingZeros;
    }

    public final long[] e(int i) {
        long[] jArr = new long[(i - 1) >>> 6];
        if ((i & 63) != 0) {
            jArr[ArraysKt___ArraysKt.z(jArr)] = (-1) << i;
        }
        return jArr;
    }
}
