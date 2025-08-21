package o;

import android.app.Activity;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.o1;
import o.ym7;
/* loaded from: classes3.dex */
public class wz0 extends o1 {
    public static final String m = "wz0";
    public static long n;
    public final m15 j;
    public final dl3 k;
    public final o1.b l;

    public wz0(Activity activity, long j) {
        super(activity);
        this.l = new a();
        dl3 dl3Var = new dl3("CompositeDelegate");
        this.k = dl3Var;
        if (activity instanceof bl3) {
            dl3Var.g(((bl3) activity).g());
        }
        this.j = new m15(activity, j);
    }

    @Override // o.o1
    public void c(boolean z) {
        super.c(z);
        this.j.c(z);
    }

    @Override // o.o1
    public boolean d(String str, PubnativeAdModel pubnativeAdModel, o1.b bVar) {
        if (!super.d(str, pubnativeAdModel, bVar)) {
            o1.i = false;
            a();
            bVar.b(false);
            return false;
        }
        boolean d = this.j.d(str, pubnativeAdModel, this.l);
        o1.i = false;
        return d;
    }

    @Override // o.o1
    public boolean f(String str) {
        boolean z = false;
        if (!((m83) oh4.b("IAdsManager")).g()) {
            this.k.f("adsEnabled");
            return false;
        }
        ym7.b b2 = b(str);
        if (b2 != null && this.j.f(str)) {
            z = (this.d || tc.h(b2, o1.i, n, GlobalConfig.getAppMoveBackTimestamp())) ? true : true;
            dl3 dl3Var = this.k;
            dl3Var.f("valid=" + z);
            return z;
        }
        this.k.f("loadStrategy fail");
        return false;
    }

    public final void i() {
        ProductionEnv.d(m, "markImpressionEvent() called");
        n = System.currentTimeMillis();
    }

    public void j() {
        m15 m15Var = this.j;
        if (m15Var != null) {
            m15Var.h();
        }
    }

    public boolean k(String str, PubnativeAdModel pubnativeAdModel, kk7 kk7Var) {
        this.k.f("showAd");
        return d(str, pubnativeAdModel, new b(kk7Var));
    }

    /* loaded from: classes3.dex */
    public class a implements o1.b {
        public a() {
        }

        @Override // o.o1.b
        public void a() {
            ProductionEnv.d(wz0.m, "native splash Ad onLoadError() called");
            wz0.this.a();
            o1.b bVar = wz0.this.g;
            if (bVar != null) {
                bVar.b(false);
                wz0 wz0Var = wz0.this;
                wz0Var.e = null;
                wz0Var.g = null;
            }
        }

        @Override // o.kk7
        public void b(boolean z) {
            String str = wz0.m;
            ProductionEnv.d(str, "onAdClosed() called with: didAdImpression = [" + z + "]");
            if (z) {
                wz0.this.i();
            }
            wz0.this.a();
            o1.b bVar = wz0.this.g;
            if (bVar != null) {
                bVar.b(z);
                wz0 wz0Var = wz0.this;
                wz0Var.e = null;
                wz0Var.g = null;
            }
        }

        @Override // o.kk7
        public void c() {
            o1.b bVar = wz0.this.g;
            if (bVar != null) {
                bVar.c();
            }
        }

        @Override // o.o1.b
        public void k() {
            wz0.this.a();
        }

        @Override // o.o1.b
        public void i() {
        }

        @Override // o.o1.b
        public void j() {
        }
    }

    /* loaded from: classes3.dex */
    public class b implements o1.b {
        public final /* synthetic */ kk7 a;

        public b(kk7 kk7Var) {
            this.a = kk7Var;
        }

        @Override // o.kk7
        public void b(boolean z) {
            this.a.b(z);
        }

        @Override // o.kk7
        public void c() {
            this.a.c();
        }

        @Override // o.o1.b
        public /* synthetic */ void k() {
            p1.a(this);
        }

        @Override // o.o1.b
        public void a() {
        }

        @Override // o.o1.b
        public void i() {
        }

        @Override // o.o1.b
        public void j() {
        }
    }
}
