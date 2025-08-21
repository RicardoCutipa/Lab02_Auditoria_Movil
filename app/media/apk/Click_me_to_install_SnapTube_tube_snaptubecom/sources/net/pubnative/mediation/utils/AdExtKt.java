package net.pubnative.mediation.utils;

import kotlin.Metadata;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isCTAInfoComplete", "", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "mediation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AdExtKt {
    public static final boolean isCTAInfoComplete(@NotNull PubnativeAdModel pubnativeAdModel) {
        String description;
        String iconUrl;
        String callToAction;
        cr3.f(pubnativeAdModel, "<this>");
        String title = pubnativeAdModel.getTitle();
        if (title != null && title.length() != 0 && (description = pubnativeAdModel.getDescription()) != null && description.length() != 0 && (iconUrl = pubnativeAdModel.getIconUrl()) != null && iconUrl.length() != 0 && (callToAction = pubnativeAdModel.getCallToAction()) != null && callToAction.length() != 0) {
            return true;
        }
        return false;
    }
}
