package o;

import java.util.Arrays;
import kotlin.Result;
import kotlin.coroutines.Continuation;
/* loaded from: classes5.dex */
public abstract class l1 {
    public n1[] a;
    public int b;
    public int c;
    public vr7 d;

    public static final /* synthetic */ int e(l1 l1Var) {
        return l1Var.b;
    }

    public static final /* synthetic */ n1[] g(l1 l1Var) {
        return l1Var.a;
    }

    public final dn7 c() {
        vr7 vr7Var;
        synchronized (this) {
            vr7Var = this.d;
            if (vr7Var == null) {
                vr7Var = new vr7(this.b);
                this.d = vr7Var;
            }
        }
        return vr7Var;
    }

    public final n1 h() {
        n1 n1Var;
        vr7 vr7Var;
        synchronized (this) {
            try {
                n1[] n1VarArr = this.a;
                if (n1VarArr == null) {
                    n1VarArr = j(2);
                    this.a = n1VarArr;
                } else if (this.b >= n1VarArr.length) {
                    Object[] copyOf = Arrays.copyOf(n1VarArr, n1VarArr.length * 2);
                    cr3.e(copyOf, "copyOf(this, newSize)");
                    this.a = (n1[]) copyOf;
                    n1VarArr = (n1[]) copyOf;
                }
                int i = this.c;
                do {
                    n1Var = n1VarArr[i];
                    if (n1Var == null) {
                        n1Var = i();
                        n1VarArr[i] = n1Var;
                    }
                    i++;
                    if (i >= n1VarArr.length) {
                        i = 0;
                    }
                } while (!n1Var.a(this));
                this.c = i;
                this.b++;
                vr7Var = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vr7Var != null) {
            vr7Var.Z(1);
        }
        return n1Var;
    }

    public abstract n1 i();

    public abstract n1[] j(int i);

    public final void k(n1 n1Var) {
        vr7 vr7Var;
        int i;
        Continuation[] b;
        synchronized (this) {
            try {
                int i2 = this.b - 1;
                this.b = i2;
                vr7Var = this.d;
                if (i2 == 0) {
                    this.c = 0;
                }
                b = n1Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : b) {
            if (continuation != null) {
                Result.a aVar = Result.Companion;
                continuation.resumeWith(Result.m508constructorimpl(dd8.a));
            }
        }
        if (vr7Var != null) {
            vr7Var.Z(-1);
        }
    }

    public final int l() {
        return this.b;
    }

    public final n1[] m() {
        return this.a;
    }
}
