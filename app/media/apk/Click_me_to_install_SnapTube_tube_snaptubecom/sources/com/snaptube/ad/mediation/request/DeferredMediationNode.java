package com.snaptube.ad.mediation.request;

import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.d;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapterFactory;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.exception.AdExceptionExtKt;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.insights.model.PubnativeInsightDataModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.am0;
import o.ca8;
import o.cc6;
import o.cr3;
import o.go1;
import o.i14;
import o.it3;
import o.j78;
import o.jv2;
import o.nf1;
import o.px0;
import o.rx0;
import o.sp4;
import o.tu2;
import o.vu2;
import o.w52;
import o.yl0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes3.dex */
public final class DeferredMediationNode implements px0 {
    public static final a g = new a(null);
    public static final String h = w52.a("MediationNode");
    public final cc6 a;
    public final AtomicInteger b;
    public final sp4 c;
    public final /* synthetic */ px0 d;
    public final i14 e;
    public final i14 f;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements PubnativeNetworkAdapter.Listener {
        public b() {
        }

        @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter.Listener
        public void onPubnativeNetworkAdapterRequestFailed(PubnativeNetworkAdapter pubnativeNetworkAdapter, AdException adException) {
            String str = DeferredMediationNode.h;
            cc6 n = DeferredMediationNode.this.n();
            ProductionEnv.w(str, n + " request failed with " + pubnativeNetworkAdapter + ", because of", adException);
            DeferredMediationNode deferredMediationNode = DeferredMediationNode.this;
            if (adException == null) {
                AdSingleRequestException adSingleRequestException = new AdSingleRequestException("unknown", 0);
                String b = DeferredMediationNode.this.n().b();
                Map d = DeferredMediationNode.this.m().d();
                adException = AdExceptionExtKt.attachBaseInfo(adSingleRequestException, b, (d == null || (r1 = (String) d.get("placement_id")) == null) ? "" : "");
            }
            deferredMediationNode.t(adException);
        }

        @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter.Listener
        public void onPubnativeNetworkAdapterRequestLoaded(PubnativeNetworkAdapter pubnativeNetworkAdapter, PubnativeAdModel pubnativeAdModel) {
            if (pubnativeAdModel != null) {
                DeferredMediationNode deferredMediationNode = DeferredMediationNode.this;
                PubnativeInsightDataModel pubnativeInsightDataModel = new PubnativeInsightDataModel();
                pubnativeInsightDataModel.network = deferredMediationNode.m().c();
                pubnativeAdModel.setTrackingInfo(pubnativeInsightDataModel);
                String str = DeferredMediationNode.h;
                cc6 n = deferredMediationNode.n();
                float price = pubnativeAdModel.getPrice();
                ProductionEnv.debugLog(str, n + " request received " + pubnativeAdModel + " at price = " + price);
                deferredMediationNode.u(pubnativeAdModel);
                return;
            }
            DeferredMediationNode deferredMediationNode2 = DeferredMediationNode.this;
            AdSingleRequestException adSingleRequestException = new AdSingleRequestException("no_fill", 5);
            String b = DeferredMediationNode.this.n().b();
            Map d = DeferredMediationNode.this.m().d();
            deferredMediationNode2.t(AdExceptionExtKt.attachBaseInfo(adSingleRequestException, b, (d == null || (r1 = (String) d.get("placement_id")) == null) ? "" : ""));
        }

        @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter.Listener
        public void onPubnativeNetworkAdapterRequestStarted(PubnativeNetworkAdapter pubnativeNetworkAdapter) {
            String str;
            String str2 = DeferredMediationNode.h;
            cc6 n = DeferredMediationNode.this.n();
            if (pubnativeNetworkAdapter != null) {
                str = pubnativeNetworkAdapter.getClass().getSimpleName();
            } else {
                str = null;
            }
            int e = DeferredMediationNode.this.m().e();
            float b = DeferredMediationNode.this.m().b();
            ProductionEnv.debugLog(str2, n + " start request with " + str + " in " + e + " priority at price " + b);
        }
    }

    public DeferredMediationNode(final String str, final String str2, cc6 cc6Var, AtomicInteger atomicInteger, sp4 sp4Var, CoroutineContext coroutineContext) {
        cr3.f(str, "version");
        cr3.f(str2, "requestId");
        cr3.f(cc6Var, "requestModel");
        cr3.f(atomicInteger, "order");
        cr3.f(sp4Var, "config");
        cr3.f(coroutineContext, "parentContext");
        this.a = cc6Var;
        this.b = atomicInteger;
        this.c = sp4Var;
        this.d = rx0.a((it3) coroutineContext.get(it3.u0));
        this.e = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.mediation.request.DeferredMediationNode$adapter$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final PubnativeNetworkAdapter invoke() {
                PubnativeNetworkAdapter createAdapter = PubnativeNetworkAdapterFactory.createAdapter(DeferredMediationNode.this.m().a(), DeferredMediationNode.this.m().d());
                if (createAdapter != null) {
                    String str3 = str;
                    DeferredMediationNode deferredMediationNode = DeferredMediationNode.this;
                    String str4 = str2;
                    createAdapter.setWaterfallConfigId(str3);
                    createAdapter.setPlacementAlias(deferredMediationNode.n().b());
                    createAdapter.setPriority(deferredMediationNode.m().e());
                    createAdapter.setRequestType(AdRequestType.REAL_TIME);
                    createAdapter.setExtras(d.i(ca8.a("ad_request_id", str4)));
                    createAdapter.setNetworkCode(deferredMediationNode.m().c());
                    createAdapter.setExpectedPrice(deferredMediationNode.m().b());
                    createAdapter.setReportParameters(deferredMediationNode.n().getParameters());
                    return createAdapter;
                }
                return null;
            }
        });
        this.f = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.mediation.request.DeferredMediationNode$provider$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final String invoke() {
                PubnativeNetworkAdapter i;
                i = DeferredMediationNode.this.i();
                String provider = i != null ? i.getProvider() : null;
                return provider == null ? "" : provider;
            }
        });
    }

    @Override // o.it3
    public Object U(Continuation continuation) {
        return this.d.U(continuation);
    }

    @Override // o.it3
    public go1 Y(boolean z, boolean z2, vu2 vu2Var) {
        cr3.f(vu2Var, "handler");
        return this.d.Y(z, z2, vu2Var);
    }

    @Override // o.it3
    public boolean a() {
        return this.d.a();
    }

    @Override // o.it3
    public void b(CancellationException cancellationException) {
        this.d.b(cancellationException);
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, jv2 jv2Var) {
        cr3.f(jv2Var, "operation");
        return this.d.fold(obj, jv2Var);
    }

    @Override // o.it3
    public go1 g0(vu2 vu2Var) {
        cr3.f(vu2Var, "handler");
        return this.d.g0(vu2Var);
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public CoroutineContext.a get(CoroutineContext.b bVar) {
        cr3.f(bVar, "key");
        return this.d.get(bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.a
    public CoroutineContext.b getKey() {
        return this.d.getKey();
    }

    @Override // o.px0
    /* renamed from: h */
    public boolean u(PubnativeAdModel pubnativeAdModel) {
        cr3.f(pubnativeAdModel, "value");
        return this.d.u(pubnativeAdModel);
    }

    public final PubnativeNetworkAdapter i() {
        return (PubnativeNetworkAdapter) this.e.getValue();
    }

    @Override // o.it3
    public boolean isActive() {
        return this.d.isActive();
    }

    @Override // o.it3
    public boolean isCancelled() {
        return this.d.isCancelled();
    }

    @Override // o.qi1
    /* renamed from: j */
    public PubnativeAdModel f() {
        return (PubnativeAdModel) this.d.f();
    }

    @Override // o.it3
    public CancellationException k() {
        return this.d.k();
    }

    @Override // o.qi1
    public Object l(Continuation continuation) {
        return this.d.l(continuation);
    }

    public final sp4 m() {
        return this.c;
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.b bVar) {
        cr3.f(bVar, "key");
        return this.d.minusKey(bVar);
    }

    public final cc6 n() {
        return this.a;
    }

    public final void o() {
        if (i() == null) {
            AdSingleRequestException adSingleRequestException = new AdSingleRequestException("pos_no_config", 4);
            String b2 = this.a.b();
            Map d = this.c.d();
            t(AdExceptionExtKt.attachBaseInfo(adSingleRequestException, b2, (d == null || (r2 = (String) d.get("placement_id")) == null) ? "" : ""));
        }
        PubnativeNetworkAdapter i = i();
        if (i != null) {
            i.doRequest(j78.a(), this.b, new b());
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        cr3.f(coroutineContext, "context");
        return this.d.plus(coroutineContext);
    }

    @Override // o.it3
    public boolean start() {
        return this.d.start();
    }

    @Override // o.px0
    public boolean t(Throwable th) {
        cr3.f(th, "exception");
        return this.d.t(th);
    }

    @Override // o.it3
    public yl0 y(am0 am0Var) {
        cr3.f(am0Var, "child");
        return this.d.y(am0Var);
    }
}
