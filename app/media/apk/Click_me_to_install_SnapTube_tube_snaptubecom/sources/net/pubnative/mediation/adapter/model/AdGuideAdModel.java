package net.pubnative.mediation.adapter.model;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.adLog.model.SnapDataMap;
import com.snaptube.ads.base.CoroutineKt;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdRequestType;
import com.snaptube.base.view.AdxBannerContainer;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.h;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import net.pubnative.mediation.adapter.model.AdGuideAdModel;
import net.pubnative.mediation.adapter.view.AdGuideBanner;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.be;
import o.cr3;
import o.e83;
import o.gl3;
import o.ir;
import o.nf1;
import o.nn1;
import o.vu0;
import o.ya3;
import o.yz3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 K2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001KBO\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b \u0010\u001eJ\u0011\u0010!\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b!\u0010\u001eJ\u0011\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\"\u0010\u001eJ\u000f\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b&\u0010\u001eJ\u0011\u0010'\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b'\u0010\u001eJ\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010$J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u001eJ\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b-\u0010\u001aJ\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\u001eJ\u000f\u0010/\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u0010\u001aJ#\u00104\u001a\u00020\u00182\b\u00101\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b6\u00107J#\u00109\u001a\u00020\u00142\b\u00101\u001a\u0004\u0018\u0001002\b\u00108\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\b;\u0010\u001aJ\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lnet/pubnative/mediation/adapter/model/AdGuideAdModel;", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "Lo/ir;", "Lo/ya3;", "Lcom/snaptube/player_guide/IPlayerGuideConfig$a;", "entry", "", "placementId", AdFbPostKey.AD_POS, "", "requestTimestamp", "", "adFilledOrder", "", "", "reportParams", "Lcom/snaptube/ads_log_v2/AdRequestType;", "requestType", "<init>", "(Lcom/snaptube/player_guide/IPlayerGuideConfig$a;Ljava/lang/String;Ljava/lang/String;JILjava/util/Map;Lcom/snaptube/ads_log_v2/AdRequestType;)V", "Lo/dd8;", "stopImpressionTracker", "()V", "updateUtmCampaignToAdPos", "", "needUpdateAdLogAttributionCacheWhenClick", "()Z", "adModelCreated", "()Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "getTitle", "()Ljava/lang/String;", "getDescription", "getIconUrl", "getBannerUrl", "getVideoUrl", "getAdVideoWidth", "()I", "getAdVideoHeight", "getCallToAction", "getPackageName", "getVideoDuration", "getProvider", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "()Lcom/snaptube/ads_log_v2/AdForm;", "canScaling", "getNetworkName", "isNative", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "interceptBindData", "(Landroid/content/Context;Landroid/view/ViewGroup;)Z", "bindAdxBanner", "(Landroid/view/ViewGroup;)Z", "adView", "startTracking", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "isValid", "Lcom/snaptube/player_guide/strategy/model/AppRes;", "getAppRes", "()Lcom/snaptube/player_guide/strategy/model/AppRes;", "Lcom/snaptube/player_guide/IPlayerGuideConfig$a;", "getEntry", "()Lcom/snaptube/player_guide/IPlayerGuideConfig$a;", "Lo/gl3;", "impressionTracker", "Lo/gl3;", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View$OnClickListener;", "Lo/gl3$f;", "impressionCallback", "Lo/gl3$f;", "Companion", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAdGuideAdModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdGuideAdModel.kt\nnet/pubnative/mediation/adapter/model/AdGuideAdModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n1855#2,2:222\n*S KotlinDebug\n*F\n+ 1 AdGuideAdModel.kt\nnet/pubnative/mediation/adapter/model/AdGuideAdModel\n*L\n199#1:222,2\n*E\n"})
/* loaded from: classes5.dex */
public class AdGuideAdModel extends PubnativeAdModel implements ir, ya3 {
    @NotNull
    public static final String BANNER_TAG = "adguide_banner_tag";
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final IPlayerGuideConfig.a entry;
    @NotNull
    private final gl3.f impressionCallback;
    @Nullable
    private gl3 impressionTracker;
    @NotNull
    private final View.OnClickListener onClickListener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lnet/pubnative/mediation/adapter/model/AdGuideAdModel$Companion;", "", "()V", "BANNER_TAG", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public AdGuideAdModel(@NotNull IPlayerGuideConfig.a aVar, @Nullable String str, @Nullable String str2, long j, int i, @NotNull Map<String, ? extends Object> map, @NotNull AdRequestType adRequestType) {
        cr3.f(aVar, "entry");
        cr3.f(map, "reportParams");
        cr3.f(adRequestType, "requestType");
        this.entry = aVar;
        this.mPlacementId = str;
        this.mAdPos = str2;
        this.mRequestTimestamp = j;
        setFilledOrder(i);
        setAdRequestType(adRequestType);
        updateUtmCampaignToAdPos();
        putExtras(map);
        this.onClickListener = new View.OnClickListener() { // from class: o.j9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdGuideAdModel.onClickListener$lambda$3(AdGuideAdModel.this, view);
            }
        };
        this.impressionCallback = new gl3.f() { // from class: net.pubnative.mediation.adapter.model.AdGuideAdModel$impressionCallback$1
            @Override // o.gl3.f
            public void onImpressionTimeout() {
            }

            @Override // o.gl3.f
            public void onValidImpression() {
                AdGuideAdModel.this.invokeOnAdImpressionConfirmed();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClickListener$lambda$3(final AdGuideAdModel adGuideAdModel, View view) {
        cr3.f(adGuideAdModel, "this$0");
        CoroutineKt.d(new Runnable() { // from class: o.k9
            @Override // java.lang.Runnable
            public final void run() {
                AdGuideAdModel.onClickListener$lambda$3$lambda$2(AdGuideAdModel.this);
            }
        }, nn1.c(), null, 0L, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClickListener$lambda$3$lambda$2(AdGuideAdModel adGuideAdModel) {
        cr3.f(adGuideAdModel, "this$0");
        adGuideAdModel.invokeOnAdClick();
        IPlayerGuide b = be.b(GlobalConfig.getAppContext());
        IPlayerGuideConfig c = b.c();
        IPlayerGuideConfig.a aVar = adGuideAdModel.entry;
        c.c(aVar.a, aVar);
        b.r(b.q(adGuideAdModel.entry), null, true);
    }

    private final void stopImpressionTracker() {
        gl3 gl3Var = this.impressionTracker;
        if (gl3Var != null) {
            gl3Var.D();
        }
        this.impressionTracker = null;
    }

    private final void updateUtmCampaignToAdPos() {
        String str;
        String f = h.f(this.entry, IPlayerGuideConfig.Key.GP_REFERRER.getName());
        if (f != null) {
            Regex regex = new Regex("(?<=utm_campaign%3D).*?(?=%26)");
            String adPos = getAdPos();
            cr3.e(adPos, AdFbPostKey.AD_POS);
            str = regex.replace(f, adPos);
        } else {
            str = null;
        }
        JSONObject jSONObject = this.entry.c;
        cr3.e(jSONObject, "entry.onlineConfig");
        JSONObject jSONObject2 = this.entry.d;
        cr3.e(jSONObject2, "entry.localConfig");
        for (JSONObject jSONObject3 : vu0.m(jSONObject, jSONObject2)) {
            h.l(jSONObject3, IPlayerGuideConfig.Key.GP_REFERRER.getName(), str);
        }
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public PubnativeAdModel adModelCreated() {
        if (!this.mCallCreated) {
            preLoadGif();
            preLoadImage();
        }
        this.mCallCreated = true;
        return this;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean bindAdxBanner(@Nullable ViewGroup viewGroup) {
        if (getAdForm() == AdForm.BANNER && viewGroup != null) {
            AdxBannerContainer prepareAdxContainer = prepareAdxContainer(viewGroup);
            View findViewWithTag = prepareAdxContainer.findViewWithTag(BANNER_TAG);
            if (findViewWithTag != null) {
                prepareAdxContainer.removeView(findViewWithTag);
            }
            ImageView imageView = new ImageView(prepareAdxContainer.getContext());
            imageView.setOnClickListener(this.onClickListener);
            withAdCover(imageView);
            cr3.e(prepareAdxContainer, "container");
            prepareAdxContainer.setBanner(new AdGuideBanner(prepareAdxContainer, imageView));
            prepareAdxContainer.bind(viewGroup, this);
            return true;
        }
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean canScaling() {
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public AdForm getAdForm() {
        if (isNative()) {
            return AdForm.NATIVE;
        }
        return AdForm.BANNER;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getAdVideoHeight() {
        Integer c = h.c(this.entry, IPlayerGuideConfig.Key.VIDEO_HEIGHT.getName());
        if (c == null) {
            return super.getAdVideoHeight();
        }
        return c.intValue();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getAdVideoWidth() {
        Integer c = h.c(this.entry, IPlayerGuideConfig.Key.VIDEO_WIDTH.getName());
        if (c == null) {
            return super.getAdVideoWidth();
        }
        return c.intValue();
    }

    @Override // o.ir
    @NotNull
    public AppRes getAppRes() {
        IPlayerGuide b = be.b(GlobalConfig.getAppContext());
        IPlayerGuideConfig c = b.c();
        IPlayerGuideConfig.a aVar = this.entry;
        c.c(aVar.a, aVar);
        AppRes q = b.q(this.entry);
        cr3.e(q, "playerGuide.getAppResByConfig(entry)");
        return q;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getBannerUrl() {
        return h.f(this.entry, IPlayerGuideConfig.Key.IMAGE_URL.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getCallToAction() {
        return h.f(this.entry, IPlayerGuideConfig.Key.CTA.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    public /* bridge */ /* synthetic */ SnapDataMap getDataMap() {
        return e83.a(this);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getDescription() {
        return h.f(this.entry, IPlayerGuideConfig.Key.DESCRIPTION.getName());
    }

    @NotNull
    public final IPlayerGuideConfig.a getEntry() {
        return this.entry;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getIconUrl() {
        return h.f(this.entry, IPlayerGuideConfig.Key.ICON_URL.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @NotNull
    public String getNetworkName() {
        if (isNative()) {
            return "adGuide_native";
        }
        return "adGuide_native_banner";
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getPackageName() {
        return h.f(this.entry, IPlayerGuideConfig.Key.PACKAGE_NAME.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @NotNull
    public String getProvider() {
        return "adGuide";
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel, o.f83
    @Nullable
    public String getTitle() {
        return h.f(this.entry, IPlayerGuideConfig.Key.TITLE.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public int getVideoDuration() {
        Integer c = h.c(this.entry, IPlayerGuideConfig.Key.DURATION.getName());
        if (c == null) {
            return super.getVideoDuration();
        }
        return c.intValue();
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    @Nullable
    public String getVideoUrl() {
        return h.f(this.entry, IPlayerGuideConfig.Key.VIDEO_URL.getName());
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean interceptBindData(@Nullable Context context, @Nullable ViewGroup viewGroup) {
        Boolean b = h.b(this.entry, IPlayerGuideConfig.Key.DIRECT_CLICK_WHEN_IMPRESSION.getName(), Boolean.FALSE);
        cr3.e(b, "directClick");
        if (b.booleanValue()) {
            PubnativeAdModel.logImpression(this);
            invokeOnAdClose();
            this.onClickListener.onClick(viewGroup);
            return true;
        }
        return super.interceptBindData(context, viewGroup);
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean isNative() {
        if (TextUtils.isEmpty(getCallToAction())) {
            return false;
        }
        if (TextUtils.isEmpty(getSocialContext()) && TextUtils.isEmpty(getDescription())) {
            return false;
        }
        return true;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean isValid() {
        if (!yz3.e() && super.isValid()) {
            return true;
        }
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public boolean needUpdateAdLogAttributionCacheWhenClick() {
        return false;
    }

    @Override // net.pubnative.mediation.request.model.PubnativeAdModel
    public void startTracking(@Nullable Context context, @Nullable ViewGroup viewGroup) {
        stopImpressionTracker();
        gl3 gl3Var = new gl3(viewGroup, this.impressionCallback);
        this.impressionTracker = gl3Var;
        gl3Var.C();
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this.onClickListener);
        }
    }
}
