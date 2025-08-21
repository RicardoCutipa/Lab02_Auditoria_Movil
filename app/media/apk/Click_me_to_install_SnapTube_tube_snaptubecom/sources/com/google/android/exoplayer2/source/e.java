package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.f;
import com.google.android.exoplayer2.source.g;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.List;
import o.ar6;
import o.dg;
import o.i17;
import o.ni8;
import o.on4;
/* loaded from: classes2.dex */
public final class e implements f, f.a {
    public final g a;
    public final g.a b;
    public final dg c;
    public f d;
    public f.a e;
    public long f;
    public a g;
    public boolean h;
    public long i = C.TIME_UNSET;

    /* loaded from: classes2.dex */
    public interface a {
        void a(g.a aVar, IOException iOException);
    }

    public e(g gVar, g.a aVar, dg dgVar, long j) {
        this.b = aVar;
        this.c = dgVar;
        this.a = gVar;
        this.f = j;
    }

    @Override // com.google.android.exoplayer2.source.f
    public long a(long j, i17 i17Var) {
        return ((f) ni8.j(this.d)).a(j, i17Var);
    }

    public void b(g.a aVar) {
        long c = c(this.f);
        f l = this.a.l(aVar, this.c, c);
        this.d = l;
        if (this.e != null) {
            l.f(this, c);
        }
    }

    public final long c(long j) {
        long j2 = this.i;
        if (j2 != C.TIME_UNSET) {
            return j2;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        f fVar = this.d;
        if (fVar != null && fVar.continueLoading(j)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.f
    public /* synthetic */ List d(List list) {
        return on4.a(this, list);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void discardBuffer(long j, boolean z) {
        ((f) ni8.j(this.d)).discardBuffer(j, z);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void f(f.a aVar, long j) {
        this.e = aVar;
        f fVar = this.d;
        if (fVar != null) {
            fVar.f(this, c(this.f));
        }
    }

    @Override // com.google.android.exoplayer2.source.f
    public long g(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, ar6[] ar6VarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.i;
        if (j3 != C.TIME_UNSET && j == this.f) {
            this.i = C.TIME_UNSET;
            j2 = j3;
        } else {
            j2 = j;
        }
        return ((f) ni8.j(this.d)).g(cVarArr, zArr, ar6VarArr, zArr2, j2);
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getBufferedPositionUs() {
        return ((f) ni8.j(this.d)).getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getNextLoadPositionUs() {
        return ((f) ni8.j(this.d)).getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f
    public TrackGroupArray getTrackGroups() {
        return ((f) ni8.j(this.d)).getTrackGroups();
    }

    @Override // com.google.android.exoplayer2.source.f.a
    public void i(f fVar) {
        ((f.a) ni8.j(this.e)).i(this);
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        f fVar = this.d;
        if (fVar != null && fVar.isLoading()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.n.a
    /* renamed from: j */
    public void e(f fVar) {
        ((f.a) ni8.j(this.e)).e(this);
    }

    public void k() {
        f fVar = this.d;
        if (fVar != null) {
            this.a.g(fVar);
        }
    }

    public void l(a aVar) {
        this.g = aVar;
    }

    @Override // com.google.android.exoplayer2.source.f
    public void maybeThrowPrepareError() {
        try {
            f fVar = this.d;
            if (fVar != null) {
                fVar.maybeThrowPrepareError();
            } else {
                this.a.maybeThrowSourceInfoRefreshError();
            }
        } catch (IOException e) {
            a aVar = this.g;
            if (aVar != null) {
                if (!this.h) {
                    this.h = true;
                    aVar.a(this.b, e);
                    return;
                }
                return;
            }
            throw e;
        }
    }

    @Override // com.google.android.exoplayer2.source.f
    public long readDiscontinuity() {
        return ((f) ni8.j(this.d)).readDiscontinuity();
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public void reevaluateBuffer(long j) {
        ((f) ni8.j(this.d)).reevaluateBuffer(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public long seekToUs(long j) {
        return ((f) ni8.j(this.d)).seekToUs(j);
    }
}
