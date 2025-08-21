package o;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public class a54 {
    public static final com.bumptech.glide.load.engine.i c = new com.bumptech.glide.load.engine.i(Object.class, Object.class, Object.class, Collections.singletonList(new com.bumptech.glide.load.engine.e(Object.class, Object.class, Object.class, Collections.emptyList(), new id8(), null)), null);
    public final mt a = new mt();
    public final AtomicReference b = new AtomicReference();

    public com.bumptech.glide.load.engine.i a(Class cls, Class cls2, Class cls3) {
        com.bumptech.glide.load.engine.i iVar;
        lw4 b = b(cls, cls2, cls3);
        synchronized (this.a) {
            iVar = (com.bumptech.glide.load.engine.i) this.a.get(b);
        }
        this.b.set(b);
        return iVar;
    }

    public final lw4 b(Class cls, Class cls2, Class cls3) {
        lw4 lw4Var = (lw4) this.b.getAndSet(null);
        if (lw4Var == null) {
            lw4Var = new lw4();
        }
        lw4Var.a(cls, cls2, cls3);
        return lw4Var;
    }

    public boolean c(com.bumptech.glide.load.engine.i iVar) {
        return c.equals(iVar);
    }

    public void d(Class cls, Class cls2, Class cls3, com.bumptech.glide.load.engine.i iVar) {
        synchronized (this.a) {
            mt mtVar = this.a;
            lw4 lw4Var = new lw4(cls, cls2, cls3);
            if (iVar == null) {
                iVar = c;
            }
            mtVar.put(lw4Var, iVar);
        }
    }
}
