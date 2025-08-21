package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.c;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import o.a00;
import o.ju;
import o.m70;
import o.ni8;
import o.sm2;
import o.uk4;
import o.ut0;
import o.vk4;
/* loaded from: classes2.dex */
public class a extends m70 {
    public final b g;
    public final long h;
    public final long i;
    public final long j;
    public final float k;
    public final long l;
    public final ut0 m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public int f224o;
    public int p;
    public long q;

    /* loaded from: classes2.dex */
    public interface b {
        long a();
    }

    /* loaded from: classes2.dex */
    public static final class c implements b {
        public final a00 a;
        public final float b;
        public final long c;
        public long[][] d;

        public c(a00 a00Var, float f, long j) {
            this.a = a00Var;
            this.b = f;
            this.c = j;
        }

        @Override // com.google.android.exoplayer2.trackselection.a.b
        public long a() {
            long[][] jArr;
            long max = Math.max(0L, (((float) this.a.getBitrateEstimate()) * this.b) - this.c);
            if (this.d == null) {
                return max;
            }
            int i = 1;
            while (true) {
                jArr = this.d;
                if (i >= jArr.length - 1 || jArr[i][0] >= max) {
                    break;
                }
                i++;
            }
            long[] jArr2 = jArr[i - 1];
            long[] jArr3 = jArr[i];
            long j = jArr2[0];
            long j2 = jArr2[1];
            return j2 + ((((float) (max - j)) / ((float) (jArr3[0] - j))) * ((float) (jArr3[1] - j2)));
        }

        public void b(long[][] jArr) {
            boolean z;
            if (jArr.length >= 2) {
                z = true;
            } else {
                z = false;
            }
            ju.a(z);
            this.d = jArr;
        }
    }

    /* loaded from: classes2.dex */
    public static class d implements c.b {
        public final a00 a;
        public final int b;
        public final int c;
        public final int d;
        public final float e;
        public final float f;
        public final long g;
        public final ut0 h;

        public d() {
            this(10000, 25000, 25000, 0.7f, 0.75f, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, ut0.a);
        }

        @Override // com.google.android.exoplayer2.trackselection.c.b
        public final com.google.android.exoplayer2.trackselection.c[] a(c.a[] aVarArr, a00 a00Var) {
            a00 a00Var2 = this.a;
            if (a00Var2 != null) {
                a00Var = a00Var2;
            }
            com.google.android.exoplayer2.trackselection.c[] cVarArr = new com.google.android.exoplayer2.trackselection.c[aVarArr.length];
            int i = 0;
            for (int i2 = 0; i2 < aVarArr.length; i2++) {
                c.a aVar = aVarArr[i2];
                if (aVar != null) {
                    int[] iArr = aVar.b;
                    if (iArr.length == 1) {
                        cVarArr[i2] = new sm2(aVar.a, iArr[0], aVar.c, aVar.d);
                        int i3 = aVar.a.a(aVar.b[0]).e;
                        if (i3 != -1) {
                            i += i3;
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < aVarArr.length; i4++) {
                c.a aVar2 = aVarArr[i4];
                if (aVar2 != null) {
                    int[] iArr2 = aVar2.b;
                    if (iArr2.length > 1) {
                        a b = b(aVar2.a, a00Var, iArr2, i);
                        arrayList.add(b);
                        cVarArr[i4] = b;
                    }
                }
            }
            if (arrayList.size() > 1) {
                long[][] jArr = new long[arrayList.size()];
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    a aVar3 = (a) arrayList.get(i5);
                    jArr[i5] = new long[aVar3.length()];
                    for (int i6 = 0; i6 < aVar3.length(); i6++) {
                        jArr[i5][i6] = aVar3.getFormat((aVar3.length() - i6) - 1).e;
                    }
                }
                long[][][] j = a.j(jArr);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ((a) arrayList.get(i7)).i(j[i7]);
                }
            }
            return cVarArr;
        }

        public a b(TrackGroup trackGroup, a00 a00Var, int[] iArr, int i) {
            return new a(trackGroup, iArr, new c(a00Var, this.e, i), this.b, this.c, this.d, this.f, this.g, this.h);
        }

        public d(a00 a00Var) {
            this(a00Var, 10000, 25000, 25000, 0.7f, 0.75f, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, ut0.a);
        }

        public d(int i, int i2, int i3, float f, float f2, long j, ut0 ut0Var) {
            this(null, i, i2, i3, f, f2, j, ut0Var);
        }

        public d(a00 a00Var, int i, int i2, int i3, float f, float f2, long j, ut0 ut0Var) {
            this.a = a00Var;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = f;
            this.f = f2;
            this.g = j;
            this.h = ut0Var;
        }
    }

    public static int g(double[][] dArr) {
        int i = 0;
        for (double[] dArr2 : dArr) {
            i += dArr2.length;
        }
        return i;
    }

    public static long[][][] j(long[][] jArr) {
        int i;
        double[][] k = k(jArr);
        double[][] m = m(k);
        int g = g(m);
        int i2 = 2;
        long[][][] jArr2 = (long[][][]) Array.newInstance(Long.TYPE, k.length, g + 3, 2);
        int[] iArr = new int[k.length];
        o(jArr2, 1, jArr, iArr);
        while (true) {
            i = g + 2;
            if (i2 >= i) {
                break;
            }
            double d2 = Double.MAX_VALUE;
            int i3 = 0;
            for (int i4 = 0; i4 < k.length; i4++) {
                int i5 = iArr[i4];
                if (i5 + 1 != k[i4].length) {
                    double d3 = m[i4][i5];
                    if (d3 < d2) {
                        i3 = i4;
                        d2 = d3;
                    }
                }
            }
            iArr[i3] = iArr[i3] + 1;
            o(jArr2, i2, jArr, iArr);
            i2++;
        }
        for (long[][] jArr3 : jArr2) {
            long[] jArr4 = jArr3[i];
            long[] jArr5 = jArr3[g + 1];
            jArr4[0] = jArr5[0] * 2;
            jArr4[1] = jArr5[1] * 2;
        }
        return jArr2;
    }

    public static double[][] k(long[][] jArr) {
        double log;
        double[][] dArr = new double[jArr.length];
        for (int i = 0; i < jArr.length; i++) {
            dArr[i] = new double[jArr[i].length];
            int i2 = 0;
            while (true) {
                long[] jArr2 = jArr[i];
                if (i2 < jArr2.length) {
                    double[] dArr2 = dArr[i];
                    long j = jArr2[i2];
                    if (j == -1) {
                        log = 0.0d;
                    } else {
                        log = Math.log(j);
                    }
                    dArr2[i2] = log;
                    i2++;
                }
            }
        }
        return dArr;
    }

    public static double[][] m(double[][] dArr) {
        double d2;
        double[][] dArr2 = new double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            double[] dArr3 = new double[dArr[i].length - 1];
            dArr2[i] = dArr3;
            if (dArr3.length != 0) {
                double[] dArr4 = dArr[i];
                double d3 = dArr4[dArr4.length - 1] - dArr4[0];
                int i2 = 0;
                while (true) {
                    double[] dArr5 = dArr[i];
                    if (i2 < dArr5.length - 1) {
                        int i3 = i2 + 1;
                        double d4 = (dArr5[i2] + dArr5[i3]) * 0.5d;
                        double[] dArr6 = dArr2[i];
                        if (d3 == 0.0d) {
                            d2 = 1.0d;
                        } else {
                            d2 = (d4 - dArr5[0]) / d3;
                        }
                        dArr6[i2] = d2;
                        i2 = i3;
                    }
                }
            }
        }
        return dArr2;
    }

    public static void o(long[][][] jArr, int i, long[][] jArr2, int[] iArr) {
        long j = 0;
        for (int i2 = 0; i2 < jArr.length; i2++) {
            long[] jArr3 = jArr[i2][i];
            long j2 = jArr2[i2][iArr[i2]];
            jArr3[1] = j2;
            j += j2;
        }
        for (long[][] jArr4 : jArr) {
            jArr4[i][0] = j;
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public void b(long j, long j2, long j3, List list, vk4[] vk4VarArr) {
        long elapsedRealtime = this.m.elapsedRealtime();
        if (this.p == 0) {
            this.p = 1;
            this.f224o = h(elapsedRealtime);
            return;
        }
        int i = this.f224o;
        int h = h(elapsedRealtime);
        this.f224o = h;
        if (h == i) {
            return;
        }
        if (!d(i, elapsedRealtime)) {
            Format format = getFormat(i);
            Format format2 = getFormat(this.f224o);
            if (format2.e > format.e && j2 < n(j3)) {
                this.f224o = i;
            } else if (format2.e < format.e && j2 >= this.i) {
                this.f224o = i;
            }
        }
        if (this.f224o != i) {
            this.p = 3;
        }
    }

    @Override // o.m70, com.google.android.exoplayer2.trackselection.c
    public void enable() {
        this.q = C.TIME_UNSET;
    }

    @Override // o.m70, com.google.android.exoplayer2.trackselection.c
    public int evaluateQueueSize(long j, List list) {
        int i;
        int i2;
        long elapsedRealtime = this.m.elapsedRealtime();
        if (!p(elapsedRealtime)) {
            return list.size();
        }
        this.q = elapsedRealtime;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long V = ni8.V(((uk4) list.get(size - 1)).f - j, this.n);
        long l = l();
        if (V < l) {
            return size;
        }
        Format format = getFormat(h(elapsedRealtime));
        for (int i3 = 0; i3 < size; i3++) {
            uk4 uk4Var = (uk4) list.get(i3);
            Format format2 = uk4Var.c;
            if (ni8.V(uk4Var.f - j, this.n) >= l && format2.e < format.e && (i = format2.f178o) != -1 && i < 720 && (i2 = format2.n) != -1 && i2 < 1280 && i < format.f178o) {
                return i3;
            }
        }
        return size;
    }

    public boolean f(Format format, int i, float f, long j) {
        if (Math.round(i * f) <= j) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public int getSelectedIndex() {
        return this.f224o;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public Object getSelectionData() {
        return null;
    }

    @Override // com.google.android.exoplayer2.trackselection.c
    public int getSelectionReason() {
        return this.p;
    }

    public final int h(long j) {
        long a = this.g.a();
        int i = 0;
        for (int i2 = 0; i2 < this.b; i2++) {
            if (j == Long.MIN_VALUE || !d(i2, j)) {
                Format format = getFormat(i2);
                if (f(format, format.e, this.n, a)) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    public void i(long[][] jArr) {
        ((c) this.g).b(jArr);
    }

    public long l() {
        return this.j;
    }

    public final long n(long j) {
        if (j != C.TIME_UNSET && j <= this.h) {
            return ((float) j) * this.k;
        }
        return this.h;
    }

    @Override // o.m70, com.google.android.exoplayer2.trackselection.c
    public void onPlaybackSpeed(float f) {
        this.n = f;
    }

    public boolean p(long j) {
        long j2 = this.q;
        if (j2 != C.TIME_UNSET && j - j2 < this.l) {
            return false;
        }
        return true;
    }

    public a(TrackGroup trackGroup, int[] iArr, b bVar, long j, long j2, long j3, float f, long j4, ut0 ut0Var) {
        super(trackGroup, iArr);
        this.g = bVar;
        this.h = j * 1000;
        this.i = j2 * 1000;
        this.j = j3 * 1000;
        this.k = f;
        this.l = j4;
        this.m = ut0Var;
        this.n = 1.0f;
        this.p = 0;
        this.q = C.TIME_UNSET;
    }
}
