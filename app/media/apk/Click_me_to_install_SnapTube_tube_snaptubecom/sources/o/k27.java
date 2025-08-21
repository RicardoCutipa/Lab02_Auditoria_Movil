package o;

import kotlinx.coroutines.sync.SemaphoreImpl;
/* loaded from: classes5.dex */
public abstract class k27 {
    public static final int a;
    public static final vt7 b;
    public static final vt7 c;
    public static final vt7 d;
    public static final vt7 e;
    public static final int f;

    static {
        int d2;
        int d3;
        d2 = tv7.d("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
        a = d2;
        b = new vt7("PERMIT");
        c = new vt7("TAKEN");
        d = new vt7("BROKEN");
        e = new vt7("CANCELLED");
        d3 = tv7.d("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
        f = d3;
    }

    public static final j27 a(int i, int i2) {
        return new SemaphoreImpl(i, i2);
    }

    public static /* synthetic */ j27 b(int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return a(i, i2);
    }

    public static final l27 j(long j, l27 l27Var) {
        return new l27(j, l27Var, 0);
    }
}
