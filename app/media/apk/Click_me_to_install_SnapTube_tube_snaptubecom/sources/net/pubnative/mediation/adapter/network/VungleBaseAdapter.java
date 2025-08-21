package net.pubnative.mediation.adapter.network;

import android.content.Context;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.Map;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.exception.AdException;
import net.pubnative.mediation.request.CommonAdListener;
import net.pubnative.mediation.request.CommonAdParams;
import net.pubnative.mediation.request.NormalAdRequestParams;
import net.pubnative.mediation.request.VungleAdRequestManager;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lnet/pubnative/mediation/adapter/network/VungleBaseAdapter;", "Lnet/pubnative/mediation/adapter/PubnativeNetworkAdapter;", "Lnet/pubnative/mediation/request/CommonAdListener;", "", "data", "<init>", "(Ljava/util/Map;)V", "Landroid/content/Context;", "context", "Lo/dd8;", AdActivity.REQUEST_KEY_EXTRA, "(Landroid/content/Context;)V", "", "getProvider", "()Ljava/lang/String;", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adModel", "onAdLoaded", "(Lnet/pubnative/mediation/request/model/PubnativeAdModel;)V", "Lnet/pubnative/mediation/exception/AdException;", "adException", "onAdLoadFail", "(Lnet/pubnative/mediation/exception/AdException;)V", "ads_vungle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public abstract class VungleBaseAdapter extends PubnativeNetworkAdapter implements CommonAdListener {
    public VungleBaseAdapter(@Nullable Map<?, ?> map) {
        super(map);
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public abstract /* synthetic */ String getNetworkName();

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getProvider() {
        return "vungle";
    }

    @Override // net.pubnative.mediation.request.CommonAdListener
    public void onAdClick(@NotNull PubnativeAdModel pubnativeAdModel) {
        CommonAdListener.DefaultImpls.onAdClick(this, pubnativeAdModel);
    }

    @Override // net.pubnative.mediation.request.CommonAdListener
    public void onAdClose(@NotNull PubnativeAdModel pubnativeAdModel) {
        CommonAdListener.DefaultImpls.onAdClose(this, pubnativeAdModel);
    }

    @Override // net.pubnative.mediation.request.CommonAdListener
    public void onAdLoadFail(@NotNull AdException adException) {
        cr3.f(adException, "adException");
        invokeFailed(adException);
    }

    @Override // net.pubnative.mediation.request.CommonAdListener
    public void onAdLoaded(@NotNull PubnativeAdModel pubnativeAdModel) {
        cr3.f(pubnativeAdModel, "adModel");
        invokeLoaded(pubnativeAdModel);
    }

    @Override // net.pubnative.mediation.request.CommonAdListener
    public void onAdRewarded(@NotNull PubnativeAdModel pubnativeAdModel) {
        CommonAdListener.DefaultImpls.onAdRewarded(this, pubnativeAdModel);
    }

    @Override // net.pubnative.mediation.request.CommonAdListener
    public void onAdShow(@NotNull PubnativeAdModel pubnativeAdModel) {
        CommonAdListener.DefaultImpls.onAdShow(this, pubnativeAdModel);
    }

    @Override // net.pubnative.mediation.request.CommonAdListener
    public void onAdShowError(@NotNull PubnativeAdModel pubnativeAdModel) {
        CommonAdListener.DefaultImpls.onAdShowError(this, pubnativeAdModel);
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public void request(@NotNull Context context) {
        cr3.f(context, "context");
        logAdRequestEvent(context);
        VungleAdRequestManager vungleAdRequestManager = VungleAdRequestManager.INSTANCE;
        String provider = getProvider();
        String str = this.placementId;
        cr3.e(str, "placementId");
        CommonAdParams commonParams = getCommonParams();
        cr3.e(commonParams, "commonParams");
        vungleAdRequestManager.requestAd(context, new NormalAdRequestParams(provider, str, null, commonParams, 4, null), this);
    }
}
