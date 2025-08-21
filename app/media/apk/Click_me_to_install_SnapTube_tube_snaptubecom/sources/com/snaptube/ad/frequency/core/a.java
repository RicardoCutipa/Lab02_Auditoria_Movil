package com.snaptube.ad.frequency.core;

import android.content.Context;
import android.os.Bundle;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.bu2;
import o.c80;
import o.cr3;
import o.ke;
import o.lj8;
import o.uc;
import o.vl5;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class a extends c80 {
    public final C0364a i;

    /* renamed from: com.snaptube.ad.frequency.core.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public final class C0364a {
        public C0364a() {
        }

        public final uc a(String str, Bundle bundle) {
            cr3.f(str, AdFbPostKey.AD_POS);
            if (uc.c.a(c(str, bundle))) {
                return uc.c.d;
            }
            if (a.this.f() < Math.floor(vl5.f(bundle))) {
                return new uc.b("in block percentage", "");
            }
            return uc.c.d;
        }

        public final uc b(String str, Bundle bundle) {
            cr3.f(str, AdFbPostKey.AD_POS);
            long k = FrequencyServiceImp.a.c().k(str, bundle);
            long n = ke.a(a.this.z()).n();
            if (0 <= n && n < k) {
                return new uc.b("in start download limit", "minTotalDownloadCount=" + k + ",totalDownloadCount=" + n);
            }
            return uc.c.d;
        }

        public final uc c(String str, Bundle bundle) {
            Boolean bool;
            if (System.currentTimeMillis() - a.this.g() < TimeUnit.MINUTES.toMillis(a.this.e().i(str, bundle))) {
                float p = a.this.e().p(str, bundle) + a.this.f();
                if (p > 1.0f && p >= a.this.e().c(str, bundle)) {
                    return uc.c.d;
                }
                Boolean bool2 = null;
                if (bundle != null) {
                    bool = Boolean.valueOf(vl5.j(bundle));
                } else {
                    bool = null;
                }
                if (bundle != null) {
                    bool2 = Boolean.valueOf(vl5.g(bundle));
                }
                return new uc.b("in download count interval", "newUser=" + bool + ",installedGuide=" + bool2 + ",price=" + a.this.e().p(str, bundle) + ",estimatedAccumulatedAmount=" + a.this.e().c(str, bundle) + ",currentAccumulatedAmount=" + a.this.f());
            }
            float m = a.this.e().m(str, bundle);
            float o2 = a.this.e().o(str);
            float j = a.this.e().j(str, bundle);
            if (m >= a.this.k() && a.this.l() > j && lj8.b(a.this.f(), o2) >= 1.0d) {
                return uc.c.d;
            }
            return new uc.b("in prepaid download count interval", "minRemainingRepayment=" + m + ",perPrepaidAmount=" + o2 + ",minTotalAmountToPrepay=" + j + ",totalAccumulatedAmount=" + a.this.l() + ",currentAccumulatedAmount=" + a.this.f());
        }

        public final uc d(String str, Bundle bundle) {
            cr3.f(str, AdFbPostKey.AD_POS);
            if (a.this.f() >= 1.0d) {
                return uc.c.d;
            }
            return c(str, bundle);
        }

        public final int e(String str, Bundle bundle) {
            cr3.f(str, AdFbPostKey.AD_POS);
            float p = a.this.e().p(str, bundle);
            if (p <= 0.0f) {
                return 0;
            }
            return (int) ((1 - a.this.f()) / p);
        }

        public final uc f(String str, Bundle bundle) {
            JSONArray optJSONArray;
            Pair j;
            cr3.f(str, AdFbPostKey.AD_POS);
            JSONArray d = a.this.e().d(str, bundle);
            int length = d.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = d.optJSONObject(i);
                if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray(SnaptubeNetworkAdapter.AD_POS)) != null && (j = a.this.j(optJSONArray)) != null) {
                    long optLong = optJSONObject.optLong("min_interval_second", 0L);
                    long currentTimeMillis = (System.currentTimeMillis() - ((Number) j.getFirst()).longValue()) / 1000;
                    if (0 <= currentTimeMillis && currentTimeMillis < optLong) {
                        Object second = j.getSecond();
                        return new uc.b("in min impression interval", second + "=" + currentTimeMillis + ",minIntervalSecond=" + optLong);
                    }
                }
            }
            return uc.c.d;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, bu2 bu2Var) {
        super(context, bu2Var);
        cr3.f(context, "context");
        cr3.f(bu2Var, "config");
        this.i = new C0364a();
    }

    public final C0364a A() {
        return this.i;
    }
}
