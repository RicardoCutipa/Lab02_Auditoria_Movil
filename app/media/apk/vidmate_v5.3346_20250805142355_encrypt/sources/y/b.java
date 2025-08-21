package y;

import androidx.lifecycle.LiveData;
import x.k;
/* compiled from: OperationImpl.java */
/* loaded from: classes.dex */
public final class b implements x.k {

    /* renamed from: c  reason: collision with root package name */
    public final androidx.lifecycle.k<k.a> f4683c = new androidx.lifecycle.k<>();

    /* renamed from: d  reason: collision with root package name */
    public final i0.c<k.a.c> f4684d = new i0.c<>();

    public b() {
        a(x.k.f4618b);
    }

    public final void a(k.a aVar) {
        boolean z5;
        androidx.lifecycle.k<k.a> kVar = this.f4683c;
        synchronized (kVar.f161a) {
            if (kVar.f164d == LiveData.f160i) {
                z5 = true;
            } else {
                z5 = false;
            }
            kVar.f164d = aVar;
        }
        if (z5) {
            b.a.w().x(kVar.f167h);
        }
        if (aVar instanceof k.a.c) {
            this.f4684d.i((k.a.c) aVar);
        } else if (aVar instanceof k.a.C0065a) {
            this.f4684d.j(((k.a.C0065a) aVar).f4619a);
        }
    }
}
