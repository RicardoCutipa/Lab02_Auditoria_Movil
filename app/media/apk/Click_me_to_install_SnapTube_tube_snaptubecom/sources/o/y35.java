package o;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
/* loaded from: classes.dex */
public class y35 extends d31 {
    public y35(Context context, rx7 rx7Var) {
        super(l78.c(context, rx7Var).d());
    }

    @Override // o.d31
    public boolean b(p59 p59Var) {
        if (p59Var.j.b() != NetworkType.UNMETERED && (Build.VERSION.SDK_INT < 30 || p59Var.j.b() != NetworkType.TEMPORARILY_UNMETERED)) {
            return false;
        }
        return true;
    }

    @Override // o.d31
    /* renamed from: i */
    public boolean c(t35 t35Var) {
        if (t35Var.a() && !t35Var.b()) {
            return false;
        }
        return true;
    }
}
