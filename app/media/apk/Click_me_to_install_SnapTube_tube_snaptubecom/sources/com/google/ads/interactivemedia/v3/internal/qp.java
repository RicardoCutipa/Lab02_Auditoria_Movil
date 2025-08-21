package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class qp extends qr {
    public final int a;
    public final long b;
    public final long c;
    public final boolean d;
    public final int e;
    public final long f;
    public final int g;
    public final long h;
    public final boolean i;
    public final boolean j;
    public final fa k;
    public final List<qq> l;
    public final long m;

    public qp(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, boolean z2, boolean z3, boolean z4, fa faVar, List<qq> list2) {
        super(str, list, z2);
        long j5;
        this.a = i;
        this.c = j2;
        this.d = z;
        this.e = i2;
        this.f = j3;
        this.g = i3;
        this.h = j4;
        this.i = z3;
        this.j = z4;
        this.k = faVar;
        this.l = Collections.unmodifiableList(list2);
        if (!list2.isEmpty()) {
            qq qqVar = list2.get(list2.size() - 1);
            this.m = qqVar.e + qqVar.c;
        } else {
            this.m = 0L;
        }
        if (j == C.TIME_UNSET) {
            j5 = -9223372036854775807L;
        } else if (j >= 0) {
            j5 = j;
        } else {
            j5 = this.m + j;
        }
        this.b = j5;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.la
    public final /* bridge */ /* synthetic */ qr a(List list) {
        return this;
    }

    public final long a() {
        return this.c + this.m;
    }
}
