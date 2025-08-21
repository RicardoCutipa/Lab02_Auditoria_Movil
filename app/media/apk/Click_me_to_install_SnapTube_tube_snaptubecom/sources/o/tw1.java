package o;

import android.content.Context;
/* loaded from: classes2.dex */
public final class tw1 implements dv4 {
    public final Context a;

    public tw1(Context context) {
        cr3.f(context, "mContext");
        this.a = context;
    }

    @Override // o.dv4
    public cv4 c(fx4 fx4Var) {
        cr3.f(fx4Var, "multiFactory");
        return new sw1(this.a);
    }

    @Override // o.dv4
    public void a() {
    }
}
