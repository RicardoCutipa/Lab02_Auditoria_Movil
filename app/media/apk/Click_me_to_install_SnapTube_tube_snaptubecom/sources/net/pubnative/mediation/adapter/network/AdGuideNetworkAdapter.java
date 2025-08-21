package net.pubnative.mediation.adapter.network;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.snaptube.ads.base.CoroutineKt;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.b;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.Map;
import kotlin.Metadata;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.adapter.model.AdGuideAdModel;
import net.pubnative.mediation.adapter.network.AdGuideNetworkAdapter;
import o.cr3;
import o.nn1;
import org.jetbrains.annotations.NotNull;
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/pubnative/mediation/adapter/network/AdGuideNetworkAdapter;", "Lnet/pubnative/mediation/adapter/PubnativeNetworkAdapter;", "", "data", "<init>", "(Ljava/util/Map;)V", "Landroid/content/Context;", "context", "Lo/dd8;", AdActivity.REQUEST_KEY_EXTRA, "(Landroid/content/Context;)V", "", "getNetworkName", "()Ljava/lang/String;", "getProvider", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "Ljava/util/Map;", "getData", "()Ljava/util/Map;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class AdGuideNetworkAdapter extends PubnativeNetworkAdapter {
    @NotNull
    private final Map<?, ?> data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdGuideNetworkAdapter(@NotNull Map<?, ?> map) {
        super(map);
        cr3.f(map, "data");
        this.data = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void request$lambda$0(IPlayerGuideConfig.a aVar, AdGuideNetworkAdapter adGuideNetworkAdapter) {
        cr3.f(adGuideNetworkAdapter, "this$0");
        if (aVar != null) {
            String placementId = adGuideNetworkAdapter.getPlacementId();
            String placementAlias = adGuideNetworkAdapter.getPlacementAlias();
            long j = adGuideNetworkAdapter.mRequestTimestamp;
            int andIncrementFilledOrder = adGuideNetworkAdapter.getAndIncrementFilledOrder();
            Map<String, Object> buildReportMap = adGuideNetworkAdapter.buildReportMap();
            cr3.e(buildReportMap, "buildReportMap()");
            AdRequestType requestType = adGuideNetworkAdapter.getRequestType();
            cr3.e(requestType, "getRequestType()");
            AdGuideAdModel adGuideAdModel = new AdGuideAdModel(aVar, placementId, placementAlias, j, andIncrementFilledOrder, buildReportMap, requestType);
            adGuideAdModel.adModelCreated();
            adGuideNetworkAdapter.invokeLoaded(adGuideAdModel);
            return;
        }
        adGuideNetworkAdapter.invokeFailed(adGuideNetworkAdapter.getRequestException("no_fill", 6));
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public AdForm getAdForm() {
        return AdForm.NATIVE;
    }

    @NotNull
    public final Map<?, ?> getData() {
        return this.data;
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getNetworkName() {
        return "adGuide_native";
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    @NotNull
    public String getProvider() {
        return "adGuide";
    }

    @Override // net.pubnative.mediation.adapter.PubnativeNetworkAdapter
    public void request(@NotNull Context context) {
        cr3.f(context, "context");
        if (TextUtils.isEmpty(this.placementId)) {
            invokeFailed(getRequestException("pos_no_config", 3));
            return;
        }
        logAdRequestEvent(context);
        b bVar = b.a;
        String placementAlias = getPlacementAlias();
        cr3.e(placementAlias, "placementAlias");
        final IPlayerGuideConfig.a i = bVar.i(context, placementAlias);
        CoroutineKt.d(new Runnable() { // from class: o.n9
            @Override // java.lang.Runnable
            public final void run() {
                AdGuideNetworkAdapter.request$lambda$0(IPlayerGuideConfig.a.this, this);
            }
        }, nn1.c(), null, 0L, 12, null);
    }
}
