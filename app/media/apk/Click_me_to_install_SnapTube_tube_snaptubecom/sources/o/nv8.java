package o;

import android.view.View;
/* loaded from: classes.dex */
public class nv8 extends lv8 {
    public static boolean h = true;

    @Override // o.rv8
    public void e(View view, int i, int i2, int i3, int i4) {
        if (h) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
    }
}
