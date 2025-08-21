package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
/* loaded from: classes2.dex */
public final class ox {
    public final long a;
    public final long b;
    private final String c;
    private int d;

    public ox(String str, long j, long j2) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    private final String b(String str) {
        return qi.b(str, this.c);
    }

    public final Uri a(String str) {
        return qi.a(str, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ox.class == obj.getClass()) {
            ox oxVar = (ox) obj;
            if (this.a == oxVar.a && this.b == oxVar.b && this.c.equals(oxVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.d == 0) {
            this.d = ((((((int) this.a) + 527) * 31) + ((int) this.b)) * 31) + this.c.hashCode();
        }
        return this.d;
    }

    public final String toString() {
        String str = this.c;
        long j = this.a;
        long j2 = this.b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 81);
        sb.append("RangedUri(referenceUri=");
        sb.append(str);
        sb.append(", start=");
        sb.append(j);
        sb.append(", length=");
        sb.append(j2);
        sb.append(")");
        return sb.toString();
    }

    public final ox a(ox oxVar, String str) {
        String b = b(str);
        if (oxVar != null && b.equals(oxVar.b(str))) {
            long j = this.b;
            if (j != -1) {
                long j2 = this.a;
                if (j2 + j == oxVar.a) {
                    long j3 = oxVar.b;
                    return new ox(b, j2, j3 != -1 ? j + j3 : -1L);
                }
            }
            long j4 = oxVar.b;
            if (j4 != -1) {
                long j5 = oxVar.a;
                if (j5 + j4 == this.a) {
                    return new ox(b, j5, j != -1 ? j4 + j : -1L);
                }
            }
        }
        return null;
    }
}
