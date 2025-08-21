package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class oc7 extends k50 {
    public final int n;

    /* renamed from: o  reason: collision with root package name */
    public final Format f619o;
    public long p;
    public boolean q;

    public oc7(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, int i2, Format format2) {
        super(aVar, dataSpec, format, i, obj, j, j2, C.TIME_UNSET, C.TIME_UNSET, j3);
        this.n = i2;
        this.f619o = format2;
    }

    @Override // o.uk4
    public boolean f() {
        return this.q;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void load() {
        m50 h = h();
        h.b(0L);
        x68 track = h.track(0, this.n);
        track.c(this.f619o);
        try {
            long a = this.h.a(this.a.e(this.p));
            if (a != -1) {
                a += this.p;
            }
            vf1 vf1Var = new vf1(this.h, this.p, a);
            for (int i = 0; i != -1; i = track.b(vf1Var, Integer.MAX_VALUE, true)) {
                this.p += i;
            }
            track.a(this.f, 1, (int) this.p, 0, null);
            ni8.n(this.h);
            this.q = true;
        } catch (Throwable th) {
            ni8.n(this.h);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void cancelLoad() {
    }
}
