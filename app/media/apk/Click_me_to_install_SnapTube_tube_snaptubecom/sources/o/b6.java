package o;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public class b6 implements c24 {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());
    public boolean b;
    public boolean c;

    @Override // o.c24
    public void a(h24 h24Var) {
        this.a.add(h24Var);
        if (this.c) {
            h24Var.onDestroy();
        } else if (this.b) {
            h24Var.onStart();
        } else {
            h24Var.onStop();
        }
    }

    public void b() {
        this.c = true;
        for (h24 h24Var : oi8.j(this.a)) {
            h24Var.onDestroy();
        }
    }

    @Override // o.c24
    public void c(h24 h24Var) {
        this.a.remove(h24Var);
    }

    public void d() {
        this.b = true;
        for (h24 h24Var : oi8.j(this.a)) {
            h24Var.onStart();
        }
    }

    public void e() {
        this.b = false;
        for (h24 h24Var : oi8.j(this.a)) {
            h24Var.onStop();
        }
    }
}
