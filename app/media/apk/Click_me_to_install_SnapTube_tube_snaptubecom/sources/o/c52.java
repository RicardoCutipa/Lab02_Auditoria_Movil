package o;

import kotlinx.coroutines.CoroutineDispatcher;
/* loaded from: classes5.dex */
public abstract class c52 extends CoroutineDispatcher {
    public long c;
    public boolean d;
    public ot e;

    public static /* synthetic */ void A0(c52 c52Var, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            c52Var.z0(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
    }

    public static /* synthetic */ void r0(c52 c52Var, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            c52Var.q0(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
    }

    public final boolean B0() {
        if (this.c >= w0(true)) {
            return true;
        }
        return false;
    }

    public final boolean C0() {
        ot otVar = this.e;
        if (otVar != null) {
            return otVar.c();
        }
        return true;
    }

    public long D0() {
        if (!E0()) {
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public final boolean E0() {
        jn1 jn1Var;
        ot otVar = this.e;
        if (otVar == null || (jn1Var = (jn1) otVar.d()) == null) {
            return false;
        }
        jn1Var.run();
        return true;
    }

    public boolean F0() {
        return false;
    }

    public final void q0(boolean z) {
        long w0 = this.c - w0(z);
        this.c = w0;
        if (w0 <= 0 && this.d) {
            shutdown();
        }
    }

    public final long w0(boolean z) {
        if (z) {
            return 4294967296L;
        }
        return 1L;
    }

    public final void x0(jn1 jn1Var) {
        ot otVar = this.e;
        if (otVar == null) {
            otVar = new ot();
            this.e = otVar;
        }
        otVar.a(jn1Var);
    }

    public long y0() {
        ot otVar = this.e;
        if (otVar == null || otVar.c()) {
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public final void z0(boolean z) {
        this.c += w0(z);
        if (!z) {
            this.d = true;
        }
    }

    public void shutdown() {
    }
}
