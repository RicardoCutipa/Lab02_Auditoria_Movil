package o;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public final class dx7 implements h24 {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.a.clear();
    }

    public List c() {
        return oi8.j(this.a);
    }

    public void d(ax7 ax7Var) {
        this.a.add(ax7Var);
    }

    public void f(ax7 ax7Var) {
        this.a.remove(ax7Var);
    }

    @Override // o.h24
    public void onDestroy() {
        for (ax7 ax7Var : oi8.j(this.a)) {
            ax7Var.onDestroy();
        }
    }

    @Override // o.h24
    public void onStart() {
        for (ax7 ax7Var : oi8.j(this.a)) {
            ax7Var.onStart();
        }
    }

    @Override // o.h24
    public void onStop() {
        for (ax7 ax7Var : oi8.j(this.a)) {
            ax7Var.onStop();
        }
    }
}
