package o;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Interpolator;
import com.snaptube.ui.anim.ViewAnimator;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class fj {
    public final ViewAnimator a;
    public final View[] b;
    public boolean d;
    public final List c = new ArrayList();
    public boolean e = false;
    public Interpolator f = null;

    public fj(ViewAnimator viewAnimator, View... viewArr) {
        this.a = viewAnimator;
        this.b = viewArr;
    }

    public ViewAnimator a() {
        return this.a.n(new AccelerateInterpolator());
    }

    public fj b(float... fArr) {
        return n("alpha", fArr);
    }

    public fj c(View... viewArr) {
        return this.a.h(viewArr);
    }

    public fj d(j24 j24Var) {
        this.a.j(j24Var);
        return this;
    }

    public List e() {
        return this.c;
    }

    public fj f(long j) {
        this.a.m(j);
        return this;
    }

    public Interpolator g() {
        return this.f;
    }

    public float[] h(float... fArr) {
        if (!this.e) {
            return fArr;
        }
        float[] fArr2 = new float[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            fArr2[i] = u(fArr[i]);
        }
        return fArr2;
    }

    public View i() {
        return this.b[0];
    }

    public fj j(Interpolator interpolator) {
        this.a.n(interpolator);
        return this;
    }

    public boolean k() {
        return this.d;
    }

    public fj l(hj hjVar) {
        this.a.q(hjVar);
        return this;
    }

    public fj m(ij ijVar) {
        this.a.r(ijVar);
        return this;
    }

    public fj n(String str, float... fArr) {
        for (View view : this.b) {
            this.c.add(ObjectAnimator.ofFloat(view, str, h(fArr)));
        }
        return this;
    }

    public fj o(float... fArr) {
        p(fArr);
        q(fArr);
        return this;
    }

    public fj p(float... fArr) {
        return n("scaleX", fArr);
    }

    public fj q(float... fArr) {
        return n("scaleY", fArr);
    }

    public ViewAnimator r() {
        this.a.s();
        return this.a;
    }

    public fj s(long j) {
        this.a.t(j);
        return this;
    }

    public fj t(View... viewArr) {
        return this.a.u(viewArr);
    }

    public float u(float f) {
        return f * this.b[0].getContext().getResources().getDisplayMetrics().density;
    }

    public fj v(float... fArr) {
        return n("translationX", fArr);
    }

    public fj w(float... fArr) {
        return n("translationY", fArr);
    }

    public fj x() {
        this.d = true;
        return this;
    }
}
