package o;

import android.content.Context;
/* loaded from: classes4.dex */
public abstract class oh1 implements yx5 {
    public final Context a;

    public oh1(Context context) {
        this.a = context;
    }

    @Override // o.yx5
    public void a(sw5 sw5Var) {
        hj4.c("Matrix.DefaultPluginListener", "%s plugin is started", sw5Var.b());
    }

    @Override // o.yx5
    public void c(sw5 sw5Var) {
        hj4.c("Matrix.DefaultPluginListener", "%s plugin is inited", sw5Var.b());
    }
}
