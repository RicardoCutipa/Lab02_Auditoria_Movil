package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;
/* loaded from: classes2.dex */
public final class pe extends pc {
    final pi g;
    final pi h;

    public pe(ox oxVar, long j, long j2, long j3, long j4, List<pf> list, pi piVar, pi piVar2) {
        super(oxVar, j, j2, j3, j4, list);
        this.g = piVar;
        this.h = piVar2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.pb
    public final ox a(oy oyVar) {
        pi piVar = this.g;
        if (piVar != null) {
            bs bsVar = oyVar.a;
            return new ox(piVar.a(bsVar.a, 0L, bsVar.d, 0L), 0L, -1L);
        }
        return super.a(oyVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.pc
    public final int b(long j) {
        List<pf> list = this.f;
        if (list != null) {
            return list.size();
        }
        if (j != C.TIME_UNSET) {
            return (int) vf.a(j, (this.e * 1000000) / this.b);
        }
        return -1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.pc
    public final ox a(oy oyVar, long j) {
        long j2;
        List<pf> list = this.f;
        if (list != null) {
            j2 = list.get((int) (j - this.d)).a;
        } else {
            j2 = (j - this.d) * this.e;
        }
        long j3 = j2;
        pi piVar = this.h;
        bs bsVar = oyVar.a;
        return new ox(piVar.a(bsVar.a, j, bsVar.d, j3), 0L, -1L);
    }
}
