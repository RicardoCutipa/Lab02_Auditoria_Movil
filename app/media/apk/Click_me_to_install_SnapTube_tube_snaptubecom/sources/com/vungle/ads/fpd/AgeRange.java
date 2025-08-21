package com.vungle.ads.fpd;

import kotlin.Metadata;
import net.pubnative.library.request.PubnativeRequest;
import o.nf1;
import o.pp3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/vungle/ads/fpd/AgeRange;", "", "", "id", "Lo/pp3;", "range", "<init>", "(Ljava/lang/String;IILo/pp3;)V", "I", "getId", "()I", "Lo/pp3;", "getRange", "()Lo/pp3;", "Companion", "AGE_18_20", "AGE_21_30", "AGE_31_40", "AGE_41_50", "AGE_51_60", "AGE_61_70", "AGE_71_75", "OTHERS", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public enum AgeRange {
    AGE_18_20(1, new pp3(18, 20)),
    AGE_21_30(2, new pp3(21, 30)),
    AGE_31_40(3, new pp3(31, 40)),
    AGE_41_50(4, new pp3(41, 50)),
    AGE_51_60(5, new pp3(51, 60)),
    AGE_61_70(6, new pp3(61, 70)),
    AGE_71_75(7, new pp3(71, 75)),
    OTHERS(0, new pp3(Integer.MIN_VALUE, Integer.MAX_VALUE));
    
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int id;
    @NotNull
    private final pp3 range;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/vungle/ads/fpd/AgeRange$Companion;", "", "()V", "fromAge", "Lcom/vungle/ads/fpd/AgeRange;", PubnativeRequest.Parameters.AGE, "", "fromAge$vungle_ads_release", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AgeRange fromAge$vungle_ads_release(int i) {
            AgeRange ageRange;
            AgeRange[] values = AgeRange.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    ageRange = values[i2];
                    pp3 range = ageRange.getRange();
                    int d = range.d();
                    if (i <= range.e() && d <= i) {
                        break;
                    }
                    i2++;
                } else {
                    ageRange = null;
                    break;
                }
            }
            if (ageRange == null) {
                return AgeRange.OTHERS;
            }
            return ageRange;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    AgeRange(int i, pp3 pp3Var) {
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
