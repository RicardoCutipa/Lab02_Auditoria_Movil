package o;

import kotlinx.coroutines.sync.MutexImpl;
/* loaded from: classes5.dex */
public abstract class jz4 {
    public static final vt7 a = new vt7("LOCK_FAIL");
    public static final vt7 b = new vt7("UNLOCK_FAIL");
    public static final vt7 c;
    public static final vt7 d;
    public static final e22 e;
    public static final e22 f;

    static {
        vt7 vt7Var = new vt7("LOCKED");
        c = vt7Var;
        vt7 vt7Var2 = new vt7("UNLOCKED");
        d = vt7Var2;
        e = new e22(vt7Var);
        f = new e22(vt7Var2);
    }

    public static final iz4 a(boolean z) {
        return new MutexImpl(z);
    }

    public static /* synthetic */ iz4 b(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return a(z);
    }
}
