package com.google.android.exoplayer2.audio;

import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.a;
import o.ju;
import o.ne1;
import o.ni8;
/* loaded from: classes2.dex */
public interface a {

    /* renamed from: com.google.android.exoplayer2.audio.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0208a {
        public final Handler a;
        public final a b;

        public C0208a(Handler handler, a aVar) {
            Handler handler2;
            if (aVar != null) {
                handler2 = (Handler) ju.e(handler);
            } else {
                handler2 = null;
            }
            this.a = handler2;
            this.b = aVar;
        }

        public void g(final int i) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.xw
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.C0208a.this.m(i);
                    }
                });
            }
        }

        public void h(final int i, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.ax
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.C0208a.this.n(i, j, j2);
                    }
                });
            }
        }

        public void i(final String str, final long j, final long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.ww
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.C0208a.this.o(str, j, j2);
                    }
                });
            }
        }

        public void j(final ne1 ne1Var) {
            ne1Var.a();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.zw
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.C0208a.this.p(ne1Var);
                    }
                });
            }
        }

        public void k(final ne1 ne1Var) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.yw
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.C0208a.this.q(ne1Var);
                    }
                });
            }
        }

        public void l(final Format format) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: o.vw
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.C0208a.this.r(format);
                    }
                });
            }
        }

        public final /* synthetic */ void m(int i) {
            ((a) ni8.j(this.b)).onAudioSessionId(i);
        }

        public final /* synthetic */ void n(int i, long j, long j2) {
            ((a) ni8.j(this.b)).onAudioSinkUnderrun(i, j, j2);
        }

        public final /* synthetic */ void o(String str, long j, long j2) {
            ((a) ni8.j(this.b)).onAudioDecoderInitialized(str, j, j2);
        }

        public final /* synthetic */ void p(ne1 ne1Var) {
            ne1Var.a();
            ((a) ni8.j(this.b)).k(ne1Var);
        }

        public final /* synthetic */ void q(ne1 ne1Var) {
            ((a) ni8.j(this.b)).b(ne1Var);
        }

        public final /* synthetic */ void r(Format format) {
            ((a) ni8.j(this.b)).x(format);
        }
    }

    void b(ne1 ne1Var);

    void k(ne1 ne1Var);

    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioSessionId(int i);

    void onAudioSinkUnderrun(int i, long j, long j2);

    void x(Format format);
}
