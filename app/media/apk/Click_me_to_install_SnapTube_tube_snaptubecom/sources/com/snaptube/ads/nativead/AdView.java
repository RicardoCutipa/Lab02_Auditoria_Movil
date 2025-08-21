package com.snaptube.ads.nativead;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.snaptube.ads.R$id;
import com.snaptube.ads.R$layout;
import com.snaptube.ads.base.CoroutineKt;
import com.snaptube.ads.nativead.AdView;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.base.ktx.AdFrequencyControlService;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.ktx.fragment.FragmentKt;
import com.snaptube.ui.library.R$color;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.utils.RxBus;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.inject.Inject;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import net.pubnative.mediation.utils.AdExtKt;
import net.pubnative.mediation.utils.AdFormFilterUtils;
import o.aa;
import o.bd3;
import o.fb1;
import o.gl3;
import o.ig1;
import o.it3;
import o.j24;
import o.jg1;
import o.jk1;
import o.k83;
import o.ke;
import o.nn1;
import o.o7;
import o.ob;
import o.qb;
import o.qr7;
import o.rd5;
import o.tb;
import o.tc;
import o.u9;
import o.vb;
import o.w3;
import o.w52;
import o.wc;
import o.wd;
import o.z9;
import o.zc3;
/* loaded from: classes3.dex */
public class AdView extends CardView implements aa, bd3, gl3.f, k83, jg1 {
    public static final String W = w52.a("AdView");
    public boolean A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public long H;
    public boolean I;
    public d J;
    public c K;
    public it3 L;
    public final CopyOnWriteArraySet M;
    public qr7 N;
    public LiveData O;
    public volatile boolean P;
    public final long Q;
    public final long R;
    public List S;
    public int T;
    public final rd5 U;
    public ob V;
    public String j;
    @Inject
    zc3 k;
    @Inject
    o7 l;
    @Inject
    tb m;
    public PubnativeAdModel n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f368o;
    public int[] p;
    public int q;
    public int r;
    public boolean s;
    public final gl3 t;
    public aa u;
    public Map v;
    public boolean w;
    public boolean x;
    public RxFragment y;
    public boolean z;

    /* loaded from: classes3.dex */
    public class a implements rd5 {
        public a() {
        }

        @Override // o.rd5
        /* renamed from: a */
        public void onChanged(PubnativeAdModel pubnativeAdModel) {
            if (pubnativeAdModel != null && TextUtils.equals(pubnativeAdModel.getAdPos(), AdView.this.j)) {
                AdView adView = AdView.this;
                if (pubnativeAdModel != adView.n) {
                    adView.l.b(adView.j, pubnativeAdModel);
                    AdView.this.u0(pubnativeAdModel);
                    AdView.this.q0();
                    AdView.this.S();
                    AdView.this.p0();
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void y(AdView adView);
    }

    /* loaded from: classes3.dex */
    public interface c {
        void a(PubnativeAdModel pubnativeAdModel);
    }

    /* loaded from: classes3.dex */
    public interface d {
        void a();

        void onAdShow();
    }

    /* loaded from: classes3.dex */
    public interface e {
        void a();

        void c();

        void d();
    }

    public AdView(Context context) {
        this(context, null, 0);
    }

    private void X(Context context) {
        setCardElevation(0.0f);
        setMaxCardElevation(0.0f);
        setCardBackgroundColor(getResources().getColor(R$color.bg));
        ((b) fb1.a(context.getApplicationContext())).y(this);
    }

    public static /* synthetic */ void g0(Throwable th) {
        ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
    }

    @Nullable
    private j24 getAdLoadLifecycleOwner() {
        j24 a2 = ViewTreeLifecycleOwner.a(this);
        if (a2 != null) {
            return a2;
        }
        RxFragment rxFragment = this.y;
        if (rxFragment != null && FragmentKt.d(rxFragment) && this.y.getView() != null) {
            return this.y.getViewLifecycleOwner();
        }
        if (getContext() instanceof j24) {
            return (j24) getContext();
        }
        return null;
    }

    private void m0() {
        qr7 qr7Var = this.N;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            return;
        }
        this.N = RxBus.d().c(1227, 1052).g(RxBus.f).s0(new w3() { // from class: o.xc
            @Override // o.w3
            public final void call(Object obj) {
                AdView.this.f0((RxBus.d) obj);
            }
        }, new w3() { // from class: o.yc
            @Override // o.w3
            public final void call(Object obj) {
                AdView.g0((Throwable) obj);
            }
        });
    }

    private void t0() {
        qr7 qr7Var = this.N;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.N.unsubscribe();
            this.N = null;
        }
    }

    public void C(e eVar) {
        if (this.M.contains(eVar)) {
            return;
        }
        this.M.add(eVar);
    }

    @Override // o.jg1
    public void F(j24 j24Var) {
        this.z = false;
        if (this.A) {
            return;
        }
        h0();
    }

    @Override // o.jg1
    public void M(j24 j24Var) {
        this.z = true;
        if (this.A) {
            return;
        }
        i0();
    }

    public final void N(String str) {
        u9 a2;
        if (this.n != null) {
            setVisibility(0);
            if (d0(this.n)) {
                this.t.C();
            }
            if (this.n != null) {
                AdFrequencyControlService.f.a().o(this.n.getRealAdPos(), this.n.getNetworkCode());
            }
            PubnativeAdModel pubnativeAdModel = this.n;
            if (pubnativeAdModel != null && pubnativeAdModel.getAdxBannerHtml() != null && (a2 = this.l.a(this.j)) != null && a2.d().isValid()) {
                a2.a();
            }
            aa aaVar = this.u;
            if (aaVar != null) {
                aaVar.onAdImpression(str, null, null);
                this.u.onAdImpression(str, null, null, this.n);
            }
            RxBus.d().i(new RxBus.d(1191, str));
            d dVar = this.J;
            if (dVar != null) {
                dVar.onAdShow();
            }
        } else {
            setVisibility(8);
        }
        v0();
    }

    public final void S() {
        PubnativeAdModel pubnativeAdModel = this.n;
        if (pubnativeAdModel == null) {
            return;
        }
        if (pubnativeAdModel.getAdForm() == AdForm.NATIVE) {
            PubnativeAdModel pubnativeAdModel2 = this.n;
            if ((pubnativeAdModel2 instanceof SnaptubeNativeAdModel) && !AdExtKt.isCTAInfoComplete(pubnativeAdModel2)) {
                String str = W;
                ProductionEnv.d(str, "commonRender: " + this.C + ", " + this.E);
                AdForm adForm = AdFormFilterUtils.getAdForm(this.j);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                marginLayoutParams.setMargins(jk1.b(getContext(), this.C), jk1.b(getContext(), this.E), jk1.b(getContext(), this.D), jk1.b(getContext(), this.F));
                setLayoutParams(marginLayoutParams);
                if (adForm == AdForm.MREC) {
                    W(R$layout.card_ad_unit_mrec_video);
                } else if (adForm == AdForm.BANNER) {
                    W(R$layout.card_ad_unit_banner_video);
                }
            } else {
                String str2 = W;
                ProductionEnv.debugLog(str2, "inflateLayout " + this.q);
                W(this.q);
            }
        }
        m0();
        this.k.f(new qb(this, this.j, this.n, this.C, this.E, this.D, this.F, getAdMaxWidth(), this.G));
        N(this.j);
    }

    public void T() {
        String str = W;
        ProductionEnv.d(str, "destroy on detachWindow" + this);
        V();
    }

    public final void V() {
        String str = W;
        ProductionEnv.d(str, "destroyAdView..." + this);
        Iterator it2 = this.M.iterator();
        while (it2.hasNext()) {
            e eVar = (e) it2.next();
            if (eVar != null) {
                eVar.d();
            }
        }
        PubnativeAdModel pubnativeAdModel = this.n;
        if (pubnativeAdModel != null) {
            pubnativeAdModel.destroy();
        }
        s0();
        k0();
        Context context = getContext();
        if (context instanceof j24) {
            ((j24) context).getLifecycle().d(this);
        }
        RxFragment rxFragment = this.y;
        if (rxFragment != null) {
            rxFragment.getLifecycle().d(this);
            this.y = null;
        }
        removeAllViews();
        t0();
        q0();
        if (tc.a.f(this.n)) {
            this.l.c(this.j);
        }
        this.n = null;
    }

    public final void W(int i) {
        boolean z = this.s;
        if ((!z || this.r != i) && i != -1) {
            if (z) {
                removeAllViews();
            }
            this.r = i;
            LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this, true);
            d dVar = this.J;
            if (dVar != null) {
                dVar.a();
            }
            this.s = true;
        }
    }

    public void Z(View.OnClickListener onClickListener) {
        if (onClickListener == null) {
            return;
        }
        super.setOnClickListener(this.V);
        this.V.g(true);
        this.V.f(onClickListener);
    }

    public boolean b0() {
        return this.x;
    }

    public final boolean d0(PubnativeAdModel pubnativeAdModel) {
        if (pubnativeAdModel != null && !pubnativeAdModel.isThirdPartyAdModel()) {
            return true;
        }
        return false;
    }

    @Override // o.bd3
    public boolean e() {
        return true;
    }

    public boolean e0() {
        RxFragment rxFragment = this.y;
        if (rxFragment != null) {
            if (this.z && rxFragment.getUserVisibleHint() && this.y.isResumed()) {
                return true;
            }
            return false;
        }
        return this.z;
    }

    public final /* synthetic */ void f0(RxBus.d dVar) {
        int i = dVar.a;
        if (i == 1227) {
            Object obj = dVar.d;
            if (!TextUtils.isEmpty(this.j) && this.j.equals(obj) && this.w) {
                o0();
            }
        } else if (i == 1052) {
            String str = W;
            ProductionEnv.d(str, "adData: " + this.n);
            PubnativeAdModel pubnativeAdModel = this.n;
            if (pubnativeAdModel == dVar.e) {
                c cVar = this.K;
                if (cVar != null) {
                    cVar.a(pubnativeAdModel);
                }
                ProductionEnv.d(str, "destroy on removeCard" + this);
                V();
            }
        }
    }

    @Override // o.k83
    public int getAdBottomMargin() {
        return this.F;
    }

    public Object getAdData() {
        return this.n;
    }

    @Override // o.k83
    public int getAdLeftMargin() {
        return this.C;
    }

    @Override // o.k83
    public int getAdMaxWidth() {
        return this.B;
    }

    public int getAdRadius() {
        return this.G;
    }

    @Override // o.k83
    public int getAdRightMargin() {
        return this.D;
    }

    @Override // o.k83
    public int getAdTopMargin() {
        return this.E;
    }

    @Override // o.bd3
    public int[] getCtaIds() {
        return this.p;
    }

    public int getLayoutId() {
        return this.q;
    }

    public Map<String, String> getParams() {
        return this.v;
    }

    @Override // o.bd3
    public String getPlacementAlias() {
        return this.j;
    }

    public void h0() {
        Iterator it2 = this.M.iterator();
        while (it2.hasNext()) {
            e eVar = (e) it2.next();
            if (eVar != null) {
                eVar.c();
            }
        }
    }

    public void i0() {
        Iterator it2 = this.M.iterator();
        while (it2.hasNext()) {
            e eVar = (e) it2.next();
            if (eVar != null) {
                eVar.a();
            }
        }
    }

    public final void j0() {
        zc3 zc3Var;
        if (!this.f368o && (zc3Var = this.k) != null) {
            zc3Var.i(this);
            this.f368o = true;
        }
    }

    public final void k0() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof AdxBannerContainer) {
                ((AdxBannerContainer) childAt).destroy();
                return;
            }
        }
    }

    public void l0(e eVar) {
        this.M.remove(eVar);
    }

    public boolean n0(String str, int i) {
        boolean z;
        j24 adLoadLifecycleOwner;
        this.j = str;
        this.q = i;
        boolean a2 = this.k.a(str);
        if (System.currentTimeMillis() - this.H > this.R) {
            z = true;
        } else {
            z = false;
        }
        String str2 = W;
        ProductionEnv.debugLog(str2, "showAd placementId=" + str + ",layoutResId=" + i + ", hasValid=" + a2 + ", needRefresh=" + z);
        if (!a2 && z) {
            this.m.c(vb.e(str).a("ad_request_scene", "ad_view"));
            ProductionEnv.debugLog(str2, "adManager preload placementId=" + str);
        }
        if (TextUtils.isEmpty(str) || (adLoadLifecycleOwner = getAdLoadLifecycleOwner()) == null || ((this.n != null && !z) || this.P)) {
            return false;
        }
        long d2 = ke.a(getContext()).d();
        p0();
        this.P = true;
        LiveData b2 = this.m.b(vb.e(str), d2);
        this.O = b2;
        b2.i(adLoadLifecycleOwner, this.U);
        return true;
    }

    public void o0() {
        if (d0(this.n)) {
            this.t.C();
        }
        n0(this.j, this.q);
    }

    @Override // o.aa
    public void onAdClick(String str, String str2, String str3) {
        aa aaVar = this.u;
        if (aaVar != null) {
            aaVar.onAdClick(str, str2, str3);
        }
    }

    @Override // o.aa
    public void onAdClose(String str) {
        aa aaVar = this.u;
        if (aaVar != null) {
            aaVar.onAdClose(str);
        }
    }

    @Override // o.aa
    public void onAdError(String str, Throwable th) {
        if (TextUtils.equals(this.j, str) && !this.s && this.n == null) {
            setVisibility(8);
        }
        aa aaVar = this.u;
        if (aaVar != null) {
            aaVar.onAdError(str, th);
        }
    }

    @Override // o.aa
    public void onAdFill(String str, String str2, String str3) {
        if (!TextUtils.equals(this.j, str)) {
            return;
        }
        String str4 = W;
        ProductionEnv.debugLog(str4, "onAdFill placementId=" + str + ",realPlacementId=" + str2 + ",provider=" + str3 + ",thread=" + Thread.currentThread());
        aa aaVar = this.u;
        if (aaVar != null) {
            aaVar.onAdFill(str, str2, str3);
        }
    }

    @Override // o.aa
    public /* synthetic */ void onAdImpression(String str, String str2, String str3, PubnativeAdModel pubnativeAdModel) {
        z9.a(this, str, str2, str3, pubnativeAdModel);
    }

    @Override // o.aa
    public void onAdNetworkRequest(String str, String str2, String str3) {
        aa aaVar = this.u;
        if (aaVar != null) {
            aaVar.onAdNetworkRequest(str, str2, str3);
        }
    }

    @Override // o.aa
    public void onAdRequest(String str) {
        aa aaVar = this.u;
        if (aaVar != null) {
            aaVar.onAdRequest(str);
        }
    }

    @Override // o.aa
    public /* synthetic */ void onAdResourceReady(int i) {
        z9.b(this, i);
    }

    @Override // o.aa
    public void onAdRewarded(String str) {
        aa aaVar = this.u;
        if (aaVar != null) {
            aaVar.onAdRewarded(str);
        }
    }

    @Override // o.aa
    public void onAdSkip(String str) {
        aa aaVar = this.u;
        if (aaVar != null) {
            aaVar.onAdSkip(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = W;
        ProductionEnv.debugLog(str, "onAttachedToWindow..." + this.j);
        this.w = true;
        j0();
        if (getContext() instanceof j24) {
            ((j24) getContext()).getLifecycle().a(this);
        }
        if (this.H != 0 && System.currentTimeMillis() - this.H < this.Q) {
            this.L = CoroutineKt.c(new wc(this), nn1.c(), CoroutineKt.e(), this.Q);
        }
        if (this.n != null) {
            m0();
        }
    }

    @Override // o.jg1
    public void onDestroy(j24 j24Var) {
        String str = W;
        ProductionEnv.d(str, "destroy on LifecycleOwner" + this);
        V();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        String str = W;
        ProductionEnv.debugLog(str, "onDetachedFromWindow..." + this.j);
        this.w = false;
        this.t.D();
        s0();
        u9 a2 = this.l.a(this.j);
        if (a2 != null) {
            a2.r();
        }
        r0();
        PubnativeAdModel pubnativeAdModel = this.n;
        if (pubnativeAdModel != null && (pubnativeAdModel instanceof SnaptubeNativeAdModel) && !TextUtils.isEmpty(pubnativeAdModel.getAdxBannerHtml())) {
            u0(null);
            this.l.c(this.j);
            removeAllViews();
            this.s = false;
        }
        if (getContext() instanceof j24) {
            ((j24) getContext()).getLifecycle().d(this);
        }
        p0();
        it3 it3Var = this.L;
        if (it3Var != null && it3Var.isActive()) {
            this.L.b(null);
        }
        t0();
    }

    @Override // o.gl3.f
    public void onImpressionTimeout() {
        String str = W;
        ProductionEnv.d(str, "onImpressionTimeout() of " + this.j);
        u9 a2 = this.l.a(this.j);
        if (a2 != null && a2.d().isValid()) {
            a2.b();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ClickReportHelper.a.k(motionEvent.getRawX(), motionEvent.getRawY());
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // o.jg1
    public /* synthetic */ void onStart(j24 j24Var) {
        ig1.e(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    @Override // o.gl3.f
    public void onValidImpression() {
        String str = W;
        ProductionEnv.d(str, "onValidImpression() of " + this.j);
        PubnativeAdModel pubnativeAdModel = this.n;
        if (d0(pubnativeAdModel)) {
            pubnativeAdModel.invokeOnAdImpressionConfirmed();
        }
        u9 a2 = this.l.a(this.j);
        if (a2 != null && a2.d().isValid()) {
            a2.a();
        }
    }

    public final void p0() {
        LiveData liveData = this.O;
        if (liveData != null) {
            liveData.n(this.U);
            this.P = false;
        }
    }

    public final void q0() {
        PubnativeAdModel pubnativeAdModel = this.n;
        if (pubnativeAdModel != null) {
            pubnativeAdModel.stopTracking();
        }
    }

    public final void r0() {
        if (this.n != null && AdFrequencyControlService.f.a().q(this.n)) {
            String str = W;
            ProductionEnv.d(str, "remove cache placementId: " + this.n.getNetworkCode());
            this.l.c(this.j);
        }
    }

    public final void s0() {
        zc3 zc3Var = this.k;
        if (zc3Var != null && this.f368o) {
            zc3Var.d(this);
            this.f368o = false;
        }
    }

    public void setAdListener(aa aaVar) {
        this.u = aaVar;
    }

    public void setAdMargins(int i, int i2, int i3, int i4) {
        this.C = i;
        this.D = i3;
        this.E = i2;
        this.F = i4;
    }

    public void setAdMaxWidth(int i) {
        this.B = i;
    }

    public void setAdRadius(int i) {
        this.G = i;
    }

    public void setAdShowListener(d dVar) {
        this.J = dVar;
    }

    public void setAtFeedStream(boolean z) {
        this.A = z;
    }

    public void setCtaViewIds(int[] iArr) {
        this.p = iArr;
    }

    public void setIndex(int i) {
        ProductionEnv.d("recyclerTest", "设置 index:" + i + "，this：" + this);
        this.T = i;
    }

    public void setLayoutId(int i) {
        this.q = i;
    }

    public void setOnAdRemoveListener(c cVar) {
        this.K = cVar;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        Z(onClickListener);
    }

    public void setParams(Map<String, String> map) {
        this.v = map;
    }

    public void setPlacementAlias(String str) {
        String str2 = W;
        ProductionEnv.debugLog(str2, "setPlacementAlias placementAlias=" + str);
        if (str == null) {
            return;
        }
        if (str.equals(this.j)) {
            ProductionEnv.debugLog(str2, "the same placementAlias=" + this.j);
            return;
        }
        this.j = str;
        this.t.A(wd.n(str));
        this.t.B(wd.o(str) / 100.0f);
    }

    public void setRxFragment(RxFragment rxFragment) {
        this.y = rxFragment;
        if (rxFragment != null) {
            rxFragment.getLifecycle().a(this);
        }
    }

    public void setShowCtaAction(boolean z) {
        this.I = z;
    }

    public void setUseFeedPlayer(boolean z) {
        this.x = z;
    }

    @Override // o.bd3
    public boolean t() {
        return false;
    }

    @Override // o.jg1
    public /* synthetic */ void u(j24 j24Var) {
        ig1.a(this, j24Var);
    }

    public final void u0(PubnativeAdModel pubnativeAdModel) {
        PubnativeAdModel pubnativeAdModel2 = this.n;
        if (pubnativeAdModel2 != null) {
            pubnativeAdModel2.destroy();
        }
        this.n = pubnativeAdModel;
    }

    public final void v0() {
        View findViewById = findViewById(R$id.nativeAdCallToAction);
        if (!this.I && findViewById != null) {
            findViewById.setVisibility(8);
        }
    }

    public AdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // o.aa
    public void onAdImpression(String str, String str2, String str3) {
        if (TextUtils.equals(str, this.j)) {
            String str4 = W;
            ProductionEnv.d(str4, "onAdImpression: " + str);
            this.H = System.currentTimeMillis();
            it3 it3Var = this.L;
            if (it3Var != null) {
                it3Var.b(null);
            }
            this.L = CoroutineKt.c(new wc(this), nn1.c(), CoroutineKt.e(), this.Q);
        }
    }

    public AdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f368o = false;
        this.q = -1;
        this.r = -1;
        this.v = null;
        this.w = false;
        this.B = -1;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0L;
        this.I = true;
        this.M = new CopyOnWriteArraySet();
        this.P = false;
        this.U = new a();
        this.V = new ob(getContext());
        this.Q = ke.a(context).N();
        this.R = ke.a(context).p();
        this.t = new gl3(this, this);
        X(context);
    }
}
