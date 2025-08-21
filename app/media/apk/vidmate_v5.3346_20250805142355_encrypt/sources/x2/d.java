package x2;

import java.util.ArrayList;
/* compiled from: ProcSample.kt */
/* loaded from: classes.dex */
public final class d implements v2.d {

    /* renamed from: b  reason: collision with root package name */
    public final c f4677b = i3.e.f1910a;

    @Override // v2.e
    public final boolean d(String str, w2.a aVar, ArrayList<String> arrayList) {
        boolean z5;
        int a6 = this.f4677b.a(aVar);
        y4.f.f("Filter: proc_filter sample, actionCode - " + str + ", process statistics count: " + a6, "msg");
        if (a6 >= aVar.d()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            this.f4677b.b(aVar);
        }
        return z5;
    }

    @Override // v2.d
    public final boolean e(String str, w2.a aVar) {
        if (aVar.d() > 0) {
            return true;
        }
        return false;
    }

    @Override // v2.e
    public final String name() {
        return "proc_filter";
    }
}
