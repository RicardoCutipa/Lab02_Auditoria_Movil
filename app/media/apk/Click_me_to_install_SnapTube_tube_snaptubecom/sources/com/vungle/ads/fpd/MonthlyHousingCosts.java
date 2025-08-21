package com.vungle.ads.fpd;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import kotlin.Metadata;
import o.nf1;
import o.pp3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/vungle/ads/fpd/MonthlyHousingCosts;", "", "", "id", "Lo/pp3;", "range", "<init>", "(Ljava/lang/String;IILo/pp3;)V", "I", "getId", "()I", "Lo/pp3;", "getRange", "()Lo/pp3;", "Companion", "UNDER_500", "FROM_500_TO_1000", "FROM_1000_TO_1500", "FROM_1500_TO_2000", "FROM_2000_TO_2500", "FROM_2500_TO_3000", "FROM_3000_TO_3500", "FROM_3500_TO_4000", "FROM_4000_TO_4500", "OVER_4500", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public enum MonthlyHousingCosts {
    UNDER_500(0, new pp3(Integer.MIN_VALUE, 500)),
    FROM_500_TO_1000(1, new pp3(PglCryptUtils.LOAD_SO_FAILED, 1000)),
    FROM_1000_TO_1500(2, new pp3(1001, 1500)),
    FROM_1500_TO_2000(3, new pp3(1501, 2000)),
    FROM_2000_TO_2500(4, new pp3(2001, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS)),
    FROM_2500_TO_3000(5, new pp3(2501, AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS)),
    FROM_3000_TO_3500(6, new pp3(3001, 3500)),
    FROM_3500_TO_4000(7, new pp3(3501, 4000)),
    FROM_4000_TO_4500(8, new pp3(4001, 4500)),
    OVER_4500(9, new pp3(4501, Integer.MAX_VALUE));
    
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int id;
    @NotNull
    private final pp3 range;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/vungle/ads/fpd/MonthlyHousingCosts$Companion;", "", "()V", "fromCost", "Lcom/vungle/ads/fpd/MonthlyHousingCosts;", "cost", "", "fromCost$vungle_ads_release", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final MonthlyHousingCosts fromCost$vungle_ads_release(int i) {
            MonthlyHousingCosts monthlyHousingCosts;
            MonthlyHousingCosts[] values = MonthlyHousingCosts.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    monthlyHousingCosts = values[i2];
                    pp3 range = monthlyHousingCosts.getRange();
                    int d = range.d();
                    if (i <= range.e() && d <= i) {
                        break;
                    }
                    i2++;
                } else {
                    monthlyHousingCosts = null;
                    break;
                }
            }
            if (monthlyHousingCosts == null) {
                return MonthlyHousingCosts.UNDER_500;
            }
            return monthlyHousingCosts;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    MonthlyHousingCosts(int i, pp3 pp3Var) {
        this.id = i;
        this.range = pp3Var;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final pp3 getRange() {
        return this.range;
    }
}
