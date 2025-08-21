package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class cm {
    public static final cm a;
    public static final cm b;
    public final long c;
    public final long d;

    static {
        cm cmVar = new cm(0L, 0L);
        a = cmVar;
        new cm(Long.MAX_VALUE, Long.MAX_VALUE);
        new cm(Long.MAX_VALUE, 0L);
        new cm(0L, Long.MAX_VALUE);
        b = cmVar;
    }

    public cm(long j, long j2) {
        boolean z;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        qi.b(z);
        qi.b(j2 >= 0);
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cm.class == obj.getClass()) {
            cm cmVar = (cm) obj;
            if (this.c == cmVar.c && this.d == cmVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.c) * 31) + ((int) this.d);
    }
}
