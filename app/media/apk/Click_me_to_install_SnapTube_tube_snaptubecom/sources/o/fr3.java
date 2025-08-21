package o;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes.dex */
public final class fr3 {
    public final vu2 a;
    public final tu2 b;
    public final ReentrantLock c;
    public final List d;
    public boolean e;

    public fr3(vu2 vu2Var, tu2 tu2Var) {
        cr3.f(vu2Var, "callbackInvoker");
        this.a = vu2Var;
        this.b = tu2Var;
        this.c = new ReentrantLock();
        this.d = new ArrayList();
    }

    public final boolean a() {
        return this.e;
    }

    public final void b() {
        if (this.e) {
            return;
        }
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            if (a()) {
                return;
            }
            this.e = true;
            List<Object> J0 = CollectionsKt___CollectionsKt.J0(this.d);
            this.d.clear();
            dd8 dd8Var = dd8.a;
            if (J0 != null) {
                vu2 vu2Var = this.a;
                for (Object obj : J0) {
                    vu2Var.invoke(obj);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c(Object obj) {
        tu2 tu2Var = this.b;
        boolean z = true;
        if (tu2Var != null && ((Boolean) tu2Var.invoke()).booleanValue()) {
            b();
        }
        if (this.e) {
            this.a.invoke(obj);
            return;
        }
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            if (a()) {
                dd8 dd8Var = dd8.a;
            } else {
                this.d.add(obj);
                z = false;
            }
            reentrantLock.unlock();
            if (z) {
                this.a.invoke(obj);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(Object obj) {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.d.remove(obj);
        } finally {
            reentrantLock.unlock();
        }
    }

    public /* synthetic */ fr3(vu2 vu2Var, tu2 tu2Var, int i, nf1 nf1Var) {
        this(vu2Var, (i & 2) != 0 ? null : tu2Var);
    }
}
