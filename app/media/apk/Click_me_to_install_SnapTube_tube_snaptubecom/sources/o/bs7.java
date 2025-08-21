package o;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes5.dex */
public final class bs7 implements qr7 {
    public List a;
    public volatile boolean b;

    public bs7() {
    }

    public static void c(Collection collection) {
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
                        List list = this.a;
                        if (list == null) {
                            list = new LinkedList();
                            this.a = list;
                        }
                        list.add(qr7Var);
                        return;
                    }
                } finally {
                }
            }
        }
        qr7Var.unsubscribe();
    }

    public void b(qr7 qr7Var) {
        if (!this.b) {
            synchronized (this) {
                List list = this.a;
                if (!this.b && list != null) {
                    boolean remove = list.remove(qr7Var);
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
                    List list = this.a;
                    this.a = null;
                    c(list);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public bs7(qr7... qr7VarArr) {
        this.a = new LinkedList(Arrays.asList(qr7VarArr));
    }

    public bs7(qr7 qr7Var) {
        LinkedList linkedList = new LinkedList();
        this.a = linkedList;
        linkedList.add(qr7Var);
    }
}
