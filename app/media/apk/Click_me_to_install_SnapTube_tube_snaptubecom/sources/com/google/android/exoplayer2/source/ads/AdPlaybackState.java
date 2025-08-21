package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import o.ju;
import o.ni8;
/* loaded from: classes2.dex */
public final class AdPlaybackState {
    public static final AdPlaybackState f = new AdPlaybackState(new long[0]);
    public final int a;
    public final long[] b;
    public final a[] c;
    public final long d;
    public final long e;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface AdState {
    }

    /* loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public final Uri[] b;
        public final int[] c;
        public final long[] d;

        public a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        public static long[] a(long[] jArr, int i) {
            int length = jArr.length;
            int max = Math.max(i, length);
            long[] copyOf = Arrays.copyOf(jArr, max);
            Arrays.fill(copyOf, length, max, (long) C.TIME_UNSET);
            return copyOf;
        }

        public static int[] b(int[] iArr, int i) {
            int length = iArr.length;
            int max = Math.max(i, length);
            int[] copyOf = Arrays.copyOf(iArr, max);
            Arrays.fill(copyOf, length, max, 0);
            return copyOf;
        }

        public int c() {
            return d(-1);
        }

        public int d(int i) {
            int i2;
            int i3 = i + 1;
            while (true) {
                int[] iArr = this.c;
                if (i3 >= iArr.length || (i2 = iArr[i3]) == 0 || i2 == 1) {
                    break;
                }
                i3++;
            }
            return i3;
        }

        public boolean e() {
            if (this.a != -1 && c() >= this.a) {
                return false;
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.a == aVar.a && Arrays.equals(this.b, aVar.b) && Arrays.equals(this.c, aVar.c) && Arrays.equals(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public a f(int i) {
            return new a(i, b(this.c, i), (Uri[]) Arrays.copyOf(this.b, i), a(this.d, i));
        }

        public a g(long[] jArr) {
            boolean z;
            if (this.a != -1 && jArr.length > this.b.length) {
                z = false;
            } else {
                z = true;
            }
            ju.a(z);
            int length = jArr.length;
            Uri[] uriArr = this.b;
            if (length < uriArr.length) {
                jArr = a(jArr, uriArr.length);
            }
            return new a(this.a, this.c, this.b, jArr);
        }

        public a h(int i, int i2) {
            boolean z;
            int i3 = this.a;
            boolean z2 = false;
            if (i3 != -1 && i2 >= i3) {
                z = false;
            } else {
                z = true;
            }
            ju.a(z);
            int[] b = b(this.c, i2 + 1);
            int i4 = b[i2];
            ju.a((i4 == 0 || i4 == 1 || i4 == i) ? true : true);
            long[] jArr = this.d;
            if (jArr.length != b.length) {
                jArr = a(jArr, b.length);
            }
            Uri[] uriArr = this.b;
            if (uriArr.length != b.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, b.length);
            }
            b[i2] = i;
            return new a(this.a, b, uriArr, jArr);
        }

        public int hashCode() {
            return (((((this.a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c)) * 31) + Arrays.hashCode(this.d);
        }

        public a i(Uri uri, int i) {
            int[] b = b(this.c, i + 1);
            long[] jArr = this.d;
            if (jArr.length != b.length) {
                jArr = a(jArr, b.length);
            }
            Uri[] uriArr = (Uri[]) Arrays.copyOf(this.b, b.length);
            uriArr[i] = uri;
            b[i] = 1;
            return new a(this.a, b, uriArr, jArr);
        }

        public a j() {
            if (this.a == -1) {
                return new a(0, new int[0], new Uri[0], new long[0]);
            }
            int[] iArr = this.c;
            int length = iArr.length;
            int[] copyOf = Arrays.copyOf(iArr, length);
            for (int i = 0; i < length; i++) {
                int i2 = copyOf[i];
                if (i2 == 1 || i2 == 0) {
                    copyOf[i] = 2;
                }
            }
            return new a(length, copyOf, this.b, this.d);
        }

        public a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            ju.a(iArr.length == uriArr.length);
            this.a = i;
            this.c = iArr;
            this.b = uriArr;
            this.d = jArr;
        }
    }

    public AdPlaybackState(long... jArr) {
        int length = jArr.length;
        this.a = length;
        this.b = Arrays.copyOf(jArr, length);
        this.c = new a[length];
        for (int i = 0; i < length; i++) {
            this.c[i] = new a();
        }
        this.d = 0L;
        this.e = C.TIME_UNSET;
    }

    public int a(long j, long j2) {
        if (j == Long.MIN_VALUE) {
            return -1;
        }
        if (j2 != C.TIME_UNSET && j >= j2) {
            return -1;
        }
        int i = 0;
        while (true) {
            long[] jArr = this.b;
            if (i >= jArr.length) {
                break;
            }
            long j3 = jArr[i];
            if (j3 == Long.MIN_VALUE || (j < j3 && this.c[i].e())) {
                break;
            }
            i++;
        }
        if (i >= this.b.length) {
            return -1;
        }
        return i;
    }

    public int b(long j, long j2) {
        int length = this.b.length - 1;
        while (length >= 0 && c(j, j2, length)) {
            length--;
        }
        if (length < 0 || !this.c[length].e()) {
            return -1;
        }
        return length;
    }

    public final boolean c(long j, long j2, int i) {
        if (j == Long.MIN_VALUE) {
            return false;
        }
        long j3 = this.b[i];
        if (j3 == Long.MIN_VALUE) {
            if (j2 != C.TIME_UNSET && j >= j2) {
                return false;
            }
            return true;
        } else if (j >= j3) {
            return false;
        } else {
            return true;
        }
    }

    public AdPlaybackState d(int i, int i2) {
        boolean z;
        if (i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        ju.a(z);
        a[] aVarArr = this.c;
        if (aVarArr[i].a == i2) {
            return this;
        }
        a[] aVarArr2 = (a[]) ni8.x0(aVarArr, aVarArr.length);
        aVarArr2[i] = this.c[i].f(i2);
        return new AdPlaybackState(this.b, aVarArr2, this.d, this.e);
    }

    public AdPlaybackState e(long[][] jArr) {
        a[] aVarArr = this.c;
        a[] aVarArr2 = (a[]) ni8.x0(aVarArr, aVarArr.length);
        for (int i = 0; i < this.a; i++) {
            aVarArr2[i] = aVarArr2[i].g(jArr[i]);
        }
        return new AdPlaybackState(this.b, aVarArr2, this.d, this.e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AdPlaybackState.class != obj.getClass()) {
            return false;
        }
        AdPlaybackState adPlaybackState = (AdPlaybackState) obj;
        if (this.a == adPlaybackState.a && this.d == adPlaybackState.d && this.e == adPlaybackState.e && Arrays.equals(this.b, adPlaybackState.b) && Arrays.equals(this.c, adPlaybackState.c)) {
            return true;
        }
        return false;
    }

    public AdPlaybackState f(int i, int i2) {
        a[] aVarArr = this.c;
        a[] aVarArr2 = (a[]) ni8.x0(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].h(4, i2);
        return new AdPlaybackState(this.b, aVarArr2, this.d, this.e);
    }

    public AdPlaybackState g(long j) {
        if (this.d == j) {
            return this;
        }
        return new AdPlaybackState(this.b, this.c, j, this.e);
    }

    public AdPlaybackState h(int i, int i2, Uri uri) {
        a[] aVarArr = this.c;
        a[] aVarArr2 = (a[]) ni8.x0(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].i(uri, i2);
        return new AdPlaybackState(this.b, aVarArr2, this.d, this.e);
    }

    public int hashCode() {
        return (((((((this.a * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
    }

    public AdPlaybackState i(long j) {
        if (this.e == j) {
            return this;
        }
        return new AdPlaybackState(this.b, this.c, this.d, j);
    }

    public AdPlaybackState j(int i, int i2) {
        a[] aVarArr = this.c;
        a[] aVarArr2 = (a[]) ni8.x0(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].h(3, i2);
        return new AdPlaybackState(this.b, aVarArr2, this.d, this.e);
    }

    public AdPlaybackState k(int i) {
        a[] aVarArr = this.c;
        a[] aVarArr2 = (a[]) ni8.x0(aVarArr, aVarArr.length);
        aVarArr2[i] = aVarArr2[i].j();
        return new AdPlaybackState(this.b, aVarArr2, this.d, this.e);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adResumePositionUs=");
        sb.append(this.d);
        sb.append(", adGroups=[");
        for (int i = 0; i < this.c.length; i++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.b[i]);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < this.c[i].c.length; i2++) {
                sb.append("ad(state=");
                int i3 = this.c[i].c[i2];
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    sb.append('?');
                                } else {
                                    sb.append('!');
                                }
                            } else {
                                sb.append('P');
                            }
                        } else {
                            sb.append('S');
                        }
                    } else {
                        sb.append('R');
                    }
                } else {
                    sb.append('_');
                }
                sb.append(", durationUs=");
                sb.append(this.c[i].d[i2]);
                sb.append(')');
                if (i2 < this.c[i].c.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < this.c.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }

    public AdPlaybackState(long[] jArr, a[] aVarArr, long j, long j2) {
        this.a = aVarArr.length;
        this.b = jArr;
        this.c = aVarArr;
        this.d = j;
        this.e = j2;
    }
}
