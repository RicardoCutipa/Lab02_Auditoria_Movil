package net.pubnative.mediation.adapter.model;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGViewBinder;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads.base.AdMediaType;
import com.snaptube.ads.base.PriceType;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads.pangle.R$id;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.d61;
import o.nn1;
import o.sl5;
import o.ta7;
import o.tl5;
import o.ul5;
import o.w52;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001@BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J#\u0010,\u001a\u00020'2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010\u0018J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010\u0018J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0014H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020!H\u0016¢\u0006\u0004\b5\u0010#J\u000f\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lnet/pubnative/mediation/adapter/model/PangleNativeAdModel;", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "Lcom/bytedance/sdk/openadsdk/api/nativeAd/PAGNativeAd;", "pagNativeAd", "", "placementId", AdFbPostKey.AD_POS, "", "requestTimestamp", "", "adFilledOrder", "", "", "reportParams", "Lcom/snaptube/ads/base/PriceType;", "priceType", "<init>", "(Lcom/bytedance/sdk/openadsdk/api/nativeAd/PAGNativeAd;Ljava/lang/String;Ljava/lang/String;JILjava/util/Map;Lcom/snaptube/ads/base/PriceType;)V", "Landroid/content/Context;", "context", "", "isNativeVideoEnable", "(Landroid/content/Context;)Z", "getTitle", "()Ljava/lang/String;", "getDescription", "getIconUrl", "getBannerUrl", "getCallToAction", "getPackageName", "Lcom/snaptube/adLog/model/SnapDataMap;", "getDataMap", "()Lcom/snaptube/adLog/model/SnapDataMap;", "", "getStarRating", "()F", "Landroid/view/View;", "getAdvertisingDisclosureView", "(Landroid/content/Context;)Landroid/view/View;", "Lo/dd8;", "stopTracking", "()V", "Landroid/view/ViewGroup;", "adView", "startTracking", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "getNetworkName", "getProvider", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "isNative", "()Z", "getPrice", "getAdMediaType", "Lcom/bytedance/sdk/openadsdk/api/nativeAd/PAGNativeAd;", "Lcom/snaptube/ads/base/PriceType;", "getPriceType", "()Lcom/snaptube/ads/base/PriceType;", "TAG", "Ljava/lang/String;", "Lnet/pubnative/mediation/adapter/model/PangleNativeAdModel$PangleNativeAdModelLifeCycleCallbacks;", "simpleActivityLifecycleCallbacks", "Lnet/pubnative/mediation/adapter/model/PangleNativeAdModel$PangleNativeAdModelLifeCycleCallbacks;", "PangleNativeAdModelLifeCycleCallbacks", "ads_pangle_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class PangleNativeAdModel extends PubnativeAdModel {
    @NotNull
    private final String TAG;
    @NotNull
    private final PAGNativeAd pagNativeAd;
    @NotNull
    private final PriceType priceType;
    @Nullable
    private PangleNativeAdModelLifeCycleCallbacks simpleActivityLifecycleCallbacks;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/pubnative/mediation/adapter/model/PangleNativeAdModel$PangleNativeAdModelLifeCycleCallbacks;", "Lo/ta7;", "Lnet/pubnative/mediation/adapter/model/PangleNativeAdModel;", "pangleNativeAdModel", "<init>", "(Lnet/pubnative/mediation/adapter/model/PangleNativeAdModel;)V", "Landroid/app/Activity;", "activity", "Lo/dd8;", "onActivityStarted", "(Landroid/app/Activity;)V", "Ljava/lang/ref/WeakReference;", "_pangleNativeAdModel", "Ljava/lang/ref/WeakReference;", "ads_pangle_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes5.dex */
    public static final class PangleNativeAdModelLifeCycleCallbacks extends ta7 {
        @NotNull
        private WeakReference<PangleNativeAdModel> _pangleNativeAdModel;

        public PangleNativeAdModelLifeCycleCallbacks(@NotNull PangleNativeAdModel pangleNativeAdModel) {
            cr3.f(pangleNativeAdModel, "pangleNativeAdModel");
            this._pangleNativeAdModel = new WeakReference<>(pangleNativeAdModel);
        }

        @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity activity) {
            ViewParent viewParent;
            ViewGroup viewGroup;
            View findViewById;
            View view;
            cr3.f(activity, "activity");
            super.onActivityStarted(activity);
            PangleNativeAdModel pangleNativeAdModel = this._pangleNativeAdModel.get();
            Context context = null;
            if (pangleNativeAdModel != null && (view = ((PubnativeAdModel) pangleNativeAdModel).mCoverView) != null) {
                viewParent = view.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewParent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                PangleNativeAdModel pangleNativeAdModel2 = this._pangleNativeAdModel.get();
                if (pangleNativeAdModel2 != null) {
                    cr3.e(pangleNativeAdModel2, "get()");
                    View view2 = ((PubnativeAdModel) pangleNativeAdModel2).mCoverView;
                    if (view2 != null) {
                        context = view2.getContext();
                    }
                }
                if (context == activity && (findViewById = viewGroup.findViewById(R$id.ad_pangle_video_view)) != null) {
                    cr3.e(findViewById, "findViewById<View>(R.id.ad_pangle_video_view)");
                    findViewById.setVisibility(0);
                }
            }
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PAGNativeAdData.PAGNativeMediaType.values().length];
            try {
                iArr[PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PangleNativeAdModel(@NotNull PAGNativeAd pAGNativeAd, @Nullable String str, @Nullable String str2, long j, int i, @NotNull Map<String, ? extends Object> map, @NotNull PriceType priceType) {
        cr3.f(pAGNativeAd, "pagNativeAd");
        cr3.f(map, "reportParams");
        cr3.f(priceType, "priceType");
        this.pagNativeAd = pAGNativeAd;
        this.priceType = priceType;
        this.TAG = w52.a("PangleNativeAdModel");
        this.mPlacementId = str;
        this.mAdPos = str2;
        this.mRequestTimestamp = j;
        setFilledOrder(i);
        sl5.a.a(pAGNativeAd, map);
        putExtras(map);
        this.simpleActivityLifecycleCallbacks = new PangleNativeAdModelLifeCycleCallbacks(this);
        if (priceType == PriceType.CLIENT_BIDDING) {
            setAuctionResultReceiverDelegate(new tl5(getPrice(), pAGNativeAd));
        }
    }

    private final boolean isNativeVideoEnable(Context context) {
        return context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0).getBoolean("/pangle/nativeVideo", true);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public AdForm getAdForm() {
        return AdForm.NATIVE;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public String getAdMediaType() {
        PAGNativeAdData.PAGNativeMediaType pAGNativeMediaType;
        int i;
        PAGNativeAdData nativeAdData = this.pagNativeAd.getNativeAdData();
        if (nativeAdData != null) {
            pAGNativeMediaType = nativeAdData.getMediaType();
        } else {
            pAGNativeMediaType = null;
        }
        if (pAGNativeMediaType == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[pAGNativeMediaType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                return AdMediaType.NONE.getType();
            }
            return AdMediaType.IMAGE.getType();
        }
        return AdMediaType.VIDEO.getType();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @Nullable
    public View getAdvertisingDisclosureView(@Nullable Context context) {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getBannerUrl() {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getCallToAction() {
        PAGNativeAdData nativeAdData = this.pagNativeAd.getNativeAdData();
        if (nativeAdData != null) {
            return nativeAdData.getButtonText();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public SnapDataMap getDataMap() {
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getDescription() {
        PAGNativeAdData nativeAdData = this.pagNativeAd.getNativeAdData();
        if (nativeAdData != null) {
            return nativeAdData.getDescription();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getIconUrl() {
        PAGImageItem icon;
        PAGNativeAdData nativeAdData = this.pagNativeAd.getNativeAdData();
        if (nativeAdData != null && (icon = nativeAdData.getIcon()) != null) {
            return icon.getImageUrl();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @NotNull
    public String getNetworkName() {
        return "pangle_native";
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getPackageName() {
        Object obj;
        Map<String, Object> extras = getExtras();
        if (extras != null) {
            obj = extras.get("arg3");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public float getPrice() {
        Float a = ul5.a(this.pagNativeAd, this.priceType);
        if (a != null) {
            return a.floatValue();
        }
        return super.getPrice();
    }

    @NotNull
    public final PriceType getPriceType() {
        return this.priceType;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public String getProvider() {
        return "pangle";
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public float getStarRating() {
        return 0.0f;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getTitle() {
        PAGNativeAdData nativeAdData = this.pagNativeAd.getNativeAdData();
        if (nativeAdData != null) {
            return nativeAdData.getTitle();
        }
        return null;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean isNative() {
        return true;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(@Nullable Context context, @Nullable ViewGroup viewGroup) {
        PAGMediaView pAGMediaView;
        ViewParent viewParent;
        ViewGroup viewGroup2;
        ProductionEnv.d(this.TAG, "startTracking...");
        ArrayList arrayList = new ArrayList();
        PAGNativeAdData nativeAdData = this.pagNativeAd.getNativeAdData();
        Application application = null;
        if (nativeAdData != null) {
            pAGMediaView = nativeAdData.getMediaView();
        } else {
            pAGMediaView = null;
        }
        if (pAGMediaView != null && this.mCoverView != null && context != null && isNativeVideoEnable(context)) {
            PAGMediaView mediaView = this.pagNativeAd.getNativeAdData().getMediaView();
            cr3.e(mediaView, "pagNativeAd.nativeAdData.mediaView");
            arrayList.add(mediaView);
            View view = this.mCoverView;
            if (view != null) {
                viewParent = view.getParent();
            } else {
                viewParent = null;
            }
            if (viewParent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewParent;
            } else {
                viewGroup2 = null;
            }
            if (viewGroup2 != null) {
                int i = R$id.ad_pangle_video_view;
                View findViewById = viewGroup2.findViewById(i);
                if (findViewById != null) {
                    cr3.e(findViewById, "findViewById<View>(R.id.ad_pangle_video_view)");
                    viewGroup2.removeView(findViewById);
                }
                this.pagNativeAd.getNativeAdData().getMediaView().setId(i);
                viewGroup2.addView(this.pagNativeAd.getNativeAdData().getMediaView(), viewGroup2.indexOfChild(this.mCoverView) + 1, this.mCoverView.getLayoutParams());
            }
        }
        if (this.mCoverView != null && arrayList.size() <= 0) {
            View view2 = this.mCoverView;
            cr3.e(view2, "mCoverView");
            arrayList.add(view2);
        }
        if (this.mIconView != null && arrayList.size() <= 0) {
            View view3 = this.mIconView;
            cr3.e(view3, "mIconView");
            arrayList.add(view3);
        }
        if (viewGroup != null) {
            this.pagNativeAd.registerViewForInteraction(new PAGViewBinder.Builder(viewGroup).build(), this.mCallToActionViews, new PAGNativeAdInteractionCallback() { // from class: net.pubnative.mediation.adapter.model.PangleNativeAdModel$startTracking$2
                @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdClicked() {
                    String str;
                    str = PangleNativeAdModel.this.TAG;
                    ProductionEnv.d(str, "onAdClicked");
                    zd0.d(d61.a(nn1.c()), null, null, new PangleNativeAdModel$startTracking$2$onAdClicked$1(PangleNativeAdModel.this, null), 3, null);
                }

                @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdDismissed() {
                    String str;
                    str = PangleNativeAdModel.this.TAG;
                    ProductionEnv.d(str, "onAdDismissed...");
                }

                @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback
                public void onAdShowFailed(@NotNull PAGErrorModel pAGErrorModel) {
                    cr3.f(pAGErrorModel, "pagErrorModel");
                    String placementId = PangleNativeAdModel.this.getPlacementId();
                    int errorCode = pAGErrorModel.getErrorCode();
                    String errorMessage = pAGErrorModel.getErrorMessage();
                    ProductionEnv.logException("AdPangleAdvertiserException", new Exception(placementId + " onAdShowFailed " + errorCode + " " + errorMessage));
                }

                @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdShowed() {
                    String str;
                    str = PangleNativeAdModel.this.TAG;
                    ProductionEnv.d(str, "onAdShow...");
                    PangleNativeAdModel.this.invokeOnAdImpressionConfirmed();
                }
            });
        }
        Context applicationContext = GlobalConfig.getAppContext().getApplicationContext();
        if (applicationContext instanceof Application) {
            application = (Application) applicationContext;
        }
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.simpleActivityLifecycleCallbacks);
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void stopTracking() {
        ViewParent viewParent;
        ViewGroup viewGroup;
        View findViewById;
        super.stopTracking();
        View view = this.mCoverView;
        Application application = null;
        if (view != null) {
            viewParent = view.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null && (findViewById = viewGroup.findViewById(R$id.ad_pangle_video_view)) != null) {
            cr3.e(findViewById, "findViewById<View>(R.id.ad_pangle_video_view)");
            viewGroup.removeView(findViewById);
        }
        Context applicationContext = GlobalConfig.getAppContext().getApplicationContext();
        if (applicationContext instanceof Application) {
            application = (Application) applicationContext;
        }
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.simpleActivityLifecycleCallbacks);
        }
    }
}
