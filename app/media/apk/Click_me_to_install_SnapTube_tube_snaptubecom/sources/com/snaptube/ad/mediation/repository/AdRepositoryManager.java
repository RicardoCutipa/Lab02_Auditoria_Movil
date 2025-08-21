package com.snaptube.ad.mediation.repository;

import com.vungle.ads.internal.ui.AdActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Ref$BooleanRef;
import net.pubnative.mediation.exception.AdErrorLogger;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.ar5;
import o.c61;
import o.cc6;
import o.cr3;
import o.d61;
import o.fb1;
import o.i14;
import o.ii6;
import o.it3;
import o.j27;
import o.j78;
import o.k27;
import o.kp7;
import o.mo2;
import o.n36;
import o.nf1;
import o.nn1;
import o.tu2;
import o.ub;
import o.v04;
import o.vb;
import o.wb;
import o.wu0;
import o.yj0;
import o.ys7;
import o.z51;
import o.zd0;
import o.zy4;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class AdRepositoryManager {
    public static final a k = new a(null);
    public static final i14 l = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.mediation.repository.AdRepositoryManager$Companion$managers$2
        @Override // o.tu2
        @NotNull
        public final ConcurrentHashMap<ar5, AdRepositoryManager> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public final ub a;
    public final z51 b;
    public final i14 c;
    public final i14 d;
    public final j27 e;
    public final AtomicInteger f;
    public yj0 g;
    public it3 h;
    public WeakReference i;
    @Inject
    public wb j;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final AdRepositoryManager a(String str) {
            Object putIfAbsent;
            cr3.f(str, "adUnit");
            Pair b = kp7.a.b(str);
            ConcurrentHashMap b2 = b();
            Object first = b.getFirst();
            Object obj = b2.get(first);
            if (obj == null && (putIfAbsent = b2.putIfAbsent(first, (obj = new AdRepositoryManager((ub) b.getSecond(), null)))) != null) {
                obj = putIfAbsent;
            }
            cr3.e(obj, "managers.getOrPut(strate…(strategy.second)\n      }");
            return (AdRepositoryManager) obj;
        }

        public final ConcurrentHashMap b() {
            return (ConcurrentHashMap) AdRepositoryManager.l.getValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void s(AdRepositoryManager adRepositoryManager);
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RedundancyType.values().length];
            try {
                iArr[RedundancyType.SINGLE_FILL_PER_SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RedundancyType.THROW_LOWER_PRICED_CACHE_OF_FIRST_PRIORITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* loaded from: classes3.dex */
    public static final class d extends kotlin.coroutines.a implements z51 {
        public d(z51.a aVar) {
            super(aVar);
        }

        @Override // o.z51
        public void handleException(CoroutineContext coroutineContext, Throwable th) {
            AdException adException;
            if (th instanceof AdException) {
                adException = (AdException) th;
            } else {
                adException = null;
            }
            if (adException == null) {
                adException = new AdException("unknown", th, 0);
            }
            AdErrorLogger.logAdError(adException.getAdPos(), adException);
        }
    }

    public /* synthetic */ AdRepositoryManager(ub ubVar, nf1 nf1Var) {
        this(ubVar);
    }

    public static /* synthetic */ void v(AdRepositoryManager adRepositoryManager, zy4 zy4Var, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        adRepositoryManager.u(zy4Var, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(o.vb r9, long r10, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.snaptube.ad.mediation.repository.AdRepositoryManager$getAd$2
            if (r0 == 0) goto L13
            r0 = r12
            com.snaptube.ad.mediation.repository.AdRepositoryManager$getAd$2 r0 = (com.snaptube.ad.mediation.repository.AdRepositoryManager$getAd$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.snaptube.ad.mediation.repository.AdRepositoryManager$getAd$2 r0 = new com.snaptube.ad.mediation.repository.AdRepositoryManager$getAd$2
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            java.lang.String r3 = "ad_cache_depth"
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r9 = r0.L$0
            com.snaptube.ad.mediation.repository.AdRepositoryManager r9 = (com.snaptube.ad.mediation.repository.AdRepositoryManager) r9
            kotlin.c.b(r12)
            goto L99
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            kotlin.c.b(r12)
            com.snaptube.ad.mediation.repository.AdRepository r12 = r8.o()
            r12.g()
            o.ub r12 = r8.a
            boolean r12 = r12.f()
            if (r12 == 0) goto L6f
            com.snaptube.ad.mediation.repository.AdRepository r12 = r8.o()
            boolean r12 = r12.b()
            if (r12 == 0) goto L6f
            com.snaptube.ad.mediation.repository.AdRepository r9 = r8.o()
            net.pubnative.mediation.request.model.PubnativeAdModel r9 = r9.f()
            if (r9 == 0) goto L6e
            com.snaptube.ad.mediation.repository.AdRepository r10 = r8.o()
            int r10 = r10.size()
            java.lang.Integer r10 = o.nc0.c(r10)
            r9.putExtras(r3, r10)
            r5 = r9
        L6e:
            return r5
        L6f:
            r6 = 0
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 <= 0) goto L82
            java.lang.String r12 = "ad_request_scene"
            java.lang.String r2 = "get_ad"
            o.vb r9 = r9.a(r12, r2)
            r12 = 0
            r2 = 2
            v(r8, r9, r12, r2, r5)
        L82:
            boolean r9 = r8.q()
            if (r9 == 0) goto L98
            com.snaptube.ad.mediation.repository.AdRepositoryManager$getAd$4 r9 = new com.snaptube.ad.mediation.repository.AdRepositoryManager$getAd$4
            r9.<init>(r8, r5)
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.TimeoutKt.d(r10, r9, r0)
            if (r9 != r1) goto L98
            return r1
        L98:
            r9 = r8
        L99:
            com.snaptube.ad.mediation.repository.AdRepository r10 = r9.o()
            net.pubnative.mediation.request.model.PubnativeAdModel r10 = r10.f()
            if (r10 == 0) goto Lb3
            com.snaptube.ad.mediation.repository.AdRepository r9 = r9.o()
            int r9 = r9.size()
            java.lang.Integer r9 = o.nc0.c(r9)
            r10.putExtras(r3, r9)
            r5 = r10
        Lb3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.mediation.repository.AdRepositoryManager.k(o.vb, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final PubnativeAdModel l(vb vbVar) {
        cr3.f(vbVar, AdActivity.REQUEST_KEY_EXTRA);
        o().g();
        PubnativeAdModel f = o().f();
        if (f != null) {
            f.putExtras("ad_cache_depth", Integer.valueOf(o().size()));
        }
        if (this.a.g()) {
            v(this, vbVar.a("ad_request_scene", "replenish"), 0, 2, null);
        }
        return f;
    }

    public final wb m() {
        wb wbVar = this.j;
        if (wbVar != null) {
            return wbVar;
        }
        cr3.w("adRequestService");
        return null;
    }

    public final c61 n() {
        return (c61) this.c.getValue();
    }

    public final AdRepository o() {
        return (AdRepository) this.d.getValue();
    }

    public final ii6 p() {
        float f;
        int i = c.a[this.a.d().ordinal()];
        if (i != 1) {
            if (i == 2) {
                PubnativeAdModel pubnativeAdModel = (PubnativeAdModel) CollectionsKt___CollectionsKt.Y(o());
                if (pubnativeAdModel != null) {
                    f = pubnativeAdModel.getPrice();
                } else {
                    f = -1.0f;
                }
                n36 n36Var = new n36(f);
                AdRepository o2 = o();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : o2) {
                    String networkCode = ((PubnativeAdModel) obj).getNetworkCode();
                    Object obj2 = linkedHashMap.get(networkCode);
                    if (obj2 == null) {
                        obj2 = new ArrayList();
                        linkedHashMap.put(networkCode, obj2);
                    }
                    ((List) obj2).add(obj);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    List list = (List) entry.getValue();
                    PubnativeAdModel pubnativeAdModel2 = (PubnativeAdModel) CollectionsKt___CollectionsKt.a0(list);
                    if (pubnativeAdModel2 == null || pubnativeAdModel2.getPriority() != 1 || list.size() < this.a.b()) {
                        PubnativeAdModel pubnativeAdModel3 = (PubnativeAdModel) CollectionsKt___CollectionsKt.a0(list);
                        if (pubnativeAdModel3 == null || pubnativeAdModel3.getPriority() != 1) {
                            if (!list.isEmpty()) {
                            }
                        }
                    }
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
                return new ii6(n36Var.b(new v04(linkedHashMap2.keySet())));
            }
            throw new NoWhenBranchMatchedException();
        }
        AdRepository<PubnativeAdModel> o3 = o();
        ArrayList arrayList = new ArrayList(wu0.t(o3, 10));
        for (PubnativeAdModel pubnativeAdModel4 : o3) {
            arrayList.add(pubnativeAdModel4.getNetworkCode());
        }
        return new ii6(new v04(CollectionsKt___CollectionsKt.O0(arrayList)));
    }

    public final boolean q() {
        if (this.e.a() < this.a.a()) {
            return true;
        }
        return false;
    }

    public final void r() {
        it3 d2;
        it3 it3Var = this.h;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        d2 = zd0.d(n(), null, null, new AdRepositoryManager$launchClearExpiredCache$1(this, null), 3, null);
        this.h = d2;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(net.pubnative.mediation.request.model.PubnativeAdModel r6, int r7) {
        /*
            r5 = this;
            r6.setAge(r7)
            o.ub r7 = r5.a
            com.snaptube.ad.mediation.repository.RedundancyType r7 = r7.d()
            com.snaptube.ad.mediation.repository.RedundancyType r0 = com.snaptube.ad.mediation.repository.RedundancyType.SINGLE_FILL_PER_SOURCE
            r1 = 0
            if (r7 != r0) goto L3b
            com.snaptube.ad.mediation.repository.AdRepository r7 = r5.o()
            r7.e(r6)
            com.snaptube.ad.mediation.repository.AdRepository r7 = r5.o()
            net.pubnative.mediation.request.model.PubnativeAdModel r7 = r7.d(r6)
            if (r7 == 0) goto L28
            float r0 = r7.getPrice()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            goto L29
        L28:
            r0 = r1
        L29:
            if (r7 == 0) goto L30
            java.lang.String r2 = r7.getBidderName()
            goto L31
        L30:
            r2 = r1
        L31:
            if (r7 == 0) goto L37
            net.pubnative.mediation.request.model.AdSourceType r1 = r7.getSourceType()
        L37:
            r6.onAuctionWon(r0, r2, r1)
            return
        L3b:
            com.snaptube.ad.mediation.repository.AdRepository r7 = r5.o()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L48:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L67
            java.lang.Object r2 = r7.next()
            r3 = r2
            net.pubnative.mediation.request.model.PubnativeAdModel r3 = (net.pubnative.mediation.request.model.PubnativeAdModel) r3
            java.lang.String r3 = r3.getPlacementId()
            java.lang.String r4 = r6.getPlacementId()
            boolean r3 = o.cr3.a(r3, r4)
            if (r3 == 0) goto L48
            r0.add(r2)
            goto L48
        L67:
            boolean r7 = r0.isEmpty()
            if (r7 == 0) goto L6e
            goto Le1
        L6e:
            java.lang.Object r7 = kotlin.collections.CollectionsKt___CollectionsKt.X(r0)
            net.pubnative.mediation.request.model.PubnativeAdModel r7 = (net.pubnative.mediation.request.model.PubnativeAdModel) r7
            float r7 = r7.getPrice()
            float r2 = r6.getPrice()
            o.ub r3 = r5.a
            float r3 = r3.c()
            float r2 = r2 * r3
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 <= 0) goto Lb2
            r6.invokeOnAdDropped()
            com.snaptube.ad.mediation.repository.AdRepository r7 = r5.o()
            java.lang.Object r7 = kotlin.collections.CollectionsKt___CollectionsKt.Y(r7)
            net.pubnative.mediation.request.model.PubnativeAdModel r7 = (net.pubnative.mediation.request.model.PubnativeAdModel) r7
            if (r7 != 0) goto L9d
            java.lang.Object r7 = kotlin.collections.CollectionsKt___CollectionsKt.X(r0)
            net.pubnative.mediation.request.model.PubnativeAdModel r7 = (net.pubnative.mediation.request.model.PubnativeAdModel) r7
        L9d:
            float r2 = r7.getPrice()
            java.lang.String r3 = r7.getBidderName()
            java.lang.String r4 = "winner.bidderName"
            o.cr3.e(r3, r4)
            net.pubnative.mediation.request.model.AdSourceType r7 = r7.getSourceType()
            r6.onAuctionLoss(r2, r3, r7)
            goto Le2
        Lb2:
            float r7 = r6.getPrice()
            java.lang.Object r2 = kotlin.collections.CollectionsKt___CollectionsKt.k0(r0)
            net.pubnative.mediation.request.model.PubnativeAdModel r2 = (net.pubnative.mediation.request.model.PubnativeAdModel) r2
            float r2 = r2.getPrice()
            o.ub r3 = r5.a
            float r3 = r3.c()
            float r2 = r2 * r3
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 <= 0) goto Le1
            com.snaptube.ad.mediation.repository.AdRepository r7 = r5.o()
            com.snaptube.ad.mediation.repository.AdRepositoryManager$offerAdModelImpl$3$1 r2 = new com.snaptube.ad.mediation.repository.AdRepositoryManager$offerAdModelImpl$3$1
            r2.<init>()
            r7.h(r2)
            java.lang.Object r7 = kotlin.collections.CollectionsKt___CollectionsKt.k0(r0)
            net.pubnative.mediation.request.model.PubnativeAdModel r7 = (net.pubnative.mediation.request.model.PubnativeAdModel) r7
            r7.invokeOnAdDropped()
        Le1:
            r0 = r1
        Le2:
            if (r0 != 0) goto L110
            com.snaptube.ad.mediation.repository.AdRepository r7 = r5.o()
            r7.e(r6)
            com.snaptube.ad.mediation.repository.AdRepository r7 = r5.o()
            net.pubnative.mediation.request.model.PubnativeAdModel r7 = r7.d(r6)
            if (r7 == 0) goto Lfe
            float r0 = r7.getPrice()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            goto Lff
        Lfe:
            r0 = r1
        Lff:
            if (r7 == 0) goto L106
            java.lang.String r2 = r7.getBidderName()
            goto L107
        L106:
            r2 = r1
        L107:
            if (r7 == 0) goto L10d
            net.pubnative.mediation.request.model.AdSourceType r1 = r7.getSourceType()
        L10d:
            r6.onAuctionWon(r0, r2, r1)
        L110:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.mediation.repository.AdRepositoryManager.s(net.pubnative.mediation.request.model.PubnativeAdModel, int):void");
    }

    public final void t(tu2 tu2Var) {
        cr3.f(tu2Var, "action");
        this.i = new WeakReference(tu2Var);
    }

    public final void u(zy4 zy4Var, int i) {
        cr3.f(zy4Var, AdActivity.REQUEST_KEY_EXTRA);
        if ((!this.a.e() && o().b()) || !this.e.b()) {
            return;
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        wb m = m();
        zy4 a2 = zy4Var.a("ad_cache_age", Integer.valueOf(i)).a("ad_request_index", Integer.valueOf(this.f.getAndIncrement()));
        cr3.d(a2, "null cannot be cast to non-null type com.snaptube.ad.mediation.request.model.ReadOnlyAdRequestModel");
        mo2.P(mo2.L(mo2.M(m.a((cc6) a2, p()), new AdRepositoryManager$preload$1(this, i, ref$BooleanRef, null)), new AdRepositoryManager$preload$2(this, null)), n());
    }

    public final boolean w() {
        o().g();
        int i = c.a[this.a.d().ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (!o().isEmpty()) {
                    return true;
                }
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        return o().b();
    }

    public AdRepositoryManager(ub ubVar) {
        this.a = ubVar;
        this.b = new d(z51.t0);
        this.c = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.mediation.repository.AdRepositoryManager$internalScope$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final c61 invoke() {
                z51 z51Var;
                CoroutineContext plus = nn1.b().plus(ys7.b(null, 1, null));
                z51Var = AdRepositoryManager.this.b;
                return d61.a(plus.plus(z51Var));
            }
        });
        this.d = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.mediation.repository.AdRepositoryManager$repository$2
            @Override // o.tu2
            @NotNull
            public final AdRepository invoke() {
                return new AdRepository();
            }
        });
        this.e = k27.b(ubVar.a(), 0, 2, null);
        this.f = new AtomicInteger();
        ((b) fb1.a(j78.a())).s(this);
    }
}
