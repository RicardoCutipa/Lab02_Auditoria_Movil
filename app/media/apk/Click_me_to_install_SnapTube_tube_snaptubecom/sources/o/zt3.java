package o;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class zt3 {
    public final Map a = new HashMap();
    public final Map b = new HashMap();

    public com.bumptech.glide.load.engine.g a(yx3 yx3Var, boolean z) {
        return (com.bumptech.glide.load.engine.g) b(z).get(yx3Var);
    }

    public final Map b(boolean z) {
        if (z) {
            return this.b;
        }
        return this.a;
    }

    public void c(yx3 yx3Var, com.bumptech.glide.load.engine.g gVar) {
        b(gVar.p()).put(yx3Var, gVar);
    }

    public void d(yx3 yx3Var, com.bumptech.glide.load.engine.g gVar) {
        Map b = b(gVar.p());
        if (gVar.equals(b.get(yx3Var))) {
            b.remove(yx3Var);
        }
    }
}
