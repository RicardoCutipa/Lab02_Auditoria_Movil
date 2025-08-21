package o;

import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.channels.AbstractChannel;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
/* loaded from: classes5.dex */
public class j21 extends AbstractChannel {
    public final ReentrantLock d;
    public Object e;

    public j21(vu2 vu2Var) {
        super(vu2Var);
        this.d = new ReentrantLock();
        this.e = y.a;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public boolean N(ed6 ed6Var) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return super.N(ed6Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public final boolean P() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public final boolean Q() {
        boolean z;
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            if (this.e == y.a) {
                z = true;
            } else {
                z = false;
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public void T(boolean z) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            UndeliveredElementException d0 = d0(y.a);
            dd8 dd8Var = dd8.a;
            reentrantLock.unlock();
            super.T(z);
            if (d0 == null) {
                return;
            }
            throw d0;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public Object X() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            Object obj = this.e;
            vt7 vt7Var = y.a;
            if (obj == vt7Var) {
                Object j = j();
                if (j == null) {
                    j = y.d;
                }
                return j;
            }
            this.e = vt7Var;
            dd8 dd8Var = dd8.a;
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public Object Y(y17 y17Var) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            Object obj = this.e;
            vt7 vt7Var = y.a;
            if (obj == vt7Var) {
                Object j = j();
                if (j == null) {
                    j = y.d;
                }
                return j;
            } else if (!y17Var.l()) {
                return z17.d();
            } else {
                Object obj2 = this.e;
                this.e = vt7Var;
                dd8 dd8Var = dd8.a;
                return obj2;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final UndeliveredElementException d0(Object obj) {
        vu2 vu2Var;
        Object obj2 = this.e;
        UndeliveredElementException undeliveredElementException = null;
        if (obj2 != y.a && (vu2Var = this.a) != null) {
            undeliveredElementException = OnUndeliveredElementKt.d(vu2Var, obj2, null, 2, null);
        }
        this.e = obj;
        return undeliveredElementException;
    }

    @Override // o.j1
    public String g() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return "(value=" + this.e + ')';
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // o.j1
    public final boolean u() {
        return false;
    }

    @Override // o.j1
    public final boolean v() {
        return false;
    }

    @Override // o.j1
    public Object x(Object obj) {
        gd6 D;
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            cu0 j = j();
            if (j != null) {
                return j;
            }
            if (this.e == y.a) {
                do {
                    D = D();
                    if (D != null) {
                        if (D instanceof cu0) {
                            return D;
                        }
                        cr3.c(D);
                    }
                } while (D.r(obj, null) == null);
                dd8 dd8Var = dd8.a;
                reentrantLock.unlock();
                D.h(obj);
                return D.b();
            }
            UndeliveredElementException d0 = d0(obj);
            if (d0 == null) {
                return y.b;
            }
            throw d0;
        } finally {
            reentrantLock.unlock();
        }
    }
}
