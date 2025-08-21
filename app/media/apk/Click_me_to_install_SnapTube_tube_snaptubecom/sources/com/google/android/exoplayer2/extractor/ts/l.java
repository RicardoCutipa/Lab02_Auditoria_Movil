package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import o.em5;
import o.ga4;
import o.tb2;
import o.x68;
/* loaded from: classes2.dex */
public final class l implements h {
    public final em5 a = new em5(10);
    public x68 b;
    public boolean c;
    public long d;
    public int e;
    public int f;

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void b(em5 em5Var) {
        if (!this.c) {
            return;
        }
        int a = em5Var.a();
        int i = this.f;
        if (i < 10) {
            int min = Math.min(a, 10 - i);
            System.arraycopy(em5Var.a, em5Var.c(), this.a.a, this.f, min);
            if (this.f + min == 10) {
                this.a.M(0);
                if (73 == this.a.z() && 68 == this.a.z() && 51 == this.a.z()) {
                    this.a.N(3);
                    this.e = this.a.y() + 10;
                } else {
                    ga4.i("Id3Reader", "Discarding invalid ID3 tag");
                    this.c = false;
                    return;
                }
            }
        }
        int min2 = Math.min(a, this.e - this.f);
        this.b.d(em5Var, min2);
        this.f += min2;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void c(tb2 tb2Var, TsPayloadReader.d dVar) {
        dVar.a();
        x68 track = tb2Var.track(dVar.c(), 4);
        this.b = track;
        track.c(Format.F(dVar.b(), MimeTypes.APPLICATION_ID3, null, -1, null));
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void d(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.c = true;
        this.d = j;
        this.e = 0;
        this.f = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void packetFinished() {
        int i;
        if (this.c && (i = this.e) != 0 && this.f == i) {
            this.b.a(this.d, 1, i, 0, null);
            this.c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public void seek() {
        this.c = false;
    }
}
