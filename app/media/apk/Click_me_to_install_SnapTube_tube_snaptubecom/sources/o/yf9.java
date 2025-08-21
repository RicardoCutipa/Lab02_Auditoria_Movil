package o;

import android.view.View;
/* loaded from: classes2.dex */
public class yf9 extends vg9 {
    public static yf9 d = new yf9();

    public static yf9 k() {
        return d;
    }

    @Override // o.vg9
    public void f(boolean z) {
        for (bf9 bf9Var : lg9.e().c()) {
            bf9Var.w().n(z);
        }
    }

    @Override // o.vg9
    public boolean h() {
        for (bf9 bf9Var : lg9.e().a()) {
            View o2 = bf9Var.o();
            if (o2 != null && o2.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
