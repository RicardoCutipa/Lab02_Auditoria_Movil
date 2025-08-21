package o;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
/* loaded from: classes3.dex */
public final class o8 {
    public final void a(Activity activity, Handler handler, vu2 vu2Var) {
        cr3.f(activity, "activity");
        cr3.f(handler, "callbackHandler");
        cr3.f(vu2Var, "callback");
        b().a(activity, handler, vu2Var);
    }

    public final n8 b() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            return new di0();
        }
        if (i >= 24) {
            return new ai0();
        }
        return new if1();
    }
}
