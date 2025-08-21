package o;

import java.util.concurrent.ConcurrentLinkedQueue;
/* loaded from: classes4.dex */
public abstract class gy4 extends com.tencent.matrix.lifecycle.a implements ng3 {
    public final ConcurrentLinkedQueue d;
    public final vu2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy4(vu2 vu2Var, pg3... pg3VarArr) {
        super(true);
        cr3.f(vu2Var, "reduceOperator");
        cr3.f(pg3VarArr, "statefulOwners");
        this.e = vu2Var;
        this.d = new ConcurrentLinkedQueue();
        for (pg3 pg3Var : pg3VarArr) {
            t(pg3Var);
        }
    }

    public final void C(com.tencent.matrix.lifecycle.a aVar) {
        this.d.remove(aVar);
        aVar.i(this);
        s();
    }

    @Override // o.ng3
    public void d() {
        s();
    }

    @Override // o.ng3
    public void e() {
        s();
    }

    @Override // com.tencent.matrix.lifecycle.a, o.og3
    public boolean f() {
        if (this.d.isEmpty()) {
            return super.f();
        }
        Boolean bool = (Boolean) this.e.invoke(this.d);
        if (bool.booleanValue()) {
            o();
        } else {
            n();
        }
        return bool.booleanValue();
    }

    public void r(com.tencent.matrix.lifecycle.a aVar) {
        cr3.f(aVar, "owner");
        t(aVar);
    }

    public final void s() {
        if (((Boolean) this.e.invoke(this.d)).booleanValue()) {
            o();
        } else {
            n();
        }
    }

    public final void t(pg3 pg3Var) {
        if (!(pg3Var instanceof gy4)) {
            this.d.add(pg3Var);
            pg3Var.a(this);
            return;
        }
        throw new IllegalArgumentException("NOT allow to add MultiSourceStatefulOwner as source, consider to add its shadow owner");
    }

    public void y(com.tencent.matrix.lifecycle.a aVar) {
        cr3.f(aVar, "owner");
        C(aVar);
    }
}
