package o;

import android.graphics.Rect;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import o.wo2;
/* loaded from: classes.dex */
public final class n13 implements wo2 {
    public static final a d = new a(null);
    public final mc0 a;
    public final b b;
    public final wo2.b c;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final void a(mc0 mc0Var) {
            cr3.f(mc0Var, "bounds");
            if (mc0Var.d() == 0 && mc0Var.a() == 0) {
                throw new IllegalArgumentException("Bounds must be non zero".toString());
            }
            if (mc0Var.b() != 0 && mc0Var.c() != 0) {
                throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features".toString());
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public static final a b = new a(null);
        public static final b c = new b("FOLD");
        public static final b d = new b("HINGE");
        public final String a;

        /* loaded from: classes.dex */
        public static final class a {
            public a() {
            }

            public final b a() {
                return b.c;
            }

            public final b b() {
                return b.d;
            }

            public /* synthetic */ a(nf1 nf1Var) {
                this();
            }
        }

        public b(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public n13(mc0 mc0Var, b bVar, wo2.b bVar2) {
        cr3.f(mc0Var, "featureBounds");
        cr3.f(bVar, "type");
        cr3.f(bVar2, RemoteConfigConstants$ResponseFieldKey.STATE);
        this.a = mc0Var;
        this.b = bVar;
        this.c = bVar2;
        d.a(mc0Var);
    }

    @Override // o.wn1
    public Rect a() {
        return this.a.f();
    }

    @Override // o.wo2
    public boolean b() {
        b bVar = this.b;
        b.a aVar = b.b;
        if (cr3.a(bVar, aVar.b())) {
            return true;
        }
        if (cr3.a(this.b, aVar.a()) && cr3.a(d(), wo2.b.d)) {
            return true;
        }
        return false;
    }

    @Override // o.wo2
    public wo2.a c() {
        if (this.a.d() > this.a.a()) {
            return wo2.a.d;
        }
        return wo2.a.c;
    }

    public wo2.b d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        if (!cr3.a(n13.class, cls)) {
            return false;
        }
        if (obj != null) {
            n13 n13Var = (n13) obj;
            if (cr3.a(this.a, n13Var.a) && cr3.a(this.b, n13Var.b) && cr3.a(d(), n13Var.d())) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + d().hashCode();
    }

    public String toString() {
        return ((Object) n13.class.getSimpleName()) + " { " + this.a + ", type=" + this.b + ", state=" + d() + " }";
    }
}
