package o;

import java.util.Queue;
/* loaded from: classes.dex */
public abstract class t40 {
    public final Queue a = oi8.f(20);

    public abstract d06 a();

    public d06 b() {
        d06 d06Var = (d06) this.a.poll();
        if (d06Var == null) {
            return a();
        }
        return d06Var;
    }

    public void c(d06 d06Var) {
        if (this.a.size() < 20) {
            this.a.offer(d06Var);
        }
    }
}
