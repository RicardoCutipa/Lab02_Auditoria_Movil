package o;

import android.os.IBinder;
import o.ah3;
/* loaded from: classes.dex */
public class q98 {
    public final ah3 a;

    public q98(ah3 ah3Var) {
        this.a = ah3Var;
    }

    public static q98 a(IBinder iBinder) {
        ah3 f0;
        if (iBinder == null) {
            f0 = null;
        } else {
            f0 = ah3.a.f0(iBinder);
        }
        if (f0 == null) {
            return null;
        }
        return new q98(f0);
    }
}
