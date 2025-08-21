package o;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
/* loaded from: classes2.dex */
public class tt8 extends CoordinatorLayout.c {
    public ut8 a;
    public int b;
    public int c;

    public tt8() {
        this.b = 0;
        this.c = 0;
    }

    public int E() {
        ut8 ut8Var = this.a;
        if (ut8Var != null) {
            return ut8Var.c();
        }
        return 0;
    }

    public void F(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.M(view, i);
    }

    public boolean G(int i) {
        ut8 ut8Var = this.a;
        if (ut8Var != null) {
            return ut8Var.f(i);
        }
        this.b = i;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        F(coordinatorLayout, view, i);
        if (this.a == null) {
            this.a = new ut8(view);
        }
        this.a.d();
        this.a.a();
        int i2 = this.b;
        if (i2 != 0) {
            this.a.f(i2);
            this.b = 0;
        }
        int i3 = this.c;
        if (i3 != 0) {
            this.a.e(i3);
            this.c = 0;
            return true;
        }
        return true;
    }

    public tt8(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.c = 0;
    }
}
