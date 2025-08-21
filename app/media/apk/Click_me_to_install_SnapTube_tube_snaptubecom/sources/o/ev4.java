package o;

import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class ev4 {
    public final fx4 a;
    public final a b;

    /* loaded from: classes.dex */
    public static class a {
        public final Map a = new HashMap();

        /* renamed from: o.ev4$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0516a {
            public final List a;

            public C0516a(List list) {
                this.a = list;
            }
        }

        public void a() {
            this.a.clear();
        }

        public List b(Class cls) {
            C0516a c0516a = (C0516a) this.a.get(cls);
            if (c0516a == null) {
                return null;
            }
            return c0516a.a;
        }

        public void c(Class cls, List list) {
            if (((C0516a) this.a.put(cls, new C0516a(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public ev4(g06 g06Var) {
        this(new fx4(g06Var));
    }

    public static Class b(Object obj) {
        return obj.getClass();
    }

    public synchronized void a(Class cls, Class cls2, dv4 dv4Var) {
        this.a.b(cls, cls2, dv4Var);
        this.b.a();
    }

    public synchronized List c(Class cls) {
        return this.a.g(cls);
    }

    public List d(Object obj) {
        List e = e(b(obj));
        if (!e.isEmpty()) {
            int size = e.size();
            List emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                cv4 cv4Var = (cv4) e.get(i);
                if (cv4Var.a(obj)) {
                    if (z) {
                        emptyList = new ArrayList(size - i);
                        z = false;
                    }
                    emptyList.add(cv4Var);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new Registry.NoModelLoaderAvailableException(obj, e);
        }
        throw new Registry.NoModelLoaderAvailableException(obj);
    }

    public final synchronized List e(Class cls) {
        List b;
        b = this.b.b(cls);
        if (b == null) {
            b = Collections.unmodifiableList(this.a.c(cls));
            this.b.c(cls, b);
        }
        return b;
    }

    public synchronized void f(Class cls, Class cls2, dv4 dv4Var) {
        this.a.i(cls, cls2, dv4Var);
        this.b.a();
    }

    public synchronized void g(Class cls, Class cls2, dv4 dv4Var) {
        h(this.a.k(cls, cls2, dv4Var));
        this.b.a();
    }

    public final void h(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((dv4) it2.next()).a();
        }
    }

    public ev4(fx4 fx4Var) {
        this.b = new a();
        this.a = fx4Var;
    }
}
