package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;
import o.em5;
import o.tb2;
import o.x68;
/* loaded from: classes2.dex */
public final class g implements h {
    public final List a;
    public final x68[] b;
    public boolean c;
    public int d;
    public int e;
    public long f;

    public g(List list) {
        this.a = list;
        this.b = new x68[list.size()];
    }

    public final boolean a(em5 em5Var, int i) {
        if (em5Var.a() == 0) {
            return false;
        }
        if (em5Var.z() != i) {
            this.c = false;
        }
        this.d--;
        return this.c;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        x68[] x68VarArr;
        if (this.c) {
            if (this.d == 2 && !a(em5Var, 32)) {
                return;
            }
            if (this.d == 1 && !a(em5Var, 0)) {
                return;
            }
            int c = em5Var.c();
            int a = em5Var.a();
            for (x68 x68Var : this.b) {
                em5Var.M(c);
                x68Var.d(em5Var, a);
            }
            this.e += a;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void c(tb2 tb2Var, TsPayloadReader.d dVar) {
        for (int i = 0; i < this.b.length; i++) {
            TsPayloadReader.a aVar = (TsPayloadReader.a) this.a.get(i);
            dVar.a();
            x68 track = tb2Var.track(dVar.c(), 3);
            track.c(Format.D(dVar.b(), MimeTypes.APPLICATION_DVBSUBS, null, -1, 0, Collections.singletonList(aVar.c), aVar.a, null));
            this.b[i] = track;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void d(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.c = true;
        this.f = j;
        this.e = 0;
        this.d = 2;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
        if (this.c) {
            for (x68 x68Var : this.b) {
                x68Var.a(this.f, 1, this.e, 0, null);
            }
            this.c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        this.c = false;
    }
}
