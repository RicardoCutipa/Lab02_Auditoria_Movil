package o;

import android.graphics.Rect;
import android.util.Log;
import it.sephiroth.android.library.tooltip.Tooltip;
/* loaded from: classes5.dex */
public abstract class bj8 {
    public static void a(String str, int i, String str2, Object... objArr) {
        if (Tooltip.a) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            Log.v(str, String.format(str2, objArr));
                            return;
                        } else {
                            Log.e(str, String.format(str2, objArr));
                            return;
                        }
                    }
                    Log.w(str, String.format(str2, objArr));
                    return;
                }
                Log.i(str, String.format(str2, objArr));
                return;
            }
            Log.d(str, String.format(str2, objArr));
        }
    }

    public static boolean b(Rect rect, Rect rect2, int i) {
        return rect.contains(rect2.left + i, rect2.top + i, rect2.right - i, rect2.bottom - i);
    }
}
