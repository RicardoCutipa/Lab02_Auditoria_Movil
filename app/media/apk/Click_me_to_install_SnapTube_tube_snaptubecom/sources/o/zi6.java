package o;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public class zi6 {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());
    public final Set b = new HashSet();
    public boolean c;

    public boolean a(ei6 ei6Var) {
        boolean z = true;
        if (ei6Var == null) {
            return true;
        }
        boolean remove = this.a.remove(ei6Var);
        if (!this.b.remove(ei6Var) && !remove) {
            z = false;
        }
        if (z) {
            ei6Var.clear();
        }
        return z;
    }

    public void b() {
        for (ei6 ei6Var : oi8.j(this.a)) {
            a(ei6Var);
        }
        this.b.clear();
    }

    public void c() {
        this.c = true;
        for (ei6 ei6Var : oi8.j(this.a)) {
            if (ei6Var.isRunning() || ei6Var.h()) {
                ei6Var.clear();
                this.b.add(ei6Var);
            }
        }
    }

    public void d() {
        this.c = true;
        for (ei6 ei6Var : oi8.j(this.a)) {
            if (ei6Var.isRunning()) {
                ei6Var.pause();
                this.b.add(ei6Var);
            }
        }
    }

    public void e() {
        for (ei6 ei6Var : oi8.j(this.a)) {
            if (!ei6Var.h() && !ei6Var.f()) {
                ei6Var.clear();
                if (!this.c) {
                    ei6Var.j();
                } else {
                    this.b.add(ei6Var);
                }
            }
        }
    }

    public void f() {
        this.c = false;
        for (ei6 ei6Var : oi8.j(this.a)) {
            if (!ei6Var.h() && !ei6Var.isRunning()) {
                ei6Var.j();
            }
        }
        this.b.clear();
    }

    public void g(ei6 ei6Var) {
        this.a.add(ei6Var);
        if (!this.c) {
            ei6Var.j();
            return;
        }
        ei6Var.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.b.add(ei6Var);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + "}";
    }
}
