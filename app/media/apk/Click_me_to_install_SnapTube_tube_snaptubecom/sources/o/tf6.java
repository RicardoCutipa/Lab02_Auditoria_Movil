package o;

import com.google.android.exoplayer2.Player;
import com.wandoujia.base.config.GlobalConfig;
import o.p56;
/* loaded from: classes3.dex */
public class tf6 extends Player.b {
    public static int h = 1;
    public static int i = -1;
    public p56 d;
    public kf3 e;
    public pe3 f;
    public volatile boolean a = false;
    public volatile boolean b = false;
    public volatile boolean c = false;
    public p56.a g = new a();

    /* loaded from: classes3.dex */
    public class a implements p56.a {
        public a() {
        }

        @Override // o.p56.a
        public void a(int i, long j) {
            tf6.this.h(j);
        }
    }

    public tf6(kf3 kf3Var) {
        p56 p56Var = new p56();
        this.d = p56Var;
        p56Var.g(this.g);
        this.e = kf3Var;
    }

    private void j() {
        this.e.m();
        if (this.c && !this.e.o()) {
            this.a = false;
            k(h);
        }
    }

    public final void h(long j) {
        i(j, this.f.getDuration());
    }

    public void i(long j, long j2) {
        if (j2 > 0 && j < j2 && j2 - j <= 10000) {
            k(h);
        }
    }

    public final void k(int i2) {
        if (!this.a && z35.G(GlobalConfig.getAppContext()) && !this.e.o()) {
            this.a = true;
            this.e.u(i2);
        }
    }

    public void l(pe3 pe3Var) {
        if (pe3Var == null) {
            return;
        }
        pe3 pe3Var2 = this.f;
        if (pe3Var2 != null) {
            pe3Var2.s(this);
        }
        this.f = pe3Var;
        this.d.h(pe3Var);
        pe3Var.J(this);
        this.c = false;
        this.a = false;
        this.b = false;
    }

    public void m() {
        pe3 pe3Var = this.f;
        if (pe3Var != null) {
            pe3Var.s(this);
            this.f = null;
        }
        this.d.j();
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void onPlayerStateChanged(boolean z, int i2) {
        this.d.f(z, i2);
        if (i2 != 4) {
            this.c = false;
        } else if (this.c) {
        } else {
            this.c = true;
            j();
        }
    }

    @Override // com.google.android.exoplayer2.Player.b, com.google.android.exoplayer2.Player.c
    public void onLoadingChanged(boolean z) {
    }
}
