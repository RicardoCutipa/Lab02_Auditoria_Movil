package o;

import androidx.fragment.app.FragmentTransaction;
import java.util.concurrent.atomic.AtomicReference;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
/* loaded from: classes5.dex */
public final class p17 {
    public static final p17 a = new p17();
    public static final int b = 65536;
    public static final k17 c = new k17(new byte[0], 0, 0, false, false);
    public static final int d;
    public static final AtomicReference[] e;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        d = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        e = atomicReferenceArr;
    }

    public static final void b(k17 k17Var) {
        boolean z;
        int i;
        cr3.f(k17Var, SnaptubeNetworkAdapter.SEGMENT);
        if (k17Var.f == null && k17Var.g == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (k17Var.d) {
                return;
            }
            AtomicReference a2 = a.a();
            k17 k17Var2 = (k17) a2.get();
            if (k17Var2 == c) {
                return;
            }
            if (k17Var2 == null) {
                i = 0;
            } else {
                i = k17Var2.c;
            }
            if (i >= b) {
                return;
            }
            k17Var.f = k17Var2;
            k17Var.b = 0;
            k17Var.c = i + FragmentTransaction.TRANSIT_EXIT_MASK;
            if (!f24.a(a2, k17Var2, k17Var)) {
                k17Var.f = null;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final k17 c() {
        AtomicReference a2 = a.a();
        k17 k17Var = c;
        k17 k17Var2 = (k17) a2.getAndSet(k17Var);
        if (k17Var2 == k17Var) {
            return new k17();
        }
        if (k17Var2 == null) {
            a2.set(null);
            return new k17();
        }
        a2.set(k17Var2.f);
        k17Var2.f = null;
        k17Var2.c = 0;
        return k17Var2;
    }

    public final AtomicReference a() {
        return e[(int) (Thread.currentThread().getId() & (d - 1))];
    }
}
