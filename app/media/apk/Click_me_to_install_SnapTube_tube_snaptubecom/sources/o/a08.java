package o;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class a08 extends p60 implements Handler.Callback {
    public final Handler l;
    public final zz7 m;
    public final is7 n;

    /* renamed from: o  reason: collision with root package name */
    public final yp2 f520o;
    public boolean p;
    public boolean q;
    public int r;
    public Format s;
    public hs7 t;
    public ks7 u;
    public ms7 v;
    public ms7 w;
    public int x;

    public a08(zz7 zz7Var, Looper looper) {
        this(zz7Var, looper, is7.a);
    }

    public final void A(List list) {
        this.m.onCues(list);
    }

    public final void B() {
        this.u = null;
        this.x = -1;
        ms7 ms7Var = this.v;
        if (ms7Var != null) {
            ms7Var.k();
            this.v = null;
        }
        ms7 ms7Var2 = this.w;
        if (ms7Var2 != null) {
            ms7Var2.k();
            this.w = null;
        }
    }

    public final void C() {
        B();
        this.t.release();
        this.t = null;
        this.r = 0;
    }

    public final void D() {
        C();
        this.t = this.n.b(this.s);
    }

    public final void E() {
        x();
        if (this.r != 0) {
            D();
            return;
        }
        B();
        this.t.flush();
    }

    public final void F(List list) {
        Handler handler = this.l;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            A(list);
        }
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    public int a(Format format) {
        int i;
        if (this.n.a(format)) {
            if (p60.w(null, format.l)) {
                i = 4;
            } else {
                i = 2;
            }
            return hh6.a(i);
        } else if (ys4.m(format.i)) {
            return hh6.a(1);
        } else {
            return hh6.a(0);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            A((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.q;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return true;
    }

    @Override // o.p60
    public void n() {
        this.s = null;
        x();
        C();
    }

    @Override // o.p60
    public void p(long j, boolean z) {
        this.p = false;
        this.q = false;
        E();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j, long j2) {
        boolean z;
        if (this.q) {
            return;
        }
        if (this.w == null) {
            this.t.setPositionUs(j);
            try {
                this.w = (ms7) this.t.dequeueOutputBuffer();
            } catch (SubtitleDecoderException e) {
                z(e);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.v != null) {
            long y = y();
            z = false;
            while (y <= j) {
                this.x++;
                y = y();
                z = true;
            }
        } else {
            z = false;
        }
        ms7 ms7Var = this.w;
        if (ms7Var != null) {
            if (ms7Var.h()) {
                if (!z && y() == Long.MAX_VALUE) {
                    if (this.r == 2) {
                        D();
                    } else {
                        B();
                        this.q = true;
                    }
                }
            } else if (this.w.b <= j) {
                ms7 ms7Var2 = this.v;
                if (ms7Var2 != null) {
                    ms7Var2.k();
                }
                ms7 ms7Var3 = this.w;
                this.v = ms7Var3;
                this.w = null;
                this.x = ms7Var3.getNextEventTimeIndex(j);
                z = true;
            }
        }
        if (z) {
            F(this.v.getCues(j));
        }
        if (this.r == 2) {
            return;
        }
        while (!this.p) {
            try {
                if (this.u == null) {
                    ks7 ks7Var = (ks7) this.t.dequeueInputBuffer();
                    this.u = ks7Var;
                    if (ks7Var == null) {
                        return;
                    }
                }
                if (this.r == 1) {
                    this.u.j(4);
                    this.t.queueInputBuffer(this.u);
                    this.u = null;
                    this.r = 2;
                    return;
                }
                int u = u(this.f520o, this.u, false);
                if (u == -4) {
                    if (this.u.h()) {
                        this.p = true;
                    } else {
                        ks7 ks7Var2 = this.u;
                        ks7Var2.h = this.f520o.c.m;
                        ks7Var2.m();
                    }
                    this.t.queueInputBuffer(this.u);
                    this.u = null;
                } else if (u == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e2) {
                z(e2);
                return;
            }
        }
    }

    @Override // o.p60
    public void t(Format[] formatArr, long j) {
        Format format = formatArr[0];
        this.s = format;
        if (this.t != null) {
            this.r = 1;
        } else {
            this.t = this.n.b(format);
        }
    }

    public final void x() {
        F(Collections.emptyList());
    }

    public final long y() {
        int i = this.x;
        if (i != -1 && i < this.v.getEventTimeCount()) {
            return this.v.getEventTime(this.x);
        }
        return Long.MAX_VALUE;
    }

    public final void z(SubtitleDecoderException subtitleDecoderException) {
        ga4.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.s, subtitleDecoderException);
        E();
    }

    public a08(zz7 zz7Var, Looper looper, is7 is7Var) {
        super(3);
        this.m = (zz7) ju.e(zz7Var);
        this.l = looper == null ? null : ni8.x(looper, this);
        this.n = is7Var;
        this.f520o = new yp2();
    }
}
