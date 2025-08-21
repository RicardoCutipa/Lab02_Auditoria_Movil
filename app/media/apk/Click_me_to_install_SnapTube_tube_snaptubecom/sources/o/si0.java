package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
/* loaded from: classes.dex */
public class si0 implements vi0 {
    @Override // o.vi0
    public float a(ui0 ui0Var) {
        return c(ui0Var) * 2.0f;
    }

    @Override // o.vi0
    public void b(ui0 ui0Var) {
        m(ui0Var, f(ui0Var));
    }

    @Override // o.vi0
    public float c(ui0 ui0Var) {
        return p(ui0Var).d();
    }

    @Override // o.vi0
    public void d(ui0 ui0Var, float f) {
        ui0Var.f().setElevation(f);
    }

    @Override // o.vi0
    public ColorStateList e(ui0 ui0Var) {
        return p(ui0Var).b();
    }

    @Override // o.vi0
    public float f(ui0 ui0Var) {
        return p(ui0Var).c();
    }

    @Override // o.vi0
    public float g(ui0 ui0Var) {
        return c(ui0Var) * 2.0f;
    }

    @Override // o.vi0
    public void h(ui0 ui0Var, float f) {
        p(ui0Var).h(f);
    }

    @Override // o.vi0
    public void i(ui0 ui0Var) {
        m(ui0Var, f(ui0Var));
    }

    @Override // o.vi0
    public void j(ui0 ui0Var, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        ui0Var.b(new ul6(colorStateList, f));
        View f4 = ui0Var.f();
        f4.setClipToOutline(true);
        f4.setElevation(f2);
        m(ui0Var, f3);
    }

    @Override // o.vi0
    public void k(ui0 ui0Var) {
        if (!ui0Var.c()) {
            ui0Var.a(0, 0, 0, 0);
            return;
        }
        float f = f(ui0Var);
        float c = c(ui0Var);
        int ceil = (int) Math.ceil(vl6.a(f, c, ui0Var.e()));
        int ceil2 = (int) Math.ceil(vl6.b(f, c, ui0Var.e()));
        ui0Var.a(ceil, ceil2, ceil, ceil2);
    }

    @Override // o.vi0
    public float l(ui0 ui0Var) {
        return ui0Var.f().getElevation();
    }

    @Override // o.vi0
    public void m(ui0 ui0Var, float f) {
        p(ui0Var).g(f, ui0Var.c(), ui0Var.e());
        k(ui0Var);
    }

    @Override // o.vi0
    public void o(ui0 ui0Var, ColorStateList colorStateList) {
        p(ui0Var).f(colorStateList);
    }

    public final ul6 p(ui0 ui0Var) {
        return (ul6) ui0Var.d();
    }

    @Override // o.vi0
    public void n() {
    }
}
