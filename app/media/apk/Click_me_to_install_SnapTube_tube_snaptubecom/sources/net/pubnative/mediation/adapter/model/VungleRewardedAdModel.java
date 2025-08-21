package net.pubnative.mediation.adapter.model;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads_log_v2.AdForm;
import com.vungle.ads.RewardedAd;
import com.vungle.ads.internal.ui.VungleActivity;
import java.util.Collections;
import java.util.List;
import net.pubnative.mediation.request.CommonAdParams;
import o.e83;
import o.vv7;
import o.x6;
import o.xg3;
/* loaded from: classes5.dex */
public class VungleRewardedAdModel extends VungleBaseAdModel implements xg3 {
    private final RewardedAd rewardedAd;

    public VungleRewardedAdModel(@NonNull RewardedAd rewardedAd, @NonNull CommonAdParams commonAdParams) {
        super(rewardedAd, commonAdParams);
        this.rewardedAd = rewardedAd;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public AdForm getAdForm() {
        return AdForm.REWARDED;
    }

    @Override // net.pubnative.mediation.adapter.model.VungleBaseAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public /* bridge */ /* synthetic */ SnapDataMap getDataMap() {
        return e83.a(this);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getNetworkName() {
        return "vungle_rewarded";
    }

    @Override // o.xg3
    @NonNull
    public List<Class<? extends Activity>> getTrackActivities() {
        return Collections.singletonList(VungleActivity.class);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(Context context, ViewGroup viewGroup) {
        if (this.rewardedAd.canPlayAd().booleanValue() && viewGroup != null && vv7.U(viewGroup.getContext())) {
            this.rewardedAd.play(x6.c());
        } else {
            invokeOnAdClose();
        }
    }
}
