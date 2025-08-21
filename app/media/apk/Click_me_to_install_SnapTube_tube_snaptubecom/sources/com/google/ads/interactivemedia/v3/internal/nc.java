package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class nc {
    public static final nc a = new nc(new long[0]);
    public final int b;
    public final long[] c;
    public final nd[] d;
    public final long e;
    private final long f;

    private nc(long... jArr) {
        int length = jArr.length;
        this.b = length;
        this.c = Arrays.copyOf(jArr, length);
        this.d = new nd[length];
        for (int i = 0; i < length; i++) {
            this.d[i] = new nd();
        }
        this.e = 0L;
        this.f = C.TIME_UNSET;
    }

    public final int a(long j) {
        int length = this.c.length - 1;
        while (length >= 0 && j != Long.MIN_VALUE) {
            long j2 = this.c[length];
            if (j2 == Long.MIN_VALUE) {
                long j3 = this.f;
                if (j3 != C.TIME_UNSET && j >= j3) {
                    break;
                }
                length--;
            } else if (j >= j2) {
                break;
            } else {
                length--;
            }
        }
        if (length >= 0 && this.d[length].a()) {
            return length;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nc.class == obj.getClass()) {
            nc ncVar = (nc) obj;
            if (this.b == ncVar.b && this.f == ncVar.f && Arrays.equals(this.c, ncVar.c) && Arrays.equals(this.d, ncVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.b * 961) + ((int) this.f)) * 31) + Arrays.hashCode(this.c)) * 31) + Arrays.hashCode(this.d);
    }
}
