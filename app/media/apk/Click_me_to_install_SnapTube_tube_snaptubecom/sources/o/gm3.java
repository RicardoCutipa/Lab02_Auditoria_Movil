package o;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes3.dex */
public class gm3 {
    public d a;

    /* loaded from: classes3.dex */
    public static class b {
        public static gm3 a = new gm3();
    }

    /* loaded from: classes3.dex */
    public interface c {
        Object a(Class cls);
    }

    /* loaded from: classes3.dex */
    public static class d {
        public c a;
        public Map b = new ConcurrentHashMap();

        public d(c cVar) {
            this.a = cVar;
        }

        public Object a(Class cls) {
            Object obj;
            Object obj2 = this.b.get(cls);
            if (obj2 != null) {
                return obj2;
            }
            synchronized (this) {
                try {
                    obj = this.b.get(cls);
                    if (obj == null) {
                        obj = this.a.a(cls);
                        this.b.put(cls, obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return obj;
        }
    }

    public static gm3 d() {
        return b.a;
    }

    public x83 a() {
        return (x83) this.a.a(x83.class);
    }

    public a93 b() {
        return (a93) this.a.a(a93.class);
    }

    public hb3 c() {
        return (hb3) this.a.a(hb3.class);
    }

    public mb3 e() {
        return (mb3) this.a.a(mb3.class);
    }

    public xb3 f() {
        return (xb3) this.a.a(xb3.class);
    }

    public md3 g() {
        return (md3) this.a.a(md3.class);
    }

    public mf3 h() {
        return (mf3) this.a.a(mf3.class);
    }

    public qf3 i() {
        return (qf3) this.a.a(qf3.class);
    }

    public fe1 j() {
        return (fe1) this.a.a(fe1.class);
    }

    public void k(c cVar) {
        this.a = new d(cVar);
    }

    public gm3() {
    }
}
