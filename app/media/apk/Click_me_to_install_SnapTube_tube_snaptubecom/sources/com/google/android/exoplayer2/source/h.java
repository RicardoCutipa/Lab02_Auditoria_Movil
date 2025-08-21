package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.g;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import o.ju;
/* loaded from: classes2.dex */
public interface h {

    /* loaded from: classes2.dex */
    public static final class a {
        public final int a;
        public final g.a b;
        public final CopyOnWriteArrayList c;
        public final long d;

        /* renamed from: com.google.android.exoplayer2.source.h$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0219a {
            public final Handler a;
            public final h b;

            public C0219a(Handler handler, h hVar) {
                this.a = handler;
                this.b = hVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        public void A(DataSpec dataSpec, Uri uri, Map map, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5) {
            z(new b(dataSpec, uri, map, j3, j4, j5), new c(i, i2, format, i3, obj, k(j), k(j2)));
        }

        public void B(DataSpec dataSpec, Uri uri, Map map, int i, long j, long j2, long j3) {
            A(dataSpec, uri, map, i, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, j, j2, j3);
        }

        public void C(final b bVar, final c cVar, final IOException iOException, final boolean z) {
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                C0219a c0219a = (C0219a) it2.next();
                final h hVar = c0219a.b;
                K(c0219a.a, new Runnable() { // from class: o.ko4
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.a.this.q(hVar, bVar, cVar, iOException, z);
                    }
                });
            }
        }

        public void D(DataSpec dataSpec, Uri uri, Map map, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
            C(new b(dataSpec, uri, map, j3, j4, j5), new c(i, i2, format, i3, obj, k(j), k(j2)), iOException, z);
        }

        public void E(DataSpec dataSpec, Uri uri, Map map, int i, long j, long j2, long j3, IOException iOException, boolean z) {
            D(dataSpec, uri, map, i, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, j, j2, j3, iOException, z);
        }

        public void F(final b bVar, final c cVar) {
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                C0219a c0219a = (C0219a) it2.next();
                final h hVar = c0219a.b;
                K(c0219a.a, new Runnable() { // from class: o.no4
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.a.this.r(hVar, bVar, cVar);
                    }
                });
            }
        }

        public void G(DataSpec dataSpec, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3) {
            F(new b(dataSpec, dataSpec.a, Collections.emptyMap(), j3, 0L, 0L), new c(i, i2, format, i3, obj, k(j), k(j2)));
        }

        public void H(DataSpec dataSpec, int i, long j) {
            G(dataSpec, i, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, j);
        }

        public void I() {
            final g.a aVar = (g.a) ju.e(this.b);
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                C0219a c0219a = (C0219a) it2.next();
                final h hVar = c0219a.b;
                K(c0219a.a, new Runnable() { // from class: o.mo4
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.a.this.s(hVar, aVar);
                    }
                });
            }
        }

        public void J() {
            final g.a aVar = (g.a) ju.e(this.b);
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                C0219a c0219a = (C0219a) it2.next();
                final h hVar = c0219a.b;
                K(c0219a.a, new Runnable() { // from class: o.io4
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.a.this.t(hVar, aVar);
                    }
                });
            }
        }

        public final void K(Handler handler, Runnable runnable) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }

        public void L() {
            final g.a aVar = (g.a) ju.e(this.b);
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                C0219a c0219a = (C0219a) it2.next();
                final h hVar = c0219a.b;
                K(c0219a.a, new Runnable() { // from class: o.jo4
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.a.this.u(hVar, aVar);
                    }
                });
            }
        }

        public void M(h hVar) {
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                C0219a c0219a = (C0219a) it2.next();
                if (c0219a.b == hVar) {
                    this.c.remove(c0219a);
                }
            }
        }

        public void N(int i, long j, long j2) {
            O(new c(1, i, null, 3, null, k(j), k(j2)));
        }

        public void O(final c cVar) {
            final g.a aVar = (g.a) ju.e(this.b);
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                C0219a c0219a = (C0219a) it2.next();
                final h hVar = c0219a.b;
                K(c0219a.a, new Runnable() { // from class: o.po4
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.a.this.v(hVar, aVar, cVar);
                    }
                });
            }
        }

        public a P(int i, g.a aVar, long j) {
            return new a(this.c, i, aVar, j);
        }

        public void j(Handler handler, h hVar) {
            boolean z;
            if (handler != null && hVar != null) {
                z = true;
            } else {
                z = false;
            }
            ju.a(z);
            this.c.add(new C0219a(handler, hVar));
        }

        public final long k(long j) {
            long b = com.google.android.exoplayer2.C.b(j);
            if (b == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            return this.d + b;
        }

        public void l(int i, Format format, int i2, Object obj, long j) {
            m(new c(1, i, format, i2, obj, k(j), C.TIME_UNSET));
        }

        public void m(final c cVar) {
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                C0219a c0219a = (C0219a) it2.next();
                final h hVar = c0219a.b;
                K(c0219a.a, new Runnable() { // from class: o.qo4
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.a.this.n(hVar, cVar);
                    }
                });
            }
        }

        public final /* synthetic */ void n(h hVar, c cVar) {
            hVar.m(this.a, this.b, cVar);
        }

        public final /* synthetic */ void o(h hVar, b bVar, c cVar) {
            hVar.r(this.a, this.b, bVar, cVar);
        }

        public final /* synthetic */ void p(h hVar, b bVar, c cVar) {
            hVar.o(this.a, this.b, bVar, cVar);
        }

        public final /* synthetic */ void q(h hVar, b bVar, c cVar, IOException iOException, boolean z) {
            hVar.t(this.a, this.b, bVar, cVar, iOException, z);
        }

        public final /* synthetic */ void r(h hVar, b bVar, c cVar) {
            hVar.h(this.a, this.b, bVar, cVar);
        }

        public final /* synthetic */ void s(h hVar, g.a aVar) {
            hVar.j(this.a, aVar);
        }

        public final /* synthetic */ void t(h hVar, g.a aVar) {
            hVar.w(this.a, aVar);
        }

        public final /* synthetic */ void u(h hVar, g.a aVar) {
            hVar.q(this.a, aVar);
        }

        public final /* synthetic */ void v(h hVar, g.a aVar, c cVar) {
            hVar.d(this.a, aVar, cVar);
        }

        public void w(final b bVar, final c cVar) {
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                C0219a c0219a = (C0219a) it2.next();
                final h hVar = c0219a.b;
                K(c0219a.a, new Runnable() { // from class: o.oo4
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.a.this.o(hVar, bVar, cVar);
                    }
                });
            }
        }

        public void x(DataSpec dataSpec, Uri uri, Map map, int i, int i2, Format format, int i3, Object obj, long j, long j2, long j3, long j4, long j5) {
            w(new b(dataSpec, uri, map, j3, j4, j5), new c(i, i2, format, i3, obj, k(j), k(j2)));
        }

        public void y(DataSpec dataSpec, Uri uri, Map map, int i, long j, long j2, long j3) {
            x(dataSpec, uri, map, i, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, j, j2, j3);
        }

        public void z(final b bVar, final c cVar) {
            Iterator it2 = this.c.iterator();
            while (it2.hasNext()) {
                C0219a c0219a = (C0219a) it2.next();
                final h hVar = c0219a.b;
                K(c0219a.a, new Runnable() { // from class: o.lo4
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.a.this.p(hVar, bVar, cVar);
                    }
                });
            }
        }

        public a(CopyOnWriteArrayList copyOnWriteArrayList, int i, g.a aVar, long j) {
            this.c = copyOnWriteArrayList;
            this.a = i;
            this.b = aVar;
            this.d = j;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final DataSpec a;
        public final Uri b;
        public final Map c;
        public final long d;
        public final long e;
        public final long f;

        public b(DataSpec dataSpec, Uri uri, Map map, long j, long j2, long j3) {
            this.a = dataSpec;
            this.b = uri;
            this.c = map;
            this.d = j;
            this.e = j2;
            this.f = j3;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public final int a;
        public final int b;
        public final Format c;
        public final int d;
        public final Object e;
        public final long f;
        public final long g;

        public c(int i, int i2, Format format, int i3, Object obj, long j, long j2) {
            this.a = i;
            this.b = i2;
            this.c = format;
            this.d = i3;
            this.e = obj;
            this.f = j;
            this.g = j2;
        }
    }

    void d(int i, g.a aVar, c cVar);

    void h(int i, g.a aVar, b bVar, c cVar);

    void j(int i, g.a aVar);

    void m(int i, g.a aVar, c cVar);

    void o(int i, g.a aVar, b bVar, c cVar);

    void q(int i, g.a aVar);

    void r(int i, g.a aVar, b bVar, c cVar);

    void t(int i, g.a aVar, b bVar, c cVar, IOException iOException, boolean z);

    void w(int i, g.a aVar);
}
