package com.snaptube.ads.mraid.utils;

import com.snaptube.ads_log_v2.ResourcesType;
import com.snaptube.ads_log_v2.b;
import com.snaptube.premium.log.ReportPropertyBuilder;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nc0;
import o.nf3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ads.mraid.utils.LoggerEventUtils$logCommon$1", f = "LoggerEventUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class LoggerEventUtils$logCommon$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $action;
    final /* synthetic */ SnaptubeNativeAdModel $adModel;
    final /* synthetic */ String $jsonObject;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggerEventUtils$logCommon$1(String str, SnaptubeNativeAdModel snaptubeNativeAdModel, String str2, Continuation<? super LoggerEventUtils$logCommon$1> continuation) {
        super(2, continuation);
        this.$action = str;
        this.$adModel = snaptubeNativeAdModel;
        this.$jsonObject = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new LoggerEventUtils$logCommon$1(this.$action, this.$adModel, this.$jsonObject, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            nf3 action = new ReportPropertyBuilder().setEventName("Ad").setAction(this.$action);
            SnaptubeNativeAdModel snaptubeNativeAdModel = this.$adModel;
            if (snaptubeNativeAdModel != null) {
                String provider = snaptubeNativeAdModel.getProvider();
                String str = "";
                if (provider == null) {
                    provider = "";
                } else {
                    cr3.e(provider, "provider?:\"\"");
                }
                nf3 property = action.setProperty("ad_provider", provider).setProperty("ad_form", "PLAYABLE");
                String placementId = snaptubeNativeAdModel.getPlacementId();
                if (placementId == null) {
                    placementId = "";
                } else {
                    cr3.e(placementId, "placementId?:\"\"");
                }
                nf3 property2 = property.setProperty("ad_placement_id", placementId);
                String adPos = snaptubeNativeAdModel.getAdPos();
                if (adPos == null) {
                    adPos = "";
                } else {
                    cr3.e(adPos, "adPos?:\"\"");
                }
                nf3 property3 = property2.setProperty(SnaptubeNetworkAdapter.AD_POS, adPos);
                String adPosToParent = AdLogDataFromAdModel.adPosToParent(snaptubeNativeAdModel.getAdPos());
                if (adPosToParent == null) {
                    adPosToParent = "";
                } else {
                    cr3.e(adPosToParent, "adPosToParent(adPos)?:\"\"");
                }
                nf3 property4 = property3.setProperty("ad_pos_parent", adPosToParent);
                String str2 = ResourcesType.AD.name;
                if (str2 == null) {
                    str2 = "";
                } else {
                    cr3.e(str2, "ResourcesType.AD.name?:\"\"");
                }
                nf3 property5 = property4.setProperty("resources_type", str2);
                String title = snaptubeNativeAdModel.getTitle();
                if (title == null) {
                    title = "";
                } else {
                    cr3.e(title, "title?:\"\"");
                }
                nf3 property6 = property5.setProperty("title", title);
                String description = snaptubeNativeAdModel.getDescription();
                if (description == null) {
                    description = "";
                } else {
                    cr3.e(description, "description?:\"\"");
                }
                nf3 property7 = property6.setProperty("subtitle", description);
                String callToAction = snaptubeNativeAdModel.getCallToAction();
                if (callToAction == null) {
                    callToAction = "";
                } else {
                    cr3.e(callToAction, "callToAction?:\"\"");
                }
                nf3 property8 = property7.setProperty("ad_cta", callToAction);
                String bannerUrl = snaptubeNativeAdModel.getBannerUrl();
                if (bannerUrl == null) {
                    bannerUrl = "";
                } else {
                    cr3.e(bannerUrl, "bannerUrl?:\"\"");
                }
                nf3 property9 = property8.setProperty("ad_banner_url", bannerUrl);
                String iconUrl = snaptubeNativeAdModel.getIconUrl();
                if (iconUrl == null) {
                    iconUrl = "";
                } else {
                    cr3.e(iconUrl, "iconUrl?:\"\"");
                }
                nf3 property10 = property9.setProperty("ad_icon_url", iconUrl);
                String packageName = snaptubeNativeAdModel.getPackageName();
                if (packageName == null) {
                    packageName = "";
                } else {
                    cr3.e(packageName, "packageName ?:\"\"");
                }
                nf3 property11 = property10.setProperty("arg3", packageName).setProperty("is_first_request_in_mediation", nc0.a(snaptubeNativeAdModel.isFirstFill()));
                String count = snaptubeNativeAdModel.getCount();
                if (count == null) {
                    count = "";
                } else {
                    cr3.e(count, "count?:\"\"");
                }
                nf3 property12 = property11.setProperty("ad_video_play_count", count).setProperty("play_duration", nc0.d(snaptubeNativeAdModel.getRenderDurationMs())).setProperty("ad_video_duration", nc0.c(snaptubeNativeAdModel.getVideoDuration()));
                String guideType = snaptubeNativeAdModel.getGuideType();
                if (guideType == null) {
                    guideType = "";
                } else {
                    cr3.e(guideType, "guideType?:\"\"");
                }
                nf3 property13 = property12.setProperty("type", guideType).setProperty("is_virtual_request_direct", nc0.a(snaptubeNativeAdModel.isVirtualRequest()));
                String str3 = snaptubeNativeAdModel.getAdRequestType().name;
                if (str3 == null) {
                    str3 = "";
                } else {
                    cr3.e(str3, "adRequestType.name?:\"\"");
                }
                nf3 property14 = property13.setProperty("request_type", str3).setProperty("number_fill_in_mediation", nc0.c(snaptubeNativeAdModel.getFilledOrder()));
                String waterfallConfig = snaptubeNativeAdModel.getWaterfallConfig();
                if (waterfallConfig != null) {
                    cr3.e(waterfallConfig, "waterfallConfig?:\"\"");
                    str = waterfallConfig;
                }
                property14.setProperty("server_waterfall_config", str).setProperty("exposure_percentage", nc0.b(snaptubeNativeAdModel.getExposurePercentage())).setProperty("is_rendering_complete", nc0.a(snaptubeNativeAdModel.isRenderingComplete())).setProperty("rendering_duration", nc0.d(snaptubeNativeAdModel.getRenderDurationMs()));
            }
            action.addAllProperties(this.$jsonObject);
            b.g().f(action);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((LoggerEventUtils$logCommon$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
