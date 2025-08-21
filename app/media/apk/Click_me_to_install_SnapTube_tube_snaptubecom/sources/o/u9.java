package o;

import android.content.Context;
import com.snaptube.adLog.model.AdStatus;
import com.snaptube.util.ProductionEnv;
import javax.inject.Inject;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public final class u9 {
    @Inject
    n83 a;
    public final String b;
    public final PubnativeAdModel c;
    public long d;
    public int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public long j;
    public long k;
    public int l;

    /* loaded from: classes3.dex */
    public interface a {
        void O(u9 u9Var);
    }

    public u9(Context context, String str, PubnativeAdModel pubnativeAdModel) {
        ((a) fb1.a(context)).O(this);
        this.b = str;
        this.c = pubnativeAdModel;
        this.d = System.currentTimeMillis() + h();
        this.e = j();
        this.f = 0;
        this.g = k();
        this.h = 0;
        this.i = i();
        this.j = 0L;
        this.k = 0L;
        this.l = 0;
    }

    public static u9 c(Context context, String str, PubnativeAdModel pubnativeAdModel) {
        return new u9(context, str, pubnativeAdModel);
    }

    public boolean a() {
        this.f++;
        int i = this.e - 1;
        this.e = i;
        if (i > 0) {
            return true;
        }
        return false;
    }

    public boolean b() {
        this.h++;
        int i = this.g - 1;
        this.g = i;
        if (i > 0) {
            return true;
        }
        return false;
    }

    public AdStatus d() {
        boolean z;
        q("getAdStatus()");
        PubnativeAdModel pubnativeAdModel = this.c;
        if (pubnativeAdModel != null) {
            AdStatus adStatus = pubnativeAdModel.getAdStatus();
            if (!adStatus.isValid()) {
                return adStatus;
            }
        }
        if (this.i > 0) {
            z = true;
        } else {
            z = false;
        }
        return e(z);
    }

    public final AdStatus e(boolean z) {
        if (z) {
            if (n() || m()) {
                return AdStatus.OVER_CUMULATIVE_IMPRESSION_TIME_QUOTA;
            }
        } else if (n()) {
            return AdStatus.OVER_IMPRESSION_QUOTA;
        }
        if (l()) {
            return AdStatus.EXPIRED;
        }
        if (o()) {
            return AdStatus.OVER_IMPRESSION_TIMEOUT_QUOTA;
        }
        return AdStatus.READY;
    }

    public int f() {
        return this.l;
    }

    public int g() {
        return this.f;
    }

    public final int h() {
        return this.a.I(this.b);
    }

    public final long i() {
        return this.a.k(this.b);
    }

    public final int j() {
        return this.a.F(this.b);
    }

    public final int k() {
        return this.a.O(this.b);
    }

    public final boolean l() {
        if (this.d <= System.currentTimeMillis()) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        if (this.j >= this.i) {
            return true;
        }
        return false;
    }

    public final boolean n() {
        if (this.e <= 0) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        if (this.g <= 0) {
            return true;
        }
        return false;
    }

    public void p() {
        this.l++;
    }

    public final void q(String str) {
        ProductionEnv.d("AdHolder", "With " + str + ":\t" + ("placement = " + this.b + " data = " + this.c + " expired = " + l() + " clickCount = " + this.l + " impressionCount = " + this.f + " impressionQuota = " + this.e + " impressionTimeoutCount = " + this.h + " impressionTimeoutQuota = " + this.g + " cumulativeShowTimestamp = " + this.j + " cumulativeShowTimestampQuota = " + this.i));
    }

    public void r() {
        long j;
        if (this.k > 0) {
            j = System.currentTimeMillis() - this.k;
            this.k = 0L;
        } else {
            ProductionEnv.d("AdHolder", "start show timestamp is <= 0");
            j = 0;
        }
        if (j > 0) {
            this.j += j;
        } else {
            ProductionEnv.d("AdHolder", "diff timestamp is <= 0");
        }
    }
}
