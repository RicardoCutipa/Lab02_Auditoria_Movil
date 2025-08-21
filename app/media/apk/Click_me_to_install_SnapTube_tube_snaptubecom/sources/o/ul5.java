package o;

import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.snaptube.ads.base.PriceType;
import java.util.Map;
/* loaded from: classes3.dex */
public abstract class ul5 {

    /* loaded from: classes3.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PriceType.values().length];
            try {
                iArr[PriceType.MEDIATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PriceType.CLIENT_BIDDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final Float a(PangleAd pangleAd, PriceType priceType) {
        PAGAdEcpmInfo winEcpm;
        String cpm;
        Float k;
        Object obj;
        String obj2;
        Float k2;
        cr3.f(pangleAd, "<this>");
        cr3.f(priceType, "priceType");
        int i = a.a[priceType.ordinal()];
        float f = 0.0f;
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            Map<String, Object> mediaExtraInfo = pangleAd.getMediaExtraInfo();
            if (mediaExtraInfo != null && (obj = mediaExtraInfo.get(BidResponsed.KEY_PRICE)) != null && (obj2 = obj.toString()) != null && (k2 = uq7.k(obj2)) != null) {
                f = k2.floatValue();
            }
            return Float.valueOf(f);
        }
        PAGRevenueInfo pAGRevenueInfo = pangleAd.getPAGRevenueInfo();
        if (pAGRevenueInfo != null && (winEcpm = pAGRevenueInfo.getWinEcpm()) != null && (cpm = winEcpm.getCpm()) != null && (k = uq7.k(cpm)) != null) {
            f = k.floatValue();
        }
        return Float.valueOf(f);
    }
}
