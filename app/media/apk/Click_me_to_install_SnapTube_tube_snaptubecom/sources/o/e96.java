package o;

import android.graphics.drawable.Drawable;
/* loaded from: classes3.dex */
public class e96 implements ax7 {
    public ax7 a;
    public v44 b;

    public e96(ax7 ax7Var, v44 v44Var) {
        this.a = ax7Var;
        this.b = v44Var;
    }

    @Override // o.ax7
    public ei6 b() {
        ax7 ax7Var = this.a;
        if (ax7Var == null) {
            return null;
        }
        return ax7Var.b();
    }

    @Override // o.ax7
    public void e(sd7 sd7Var) {
        ax7 ax7Var = this.a;
        if (ax7Var != null) {
            ax7Var.e(sd7Var);
        }
    }

    @Override // o.ax7
    public void i(Object obj, d88 d88Var) {
        v44 v44Var = this.b;
        if (v44Var != null) {
            v44Var.onResourceReady(obj);
        }
        ax7 ax7Var = this.a;
        if (ax7Var != null) {
            ax7Var.i(obj, d88Var);
        }
    }

    @Override // o.ax7
    public void k(ei6 ei6Var) {
        ax7 ax7Var = this.a;
        if (ax7Var != null) {
            ax7Var.k(ei6Var);
        }
    }

    @Override // o.ax7
    public void l(sd7 sd7Var) {
        ax7 ax7Var = this.a;
        if (ax7Var != null) {
            ax7Var.l(sd7Var);
        }
    }

    @Override // o.ax7
    public void n(Drawable drawable) {
        ax7 ax7Var = this.a;
        if (ax7Var != null) {
            ax7Var.n(drawable);
        }
    }

    @Override // o.h24
    public void onDestroy() {
        ax7 ax7Var = this.a;
        if (ax7Var != null) {
            ax7Var.onDestroy();
        }
    }

    @Override // o.h24
    public void onStart() {
        ax7 ax7Var = this.a;
        if (ax7Var != null) {
            ax7Var.onStart();
        }
    }

    @Override // o.h24
    public void onStop() {
        ax7 ax7Var = this.a;
        if (ax7Var != null) {
            ax7Var.onStop();
        }
    }

    @Override // o.ax7
    public void p(Drawable drawable) {
        v44 v44Var = this.b;
        if (v44Var != null) {
            v44Var.onLoadCleared();
        }
        ax7 ax7Var = this.a;
        if (ax7Var != null) {
            ax7Var.p(drawable);
        }
    }

    @Override // o.ax7
    public void s(Drawable drawable) {
        v44 v44Var = this.b;
        if (v44Var != null) {
            v44Var.onLoadFailed();
        }
        ax7 ax7Var = this.a;
        if (ax7Var != null) {
            ax7Var.s(drawable);
        }
    }
}
