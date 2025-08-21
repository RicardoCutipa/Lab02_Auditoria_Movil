package o;

import android.os.Bundle;
/* loaded from: classes.dex */
public final class p15 {
    public final int a;
    public x15 b;
    public Bundle c;

    public p15(int i, x15 x15Var, Bundle bundle) {
        this.a = i;
        this.b = x15Var;
        this.c = bundle;
    }

    public final Bundle a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final x15 c() {
        return this.b;
    }

    public final void d(Bundle bundle) {
        this.c = bundle;
    }

    public final void e(x15 x15Var) {
        this.b = x15Var;
    }

    public /* synthetic */ p15(int i, x15 x15Var, Bundle bundle, int i2, nf1 nf1Var) {
        this(i, (i2 & 2) != 0 ? null : x15Var, (i2 & 4) != 0 ? null : bundle);
    }
}
