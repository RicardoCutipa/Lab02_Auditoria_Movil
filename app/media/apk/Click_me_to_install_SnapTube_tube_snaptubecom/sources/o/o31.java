package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.ho0;
/* loaded from: classes2.dex */
public class o31 extends k50 {
    public static final y06 t = new y06();
    public final int n;

    /* renamed from: o  reason: collision with root package name */
    public final long f614o;
    public final ho0 p;
    public long q;
    public volatile boolean r;
    public boolean s;

    public o31(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, ho0 ho0Var) {
        super(aVar, dataSpec, format, i, obj, j, j2, j3, j4, j5);
        this.n = i2;
        this.f614o = j6;
        this.p = ho0Var;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void cancelLoad() {
        this.r = true;
    }

    @Override // o.uk4
    public long e() {
        return this.i + this.n;
    }

    @Override // o.uk4
    public boolean f() {
        return this.s;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void load() {
        long j;
        long j2;
        if (this.q == 0) {
            m50 h = h();
            h.b(this.f614o);
            ho0 ho0Var = this.p;
            ho0.b j3 = j(h);
            long j4 = this.j;
            if (j4 == C.TIME_UNSET) {
                j = -9223372036854775807L;
            } else {
                j = j4 - this.f614o;
            }
            long j5 = this.k;
            if (j5 == C.TIME_UNSET) {
                j2 = -9223372036854775807L;
            } else {
                j2 = j5 - this.f614o;
            }
            ho0Var.c(j3, j, j2);
        }
        try {
            DataSpec e = this.a.e(this.q);
            bo7 bo7Var = this.h;
            vf1 vf1Var = new vf1(bo7Var, e.e, bo7Var.a(e));
            Extractor extractor = this.p.a;
            boolean z = false;
            int i = 0;
            while (i == 0 && !this.r) {
                i = extractor.d(vf1Var, t);
            }
            if (i != 1) {
                z = true;
            }
            ju.g(z);
            this.q = vf1Var.getPosition() - this.a.e;
            ni8.n(this.h);
            this.s = true;
        } catch (Throwable th) {
            ni8.n(this.h);
            throw th;
        }
    }

    public ho0.b j(m50 m50Var) {
        return m50Var;
    }
}
