package o;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
/* loaded from: classes.dex */
public class e35 extends d31 {
    public e35(Context context, rx7 rx7Var) {
        super(l78.c(context, rx7Var).d());
    }

    @Override // o.d31
    public boolean b(p59 p59Var) {
        if (p59Var.j.b() == NetworkType.CONNECTED) {
            return true;
        }
        return false;
    }

    @Override // o.d31
    /* renamed from: i */
    public boolean c(t35 t35Var) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (!t35Var.a() || !t35Var.d()) {
                return true;
            }
            return false;
        }
        return !t35Var.a();
    }
}
