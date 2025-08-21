package net.pubnative.mediation.request;

import kotlin.Metadata;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lnet/pubnative/mediation/request/CommonAdListener;", "", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adModel", "Lo/dd8;", "onAdLoaded", "(Lnet/pubnative/mediation/request/model/PubnativeAdModel;)V", "Lnet/pubnative/mediation/exception/AdException;", "adException", "onAdLoadFail", "(Lnet/pubnative/mediation/exception/AdException;)V", "onAdShow", "onAdShowError", "onAdClick", "onAdClose", "onAdRewarded", "mediation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public interface CommonAdListener {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static void onAdClick(@NotNull CommonAdListener commonAdListener, @NotNull PubnativeAdModel pubnativeAdModel) {
            cr3.f(pubnativeAdModel, "adModel");
        }

        public static void onAdClose(@NotNull CommonAdListener commonAdListener, @NotNull PubnativeAdModel pubnativeAdModel) {
            cr3.f(pubnativeAdModel, "adModel");
        }

        public static void onAdRewarded(@NotNull CommonAdListener commonAdListener, @NotNull PubnativeAdModel pubnativeAdModel) {
            cr3.f(pubnativeAdModel, "adModel");
        }

        public static void onAdShow(@NotNull CommonAdListener commonAdListener, @NotNull PubnativeAdModel pubnativeAdModel) {
            cr3.f(pubnativeAdModel, "adModel");
        }

        public static void onAdShowError(@NotNull CommonAdListener commonAdListener, @NotNull PubnativeAdModel pubnativeAdModel) {
            cr3.f(pubnativeAdModel, "adModel");
        }
    }

    void onAdClick(@NotNull PubnativeAdModel pubnativeAdModel);

    void onAdClose(@NotNull PubnativeAdModel pubnativeAdModel);

    void onAdLoadFail(@NotNull AdException adException);

    void onAdLoaded(@NotNull PubnativeAdModel pubnativeAdModel);

    void onAdRewarded(@NotNull PubnativeAdModel pubnativeAdModel);

    void onAdShow(@NotNull PubnativeAdModel pubnativeAdModel);

    void onAdShowError(@NotNull PubnativeAdModel pubnativeAdModel);
}
