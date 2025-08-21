package o;

import com.snaptube.ads.mraid.download.IDownloadDelegate;
/* loaded from: classes4.dex */
public final class bf implements a76 {
    public final te a;

    public bf(te teVar) {
        this.a = teVar;
    }

    public static bf a(te teVar) {
        return new bf(teVar);
    }

    public static IDownloadDelegate c(te teVar) {
        return (IDownloadDelegate) d26.d(teVar.i());
    }

    @Override // o.a76
    /* renamed from: b */
    public IDownloadDelegate get() {
        return c(this.a);
    }
}
