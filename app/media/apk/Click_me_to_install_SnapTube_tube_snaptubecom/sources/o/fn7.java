package o;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class fn7 extends n1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(fn7.class, Object.class, "_state");
    @NotNull
    volatile /* synthetic */ Object _state = null;

    @Override // o.n1
    /* renamed from: c */
    public boolean a(StateFlowImpl stateFlowImpl) {
        vt7 vt7Var;
        if (this._state == null) {
            vt7Var = en7.a;
            this._state = vt7Var;
            return true;
        }
        return false;
    }

    public final Object d(Continuation continuation) {
        vt7 vt7Var;
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        vt7Var = en7.a;
        if (!i1.a(atomicReferenceFieldUpdater, this, vt7Var, kh0Var)) {
            Result.a aVar = Result.Companion;
            kh0Var.resumeWith(Result.m508constructorimpl(dd8.a));
        }
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        if (u == dr3.f()) {
            return u;
        }
        return dd8.a;
    }

    @Override // o.n1
    /* renamed from: e */
    public Continuation[] b(StateFlowImpl stateFlowImpl) {
        this._state = null;
        return m1.a;
    }

    public final void f() {
        vt7 vt7Var;
        vt7 vt7Var2;
        vt7 vt7Var3;
        vt7 vt7Var4;
        while (true) {
            Object obj = this._state;
            if (obj != null) {
                vt7Var = en7.b;
                if (obj != vt7Var) {
                    vt7Var2 = en7.a;
                    if (obj == vt7Var2) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
                        vt7Var3 = en7.b;
                        if (i1.a(atomicReferenceFieldUpdater, this, obj, vt7Var3)) {
                            return;
                        }
                    } else {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
                        vt7Var4 = en7.a;
                        if (i1.a(atomicReferenceFieldUpdater2, this, obj, vt7Var4)) {
                            Result.a aVar = Result.Companion;
                            ((kh0) obj).resumeWith(Result.m508constructorimpl(dd8.a));
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final boolean g() {
        vt7 vt7Var;
        vt7 vt7Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        vt7Var = en7.a;
        Object andSet = atomicReferenceFieldUpdater.getAndSet(this, vt7Var);
        cr3.c(andSet);
        vt7Var2 = en7.b;
        if (andSet == vt7Var2) {
            return true;
        }
        return false;
    }
}
