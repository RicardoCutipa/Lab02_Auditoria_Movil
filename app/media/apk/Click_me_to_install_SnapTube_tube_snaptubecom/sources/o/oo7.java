package o;

import java.util.List;
/* loaded from: classes.dex */
public abstract class oo7 implements Runnable {
    public final j57 a = j57.t();

    /* loaded from: classes.dex */
    public class a extends oo7 {
        public final /* synthetic */ c59 b;
        public final /* synthetic */ String c;

        public a(c59 c59Var, String str) {
            this.b = c59Var;
            this.c = str;
        }

        @Override // o.oo7
        /* renamed from: d */
        public List c() {
            return (List) p59.t.apply(this.b.u().r().i(this.c));
        }
    }

    public static oo7 a(c59 c59Var, String str) {
        return new a(c59Var, str);
    }

    public i44 b() {
        return this.a;
    }

    public abstract Object c();

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.p(c());
        } catch (Throwable th) {
            this.a.q(th);
        }
    }
}
