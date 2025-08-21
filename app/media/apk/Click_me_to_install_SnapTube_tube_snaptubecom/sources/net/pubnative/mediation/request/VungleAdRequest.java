package net.pubnative.mediation.request;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/pubnative/mediation/request/VungleAdRequest;", "", "Landroid/content/Context;", "context", "", "placementId", "adm", "Lnet/pubnative/mediation/request/CommonAdParams;", "commonAdParams", "Lnet/pubnative/mediation/request/CommonAdListener;", "commonAdListener", "Lo/dd8;", "requestAd", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lnet/pubnative/mediation/request/CommonAdParams;Lnet/pubnative/mediation/request/CommonAdListener;)V", "ads_vungle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public interface VungleAdRequest {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void requestAd$default(VungleAdRequest vungleAdRequest, Context context, String str, String str2, CommonAdParams commonAdParams, CommonAdListener commonAdListener, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str2 = null;
                }
                vungleAdRequest.requestAd(context, str, str2, commonAdParams, commonAdListener);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestAd");
        }
    }

    void requestAd(@NotNull Context context, @NotNull String str, @Nullable String str2, @NotNull CommonAdParams commonAdParams, @NotNull CommonAdListener commonAdListener);
}
