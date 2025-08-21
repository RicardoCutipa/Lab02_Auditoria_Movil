package o;

import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class lc7 extends hq2 {
    public final AdPlaybackState c;

    public lc7(com.google.android.exoplayer2.k kVar, AdPlaybackState adPlaybackState) {
        super(kVar);
        boolean z;
        if (kVar.i() == 1) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        ju.g(kVar.p() == 1);
        this.c = adPlaybackState;
    }

    @Override // com.google.android.exoplayer2.k
    public k.b g(int i, k.b bVar, boolean z) {
        this.b.g(i, bVar, z);
        long j = bVar.d;
        if (j == C.TIME_UNSET) {
            j = this.c.e;
        }
        bVar.q(bVar.a, bVar.b, bVar.c, j, bVar.m(), this.c);
        return bVar;
    }
}
