package o;

import android.content.Context;
import android.view.View;
import o.e3;
/* loaded from: classes2.dex */
public class ys0 extends androidx.core.view.a {
    public final e3.a d;

    public ys0(Context context, int i) {
        this.d = new e3.a(16, context.getString(i));
    }

    @Override // androidx.core.view.a
    public void g(View view, e3 e3Var) {
        super.g(view, e3Var);
        e3Var.b(this.d);
    }
}
