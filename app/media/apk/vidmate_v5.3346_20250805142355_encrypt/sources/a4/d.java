package a4;

import i4.g;
import java.util.ArrayList;
import java.util.LinkedList;
/* compiled from: ListCompositeDisposable.java */
/* loaded from: classes.dex */
public final class d implements x3.b, a {

    /* renamed from: a  reason: collision with root package name */
    public LinkedList f142a;

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f143b;

    @Override // a4.a
    public final boolean a(x3.b bVar) {
        if (b(bVar)) {
            ((g) bVar).g();
            return true;
        }
        return false;
    }

    @Override // a4.a
    public final boolean b(x3.b bVar) {
        if (bVar != null) {
            if (this.f143b) {
                return false;
            }
            synchronized (this) {
                if (this.f143b) {
                    return false;
                }
                LinkedList linkedList = this.f142a;
                if (linkedList != null && linkedList.remove(bVar)) {
                    return true;
                }
                return false;
            }
        }
        throw new NullPointerException("Disposable item is null");
    }

    @Override // a4.a
    public final boolean c(x3.b bVar) {
        if (!this.f143b) {
            synchronized (this) {
                if (!this.f143b) {
                    LinkedList linkedList = this.f142a;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.f142a = linkedList;
                    }
                    linkedList.add(bVar);
                    return true;
                }
            }
        }
        bVar.g();
        return false;
    }

    @Override // x3.b
    public final void g() {
        if (this.f143b) {
            return;
        }
        synchronized (this) {
            if (this.f143b) {
                return;
            }
            this.f143b = true;
            LinkedList<x3.b> linkedList = this.f142a;
            ArrayList arrayList = null;
            this.f142a = null;
            if (linkedList != null) {
                for (x3.b bVar : linkedList) {
                    try {
                        bVar.g();
                    } catch (Throwable th) {
                        c1.a.o(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() == 1) {
                        throw k4.c.a((Throwable) arrayList.get(0));
                    }
                    throw new y3.a(arrayList);
                }
            }
        }
    }
}
