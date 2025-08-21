package androidx.lifecycle;

import android.app.Application;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.reflect.InvocationTargetException;
import o.bi;
import o.bz4;
import o.cr3;
import o.gt8;
import o.jt8;
import o.lt8;
import o.mt8;
import o.nf1;
import o.nt8;
import o.x71;
/* loaded from: classes.dex */
public class n {
    public final mt8 a;
    public final b b;
    public final x71 c;

    /* loaded from: classes.dex */
    public interface b {
        gt8 create(Class cls);

        gt8 create(Class cls, x71 x71Var);
    }

    /* loaded from: classes.dex */
    public static class c implements b {
        public static c b;
        public static final a a = new a(null);
        public static final x71.b c = a.C0027a.a;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: androidx.lifecycle.n$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0027a implements x71.b {
                public static final C0027a a = new C0027a();
            }

            public a() {
            }

            public final c a() {
                if (c.b == null) {
                    c.b = new c();
                }
                c cVar = c.b;
                cr3.c(cVar);
                return cVar;
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        @Override // androidx.lifecycle.n.b
        public /* synthetic */ gt8 create(Class cls, x71 x71Var) {
            return jt8.b(this, cls, x71Var);
        }

        @Override // androidx.lifecycle.n.b
        public gt8 create(Class cls) {
            cr3.f(cls, "modelClass");
            try {
                Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
                cr3.e(newInstance, "{\n                modelC…wInstance()\n            }");
                return (gt8) newInstance;
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public void a(gt8 gt8Var) {
            cr3.f(gt8Var, "viewModel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(mt8 mt8Var, b bVar) {
        this(mt8Var, bVar, null, 4, null);
        cr3.f(mt8Var, "store");
        cr3.f(bVar, "factory");
    }

    public gt8 a(Class cls) {
        cr3.f(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public gt8 b(String str, Class cls) {
        gt8 create;
        d dVar;
        cr3.f(str, "key");
        cr3.f(cls, "modelClass");
        gt8 b2 = this.a.b(str);
        if (cls.isInstance(b2)) {
            b bVar = this.b;
            if (bVar instanceof d) {
                dVar = (d) bVar;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                cr3.c(b2);
                dVar.a(b2);
            }
            cr3.d(b2, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return b2;
        }
        bz4 bz4Var = new bz4(this.c);
        bz4Var.c(c.c, str);
        try {
            create = this.b.create(cls, bz4Var);
        } catch (AbstractMethodError unused) {
            create = this.b.create(cls);
        }
        this.a.d(str, create);
        return create;
    }

    /* loaded from: classes.dex */
    public static class a extends c {
        public static a f;
        public final Application d;
        public static final C0025a e = new C0025a(null);
        public static final x71.b g = C0025a.C0026a.a;

        /* renamed from: androidx.lifecycle.n$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0025a {

            /* renamed from: androidx.lifecycle.n$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0026a implements x71.b {
                public static final C0026a a = new C0026a();
            }

            public C0025a() {
            }

            public final b a(nt8 nt8Var) {
                cr3.f(nt8Var, "owner");
                if (nt8Var instanceof androidx.lifecycle.d) {
                    return ((androidx.lifecycle.d) nt8Var).getDefaultViewModelProviderFactory();
                }
                return c.a.a();
            }

            public final a b(Application application) {
                cr3.f(application, MimeTypes.BASE_TYPE_APPLICATION);
                if (a.f == null) {
                    a.f = new a(application);
                }
                a aVar = a.f;
                cr3.c(aVar);
                return aVar;
            }

            public /* synthetic */ C0025a(nf1 nf1Var) {
                this();
            }
        }

        public a(Application application, int i) {
            this.d = application;
        }

        @Override // androidx.lifecycle.n.c, androidx.lifecycle.n.b
        public gt8 create(Class cls, x71 x71Var) {
            cr3.f(cls, "modelClass");
            cr3.f(x71Var, "extras");
            if (this.d != null) {
                return create(cls);
            }
            Application application = (Application) x71Var.a(g);
            if (application != null) {
                return e(cls, application);
            }
            if (!bi.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }

        public final gt8 e(Class cls, Application application) {
            if (bi.class.isAssignableFrom(cls)) {
                try {
                    gt8 gt8Var = (gt8) cls.getConstructor(Application.class).newInstance(application);
                    cr3.e(gt8Var, "{\n                try {\n…          }\n            }");
                    return gt8Var;
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e2);
                } catch (InstantiationException e3) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e3);
                } catch (NoSuchMethodException e4) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e4);
                } catch (InvocationTargetException e5) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e5);
                }
            }
            return super.create(cls);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            cr3.f(application, MimeTypes.BASE_TYPE_APPLICATION);
        }

        @Override // androidx.lifecycle.n.c, androidx.lifecycle.n.b
        public gt8 create(Class cls) {
            cr3.f(cls, "modelClass");
            Application application = this.d;
            if (application != null) {
                return e(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }

    public n(mt8 mt8Var, b bVar, x71 x71Var) {
        cr3.f(mt8Var, "store");
        cr3.f(bVar, "factory");
        cr3.f(x71Var, "defaultCreationExtras");
        this.a = mt8Var;
        this.b = bVar;
        this.c = x71Var;
    }

    public /* synthetic */ n(mt8 mt8Var, b bVar, x71 x71Var, int i, nf1 nf1Var) {
        this(mt8Var, bVar, (i & 4) != 0 ? x71.a.b : x71Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(nt8 nt8Var) {
        this(nt8Var.getViewModelStore(), a.e.a(nt8Var), lt8.a(nt8Var));
        cr3.f(nt8Var, "owner");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(nt8 nt8Var, b bVar) {
        this(nt8Var.getViewModelStore(), bVar, lt8.a(nt8Var));
        cr3.f(nt8Var, "owner");
        cr3.f(bVar, "factory");
    }
}
