package o;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class mt8 {
    public final Map a = new LinkedHashMap();

    public final void a() {
        for (gt8 gt8Var : this.a.values()) {
            gt8Var.clear();
        }
        this.a.clear();
    }

    public final gt8 b(String str) {
        cr3.f(str, "key");
        return (gt8) this.a.get(str);
    }

    public final Set c() {
        return new HashSet(this.a.keySet());
    }

    public final void d(String str, gt8 gt8Var) {
        cr3.f(str, "key");
        cr3.f(gt8Var, "viewModel");
        gt8 gt8Var2 = (gt8) this.a.put(str, gt8Var);
        if (gt8Var2 != null) {
            gt8Var2.onCleared();
        }
    }
}
