package o;

import android.os.Build;
import android.view.View;
/* loaded from: classes.dex */
public class pv8 extends nv8 {
    public static boolean i = true;

    @Override // o.rv8
    public void g(View view, int i2) {
        if (Build.VERSION.SDK_INT == 28) {
            super.g(view, i2);
        } else if (i) {
            try {
                view.setTransitionVisibility(i2);
            } catch (NoSuchMethodError unused) {
                i = false;
            }
        }
    }
}
