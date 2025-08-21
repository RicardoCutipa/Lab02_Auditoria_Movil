package o;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
/* loaded from: classes5.dex */
public final class xz0 implements qr7 {
    public Set a;
    public volatile boolean b;

    private static void d(Collection collection) {
        if (collection == null) {
            return;
        }
        Iterator it2 = collection.iterator();
        ArrayList arrayList = null;
        while (it2.hasNext()) {
            try {
                ((qr7) it2.next()).unsubscribe();
            } catch (Throwable th) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        b62.d(arrayList);
    }

    public void a(qr7 qr7Var) {
        if (qr7Var.isUnsubscribed()) {
            return;
        }
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        if (this.a == null) {
                            this.a = new HashSet(4);
                        }
                        this.a.add(qr7Var);
                        return;
                    }
                } finally {
                }
            }
        }
        qr7Var.unsubscribe();
    }

    public void b() {
        Set set;
        if (!this.b) {
            synchronized (this) {
                if (!this.b && (set = this.a) != null) {
                    this.a = null;
                    d(set);
                }
            }
        }
    }

    public void c(qr7 qr7Var) {
        Set set;
        if (!this.b) {
            synchronized (this) {
                if (!this.b && (set = this.a) != null) {
                    boolean remove = set.remove(qr7Var);
                    if (remove) {
                        qr7Var.unsubscribe();
                    }
                }
            }
        }
    }

    @Override // o.qr7
    public boolean isUnsubscribed() {
        return this.b;
    }

    @Override // o.qr7
    public void unsubscribe() {
        if (!this.b) {
            synchronized (this) {
                try {
                    if (this.b) {
                        return;
                    }
                    this.b = true;
                    Set set = this.a;
                    this.a = null;
                    d(set);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
