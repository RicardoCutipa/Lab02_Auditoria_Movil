package o;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import o.r40;
/* loaded from: classes4.dex */
public final class st1 extends r40 {

    /* loaded from: classes4.dex */
    public interface a {
        Object L();

        void t(Object obj);
    }

    public st1() {
    }

    public static final void D0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "$holder");
        if (a0Var.itemView.isAttachedToWindow()) {
            r40.c cVar = r40.t;
            View view = a0Var.itemView;
            cr3.e(view, "holder.itemView");
            cVar.a(view);
        }
    }

    public final void C0(final RecyclerView.a0 a0Var) {
        if (a0Var instanceof a) {
            E0(a0Var);
            Runnable runnable = new Runnable() { // from class: o.rt1
                @Override // java.lang.Runnable
                public final void run() {
                    st1.D0(RecyclerView.a0.this);
                }
            };
            ((a) a0Var).t(runnable);
            a0Var.itemView.postDelayed(runnable, l());
        }
    }

    public final void E0(RecyclerView.a0 a0Var) {
        Object L;
        if ((a0Var instanceof a) && (L = ((a) a0Var).L()) != null) {
            if (!(L instanceof Runnable)) {
                L = null;
            }
            Runnable runnable = (Runnable) L;
            if (runnable != null) {
                a0Var.itemView.removeCallbacks(runnable);
            }
        }
    }

    @Override // o.r40
    public void d0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        E0(a0Var);
        ViewPropertyAnimator animate = a0Var.itemView.animate();
        animate.alpha(1.0f);
        animate.translationY(0.0f);
        animate.setDuration(l());
        animate.setInterpolator(q0());
        animate.setListener(new r40.d(this, a0Var));
        animate.start();
    }

    @Override // o.r40
    public void g0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        ViewPropertyAnimator animate = a0Var.itemView.animate();
        animate.alpha(0.0f);
        animate.setDuration(1L);
        animate.setInterpolator(q0());
        animate.setListener(new r40.e(this, a0Var));
        animate.start();
    }

    @Override // o.r40, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void j(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "item");
        super.j(a0Var);
        r40.c cVar = r40.t;
        View view = a0Var.itemView;
        cr3.e(view, "item.itemView");
        cVar.a(view);
    }

    @Override // o.r40
    public void u0(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        a0Var.itemView.setAlpha(0.0f);
        View view = a0Var.itemView;
        view.setTranslationY((-view.getHeight()) * 0.3f);
        C0(a0Var);
    }

    public st1(Interpolator interpolator) {
        cr3.f(interpolator, "interpolator");
        A0(interpolator);
    }
}
