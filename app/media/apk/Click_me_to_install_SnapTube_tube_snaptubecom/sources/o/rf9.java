package o;

import android.view.View;
/* loaded from: classes2.dex */
public class rf9 extends ah9 {
    public static rf9 d = new rf9();

    public static rf9 k() {
        return d;
    }

    @Override // o.ah9
    public void f(boolean z) {
        for (se9 se9Var : qg9.e().c()) {
            se9Var.p().k(z);
        }
    }

    @Override // o.ah9
    public boolean h() {
        for (se9 se9Var : qg9.e().a()) {
            View j = se9Var.j();
            if (j != null && j.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
