package o;

import android.net.Uri;
import coil.fetch.HttpFetcher;
import o.ig0;
/* loaded from: classes.dex */
public final class l73 extends HttpFetcher {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l73(ig0.a aVar) {
        super(aVar);
        cr3.f(aVar, "callFactory");
    }

    @Override // coil.fetch.HttpFetcher, o.vg2
    /* renamed from: g */
    public boolean a(Uri uri) {
        cr3.f(uri, "data");
        if (!cr3.a(uri.getScheme(), "http") && !cr3.a(uri.getScheme(), "https")) {
            return false;
        }
        return true;
    }

    @Override // o.vg2
    /* renamed from: h */
    public String c(Uri uri) {
        cr3.f(uri, "data");
        String uri2 = uri.toString();
        cr3.e(uri2, "data.toString()");
        return uri2;
    }

    @Override // coil.fetch.HttpFetcher
    /* renamed from: i */
    public m73 f(Uri uri) {
        cr3.f(uri, "<this>");
        m73 h = m73.h(uri.toString());
        cr3.e(h, "get(toString())");
        return h;
    }
}
