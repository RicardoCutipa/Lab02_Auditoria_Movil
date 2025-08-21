package o;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import o.d88;
/* loaded from: classes.dex */
public abstract class jk3 extends mu8 implements d88.a {
    public Animatable i;

    public jk3(ImageView imageView) {
        super(imageView);
    }

    @Override // o.ax7
    public void i(Object obj, d88 d88Var) {
        if (d88Var != null && d88Var.a(obj, this)) {
            x(obj);
        } else {
            z(obj);
        }
    }

    @Override // o.d88.a
    public void j(Drawable drawable) {
        ((ImageView) this.b).setImageDrawable(drawable);
    }

    @Override // o.d88.a
    public Drawable m() {
        return ((ImageView) this.b).getDrawable();
    }

    @Override // o.mu8, o.j70, o.ax7
    public void n(Drawable drawable) {
        super.n(drawable);
        z(null);
        j(drawable);
    }

    @Override // o.j70, o.h24
    public void onStart() {
        Animatable animatable = this.i;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // o.j70, o.h24
    public void onStop() {
        Animatable animatable = this.i;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // o.mu8, o.j70, o.ax7
    public void p(Drawable drawable) {
        super.p(drawable);
        Animatable animatable = this.i;
        if (animatable != null) {
            animatable.stop();
        }
        z(null);
        j(drawable);
    }

    @Override // o.j70, o.ax7
    public void s(Drawable drawable) {
        super.s(drawable);
        z(null);
        j(drawable);
    }

    public final void x(Object obj) {
        if (obj instanceof Animatable) {
            Animatable animatable = (Animatable) obj;
            this.i = animatable;
            animatable.start();
            return;
        }
        this.i = null;
    }

    public abstract void y(Object obj);

    public final void z(Object obj) {
        y(obj);
        x(obj);
    }
}
