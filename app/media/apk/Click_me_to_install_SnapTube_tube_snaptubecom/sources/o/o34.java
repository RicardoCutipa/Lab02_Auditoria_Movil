package o;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes5.dex */
public final class o34 implements co1, eo1 {
    public List a;
    public volatile boolean b;

    @Override // o.eo1
    public boolean a(co1 co1Var) {
        sc5.d(co1Var, "Disposable item is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                List list = this.a;
                if (list != null && list.remove(co1Var)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // o.eo1
    public boolean b(co1 co1Var) {
        if (a(co1Var)) {
            co1Var.dispose();
            return true;
        }
        return false;
    }

    @Override // o.eo1
    public boolean c(co1 co1Var) {
        sc5.d(co1Var, "d is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        List list = this.a;
                        if (list == null) {
                            list = new LinkedList();
                            this.a = list;
                        }
                        list.add(co1Var);
                        return true;
                    }
                } finally {
                }
            }
        }
        co1Var.dispose();
        return false;
    }

    public void d(List list) {
        if (list == null) {
            return;
        }
        Iterator it2 = list.iterator();
        ArrayList arrayList = null;
        while (it2.hasNext()) {
            try {
                ((co1) it2.next()).dispose();
            } catch (Throwable th) {
                a62.b(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() == 1) {
                throw ExceptionHelper.c((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }

    @Override // o.co1
    public void dispose() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                List list = this.a;
                this.a = null;
                d(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.co1
    public boolean isDisposed() {
        return this.b;
    }
}
