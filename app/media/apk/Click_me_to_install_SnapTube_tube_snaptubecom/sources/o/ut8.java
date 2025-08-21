package o;

import android.view.View;
import androidx.core.view.ViewCompat;
/* loaded from: classes2.dex */
public class ut8 {
    public final View a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f = true;
    public boolean g = true;

    public ut8(View view) {
        this.a = view;
    }

    public void a() {
        View view = this.a;
        ViewCompat.offsetTopAndBottom(view, this.d - (view.getTop() - this.b));
        View view2 = this.a;
        ViewCompat.offsetLeftAndRight(view2, this.e - (view2.getLeft() - this.c));
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.d;
    }

    public void d() {
        this.b = this.a.getTop();
        this.c = this.a.getLeft();
    }

    public boolean e(int i) {
        if (this.g && this.e != i) {
            this.e = i;
            a();
            return true;
        }
        return false;
    }

    public boolean f(int i) {
        if (this.f && this.d != i) {
            this.d = i;
            a();
            return true;
        }
        return false;
    }
}
