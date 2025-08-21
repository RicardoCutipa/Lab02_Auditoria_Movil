package o;

import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import o.nq8;
/* loaded from: classes2.dex */
public interface nq8 {

    /* loaded from: classes2.dex */
    public static final class a {
        public final Handler a;
        public final nq8 b;

        public a(Handler handler, nq8 nq8Var) {
            Handler handler2;
            if (nq8Var != null) {
                handler2 = (Handler) ju.e(handler);
            } else {
                handler2 = null;
            }
            this.a = handler2;
            this.b = nq8Var;
        }

        public void h(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.kq8
                    @Override // java.lang.Runnable
                    public final void run() {
                        nq8.a.this.m(str, j, j2);
                    }
                });
            }
        }

        public void i(final ne1 ne1Var) {
            ne1Var.a();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.jq8
                    @Override // java.lang.Runnable
                    public final void run() {
                        nq8.a.this.n(ne1Var);
                    }
                });
            }
        }

        public void j(final int i, final long j) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.hq8
                    @Override // java.lang.Runnable
                    public final void run() {
                        nq8.a.this.o(i, j);
                    }
                });
            }
        }

        public void k(final ne1 ne1Var) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.lq8
                    @Override // java.lang.Runnable
                    public final void run() {
                        nq8.a.this.p(ne1Var);
                    }
                });
            }
        }

        public void l(final Format format) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.mq8
                    @Override // java.lang.Runnable
                    public final void run() {
                        nq8.a.this.q(format);
                    }
                });
            }
        }

        public final /* synthetic */ void m(String str, long j, long j2) {
            ((nq8) ni8.j(this.b)).onVideoDecoderInitialized(str, j, j2);
        }

        public final /* synthetic */ void n(ne1 ne1Var) {
            ne1Var.a();
            ((nq8) ni8.j(this.b)).u(ne1Var);
        }

        public final /* synthetic */ void o(int i, long j) {
            ((nq8) ni8.j(this.b)).onDroppedFrames(i, j);
        }

        public final /* synthetic */ void p(ne1 ne1Var) {
            ((nq8) ni8.j(this.b)).l(ne1Var);
        }

        public final /* synthetic */ void q(Format format) {
            ((nq8) ni8.j(this.b)).i(format);
        }

        public final /* synthetic */ void r(Surface surface) {
            ((nq8) ni8.j(this.b)).onRenderedFirstFrame(surface);
        }

        public final /* synthetic */ void s(int i, int i2, int i3, float f) {
            ((nq8) ni8.j(this.b)).onVideoSizeChanged(i, i2, i3, f);
        }

        public void t(final Surface surface) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.iq8
                    @Override // java.lang.Runnable
                    public final void run() {
                        nq8.a.this.r(surface);
                    }
                });
            }
        }

        public void u(final int i, final int i2, final int i3, final float f) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.gq8
                    @Override // java.lang.Runnable
                    public final void run() {
                        nq8.a.this.s(i, i2, i3, f);
                    }
                });
            }
        }
    }

    void i(Format format);

    void l(ne1 ne1Var);

    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Surface surface);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoSizeChanged(int i, int i2, int i3, float f);

    void u(ne1 ne1Var);
}
