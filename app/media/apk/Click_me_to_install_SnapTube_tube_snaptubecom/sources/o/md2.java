package o;

import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
/* loaded from: classes3.dex */
public final class md2 {
    public final String a;
    public final long b;
    public final long c;
    public final SnaptubeAdModel d;

    public md2(String str, long j, long j2, SnaptubeAdModel snaptubeAdModel) {
        cr3.f(str, "globalId");
        cr3.f(snaptubeAdModel, "data");
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = snaptubeAdModel;
    }

    public final SnaptubeAdModel a() {
        return this.d;
    }

    public final long b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public /* synthetic */ md2(String str, long j, long j2, SnaptubeAdModel snaptubeAdModel, int i, nf1 nf1Var) {
        this(str, (i & 2) != 0 ? System.currentTimeMillis() : j, j2, snaptubeAdModel);
    }
}
