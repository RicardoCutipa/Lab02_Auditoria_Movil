package net.pubnative.mediation.adapter.model;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads_log_v2.AdForm;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.internal.ui.VungleActivity;
import java.util.List;
import kotlin.Metadata;
import net.pubnative.mediation.request.CommonAdParams;
import net.pubnative.mediation.utils.AdQualityTracking;
import net.pubnative.mediation.utils.CloseAdListener;
import o.cr3;
import o.dd8;
import o.e83;
import o.jv2;
import o.uu0;
import o.vv7;
import o.x6;
import o.xg3;
import o.y5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u0012\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00180\u00170\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001b¨\u0006\u001c"}, d2 = {"Lnet/pubnative/mediation/adapter/model/VungleInterstitialAdModel;", "Lnet/pubnative/mediation/adapter/model/VungleBaseAdModel;", "Lo/xg3;", "Lcom/vungle/ads/InterstitialAd;", "interstitialAd", "Lnet/pubnative/mediation/request/CommonAdParams;", "commonAdParams", "<init>", "(Lcom/vungle/ads/InterstitialAd;Lnet/pubnative/mediation/request/CommonAdParams;)V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "adView", "Lo/dd8;", "startTracking", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "", "getNetworkName", "()Ljava/lang/String;", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "getTrackActivities", "()Ljava/util/List;", "Lcom/vungle/ads/InterstitialAd;", "ads_vungle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class VungleInterstitialAdModel extends VungleBaseAdModel implements xg3 {
    @NotNull
    private final InterstitialAd interstitialAd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VungleInterstitialAdModel(@NotNull InterstitialAd interstitialAd, @NotNull CommonAdParams commonAdParams) {
        super(interstitialAd, commonAdParams);
        cr3.f(interstitialAd, "interstitialAd");
        cr3.f(commonAdParams, "commonAdParams");
        this.interstitialAd = interstitialAd;
        setAdQualityTrackingListener(new AdQualityTracking(new jv2() { // from class: net.pubnative.mediation.adapter.model.VungleInterstitialAdModel.1
            @Override // o.jv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Activity) obj, (CloseAdListener) obj2);
                return dd8.a;
            }

            public final void invoke(@NotNull Activity activity, @NotNull CloseAdListener closeAdListener) {
                cr3.f(activity, "activity");
                cr3.f(closeAdListener, "closeAdListener");
                WebView a = y5.a(activity);
                if (a != null) {
                    VungleWebViewExKt.tryAddVungleCloseListener(a, closeAdListener);
                }
            }
        }));
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public AdForm getAdForm() {
        return AdForm.INTERSTITIAL;
    }

    @Override // net.pubnative.mediation.adapter.model.VungleBaseAdModel, net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public /* bridge */ /* synthetic */ SnapDataMap getDataMap() {
        return e83.a(this);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @NotNull
    public String getNetworkName() {
        return "vungle_interstitial";
    }

    @Override // o.xg3
    @NotNull
    public List<Class<? extends Activity>> getTrackActivities() {
        return uu0.d(VungleActivity.class);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(@NotNull Context context, @Nullable ViewGroup viewGroup) {
        cr3.f(context, "context");
        if (this.interstitialAd.canPlayAd().booleanValue() && viewGroup != null && vv7.U(viewGroup.getContext())) {
            this.interstitialAd.play(x6.c());
        } else {
            invokeOnAdClose();
        }
    }
}
