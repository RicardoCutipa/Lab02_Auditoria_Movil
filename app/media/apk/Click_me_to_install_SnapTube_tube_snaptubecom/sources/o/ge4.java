package o;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
/* loaded from: classes.dex */
public final class ge4 implements nt {
    public final yz2 a;
    public final b b;
    public final Map c;
    public final Map d;
    public final int e;
    public int f;

    /* loaded from: classes.dex */
    public static final class a implements d06 {
        public final b a;
        public int b;
        public Class c;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // o.d06
        public void a() {
            this.a.c(this);
        }

        public void b(int i, Class cls) {
            this.b = i;
            this.c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.b != aVar.b || this.c != aVar.c) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int i;
            int i2 = this.b * 31;
            Class cls = this.c;
            if (cls != null) {
                i = cls.hashCode();
            } else {
                i = 0;
            }
            return i2 + i;
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends t40 {
        @Override // o.t40
        /* renamed from: d */
        public a a() {
            return new a(this);
        }

        public a e(int i, Class cls) {
            a aVar = (a) b();
            aVar.b(i, cls);
            return aVar;
        }
    }

    @VisibleForTesting
    public ge4() {
        this.a = new yz2();
        this.b = new b();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = 4194304;
    }

    @Override // o.nt
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                c();
            } else if (i >= 20 || i == 15) {
                g(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(int i, Class cls) {
        NavigableMap l = l(cls);
        Integer num = (Integer) l.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                l.remove(Integer.valueOf(i));
                return;
            } else {
                l.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    @Override // o.nt
    public synchronized void c() {
        g(0);
    }

    @Override // o.nt
    public synchronized Object d(int i, Class cls) {
        a e;
        try {
            Integer num = (Integer) l(cls).ceilingKey(Integer.valueOf(i));
            if (o(i, num)) {
                e = this.b.e(num.intValue(), cls);
            } else {
                e = this.b.e(i, cls);
            }
        } catch (Throwable th) {
            throw th;
        }
        return k(e, cls);
    }

    @Override // o.nt
    public synchronized Object e(int i, Class cls) {
        return k(this.b.e(i, cls), cls);
    }

    public final void f() {
        g(this.e);
    }

    public final void g(int i) {
        while (this.f > i) {
            Object f = this.a.f();
            w16.d(f);
            dt h = h(f);
            this.f -= h.b(f) * h.a();
            b(h.b(f), f.getClass());
            if (Log.isLoggable(h.getTag(), 2)) {
                Log.v(h.getTag(), "evicted: " + h.b(f));
            }
        }
    }

    public final dt h(Object obj) {
        return i(obj.getClass());
    }

    public final dt i(Class cls) {
        dt dtVar = (dt) this.d.get(cls);
        if (dtVar == null) {
            if (cls.equals(int[].class)) {
                dtVar = new sp3();
            } else if (cls.equals(byte[].class)) {
                dtVar = new ge0();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.d.put(cls, dtVar);
        }
        return dtVar;
    }

    public final Object j(a aVar) {
        return this.a.a(aVar);
    }

    public final Object k(a aVar, Class cls) {
        dt i = i(cls);
        Object j = j(aVar);
        if (j != null) {
            this.f -= i.b(j) * i.a();
            b(i.b(j), cls);
        }
        if (j == null) {
            if (Log.isLoggable(i.getTag(), 2)) {
                Log.v(i.getTag(), "Allocated " + aVar.b + " bytes");
            }
            return i.newArray(aVar.b);
        }
        return j;
    }

    public final NavigableMap l(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.c.get(cls);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.c.put(cls, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    public final boolean m() {
        int i = this.f;
        if (i != 0 && this.e / i < 2) {
            return false;
        }
        return true;
    }

    public final boolean n(int i) {
        if (i <= this.e / 2) {
            return true;
        }
        return false;
    }

    public final boolean o(int i, Integer num) {
        if (num != null && (m() || num.intValue() <= i * 8)) {
            return true;
        }
        return false;
    }

    @Override // o.nt
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        dt i = i(cls);
        int b2 = i.b(obj);
        int a2 = i.a() * b2;
        if (!n(a2)) {
            return;
        }
        a e = this.b.e(b2, cls);
        this.a.d(e, obj);
        NavigableMap l = l(cls);
        Integer num = (Integer) l.get(Integer.valueOf(e.b));
        Integer valueOf = Integer.valueOf(e.b);
        int i2 = 1;
        if (num != null) {
            i2 = 1 + num.intValue();
        }
        l.put(valueOf, Integer.valueOf(i2));
        this.f += a2;
        f();
    }

    public ge4(int i) {
        this.a = new yz2();
        this.b = new b();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = i;
    }
}
