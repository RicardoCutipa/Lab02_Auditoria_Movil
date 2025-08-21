package o;

import android.os.Handler;
/* loaded from: classes4.dex */
public final class y62 {
    public static Runnable b;
    public static final y62 a = new y62();
    public static Handler c = new Handler();

    public static final void a() {
        Runnable runnable = b;
        if (runnable != null) {
            c.removeCallbacks(runnable);
        }
        b = null;
    }
}
