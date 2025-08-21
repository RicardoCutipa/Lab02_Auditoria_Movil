package o;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import o.cv4;
/* loaded from: classes.dex */
public class fx4 {
    public static final c e = new c();
    public static final cv4 f = new a();
    public final List a;
    public final c b;
    public final Set c;
    public final g06 d;

    /* loaded from: classes.dex */
    public static class a implements cv4 {
        @Override // o.cv4
        public boolean a(Object obj) {
            return false;
        }

        @Override // o.cv4
        public cv4.a b(Object obj, int i, int i2, pj5 pj5Var) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public final Class a;
        public final Class b;
        public final dv4 c;

        public b(Class cls, Class cls2, dv4 dv4Var) {
            this.a = cls;
            this.b = cls2;
            this.c = dv4Var;
        }

        public boolean a(Class cls) {
            return this.a.isAssignableFrom(cls);
        }

        public boolean b(Class cls, Class cls2) {
            if (a(cls) && this.b.isAssignableFrom(cls2)) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public ex4 a(List list, g06 g06Var) {
            return new ex4(list, g06Var);
        }
    }

    public fx4(g06 g06Var) {
        this(g06Var, e);
    }

    public static cv4 f() {
        return f;
    }

    public final void a(Class cls, Class cls2, dv4 dv4Var, boolean z) {
        int i;
        b bVar = new b(cls, cls2, dv4Var);
        List list = this.a;
        if (z) {
            i = list.size();
        } else {
            i = 0;
        }
        list.add(i, bVar);
    }

    public synchronized void b(Class cls, Class cls2, dv4 dv4Var) {
        a(cls, cls2, dv4Var, true);
    }

    public synchronized List c(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.a) {
                if (!this.c.contains(bVar) && bVar.a(cls)) {
                    this.c.add(bVar);
                    arrayList.add(e(bVar));
                    this.c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
        return arrayList;
    }

    public synchronized cv4 d(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b bVar : this.a) {
                if (this.c.contains(bVar)) {
                    z = true;
                } else if (bVar.b(cls, cls2)) {
                    this.c.add(bVar);
                    arrayList.add(e(bVar));
                    this.c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.b.a(arrayList, this.d);
            } else if (arrayList.size() == 1) {
                return (cv4) arrayList.get(0);
            } else if (z) {
                return f();
            } else {
                throw new Registry.NoModelLoaderAvailableException(cls, cls2);
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
    }

    public final cv4 e(b bVar) {
        return (cv4) w16.d(bVar.c.c(this));
    }

    public synchronized List g(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.a) {
            if (!arrayList.contains(bVar.b) && bVar.a(cls)) {
                arrayList.add(bVar.b);
            }
        }
        return arrayList;
    }

    public final dv4 h(b bVar) {
        return bVar.c;
    }

    public synchronized void i(Class cls, Class cls2, dv4 dv4Var) {
        a(cls, cls2, dv4Var, false);
    }

    public synchronized List j(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            b bVar = (b) it2.next();
            if (bVar.b(cls, cls2)) {
                it2.remove();
                arrayList.add(h(bVar));
            }
        }
        return arrayList;
    }

    public synchronized List k(Class cls, Class cls2, dv4 dv4Var) {
        List j;
        j = j(cls, cls2);
        b(cls, cls2, dv4Var);
        return j;
    }

    public fx4(g06 g06Var, c cVar) {
        this.a = new ArrayList();
        this.c = new HashSet();
        this.d = g06Var;
        this.b = cVar;
    }
}
