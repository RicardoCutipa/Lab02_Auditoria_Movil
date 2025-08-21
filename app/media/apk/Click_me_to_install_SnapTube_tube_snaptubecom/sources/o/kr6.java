package o;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import o.r40;
/* loaded from: classes4.dex */
public final class kr6 extends r40 {
    public kr6() {
        A(300L);
    }

    @Override // o.r40
    public void d0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        ViewPropertyAnimator animate = a0Var.itemView.animate();
        animate.scaleX(1.0f);
        animate.scaleY(1.0f);
        animate.setDuration(l());
        animate.setInterpolator(q0());
        animate.setListener(new r40.d(this, a0Var));
        animate.setStartDelay(p0(a0Var));
        animate.start();
    }

    @Override // o.r40
    public void g0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        ViewPropertyAnimator animate = a0Var.itemView.animate();
        animate.scaleX(0.25f);
        animate.scaleY(0.25f);
        animate.alpha(0.0f);
        animate.setDuration(o());
        animate.setInterpolator(q0());
        animate.setListener(new r40.e(this, a0Var));
        animate.setStartDelay(s0(a0Var));
        animate.start();
    }

    @Override // o.r40
    public void u0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        View view = a0Var.itemView;
        view.setPivotY(view.getHeight());
        a0Var.itemView.setScaleX(0.0f);
        a0Var.itemView.setScaleY(0.0f);
    }

    @Override // o.r40
    public void w0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        View view = a0Var.itemView;
        view.setPivotY(view.getHeight());
        a0Var.itemView.setPivotX(0.0f);
    }
}
