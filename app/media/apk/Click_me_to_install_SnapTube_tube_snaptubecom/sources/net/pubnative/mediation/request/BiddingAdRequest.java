package net.pubnative.mediation.request;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/pubnative/mediation/request/BiddingAdRequest;", "Lnet/pubnative/mediation/request/IAdRequest;", "Landroid/content/Context;", "context", "Lnet/pubnative/mediation/request/BiddingAdRequestParams;", "biddingAdRequestParams", "Lnet/pubnative/mediation/request/CommonAdListener;", "commonAdListener", "Lo/dd8;", "requestBiddingAd", "(Landroid/content/Context;Lnet/pubnative/mediation/request/BiddingAdRequestParams;Lnet/pubnative/mediation/request/CommonAdListener;)V", "mediation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public interface BiddingAdRequest extends IAdRequest {
    void requestBiddingAd(@NotNull Context context, @NotNull BiddingAdRequestParams biddingAdRequestParams, @NotNull CommonAdListener commonAdListener);
}
