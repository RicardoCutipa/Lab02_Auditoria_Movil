package o;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
/* loaded from: classes.dex */
public class m35 extends d31 {
    public static final String e = gb4.f("NetworkNotRoamingCtrlr");

    public m35(Context context, rx7 rx7Var) {
        super(l78.c(context, rx7Var).d());
    }

    @Override // o.d31
    public boolean b(p59 p59Var) {
        if (p59Var.j.b() == NetworkType.NOT_ROAMING) {
            return true;
        }
        return false;
    }

    @Override // o.d31
    /* renamed from: i */
    public boolean c(t35 t35Var) {
        if (Build.VERSION.SDK_INT < 24) {
            gb4.c().a(e, "Not-roaming network constraint is not supported before API 24, only checking for connected state.", new Throwable[0]);
            return !t35Var.a();
        } else if (!t35Var.a() || !t35Var.c()) {
            return true;
        } else {
            return false;
        }
    }
}
