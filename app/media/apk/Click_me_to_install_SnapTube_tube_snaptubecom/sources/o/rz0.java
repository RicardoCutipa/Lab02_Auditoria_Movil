package o;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
/* loaded from: classes5.dex */
public final class rz0 implements co1, eo1 {
    public bi5 a;
    public volatile boolean b;

    @Override // o.eo1
    public boolean a(co1 co1Var) {
        sc5.d(co1Var, "disposables is null");
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                bi5 bi5Var = this.a;
                if (bi5Var != null && bi5Var.e(co1Var)) {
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
        sc5.d(co1Var, "disposable is null");
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        bi5 bi5Var = this.a;
                        if (bi5Var == null) {
                            bi5Var = new bi5();
                            this.a = bi5Var;
                        }
                        bi5Var.a(co1Var);
                        return true;
                    }
                } finally {
                }
            }
        }
        co1Var.dispose();
        return false;
    }

    public void d() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                bi5 bi5Var = this.a;
                this.a = null;
                e(bi5Var);
            } catch (Throwable th) {
                throw th;
            }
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
                bi5 bi5Var = this.a;
                this.a = null;
                e(bi5Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(bi5 bi5Var) {
        Object[] b;
        if (bi5Var == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : bi5Var.b()) {
            if (obj instanceof co1) {
                try {
                    ((co1) obj).dispose();
                } catch (Throwable th) {
                    a62.b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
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
    public boolean isDisposed() {
        return this.b;
    }
}
