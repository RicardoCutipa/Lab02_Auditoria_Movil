package o;

import java.util.List;
import java.util.concurrent.ExecutionException;
import o.x30;
/* loaded from: classes4.dex */
public class sg2 {
    public final int a;
    public final int b;
    public int c;
    public final boolean d;
    public final x30 f;
    public final x30.d g;
    public final x30.d h = new a();
    public boolean e = true;

    /* loaded from: classes4.dex */
    public class a implements x30.d {
        @Override // o.x30.d
        public void a(int i, ExecutionException executionException) {
            sg2.this.g.a(i, executionException);
        }

        @Override // o.x30.d
        public void b(int i, int i2, x30.e eVar) {
            boolean z;
            sg2 sg2Var = sg2.this;
            List list = eVar.a;
            if (list != null && !list.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            sg2Var.e = z;
            sg2.this.c = eVar.a.size() + i;
            sg2.this.g.b(i, i2, eVar);
        }

        public a() {
        }
    }

    public sg2(x30 x30Var, x30.d dVar, int i, int i2, boolean z) {
        this.f = x30Var;
        this.g = dVar;
        this.a = i;
        this.b = i2;
        this.d = z;
    }

    public void c() {
        int i = this.c;
        if (i == 0) {
            i = this.a;
        }
        x30 x30Var = this.f;
        if (x30Var != null) {
            x30Var.f(0, i, this.h, this.d);
        }
    }
}
