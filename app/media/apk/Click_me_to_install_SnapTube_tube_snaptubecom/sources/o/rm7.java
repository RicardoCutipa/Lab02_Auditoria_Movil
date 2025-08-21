package o;

import com.google.android.exoplayer2.C;
/* loaded from: classes2.dex */
public final class rm7 implements wk4 {
    public final ut0 a;
    public boolean b;
    public long c;
    public long d;
    public it5 e = it5.e;

    public rm7(ut0 ut0Var) {
        this.a = ut0Var;
    }

    public void a(long j) {
        this.c = j;
        if (this.b) {
            this.d = this.a.elapsedRealtime();
        }
    }

    @Override // o.wk4
    public void b(it5 it5Var) {
        if (this.b) {
            a(getPositionUs());
        }
        this.e = it5Var;
    }

    public void c() {
        if (!this.b) {
            this.d = this.a.elapsedRealtime();
            this.b = true;
        }
    }

    public void d() {
        if (this.b) {
            a(getPositionUs());
            this.b = false;
        }
    }

    @Override // o.wk4
    public it5 getPlaybackParameters() {
        return this.e;
    }

    @Override // o.wk4
    public long getPositionUs() {
        long a;
        long j = this.c;
        if (this.b) {
            long elapsedRealtime = this.a.elapsedRealtime() - this.d;
            it5 it5Var = this.e;
            if (it5Var.a == 1.0f) {
                a = C.a(elapsedRealtime);
            } else {
                a = it5Var.a(elapsedRealtime);
            }
            return j + a;
        }
        return j;
    }
}
