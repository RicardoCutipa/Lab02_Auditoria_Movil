package o;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public class fv4 {
    public final AtomicReference a = new AtomicReference();
    public final mt b = new mt();

    public List a(Class cls, Class cls2, Class cls3) {
        List list;
        lw4 lw4Var = (lw4) this.a.getAndSet(null);
        if (lw4Var == null) {
            lw4Var = new lw4(cls, cls2, cls3);
        } else {
            lw4Var.a(cls, cls2, cls3);
        }
        synchronized (this.b) {
            list = (List) this.b.get(lw4Var);
        }
        this.a.set(lw4Var);
        return list;
    }

    public void b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.b) {
            this.b.put(new lw4(cls, cls2, cls3), list);
        }
    }
}
