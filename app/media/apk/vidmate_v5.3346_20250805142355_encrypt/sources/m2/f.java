package m2;
/* compiled from: GetIdListener.java */
/* loaded from: classes.dex */
public final class f implements i {

    /* renamed from: a  reason: collision with root package name */
    public final s1.i<String> f2494a;

    public f(s1.i<String> iVar) {
        this.f2494a = iVar;
    }

    @Override // m2.i
    public final boolean a(n2.a aVar) {
        boolean z5;
        boolean z6;
        boolean z7;
        if (aVar.f() == 3) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            if (aVar.f() == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (!z6) {
                if (aVar.f() == 5) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (!z7) {
                    return false;
                }
            }
        }
        this.f2494a.c(aVar.f3186b);
        return true;
    }

    @Override // m2.i
    public final boolean b(Exception exc) {
        return false;
    }
}
