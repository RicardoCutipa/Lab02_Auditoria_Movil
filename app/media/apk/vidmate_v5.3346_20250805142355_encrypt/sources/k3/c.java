package k3;

import x4.l;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements z3.d, z3.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2147a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f2148b;

    public /* synthetic */ c(l lVar, int i6) {
        this.f2147a = i6;
        this.f2148b = lVar;
    }

    @Override // z3.c
    public final void accept(Object obj) {
        switch (this.f2147a) {
            case 1:
                l lVar = this.f2148b;
                y4.f.f(lVar, "$tmp0");
                lVar.a(obj);
                return;
            default:
                l lVar2 = this.f2148b;
                y4.f.f(lVar2, "$tmp0");
                lVar2.a(obj);
                return;
        }
    }

    @Override // z3.d
    public final Object apply(Object obj) {
        l lVar = this.f2148b;
        y4.f.f(lVar, "$tmp0");
        y4.f.f(obj, "p0");
        return (q4.d) lVar.a(obj);
    }
}
