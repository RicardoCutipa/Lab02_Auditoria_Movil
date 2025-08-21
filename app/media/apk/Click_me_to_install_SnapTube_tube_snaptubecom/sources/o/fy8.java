package o;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes4.dex */
public class fy8 {
    public final ArrayList a = new ArrayList();

    /* loaded from: classes4.dex */
    public class a implements b {
        public Iterator a;

        @Override // o.fy8.b
        public Object next() {
            while (this.a.hasNext()) {
                Object obj = ((WeakReference) this.a.next()).get();
                if (obj != null) {
                    return obj;
                }
                this.a.remove();
            }
            return null;
        }

        public a() {
            this.a = fy8.this.a.iterator();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        Object next();
    }

    public b b() {
        return new a();
    }

    public void c(Object obj) {
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            Object obj2 = ((WeakReference) it2.next()).get();
            if (obj2 != null && obj2 == obj) {
                return;
            }
        }
        this.a.add(new WeakReference(obj));
    }

    public void d(Object obj) {
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            Object obj2 = ((WeakReference) it2.next()).get();
            if (obj2 != null && obj2 == obj) {
                it2.remove();
            }
        }
    }
}
