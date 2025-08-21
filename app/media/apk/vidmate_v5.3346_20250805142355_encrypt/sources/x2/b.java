package x2;

import java.util.ArrayList;
/* compiled from: DaySample.kt */
/* loaded from: classes.dex */
public final class b implements v2.d {

    /* renamed from: b  reason: collision with root package name */
    public final c f4676b = i3.c.f1903a;

    @Override // v2.e
    public final boolean d(String str, w2.a aVar, ArrayList<String> arrayList) {
        boolean z5;
        int a6 = this.f4676b.a(aVar);
        y4.f.f("Filter: day_filter sample, actionCode - " + str + ", day statistics count: " + a6, "msg");
        if (a6 >= aVar.b()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            this.f4676b.b(aVar);
        }
        return z5;
    }

    @Override // v2.d
    public final boolean e(String str, w2.a aVar) {
        if (aVar.b() > 0) {
            return true;
        }
        return false;
    }

    @Override // v2.e
    public final String name() {
        return "day_filter";
    }
}
