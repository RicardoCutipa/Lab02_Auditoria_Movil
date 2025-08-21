package o;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public abstract class hd2 {
    public static final g a = new a();

    /* loaded from: classes.dex */
    public class b implements d {
        @Override // o.hd2.d
        /* renamed from: a */
        public List create() {
            return new ArrayList();
        }
    }

    /* loaded from: classes.dex */
    public class c implements g {
        @Override // o.hd2.g
        /* renamed from: b */
        public void a(List list) {
            list.clear();
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        Object create();
    }

    /* loaded from: classes.dex */
    public static final class e implements g06 {
        public final d a;
        public final g b;
        public final g06 c;

        public e(g06 g06Var, d dVar, g gVar) {
            this.c = g06Var;
            this.a = dVar;
            this.b = gVar;
        }

        @Override // o.g06
        public Object a() {
            Object a = this.c.a();
            if (a == null) {
                a = this.a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + a.getClass());
                }
            }
            if (a instanceof f) {
                ((f) a).d().b(false);
            }
            return a;
        }

        @Override // o.g06
        public boolean b(Object obj) {
            if (obj instanceof f) {
                ((f) obj).d().b(true);
            }
            this.b.a(obj);
            return this.c.b(obj);
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        ln7 d();
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(Object obj);
    }

    public static g06 a(g06 g06Var, d dVar) {
        return b(g06Var, dVar, c());
    }

    public static g06 b(g06 g06Var, d dVar, g gVar) {
        return new e(g06Var, dVar, gVar);
    }

    public static g c() {
        return a;
    }

    public static g06 d(int i, d dVar) {
        return a(new k06(i), dVar);
    }

    public static g06 e() {
        return f(20);
    }

    public static g06 f(int i) {
        return b(new k06(i), new b(), new c());
    }

    /* loaded from: classes.dex */
    public class a implements g {
        @Override // o.hd2.g
        public void a(Object obj) {
        }
    }
}
