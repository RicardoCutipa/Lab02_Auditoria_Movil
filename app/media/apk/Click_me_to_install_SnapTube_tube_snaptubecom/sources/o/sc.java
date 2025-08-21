package o;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes3.dex */
public class sc {
    public long a;
    public long b;
    public long c;
    public long d;
    public boolean f;
    public b g;
    public Runnable h = new a();
    public Handler e = new Handler(Looper.getMainLooper());

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (sc.this.f && ((sc.this.d > 0 && sc.this.c < sc.this.b) || (sc.this.d < 0 && sc.this.c > sc.this.b))) {
                sc.this.e.postDelayed(sc.this.h, Math.abs(sc.this.d));
                sc scVar = sc.this;
                b bVar = scVar.g;
                if (bVar != null) {
                    bVar.c(scVar.c);
                }
                sc.this.c += sc.this.d;
                return;
            }
            sc scVar2 = sc.this;
            b bVar2 = scVar2.g;
            if (bVar2 != null) {
                bVar2.a(scVar2.f);
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a(boolean z);

        void b(long j);

        void c(long j);
    }

    public sc(long j, long j2, long j3, b bVar) {
        this.a = j;
        this.d = j2;
        this.b = j3;
        this.g = bVar;
    }

    public void h() {
        if (!this.f) {
            this.f = true;
            this.c = this.a;
            this.e.post(this.h);
            b bVar = this.g;
            if (bVar != null) {
                bVar.b(this.c);
            }
        }
    }

    public void i() {
        this.f = false;
        this.e.removeCallbacks(this.h);
        b bVar = this.g;
        if (bVar != null) {
            bVar.a(false);
        }
    }
}
