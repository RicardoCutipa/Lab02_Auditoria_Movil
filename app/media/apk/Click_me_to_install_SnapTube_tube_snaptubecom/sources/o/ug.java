package o;

import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.h;
import java.io.IOException;
/* loaded from: classes2.dex */
public interface ug {

    /* loaded from: classes2.dex */
    public static final class a {
        public final long a;
        public final com.google.android.exoplayer2.k b;
        public final int c;
        public final g.a d;
        public final long e;
        public final long f;
        public final long g;

        public a(long j, com.google.android.exoplayer2.k kVar, int i, g.a aVar, long j2, long j3, long j4) {
            this.a = j;
            this.b = kVar;
            this.c = i;
            this.d = aVar;
            this.e = j2;
            this.f = j3;
            this.g = j4;
        }
    }

    void A(a aVar, int i, long j, long j2);

    void B(a aVar, int i, ne1 ne1Var);

    void C(a aVar, h.b bVar, h.c cVar);

    void D(a aVar, int i);

    void E(a aVar, int i, long j, long j2);

    void F(a aVar);

    void G(a aVar, int i);

    void H(a aVar, ExoPlaybackException exoPlaybackException);

    void I(a aVar, h.c cVar);

    void a(a aVar, int i, int i2);

    void b(a aVar, int i);

    void c(a aVar, boolean z);

    void d(a aVar, Surface surface);

    void e(a aVar, TrackGroupArray trackGroupArray, a78 a78Var);

    void f(a aVar, h.b bVar, h.c cVar);

    void g(a aVar, boolean z);

    void h(a aVar, Metadata metadata);

    void i(a aVar, int i);

    void j(a aVar);

    void k(a aVar, int i, String str, long j);

    void l(a aVar, int i, Format format);

    void m(a aVar, boolean z, int i);

    void n(a aVar);

    void o(a aVar);

    void p(a aVar, h.b bVar, h.c cVar);

    void q(a aVar, h.b bVar, h.c cVar, IOException iOException, boolean z);

    void r(a aVar, int i, long j);

    void s(a aVar, int i);

    void t(a aVar, boolean z);

    void u(a aVar, int i, ne1 ne1Var);

    void v(a aVar);

    void w(a aVar, int i, int i2, int i3, float f);

    void x(a aVar, h.c cVar);

    void y(a aVar, float f);

    void z(a aVar, it5 it5Var);
}
