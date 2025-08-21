package o;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes4.dex */
public final class wr5 implements Runnable {
    public final uf4 a;
    public boolean b;
    public final Handler c;

    public wr5(uf4 uf4Var) {
        cr3.f(uf4Var, "lyricsRefreshInterface");
        this.a = uf4Var;
        this.c = new Handler(Looper.getMainLooper());
    }

    public final yr5 a() {
        return null;
    }

    public final void b(yr5 yr5Var) {
        d();
    }

    public final void c() {
        d();
    }

    public final void d() {
        this.b = false;
        this.c.removeCallbacksAndMessages(null);
    }

    @Override // java.lang.Runnable
    public void run() {
    }
}
