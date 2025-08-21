package o;

import android.database.Observable;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.mediation.exception.AdErrorLogger;
import net.pubnative.mediation.exception.AdException;
/* loaded from: classes3.dex */
public abstract class na implements i83 {
    public a a = new a();

    /* loaded from: classes3.dex */
    public static class a extends Observable {
        public List a() {
            ArrayList arrayList;
            synchronized (((Observable) this).mObservers) {
                arrayList = new ArrayList(((Observable) this).mObservers);
            }
            return arrayList;
        }

        @Override // android.database.Observable
        /* renamed from: b */
        public void registerObserver(aa aaVar) {
            try {
                super.registerObserver(aaVar);
            } catch (IllegalStateException unused) {
            }
        }

        @Override // android.database.Observable
        /* renamed from: c */
        public void unregisterObserver(aa aaVar) {
            try {
                super.unregisterObserver(aaVar);
            } catch (IllegalStateException unused) {
            }
        }

        public a() {
        }
    }

    public final /* synthetic */ void A(String str, String str2, String str3) {
        wn2.j("展示：" + str + " " + str2);
        for (aa aaVar : this.a.a()) {
            aaVar.onAdImpression(str, str2, str3);
        }
    }

    public final /* synthetic */ void B(int i) {
        for (aa aaVar : this.a.a()) {
            aaVar.onAdResourceReady(i);
        }
    }

    public final /* synthetic */ void C(String str) {
        for (aa aaVar : this.a.a()) {
            aaVar.onAdRewarded(str);
        }
    }

    public final /* synthetic */ void D(String str) {
        for (aa aaVar : this.a.a()) {
            aaVar.onAdSkip(str);
        }
    }

    public List E() {
        return this.a.a();
    }

    public void F() {
        this.a.unregisterAll();
    }

    @Override // o.i83
    public void d(aa aaVar) {
        this.a.unregisterObserver(aaVar);
    }

    @Override // o.i83
    public void i(aa aaVar) {
        this.a.registerObserver(aaVar);
    }

    public void q(final String str, final String str2, final String str3) {
        ProductionEnv.d("Ads", "ad click: " + str);
        o18.k(new Runnable() { // from class: o.ga
            @Override // java.lang.Runnable
            public final void run() {
                na.this.x(str, str2, str3);
            }
        });
    }

    public void r(final String str) {
        ProductionEnv.d("Ads", "ad close: " + str);
        o18.k(new Runnable() { // from class: o.ia
            @Override // java.lang.Runnable
            public final void run() {
                na.this.y(str);
            }
        });
    }

    public void s(final String str, final AdException adException) {
        AdErrorLogger.logAdError(str, adException);
        ProductionEnv.d("Ads", "ad error: " + str + ", " + adException.toString());
        o18.k(new Runnable() { // from class: o.ja
            @Override // java.lang.Runnable
            public final void run() {
                na.this.z(str, adException);
            }
        });
    }

    public void t(final String str, final String str2, final String str3) {
        ProductionEnv.d("Ads", "ad impression: " + str);
        o18.k(new Runnable() { // from class: o.fa
            @Override // java.lang.Runnable
            public final void run() {
                na.this.A(str, str2, str3);
            }
        });
    }

    public void u(final int i) {
        ProductionEnv.d("Ads", "invokeResourceReady");
        o18.k(new Runnable() { // from class: o.la
            @Override // java.lang.Runnable
            public final void run() {
                na.this.B(i);
            }
        });
    }

    public void v(final String str) {
        ProductionEnv.d("Ads", "ad rewarded: " + str);
        o18.k(new Runnable() { // from class: o.ha
            @Override // java.lang.Runnable
            public final void run() {
                na.this.C(str);
            }
        });
    }

    public void w(final String str) {
        ProductionEnv.d("Ads", "ad skip: " + str);
        o18.k(new Runnable() { // from class: o.ka
            @Override // java.lang.Runnable
            public final void run() {
                na.this.D(str);
            }
        });
    }

    public final /* synthetic */ void x(String str, String str2, String str3) {
        for (aa aaVar : this.a.a()) {
            aaVar.onAdClick(str, str2, str3);
        }
    }

    public final /* synthetic */ void y(String str) {
        for (aa aaVar : this.a.a()) {
            aaVar.onAdClose(str);
        }
    }

    public final /* synthetic */ void z(String str, AdException adException) {
        wn2.j("失败：" + str + " " + adException.getMessage());
        for (aa aaVar : this.a.a()) {
            aaVar.onAdError(str, adException);
        }
    }
}
