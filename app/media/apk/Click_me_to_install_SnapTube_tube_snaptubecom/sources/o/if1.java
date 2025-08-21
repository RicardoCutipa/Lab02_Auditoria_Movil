package o;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import com.snaptube.util.ViewExtKt;
/* loaded from: classes3.dex */
public final class if1 implements n8 {
    @Override // o.n8
    public void a(Activity activity, Handler handler, vu2 vu2Var) {
        cr3.f(activity, "activity");
        cr3.f(handler, "callbackHandler");
        cr3.f(vu2Var, "callback");
        View decorView = activity.getWindow().getDecorView();
        cr3.e(decorView, "activity.window.decorView");
        vu2Var.invoke(ViewExtKt.a(decorView));
    }
}
