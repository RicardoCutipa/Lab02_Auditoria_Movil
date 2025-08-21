package k3;

import x4.l;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements z3.d, z3.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2145a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f2146b;

    public /* synthetic */ b(l lVar, int i6) {
        this.f2145a = i6;
        this.f2146b = lVar;
    }

    @Override // z3.c
    public final void accept(Object obj) {
        switch (this.f2145a) {
            case 1:
                l lVar = this.f2146b;
                y4.f.f(lVar, "$tmp0");
                lVar.a(obj);
                return;
            default:
                l lVar2 = this.f2146b;
                y4.f.f(lVar2, "$tmp0");
                lVar2.a(obj);
                return;
        }
    }

    @Override // z3.d
    public final Object apply(Object obj) {
        l lVar = this.f2146b;
        y4.f.f(lVar, "$tmp0");
        y4.f.f(obj, "p0");
        return (v3.g) lVar.a(obj);
    }
}
