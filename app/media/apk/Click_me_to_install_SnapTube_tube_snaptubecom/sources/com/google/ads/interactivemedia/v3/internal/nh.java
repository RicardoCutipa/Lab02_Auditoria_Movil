package com.google.ads.interactivemedia.v3.internal;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class nh implements fs {
    public final fq a;
    private final int b;
    private final bs c;
    private final SparseArray<ni> d = new SparseArray<>();
    private boolean e;
    private nj f;
    private long g;
    private fy h;
    private bs[] i;

    public nh(fq fqVar, int i, bs bsVar) {
        this.a = fqVar;
        this.b = i;
        this.c = bsVar;
    }

    public final void a(nj njVar, long j, long j2) {
        this.f = njVar;
        this.g = j2;
        if (!this.e) {
            this.a.a(this);
            if (j != C.TIME_UNSET) {
                this.a.a(0L, j);
            }
            this.e = true;
            return;
        }
        fq fqVar = this.a;
        if (j == C.TIME_UNSET) {
            j = 0;
        }
        fqVar.a(0L, j);
        for (int i = 0; i < this.d.size(); i++) {
            this.d.valueAt(i).a(njVar, j2);
        }
    }

    public final fy b() {
        return this.h;
    }

    public final bs[] c() {
        return this.i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fs
    public final gc a(int i, int i2) {
        ni niVar = this.d.get(i);
        if (niVar == null) {
            qi.c(this.i == null);
            niVar = new ni(i, i2, i2 == this.b ? this.c : null);
            niVar.a(this.f, this.g);
            this.d.put(i, niVar);
        }
        return niVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fs
    public final void a() {
        bs[] bsVarArr = new bs[this.d.size()];
        for (int i = 0; i < this.d.size(); i++) {
            bsVarArr[i] = this.d.valueAt(i).a;
        }
        this.i = bsVarArr;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fs
    public final void a(fy fyVar) {
        this.h = fyVar;
    }
}
