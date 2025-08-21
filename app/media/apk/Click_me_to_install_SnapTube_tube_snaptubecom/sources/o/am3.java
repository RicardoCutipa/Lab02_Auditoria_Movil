package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.ho0;
/* loaded from: classes2.dex */
public final class am3 extends go0 {
    public static final y06 m = new y06();
    public final ho0 i;
    public ho0.b j;
    public long k;
    public volatile boolean l;

    public am3(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, Format format, int i, Object obj, ho0 ho0Var) {
        super(aVar, dataSpec, 2, format, i, obj, C.TIME_UNSET, C.TIME_UNSET);
        this.i = ho0Var;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void cancelLoad() {
        this.l = true;
    }

    public void e(ho0.b bVar) {
        this.j = bVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void load() {
        if (this.k == 0) {
            this.i.c(this.j, C.TIME_UNSET, C.TIME_UNSET);
        }
        try {
            DataSpec e = this.a.e(this.k);
            bo7 bo7Var = this.h;
            vf1 vf1Var = new vf1(bo7Var, e.e, bo7Var.a(e));
            Extractor extractor = this.i.a;
            boolean z = false;
            int i = 0;
            while (i == 0 && !this.l) {
                i = extractor.d(vf1Var, m);
            }
            if (i != 1) {
                z = true;
            }
            ju.g(z);
            this.k = vf1Var.getPosition() - this.a.e;
        } finally {
            ni8.n(this.h);
        }
    }
}
