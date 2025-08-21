package o;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes.dex */
public class wh1 implements lm6 {
    public final Handler a = c13.a(Looper.getMainLooper());

    @Override // o.lm6
    public void a(Runnable runnable) {
        this.a.removeCallbacks(runnable);
    }

    @Override // o.lm6
    public void b(long j, Runnable runnable) {
        this.a.postDelayed(runnable, j);
    }
}
