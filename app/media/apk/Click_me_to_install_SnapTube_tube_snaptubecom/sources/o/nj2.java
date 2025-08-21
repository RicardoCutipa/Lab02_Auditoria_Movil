package o;

import com.google.android.exoplayer2.offline.FilteringManifestParser;
import com.google.android.exoplayer2.upstream.h;
import java.util.List;
/* loaded from: classes2.dex */
public final class nj2 implements k43 {
    public final k43 a;
    public final List b;

    public nj2(k43 k43Var, List list) {
        this.a = k43Var;
        this.b = list;
    }

    @Override // o.k43
    public h.a a() {
        return new FilteringManifestParser(this.a.a(), this.b);
    }

    @Override // o.k43
    public h.a b(com.google.android.exoplayer2.source.hls.playlist.b bVar) {
        return new FilteringManifestParser(this.a.b(bVar), this.b);
    }
}
