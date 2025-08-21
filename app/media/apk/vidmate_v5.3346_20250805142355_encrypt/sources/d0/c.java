package d0;

import g0.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import x.h;
/* compiled from: ConstraintController.java */
/* loaded from: classes.dex */
public abstract class c<T> implements c0.a<T> {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1117a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public T f1118b;

    /* renamed from: c  reason: collision with root package name */
    public e0.d<T> f1119c;

    /* renamed from: d  reason: collision with root package name */
    public a f1120d;

    /* compiled from: ConstraintController.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    public c(e0.d<T> dVar) {
        this.f1119c = dVar;
    }

    @Override // c0.a
    public final void a(T t6) {
        this.f1118b = t6;
        e(this.f1120d, t6);
    }

    public abstract boolean b(o oVar);

    public abstract boolean c(T t6);

    public final void d(Collection collection) {
        this.f1117a.clear();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            if (b(oVar)) {
                this.f1117a.add(oVar.f1451a);
            }
        }
        if (this.f1117a.isEmpty()) {
            e0.d<T> dVar = this.f1119c;
            synchronized (dVar.f1167c) {
                if (dVar.f1168d.remove(this) && dVar.f1168d.isEmpty()) {
                    dVar.d();
                }
            }
        } else {
            e0.d<T> dVar2 = this.f1119c;
            synchronized (dVar2.f1167c) {
                if (dVar2.f1168d.add(this)) {
                    if (dVar2.f1168d.size() == 1) {
                        dVar2.e = dVar2.a();
                        h a6 = h.a();
                        String.format("%s: initial state = %s", dVar2.getClass().getSimpleName(), dVar2.e);
                        a6.getClass();
                        dVar2.c();
                    }
                    a(dVar2.e);
                }
            }
        }
        e(this.f1120d, this.f1118b);
    }

    public final void e(a aVar, T t6) {
        if (!this.f1117a.isEmpty() && aVar != null) {
            if (t6 != null && !c(t6)) {
                ArrayList arrayList = this.f1117a;
                c0.d dVar = (c0.d) aVar;
                synchronized (dVar.f352c) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (dVar.a(str)) {
                            h a6 = h.a();
                            String.format("Constraints met for %s", str);
                            a6.getClass();
                            arrayList2.add(str);
                        }
                    }
                    c0.c cVar = dVar.f350a;
                    if (cVar != null) {
                        cVar.e(arrayList2);
                    }
                }
                return;
            }
            ArrayList arrayList3 = this.f1117a;
            c0.d dVar2 = (c0.d) aVar;
            synchronized (dVar2.f352c) {
                c0.c cVar2 = dVar2.f350a;
                if (cVar2 != null) {
                    cVar2.c(arrayList3);
                }
            }
        }
    }
}
