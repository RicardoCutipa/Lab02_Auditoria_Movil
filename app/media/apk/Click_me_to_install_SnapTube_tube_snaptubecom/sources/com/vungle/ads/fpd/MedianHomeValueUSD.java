package com.vungle.ads.fpd;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import kotlin.Metadata;
import o.nf1;
import o.pp3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/vungle/ads/fpd/MedianHomeValueUSD;", "", "", "id", "Lo/pp3;", "range", "<init>", "(Ljava/lang/String;IILo/pp3;)V", "I", "getId", "()I", "Lo/pp3;", "getRange", "()Lo/pp3;", "Companion", "UNDER_100K", "FROM_100K_TO_300K", "FROM_300K_TO_500K", "FROM_500K_TO_700K", "FROM_700K_TO_900K", "FROM_900K_TO_1M1", "FROM_1M1_TO_1M3", "FROM_1M3_TO_1M5", "FROM_1M5_TO_1M7", "OVER_1M7", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public enum MedianHomeValueUSD {
    UNDER_100K(0, new pp3(Integer.MIN_VALUE, DefaultOggSeeker.MATCH_BYTE_RANGE)),
    FROM_100K_TO_300K(1, new pp3(100001, 300000)),
    FROM_300K_TO_500K(2, new pp3(300001, 500000)),
    FROM_500K_TO_700K(3, new pp3(500001, 700000)),
    FROM_700K_TO_900K(4, new pp3(700001, 900000)),
    FROM_900K_TO_1M1(5, new pp3(900001, 1100000)),
    FROM_1M1_TO_1M3(6, new pp3(1100001, 1300000)),
    FROM_1M3_TO_1M5(7, new pp3(1300001, 1500000)),
    FROM_1M5_TO_1M7(8, new pp3(1500001, 1700000)),
    OVER_1M7(9, new pp3(1700001, Integer.MAX_VALUE));
    
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int id;
    @NotNull
    private final pp3 range;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/vungle/ads/fpd/MedianHomeValueUSD$Companion;", "", "()V", "fromPrice", "Lcom/vungle/ads/fpd/MedianHomeValueUSD;", BidResponsed.KEY_PRICE, "", "fromPrice$vungle_ads_release", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final MedianHomeValueUSD fromPrice$vungle_ads_release(int i) {
            MedianHomeValueUSD medianHomeValueUSD;
            MedianHomeValueUSD[] values = MedianHomeValueUSD.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    medianHomeValueUSD = values[i2];
                    pp3 range = medianHomeValueUSD.getRange();
                    int d = range.d();
                    if (i <= range.e() && d <= i) {
                        break;
                    }
                    i2++;
                } else {
                    medianHomeValueUSD = null;
                    break;
                }
            }
            if (medianHomeValueUSD == null) {
                return MedianHomeValueUSD.UNDER_100K;
            }
            return medianHomeValueUSD;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    MedianHomeValueUSD(int i, pp3 pp3Var) {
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
