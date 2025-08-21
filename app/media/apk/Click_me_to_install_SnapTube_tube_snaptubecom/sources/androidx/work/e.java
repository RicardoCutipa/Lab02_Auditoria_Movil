package androidx.work;

import android.os.Build;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import o.h31;
import o.p59;
/* loaded from: classes.dex */
public abstract class e {
    public UUID a;
    public p59 b;
    public Set c;

    /* loaded from: classes.dex */
    public static abstract class a {
        public p59 c;
        public Class e;
        public boolean a = false;
        public Set d = new HashSet();
        public UUID b = UUID.randomUUID();

        public a(Class cls) {
            this.e = cls;
            this.c = new p59(this.b.toString(), cls.getName());
            a(cls.getName());
        }

        public final a a(String str) {
            this.d.add(str);
            return d();
        }

        public final e b() {
            boolean z;
            e c = c();
            h31 h31Var = this.c.j;
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || !h31Var.e()) && !h31Var.f() && !h31Var.g() && (i < 23 || !h31Var.h())) {
                z = false;
            } else {
                z = true;
            }
            if (this.c.q && z) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            this.b = UUID.randomUUID();
            p59 p59Var = new p59(this.c);
            this.c = p59Var;
            p59Var.a = this.b.toString();
            return c;
        }

        public abstract e c();

        public abstract a d();

        public final a e(h31 h31Var) {
            this.c.j = h31Var;
            return d();
        }

        public final a f(b bVar) {
            this.c.e = bVar;
            return d();
        }
    }

    public e(UUID uuid, p59 p59Var, Set set) {
        this.a = uuid;
        this.b = p59Var;
        this.c = set;
    }

    public String a() {
        return this.a.toString();
    }

    public Set b() {
        return this.c;
    }

    public p59 c() {
        return this.b;
    }
}
