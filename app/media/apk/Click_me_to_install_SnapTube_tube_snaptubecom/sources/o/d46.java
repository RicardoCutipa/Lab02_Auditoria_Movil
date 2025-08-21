package o;

import com.tencent.matrix.lifecycle.ReduceOperators;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import o.ag3;
/* loaded from: classes4.dex */
public final class d46 extends com.tencent.matrix.lifecycle.a implements z83 {
    public static final d46 e = new d46();
    public static final a d = new a(ReduceOperators.d.a(), new pg3[]{com.tencent.matrix.lifecycle.b.c(h46.b), ProcessExplicitBackgroundOwner.f, com.tencent.matrix.lifecycle.b.c(g46.g)});

    /* loaded from: classes4.dex */
    public static final class a extends yk3 implements ag3 {
        public a(vu2 vu2Var, pg3[] pg3VarArr) {
            super(vu2Var, pg3VarArr);
        }

        @Override // o.ag3
        public boolean c() {
            return ag3.a.a(this);
        }
    }

    public d46() {
        super(false, 1, null);
    }

    @Override // com.tencent.matrix.lifecycle.a, o.mg3
    public void a(ng3 ng3Var) {
        cr3.f(ng3Var, "observer");
        d.a(ng3Var);
    }

    @Override // com.tencent.matrix.lifecycle.a, o.og3
    public boolean f() {
        return d.f();
    }

    @Override // com.tencent.matrix.lifecycle.a
    public void i(ng3 ng3Var) {
        cr3.f(ng3Var, "observer");
        d.i(ng3Var);
    }
}
