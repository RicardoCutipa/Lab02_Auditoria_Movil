package o;

import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;
/* loaded from: classes3.dex */
public final class xm7 {
    public final Lifecycle a;
    public final ArrayList b;

    public xm7(Lifecycle lifecycle) {
        cr3.f(lifecycle, "lifecycle");
        this.a = lifecycle;
        this.b = new ArrayList();
    }

    public final void a(i24 i24Var) {
        cr3.f(i24Var, "observer");
        if (!this.b.contains(i24Var)) {
            this.b.add(i24Var);
        }
    }

    public final void b() {
        for (i24 i24Var : this.b) {
            this.a.d(i24Var);
        }
        this.b.clear();
    }

    public final void c(i24 i24Var) {
        cr3.f(i24Var, "observer");
        this.b.remove(i24Var);
    }
}
