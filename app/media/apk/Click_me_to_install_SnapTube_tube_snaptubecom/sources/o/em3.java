package o;

import androidx.lifecycle.n;
/* loaded from: classes.dex */
public final class em3 implements n.b {
    public final ht8[] a;

    public em3(ht8... ht8VarArr) {
        cr3.f(ht8VarArr, "initializers");
        this.a = ht8VarArr;
    }

    @Override // androidx.lifecycle.n.b
    public /* synthetic */ gt8 create(Class cls) {
        return jt8.a(this, cls);
    }

    @Override // androidx.lifecycle.n.b
    public gt8 create(Class cls, x71 x71Var) {
        ht8[] ht8VarArr;
        cr3.f(cls, "modelClass");
        cr3.f(x71Var, "extras");
        gt8 gt8Var = null;
        for (ht8 ht8Var : this.a) {
            if (cr3.a(ht8Var.a(), cls)) {
                Object invoke = ht8Var.b().invoke(x71Var);
                gt8Var = invoke instanceof gt8 ? (gt8) invoke : null;
            }
        }
        if (gt8Var != null) {
            return gt8Var;
        }
        throw new IllegalArgumentException("No initializer set for given class " + cls.getName());
    }
}
