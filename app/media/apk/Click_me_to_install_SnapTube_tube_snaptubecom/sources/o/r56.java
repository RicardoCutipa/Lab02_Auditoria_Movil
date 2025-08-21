package o;

import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.playerv2.player.IPlayer;
import com.snaptube.util.ProductionEnv;
import o.ke3;
/* loaded from: classes3.dex */
public final class r56 {
    public static final b i = new b(null);
    public final IPlayer a;
    public final c b;
    public final String c;
    public int d;
    public long e;
    public boolean f;
    public final a g;
    public final Runnable h;

    /* loaded from: classes3.dex */
    public static final class a implements ke3 {
        public a() {
        }

        @Override // o.ke3
        public void a(int i, int i2) {
            ke3.a.f(this, i, i2);
        }

        @Override // o.ke3
        public void b() {
            ke3.a.c(this);
        }

        @Override // o.ke3
        public void c(Exception exc) {
            ke3.a.a(this, exc);
        }

        @Override // o.ke3
        public void d(VideoInfo videoInfo) {
            ke3.a.e(this, videoInfo);
        }

        @Override // o.ke3
        public void f(ie3 ie3Var, ie3 ie3Var2) {
            ke3.a.b(this, ie3Var, ie3Var2);
        }

        @Override // o.ke3
        public void g(boolean z, int i) {
            if (!z || i != 3) {
                r56.this.j();
            } else {
                r56.this.h();
            }
        }

        @Override // o.ke3
        public void h() {
            ke3.a.d(this);
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void a(long j, int i);
    }

    public r56(IPlayer iPlayer, c cVar) {
        cr3.f(iPlayer, "mPlayer");
        cr3.f(cVar, "mListener");
        this.a = iPlayer;
        this.b = cVar;
        this.c = r56.class.getSimpleName();
        this.d = -1;
        this.e = -1L;
        this.g = new a();
        this.h = new Runnable() { // from class: o.o56
            @Override // java.lang.Runnable
            public final void run() {
                r56.e(r56.this);
            }
        };
    }

    public static final void e(r56 r56Var) {
        cr3.f(r56Var, "this$0");
        r56Var.f();
    }

    public final void d(boolean z) {
        this.f = z;
    }

    public final void f() {
        long j;
        k();
        long currentPosition = this.a.getCurrentPosition();
        if (this.f) {
            j = 30;
        } else {
            long j2 = 1000;
            j = 10 + (j2 - (currentPosition % j2));
        }
        q18.a.postDelayed(this.h, j);
    }

    public final void g() {
        this.a.j(this.g);
        this.a.s(this.g);
        h();
    }

    public final void h() {
        j();
        q18.a.post(this.h);
    }

    public final void i() {
        this.a.j(this.g);
        j();
        this.d = -1;
        this.e = -1L;
    }

    public final void j() {
        q18.a.removeCallbacks(this.h);
    }

    public final void k() {
        long currentPosition = this.a.getCurrentPosition();
        long duration = this.a.getDuration();
        if (duration <= 0) {
            return;
        }
        int i2 = (int) ((100 * currentPosition) / duration);
        String str = this.c;
        ProductionEnv.debugLog(str, "video duration: " + duration + ",  current position: " + currentPosition + ", progress percent: " + i2);
        if (i2 != this.d || currentPosition != this.e) {
            this.d = i2;
            this.e = currentPosition;
            this.b.a(currentPosition, i2);
        }
    }
}
