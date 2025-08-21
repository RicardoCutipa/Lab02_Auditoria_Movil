package o;

import android.os.Handler;
/* loaded from: classes3.dex */
public class p56 {
    public static Handler f = new Handler();
    public pe3 a;
    public a b;
    public final b c = new b();
    public int d = -1;
    public long e = -1;

    /* loaded from: classes3.dex */
    public interface a {
        void a(int i, long j);
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public long a;

        @Override // java.lang.Runnable
        public void run() {
            if (p56.this.b != null && p56.this.a != null) {
                p56.this.k();
                p56.f.postDelayed(p56.this.c, this.a);
            }
        }

        public b() {
            this.a = 1000L;
        }
    }

    public void f(boolean z, int i) {
        if (z && i == 3) {
            i();
        } else {
            j();
        }
    }

    public void g(a aVar) {
        this.b = aVar;
    }

    public void h(pe3 pe3Var) {
        this.a = pe3Var;
    }

    public void i() {
        f.removeCallbacks(this.c);
        f.post(this.c);
    }

    public void j() {
        f.removeCallbacks(this.c);
    }

    public final void k() {
        pe3 pe3Var = this.a;
        if (pe3Var == null) {
            return;
        }
        long currentPosition = pe3Var.getCurrentPosition();
        long duration = this.a.getDuration();
        if (duration <= 0) {
            return;
        }
        int i = (int) ((100 * currentPosition) / duration);
        if (i != this.d || currentPosition != this.e) {
            this.d = i;
            this.e = currentPosition;
            this.b.a(i, currentPosition);
        }
    }
}
