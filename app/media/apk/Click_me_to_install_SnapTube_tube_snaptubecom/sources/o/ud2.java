package o;

import java.util.HashMap;
import java.util.Map;
import o.vq6;
/* loaded from: classes.dex */
public class ud2 extends vq6 {
    public final HashMap e = new HashMap();

    @Override // o.vq6
    public vq6.c b(Object obj) {
        return (vq6.c) this.e.get(obj);
    }

    public boolean contains(Object obj) {
        return this.e.containsKey(obj);
    }

    @Override // o.vq6
    public Object f(Object obj, Object obj2) {
        vq6.c b = b(obj);
        if (b != null) {
            return b.b;
        }
        this.e.put(obj, e(obj, obj2));
        return null;
    }

    @Override // o.vq6
    public Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }

    public Map.Entry h(Object obj) {
        if (contains(obj)) {
            return ((vq6.c) this.e.get(obj)).d;
        }
        return null;
    }
}
