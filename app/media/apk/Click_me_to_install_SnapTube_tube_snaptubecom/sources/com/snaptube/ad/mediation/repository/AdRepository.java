package com.snaptube.ad.mediation.repository;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.b;
import net.pubnative.mediation.config.AdBlockManager;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.av0;
import o.cr3;
import o.i14;
import o.ix3;
import o.nf1;
import o.tu2;
import o.vu2;
import o.w52;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class AdRepository implements Iterable, ix3 {
    public static final a b = new a(null);
    public static final String c = w52.a("AdRepository");
    public final i14 a = b.b(new tu2() { // from class: com.snaptube.ad.mediation.repository.AdRepository$queue$2
        @Override // o.tu2
        @NotNull
        public final ConcurrentSkipListSet<PubnativeAdModel> invoke() {
            return new ConcurrentSkipListSet<>();
        }
    });

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final ConcurrentSkipListSet a() {
        return (ConcurrentSkipListSet) this.a.getValue();
    }

    public final boolean b() {
        ConcurrentSkipListSet<PubnativeAdModel> a2 = a();
        if ((a2 instanceof Collection) && a2.isEmpty()) {
            return false;
        }
        for (PubnativeAdModel pubnativeAdModel : a2) {
            if (pubnativeAdModel.getIsHighestPriceOfRequests()) {
                return true;
            }
        }
        return false;
    }

    public final PubnativeAdModel d(PubnativeAdModel pubnativeAdModel) {
        cr3.f(pubnativeAdModel, "adModel");
        return (PubnativeAdModel) a().lower(pubnativeAdModel);
    }

    public final boolean e(PubnativeAdModel pubnativeAdModel) {
        cr3.f(pubnativeAdModel, "adModel");
        return a().add(pubnativeAdModel);
    }

    public final PubnativeAdModel f() {
        Object obj;
        Iterator it2 = a().iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((PubnativeAdModel) obj).getIsHighestPriceOfRequests()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        PubnativeAdModel pubnativeAdModel = (PubnativeAdModel) obj;
        if (pubnativeAdModel != null) {
            PubnativeAdModel pubnativeAdModel2 = (PubnativeAdModel) a().pollFirst();
            if (!cr3.a(pubnativeAdModel2, pubnativeAdModel)) {
                pubnativeAdModel.setIsHighestPriceOfRequests(false);
            }
            if (pubnativeAdModel2 != null) {
                return pubnativeAdModel2;
            }
        }
        return (PubnativeAdModel) a().pollFirst();
    }

    public final void g() {
        av0.C(a(), new vu2() { // from class: com.snaptube.ad.mediation.repository.AdRepository$pruneInvalidAds$1
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(PubnativeAdModel pubnativeAdModel) {
                boolean z;
                if (pubnativeAdModel.isValid()) {
                    AdBlockManager adBlockManager = AdBlockManager.INSTANCE;
                    cr3.e(pubnativeAdModel, "it");
                    if (!adBlockManager.checkAndNotifyIfAdBlocked(pubnativeAdModel)) {
                        z = false;
                        return Boolean.valueOf(z);
                    }
                }
                z = true;
                return Boolean.valueOf(z);
            }
        });
    }

    public final boolean h(vu2 vu2Var) {
        cr3.f(vu2Var, "predicate");
        return av0.C(a(), vu2Var);
    }

    public final boolean isEmpty() {
        return a().isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it2 = a().iterator();
        cr3.e(it2, "queue.iterator()");
        return it2;
    }

    public final int size() {
        return a().size();
    }
}
