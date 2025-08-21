package o;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class mt extends xa7 implements Map {
    public th4 h;

    /* loaded from: classes.dex */
    public class a extends th4 {
        public a() {
        }

        @Override // o.th4
        public void a() {
            mt.this.clear();
        }

        @Override // o.th4
        public Object b(int i, int i2) {
            return mt.this.b[(i << 1) + i2];
        }

        @Override // o.th4
        public Map c() {
            return mt.this;
        }

        @Override // o.th4
        public int d() {
            return mt.this.c;
        }

        @Override // o.th4
        public int e(Object obj) {
            return mt.this.g(obj);
        }

        @Override // o.th4
        public int f(Object obj) {
            return mt.this.i(obj);
        }

        @Override // o.th4
        public void g(Object obj, Object obj2) {
            mt.this.put(obj, obj2);
        }

        @Override // o.th4
        public void h(int i) {
            mt.this.l(i);
        }

        @Override // o.th4
        public Object i(int i, Object obj) {
            return mt.this.m(i, obj);
        }
    }

    public mt() {
    }

    @Override // java.util.Map
    public Set entrySet() {
        return o().l();
    }

    @Override // java.util.Map
    public Set keySet() {
        return o().m();
    }

    public final th4 o() {
        if (this.h == null) {
            this.h = new a();
        }
        return this.h;
    }

    public boolean p(Collection collection) {
        return th4.p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        d(this.c + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection values() {
        return o().n();
    }

    public mt(int i) {
        super(i);
    }

    public mt(xa7 xa7Var) {
        super(xa7Var);
    }
}
