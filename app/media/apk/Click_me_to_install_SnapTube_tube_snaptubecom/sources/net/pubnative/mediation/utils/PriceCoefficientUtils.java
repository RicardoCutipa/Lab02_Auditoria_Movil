package net.pubnative.mediation.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¨\u0006\t"}, d2 = {"Lnet/pubnative/mediation/utils/PriceCoefficientUtils;", "", "()V", "calculateCoefficientPrice", "", "winPrice", "lossPrice", "minCoefficient", "maxCoefficient", "mediation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PriceCoefficientUtils {
    @NotNull
    public static final PriceCoefficientUtils INSTANCE = new PriceCoefficientUtils();

    private PriceCoefficientUtils() {
    }

    public final float calculateCoefficientPrice(float f, float f2, float f3, float f4) {
        return f2 + ((f - f2) * RandomAbility.INSTANCE.randomFloatBetween(f3, f4));
    }
}
