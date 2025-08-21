package n1;

import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class s5 implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3061a = 0;

    /* renamed from: b  reason: collision with root package name */
    public Iterator f3062b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Iterable f3063c;

    public s5(q5 q5Var) {
        this.f3063c = q5Var;
        this.f3062b = q5Var.f3006a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3061a) {
            case 0:
                return this.f3062b.hasNext();
            default:
                return this.f3062b.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        switch (this.f3061a) {
            case 0:
                return (String) this.f3062b.next();
            default:
                return (String) this.f3062b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3061a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Remove not supported");
        }
    }

    public s5(p1.j jVar) {
        this.f3063c = jVar;
        this.f3062b = jVar.f3637a.keySet().iterator();
    }
}
