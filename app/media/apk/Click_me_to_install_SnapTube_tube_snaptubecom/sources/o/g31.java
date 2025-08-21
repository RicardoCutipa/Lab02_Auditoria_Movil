package o;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class g31 {
    public static final String f = gb4.f("ConstraintTracker");
    public final rx7 a;
    public final Context b;
    public final Object c = new Object();
    public final Set d = new LinkedHashSet();
    public Object e;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (f31 f31Var : this.a) {
                f31Var.a(g31.this.e);
            }
        }
    }

    public g31(Context context, rx7 rx7Var) {
        this.b = context.getApplicationContext();
        this.a = rx7Var;
    }

    public void a(f31 f31Var) {
        synchronized (this.c) {
            try {
                if (this.d.add(f31Var)) {
                    if (this.d.size() == 1) {
                        this.e = b();
                        gb4.c().a(f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.e), new Throwable[0]);
                        e();
                    }
                    f31Var.a(this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Object b();

    public void c(f31 f31Var) {
        synchronized (this.c) {
            try {
                if (this.d.remove(f31Var) && this.d.isEmpty()) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Object obj) {
        synchronized (this.c) {
            try {
                Object obj2 = this.e;
                if (obj2 != obj && (obj2 == null || !obj2.equals(obj))) {
                    this.e = obj;
                    this.a.a().execute(new a(new ArrayList(this.d)));
                }
            } finally {
            }
        }
    }

    public abstract void e();

    public abstract void f();
}
