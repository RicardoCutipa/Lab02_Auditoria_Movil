package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class qq implements Comparable<Long> {
    public final String a;
    public final qq b;
    public final long c;
    public final int d;
    public final long e;
    public final fa f;
    public final String g;
    public final String h;
    public final long i;
    public final long j;
    public final boolean k;

    public qq(String str, long j, long j2, String str2, String str3) {
        this(str, null, "", 0L, -1, C.TIME_UNSET, null, str2, str3, j, j2, false);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Long l) {
        Long l2 = l;
        if (this.e > l2.longValue()) {
            return 1;
        }
        if (this.e < l2.longValue()) {
            return -1;
        }
        return 0;
    }

    public qq(String str, qq qqVar, String str2, long j, int i, long j2, fa faVar, String str3, String str4, long j3, long j4, boolean z) {
        this.a = str;
        this.b = qqVar;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = faVar;
        this.g = str3;
        this.h = str4;
        this.i = j3;
        this.j = j4;
        this.k = z;
    }
}
