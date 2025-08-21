package o;

import android.graphics.drawable.ColorDrawable;
import coil.size.Size;
import kotlin.coroutines.Continuation;
/* loaded from: classes.dex */
public final class n22 implements me1 {
    public static final n22 a = new n22();
    public static final ie1 b = new ie1(new ColorDrawable(), false);
    public static final zc7 c = se5.b();

    @Override // o.me1
    public boolean a(ud0 ud0Var, String str) {
        cr3.f(ud0Var, "source");
        return false;
    }

    @Override // o.me1
    public Object b(ma0 ma0Var, ud0 ud0Var, Size size, rj5 rj5Var, Continuation continuation) {
        try {
            nc0.d(ud0Var.s0(c));
            bu0.a(ud0Var, null);
            return b;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bu0.a(ud0Var, th);
                throw th2;
            }
        }
    }
}
