package o;

import android.graphics.Bitmap;
import coil.size.Size;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.ui.AdActivity;
import io.intercom.android.sdk.metrics.MetricTracker;
import o.dk3;
import o.ek3;
import o.y42;
/* loaded from: classes.dex */
public interface y42 extends dk3.b {
    public static final b a = b.a;
    public static final y42 b = new a();

    /* loaded from: classes.dex */
    public static final class a implements y42 {
        @Override // o.y42
        public void a(dk3 dk3Var, Object obj) {
            c.e(this, dk3Var, obj);
        }

        @Override // o.y42
        public void b(dk3 dk3Var, Object obj) {
            c.f(this, dk3Var, obj);
        }

        @Override // o.y42
        public void c(dk3 dk3Var, me1 me1Var, rj5 rj5Var) {
            c.b(this, dk3Var, me1Var, rj5Var);
        }

        @Override // o.y42
        public void d(dk3 dk3Var, vg2 vg2Var, rj5 rj5Var, tg2 tg2Var) {
            c.c(this, dk3Var, vg2Var, rj5Var, tg2Var);
        }

        @Override // o.y42
        public void e(dk3 dk3Var, Bitmap bitmap) {
            c.m(this, dk3Var, bitmap);
        }

        @Override // o.y42
        public void f(dk3 dk3Var, Bitmap bitmap) {
            c.n(this, dk3Var, bitmap);
        }

        @Override // o.y42
        public void g(dk3 dk3Var, vg2 vg2Var, rj5 rj5Var) {
            c.d(this, dk3Var, vg2Var, rj5Var);
        }

        @Override // o.y42
        public void h(dk3 dk3Var, Size size) {
            c.k(this, dk3Var, size);
        }

        @Override // o.y42
        public void i(dk3 dk3Var) {
            c.l(this, dk3Var);
        }

        @Override // o.y42
        public void j(dk3 dk3Var) {
            c.o(this, dk3Var);
        }

        @Override // o.y42
        public void k(dk3 dk3Var, me1 me1Var, rj5 rj5Var, ie1 ie1Var) {
            c.a(this, dk3Var, me1Var, rj5Var, ie1Var);
        }

        @Override // o.y42
        public void l(dk3 dk3Var) {
            c.p(this, dk3Var);
        }

        @Override // o.y42, o.dk3.b
        public void onCancel(dk3 dk3Var) {
            c.g(this, dk3Var);
        }

        @Override // o.y42, o.dk3.b
        public void onError(dk3 dk3Var, Throwable th) {
            c.h(this, dk3Var, th);
        }

        @Override // o.y42, o.dk3.b
        public void onStart(dk3 dk3Var) {
            c.i(this, dk3Var);
        }

        @Override // o.y42, o.dk3.b
        public void onSuccess(dk3 dk3Var, ek3.a aVar) {
            c.j(this, dk3Var, aVar);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public static final /* synthetic */ b a = new b();
    }

    /* loaded from: classes.dex */
    public static final class c {
        public static void a(y42 y42Var, dk3 dk3Var, me1 me1Var, rj5 rj5Var, ie1 ie1Var) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(me1Var, "decoder");
            cr3.f(rj5Var, "options");
            cr3.f(ie1Var, DbParams.KEY_CHANNEL_RESULT);
        }

        public static void b(y42 y42Var, dk3 dk3Var, me1 me1Var, rj5 rj5Var) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(me1Var, "decoder");
            cr3.f(rj5Var, "options");
        }

        public static void c(y42 y42Var, dk3 dk3Var, vg2 vg2Var, rj5 rj5Var, tg2 tg2Var) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(vg2Var, "fetcher");
            cr3.f(rj5Var, "options");
            cr3.f(tg2Var, DbParams.KEY_CHANNEL_RESULT);
        }

        public static void d(y42 y42Var, dk3 dk3Var, vg2 vg2Var, rj5 rj5Var) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(vg2Var, "fetcher");
            cr3.f(rj5Var, "options");
        }

        public static void e(y42 y42Var, dk3 dk3Var, Object obj) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(obj, "output");
        }

        public static void f(y42 y42Var, dk3 dk3Var, Object obj) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(obj, MetricTracker.Object.INPUT);
        }

        public static void g(y42 y42Var, dk3 dk3Var) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        }

        public static void h(y42 y42Var, dk3 dk3Var, Throwable th) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(th, "throwable");
        }

        public static void i(y42 y42Var, dk3 dk3Var) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        }

        public static void j(y42 y42Var, dk3 dk3Var, ek3.a aVar) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(aVar, TtmlNode.TAG_METADATA);
        }

        public static void k(y42 y42Var, dk3 dk3Var, Size size) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(size, Format.Fields.SIZE);
        }

        public static void l(y42 y42Var, dk3 dk3Var) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        }

        public static void m(y42 y42Var, dk3 dk3Var, Bitmap bitmap) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(bitmap, "output");
        }

        public static void n(y42 y42Var, dk3 dk3Var, Bitmap bitmap) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
            cr3.f(bitmap, MetricTracker.Object.INPUT);
        }

        public static void o(y42 y42Var, dk3 dk3Var) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        }

        public static void p(y42 y42Var, dk3 dk3Var) {
            cr3.f(y42Var, "this");
            cr3.f(dk3Var, AdActivity.REQUEST_KEY_EXTRA);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        public static final a a;
        public static final d b;

        /* loaded from: classes.dex */
        public static final class a {
            public static final /* synthetic */ a a = new a();

            public static final y42 c(y42 y42Var, dk3 dk3Var) {
                cr3.f(y42Var, "$listener");
                cr3.f(dk3Var, "it");
                return y42Var;
            }

            public final d b(final y42 y42Var) {
                cr3.f(y42Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                return new d() { // from class: o.z42
                    @Override // o.y42.d
                    public final y42 a(dk3 dk3Var) {
                        y42 c;
                        c = y42.d.a.c(y42.this, dk3Var);
                        return c;
                    }
                };
            }
        }

        static {
            a aVar = a.a;
            a = aVar;
            b = aVar.b(y42.b);
        }

        y42 a(dk3 dk3Var);
    }

    void a(dk3 dk3Var, Object obj);

    void b(dk3 dk3Var, Object obj);

    void c(dk3 dk3Var, me1 me1Var, rj5 rj5Var);

    void d(dk3 dk3Var, vg2 vg2Var, rj5 rj5Var, tg2 tg2Var);

    void e(dk3 dk3Var, Bitmap bitmap);

    void f(dk3 dk3Var, Bitmap bitmap);

    void g(dk3 dk3Var, vg2 vg2Var, rj5 rj5Var);

    void h(dk3 dk3Var, Size size);

    void i(dk3 dk3Var);

    void j(dk3 dk3Var);

    void k(dk3 dk3Var, me1 me1Var, rj5 rj5Var, ie1 ie1Var);

    void l(dk3 dk3Var);

    @Override // o.dk3.b
    void onCancel(dk3 dk3Var);

    @Override // o.dk3.b
    void onError(dk3 dk3Var, Throwable th);

    @Override // o.dk3.b
    void onStart(dk3 dk3Var);

    @Override // o.dk3.b
    void onSuccess(dk3 dk3Var, ek3.a aVar);
}
