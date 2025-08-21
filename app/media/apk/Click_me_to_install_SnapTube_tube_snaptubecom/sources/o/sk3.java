package o;

import android.view.View;
import com.trello.rxlifecycle.components.RxFragment;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public abstract class sk3 extends wu4 implements jb3 {
    public final /* synthetic */ rk3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk3(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, "itemView");
        cr3.f(vc3Var, "actionListener");
        this.m = new rk3(view, null, 0L, 0.0f, 14, null);
    }

    @Override // o.lb3
    public void E() {
        this.m.E();
    }

    @Override // o.lb3
    public boolean G() {
        return this.m.G();
    }

    @Override // o.jb3
    public void g() {
        this.m.g();
    }

    @Override // o.lb3
    public void l() {
        this.m.l();
    }

    @Override // o.lb3
    public boolean r(int i, int i2) {
        return this.m.r(i, i2);
    }

    @Override // o.jb3
    public void u() {
        this.m.u();
    }
}
