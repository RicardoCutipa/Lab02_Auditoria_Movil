package o;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import o.dz0;
/* loaded from: classes2.dex */
public class dz0 extends e0 implements ty0 {
    public static final b76 h = new b76() { // from class: o.zy0
        @Override // o.b76
        public final Object get() {
            return Collections.emptySet();
        }
    };
    public final Map a;
    public final Map b;
    public final Map c;
    public final List d;
    public final q42 e;
    public final AtomicReference f;
    public final xy0 g;

    public static b i(Executor executor) {
        return new b(executor);
    }

    public static List m(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    @Override // o.e0, o.my0
    public /* bridge */ /* synthetic */ Object a(Class cls) {
        return super.a(cls);
    }

    @Override // o.my0
    public synchronized b76 b(Class cls) {
        o14 o14Var = (o14) this.c.get(cls);
        if (o14Var != null) {
            return o14Var;
        }
        return h;
    }

    @Override // o.e0, o.my0
    public /* bridge */ /* synthetic */ Set c(Class cls) {
        return super.c(cls);
    }

    @Override // o.my0
    public synchronized b76 d(Class cls) {
        z16.c(cls, "Null interface requested.");
        return (b76) this.b.get(cls);
    }

    @Override // o.my0
    public pi1 e(Class cls) {
        b76 d = d(cls);
        if (d == null) {
            return nj5.e();
        }
        if (d instanceof nj5) {
            return (nj5) d;
        }
        return nj5.i(d);
    }

    public final void j(List list) {
        ArrayList<Runnable> arrayList = new ArrayList();
        synchronized (this) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((b76) it2.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.g.a(componentRegistrar));
                        it2.remove();
                    }
                } catch (InvalidRegistrarException e) {
                    it2.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            if (this.a.isEmpty()) {
                ca1.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.a.keySet());
                arrayList2.addAll(list);
                ca1.a(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final gy0 gy0Var = (gy0) it3.next();
                this.a.put(gy0Var, new j14(new b76() { // from class: o.az0
                    @Override // o.b76
                    public final Object get() {
                        Object n;
                        n = dz0.this.n(gy0Var);
                        return n;
                    }
                }));
            }
            arrayList.addAll(s(list));
            arrayList.addAll(t());
            r();
        }
        for (Runnable runnable : arrayList) {
            runnable.run();
        }
        q();
    }

    public final void k(Map map, boolean z) {
        for (Map.Entry entry : map.entrySet()) {
            gy0 gy0Var = (gy0) entry.getKey();
            b76 b76Var = (b76) entry.getValue();
            if (gy0Var.l() || (gy0Var.m() && z)) {
                b76Var.get();
            }
        }
        this.e.d();
    }

    public void l(boolean z) {
        HashMap hashMap;
        if (!f24.a(this.f, null, Boolean.valueOf(z))) {
            return;
        }
        synchronized (this) {
            hashMap = new HashMap(this.a);
        }
        k(hashMap, z);
    }

    public final /* synthetic */ Object n(gy0 gy0Var) {
        return gy0Var.f().a(new mk6(gy0Var, this));
    }

    public final void q() {
        Boolean bool = (Boolean) this.f.get();
        if (bool != null) {
            k(this.a, bool.booleanValue());
        }
    }

    public final void r() {
        for (gy0 gy0Var : this.a.keySet()) {
            for (mk1 mk1Var : gy0Var.e()) {
                if (mk1Var.g() && !this.c.containsKey(mk1Var.c())) {
                    this.c.put(mk1Var.c(), o14.b(Collections.emptySet()));
                } else if (this.b.containsKey(mk1Var.c())) {
                    continue;
                } else if (!mk1Var.f()) {
                    if (!mk1Var.g()) {
                        this.b.put(mk1Var.c(), nj5.e());
                    }
                } else {
                    throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", gy0Var, mk1Var.c()));
                }
            }
        }
    }

    public final List s(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            gy0 gy0Var = (gy0) it2.next();
            if (gy0Var.n()) {
                final b76 b76Var = (b76) this.a.get(gy0Var);
                for (Class cls : gy0Var.h()) {
                    if (!this.b.containsKey(cls)) {
                        this.b.put(cls, b76Var);
                    } else {
                        final nj5 nj5Var = (nj5) ((b76) this.b.get(cls));
                        arrayList.add(new Runnable() { // from class: o.bz0
                            @Override // java.lang.Runnable
                            public final void run() {
                                nj5.this.j(b76Var);
                            }
                        });
                    }
                }
            }
        }
        return arrayList;
    }

    public final List t() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            gy0 gy0Var = (gy0) entry.getKey();
            if (!gy0Var.n()) {
                b76 b76Var = (b76) entry.getValue();
                for (Class cls : gy0Var.h()) {
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, new HashSet());
                    }
                    ((Set) hashMap.get(cls)).add(b76Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (!this.c.containsKey(entry2.getKey())) {
                this.c.put((Class) entry2.getKey(), o14.b((Collection) entry2.getValue()));
            } else {
                final o14 o14Var = (o14) this.c.get(entry2.getKey());
                for (final b76 b76Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: o.cz0
                        @Override // java.lang.Runnable
                        public final void run() {
                            o14.this.a(b76Var2);
                        }
                    });
                }
            }
        }
        return arrayList;
    }

    public dz0(Executor executor, Iterable iterable, Collection collection, xy0 xy0Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.f = new AtomicReference();
        q42 q42Var = new q42(executor);
        this.e = q42Var;
        this.g = xy0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(gy0.q(q42Var, q42.class, or7.class, t96.class));
        arrayList.add(gy0.q(this, ty0.class, new Class[0]));
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            gy0 gy0Var = (gy0) it2.next();
            if (gy0Var != null) {
                arrayList.add(gy0Var);
            }
        }
        this.d = m(iterable);
        j(arrayList);
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final Executor a;
        public final List b = new ArrayList();
        public final List c = new ArrayList();
        public xy0 d = xy0.a;

        public b(Executor executor) {
            this.a = executor;
        }

        public b b(gy0 gy0Var) {
            this.c.add(gy0Var);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.b.add(new b76() { // from class: o.ez0
                @Override // o.b76
                public final Object get() {
                    ComponentRegistrar f;
                    f = dz0.b.f(ComponentRegistrar.this);
                    return f;
                }
            });
            return this;
        }

        public b d(Collection collection) {
            this.b.addAll(collection);
            return this;
        }

        public dz0 e() {
            return new dz0(this.a, this.b, this.c, this.d);
        }

        public b g(xy0 xy0Var) {
            this.d = xy0Var;
            return this;
        }

        public static /* synthetic */ ComponentRegistrar f(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
