package o;

import kotlinx.coroutines.CoroutineDispatcher;
/* loaded from: classes5.dex */
public abstract class fh4 extends CoroutineDispatcher {
    public abstract fh4 q0();

    public final String r0() {
        fh4 fh4Var;
        fh4 c = nn1.c();
        if (this == c) {
            return "Dispatchers.Main";
        }
        try {
            fh4Var = c.q0();
        } catch (UnsupportedOperationException unused) {
            fh4Var = null;
        }
        if (this != fh4Var) {
            return null;
        }
        return "Dispatchers.Main.immediate";
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String r0 = r0();
        if (r0 == null) {
            return ce1.a(this) + '@' + ce1.b(this);
        }
        return r0;
    }
}
