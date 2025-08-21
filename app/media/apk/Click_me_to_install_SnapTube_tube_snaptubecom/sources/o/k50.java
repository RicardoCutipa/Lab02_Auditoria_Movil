package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
/* loaded from: classes2.dex */
public abstract class k50 extends uk4 {
    public final long j;
    public final long k;
    public m50 l;
    public int[] m;

    public k50(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, Format format, int i, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(aVar, dataSpec, format, i, obj, j, j2, j5);
        this.j = j3;
        this.k = j4;
    }

    public final int g(int i) {
        return this.m[i];
    }

    public final m50 h() {
        return this.l;
    }

    public void i(m50 m50Var) {
        this.l = m50Var;
        this.m = m50Var.a();
    }
}
