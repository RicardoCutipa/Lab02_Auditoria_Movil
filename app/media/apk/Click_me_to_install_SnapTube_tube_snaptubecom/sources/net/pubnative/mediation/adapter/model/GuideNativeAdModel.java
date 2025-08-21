package net.pubnative.mediation.adapter.model;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.h;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Map;
import net.pubnative.mediation.adapter.model.GuideNativeAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.be;
import o.gl3;
import o.q18;
import o.ya3;
/* loaded from: classes5.dex */
public class GuideNativeAdModel extends PubnativeAdModel implements ya3 {
    public static final String NETWORK_NAME = "guide";
    public static final String NETWORK_NAME_NATIVE = "guide_native";
    private static final String TAG = "GuideNativeAdModel";
    private final IPlayerGuideConfig.a config;
    private gl3 impressionTracker;
    private final View.OnClickListener onClickListener = new a();
    private final gl3.f impressionCallback = new b();

    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        public final /* synthetic */ void c() {
            GuideNativeAdModel.this.invokeOnAdClick();
        }

        public final /* synthetic */ void d() {
            IPlayerGuide b = be.b(GlobalConfig.getAppContext());
            b.r(b.q(GuideNativeAdModel.this.config), null, false);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ProductionEnv.debugLog(GuideNativeAdModel.TAG, "onClick....");
            Handler handler = q18.a;
            handler.post(new Runnable() { // from class: o.p03
                @Override // java.lang.Runnable
                public final void run() {
                    GuideNativeAdModel.a.this.c();
                }
            });
            handler.post(new Runnable() { // from class: o.q03
                @Override // java.lang.Runnable
                public final void run() {
                    GuideNativeAdModel.a.this.d();
                }
            });
        }
    }

    /* loaded from: classes5.dex */
    public class b implements gl3.f {
        public b() {
        }

        @Override // o.gl3.f
        public void onImpressionTimeout() {
        }

        @Override // o.gl3.f
        public void onValidImpression() {
            GuideNativeAdModel.this.invokeOnAdImpressionConfirmed();
        }
    }

    public GuideNativeAdModel(@NonNull IPlayerGuideConfig.a aVar, String str, String str2, long j, int i, Map<String, Object> map, AdRequestType adRequestType) {
        this.config = aVar;
        this.mPlacementId = str;
        this.mAdPos = str2;
        this.mRequestTimestamp = j;
        this.mFilledOrder = i;
        this.mAdRequestType = adRequestType;
        putExtras(map);
    }

    private void stopImpressionTracker() {
        gl3 gl3Var = this.impressionTracker;
        if (gl3Var != null) {
            gl3Var.D();
            this.impressionTracker = null;
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NonNull
    public PubnativeAdModel adModelCreated() {
        if (!this.mCallCreated) {
            preLoadGif();
            preLoadImage();
        }
        this.mCallCreated = true;
        return this;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public AdForm getAdForm() {
        return AdForm.NATIVE;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getAdVideoHeight() {
        return h.c(this.config, IPlayerGuideConfig.Key.VIDEO_HEIGHT.getName()).intValue();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getAdVideoWidth() {
        return h.c(this.config, IPlayerGuideConfig.Key.VIDEO_WIDTH.getName()).intValue();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public View getAdvertisingDisclosureView(Context context) {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getBannerUrl() {
        return h.f(this.config, IPlayerGuideConfig.Key.IMAGE_URL.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getCallToAction() {
        return h.f(this.config, IPlayerGuideConfig.Key.CTA.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public SnapDataMap getDataMap() {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getDescription() {
        return h.f(this.config, IPlayerGuideConfig.Key.SUBTITLE.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getGuideType() {
        return h.f(this.config, IPlayerGuideConfig.Key.TYPE.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getIconUrl() {
        return h.f(this.config, IPlayerGuideConfig.Key.ICON_URL.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getNetworkName() {
        return NETWORK_NAME_NATIVE;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getPackageName() {
        return h.f(this.config, IPlayerGuideConfig.Key.PACKAGE_NAME.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getProvider() {
        return NETWORK_NAME;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public float getStarRating() {
        return 0.0f;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public String getTitle() {
        return h.f(this.config, IPlayerGuideConfig.Key.TITLE.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getVideoDuration() {
        Integer c = h.c(this.config, IPlayerGuideConfig.Key.DURATION.getName());
        if (c == null) {
            return 0;
        }
        return c.intValue();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public String getVideoUrl() {
        return h.f(this.config, IPlayerGuideConfig.Key.VIDEO_URL.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean isNative() {
        return true;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(Context context, ViewGroup viewGroup) {
        stopImpressionTracker();
        gl3 gl3Var = new gl3(viewGroup, this.impressionCallback);
        this.impressionTracker = gl3Var;
        gl3Var.C();
        viewGroup.setOnClickListener(this.onClickListener);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void stopTracking() {
        stopImpressionTracker();
        super.stopTracking();
    }
}
