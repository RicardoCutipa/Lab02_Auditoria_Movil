package o;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import o.cu7;
/* loaded from: classes2.dex */
public class bi1 implements gu6 {
    public static final Logger f = Logger.getLogger(d98.class.getName());
    public final o59 a;
    public final Executor b;
    public final pz c;
    public final n52 d;
    public final cu7 e;

    public bi1(Executor executor, pz pzVar, o59 o59Var, n52 n52Var, cu7 cu7Var) {
        this.b = executor;
        this.c = pzVar;
        this.a = o59Var;
        this.d = n52Var;
        this.e = cu7Var;
    }

    @Override // o.gu6
    public void a(final p88 p88Var, final x42 x42Var, final g98 g98Var) {
        this.b.execute(new Runnable() { // from class: o.yh1
            @Override // java.lang.Runnable
            public final void run() {
                bi1.this.e(p88Var, g98Var, x42Var);
            }
        });
    }

    public final /* synthetic */ Object d(p88 p88Var, x42 x42Var) {
        this.d.S(p88Var, x42Var);
        this.a.b(p88Var, 1);
        return null;
    }

    public final /* synthetic */ void e(final p88 p88Var, g98 g98Var, x42 x42Var) {
        try {
            o88 a = this.c.a(p88Var.b());
            if (a == null) {
                String format = String.format("Transport backend '%s' is not registered", p88Var.b());
                f.warning(format);
                g98Var.a(new IllegalArgumentException(format));
                return;
            }
            final x42 b = a.b(x42Var);
            this.e.a(new cu7.a() { // from class: o.zh1
                @Override // o.cu7.a
                public final Object execute() {
                    Object d;
                    d = bi1.this.d(p88Var, b);
                    return d;
                }
            });
            g98Var.a(null);
        } catch (Exception e) {
            Logger logger = f;
            logger.warning("Error scheduling event " + e.getMessage());
            g98Var.a(e);
        }
    }
}
