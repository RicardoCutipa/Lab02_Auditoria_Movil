package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
/* loaded from: classes2.dex */
public class rv {
    private final sh a;
    private final int b;
    private final int c;
    private final int d;
    private final float e;
    private final float f;
    private final long g;
    private final ua h;
    private rq i;

    public rv() {
        this(10000, 25000, 25000, 0.75f, 0.75f, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, ua.a);
    }

    public rt[] a(ru[] ruVarArr, sh shVar) {
        rt[] rtVarArr = new rt[ruVarArr.length];
        for (int i = 0; i < ruVarArr.length; i++) {
            ru ruVar = ruVarArr[i];
            if (ruVar != null) {
                int[] iArr = ruVar.b;
                if (iArr.length > 1) {
                    rtVarArr[i] = a(ruVar.a, shVar, iArr);
                } else {
                    rtVarArr[i] = new ro(ruVar.a, iArr[0]);
                    int i2 = ruVar.a.a(ruVar.b[0]).d;
                }
            }
        }
        return rtVarArr;
    }

    public rv(int i, int i2, int i3, float f, float f2, long j, ua uaVar) {
        this(null, 10000, 25000, 25000, 0.75f, 0.75f, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, uaVar);
    }

    @Deprecated
    public rv(sh shVar, int i, int i2, int i3, float f, float f2, long j, ua uaVar) {
        this.a = null;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
        this.f = f2;
        this.g = j;
        this.h = uaVar;
        this.i = rq.a;
    }

    private re a(mx mxVar, sh shVar, int[] iArr) {
        sh shVar2 = this.a;
        if (shVar2 == null) {
            shVar2 = shVar;
        }
        re reVar = new re(mxVar, iArr, new rf(shVar2, this.e), this.b, this.c, this.d, this.f, this.g, this.h, (byte) 0);
        reVar.a(this.i);
        return reVar;
    }
}
