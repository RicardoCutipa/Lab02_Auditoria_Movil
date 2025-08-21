package o;

import java.util.concurrent.Executor;
import o.cu7;
/* loaded from: classes2.dex */
public class y49 {
    public final Executor a;
    public final n52 b;
    public final o59 c;
    public final cu7 d;

    public y49(Executor executor, n52 n52Var, o59 o59Var, cu7 cu7Var) {
        this.a = executor;
        this.b = n52Var;
        this.c = o59Var;
        this.d = cu7Var;
    }

    public void c() {
        this.a.execute(new Runnable() { // from class: o.w49
            @Override // java.lang.Runnable
            public final void run() {
                y49.this.e();
            }
        });
    }

    public final /* synthetic */ Object d() {
        for (p88 p88Var : this.b.I()) {
            this.c.b(p88Var, 1);
        }
        return null;
    }

    public final /* synthetic */ void e() {
        this.d.a(new cu7.a() { // from class: o.x49
            @Override // o.cu7.a
            public final Object execute() {
                Object d;
                d = y49.this.d();
                return d;
            }
        });
    }
}
