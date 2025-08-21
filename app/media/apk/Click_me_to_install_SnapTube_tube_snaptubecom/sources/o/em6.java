package o;

import java.util.LinkedHashSet;
import java.util.Set;
/* loaded from: classes5.dex */
public final class em6 {
    public final Set a = new LinkedHashSet();

    public final synchronized void a(cm6 cm6Var) {
        cr3.f(cm6Var, "route");
        this.a.remove(cm6Var);
    }

    public final synchronized void b(cm6 cm6Var) {
        cr3.f(cm6Var, "failedRoute");
        this.a.add(cm6Var);
    }

    public final synchronized boolean c(cm6 cm6Var) {
        cr3.f(cm6Var, "route");
        return this.a.contains(cm6Var);
    }
}
