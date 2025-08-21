package x2;

import java.util.ArrayList;
/* compiled from: RatioSample.kt */
/* loaded from: classes.dex */
public final class f implements v2.d, v2.e {

    /* renamed from: b  reason: collision with root package name */
    public final int f4679b;

    /* renamed from: c  reason: collision with root package name */
    public v2.e f4680c;

    public f(int i6) {
        this.f4679b = i6;
    }

    @Override // v2.e
    public final boolean d(String str, w2.a aVar, ArrayList<String> arrayList) {
        v2.e dVar;
        String f6 = aVar.f();
        if (y4.f.a(f6, "pv")) {
            dVar = new e();
        } else if (y4.f.a(f6, "uv")) {
            dVar = new l1.d(this.f4679b);
        } else {
            dVar = new l1.d(this.f4679b);
        }
        this.f4680c = dVar;
        return dVar.d(str, aVar, arrayList);
    }

    @Override // v2.d
    public final boolean e(String str, w2.a aVar) {
        return true;
    }

    @Override // v2.e
    public final String name() {
        return "ratio_filter";
    }
}
