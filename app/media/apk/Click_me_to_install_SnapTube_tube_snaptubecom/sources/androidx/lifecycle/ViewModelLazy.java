package androidx.lifecycle;

import androidx.lifecycle.n;
import o.bx3;
import o.cr3;
import o.ex3;
import o.gt8;
import o.i14;
import o.mt8;
import o.nf1;
import o.tu2;
import o.x71;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class ViewModelLazy implements i14 {
    public final ex3 a;
    public final tu2 b;
    public final tu2 c;
    public final tu2 d;
    public gt8 e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelLazy(ex3 ex3Var, tu2 tu2Var, tu2 tu2Var2) {
        this(ex3Var, tu2Var, tu2Var2, null, 8, null);
        cr3.f(ex3Var, "viewModelClass");
        cr3.f(tu2Var, "storeProducer");
        cr3.f(tu2Var2, "factoryProducer");
    }

    @Override // o.i14
    /* renamed from: a */
    public gt8 getValue() {
        gt8 gt8Var = this.e;
        if (gt8Var == null) {
            gt8 a = new n((mt8) this.b.invoke(), (n.b) this.c.invoke(), (x71) this.d.invoke()).a(bx3.a(this.a));
            this.e = a;
            return a;
        }
        return gt8Var;
    }

    public ViewModelLazy(ex3 ex3Var, tu2 tu2Var, tu2 tu2Var2, tu2 tu2Var3) {
        cr3.f(ex3Var, "viewModelClass");
        cr3.f(tu2Var, "storeProducer");
        cr3.f(tu2Var2, "factoryProducer");
        cr3.f(tu2Var3, "extrasProducer");
        this.a = ex3Var;
        this.b = tu2Var;
        this.c = tu2Var2;
        this.d = tu2Var3;
    }

    public /* synthetic */ ViewModelLazy(ex3 ex3Var, tu2 tu2Var, tu2 tu2Var2, tu2 tu2Var3, int i, nf1 nf1Var) {
        this(ex3Var, tu2Var, tu2Var2, (i & 8) != 0 ? new tu2() { // from class: androidx.lifecycle.ViewModelLazy.1
            @Override // o.tu2
            @NotNull
            public final x71.a invoke() {
                return x71.a.b;
            }
        } : tu2Var3);
    }
}
