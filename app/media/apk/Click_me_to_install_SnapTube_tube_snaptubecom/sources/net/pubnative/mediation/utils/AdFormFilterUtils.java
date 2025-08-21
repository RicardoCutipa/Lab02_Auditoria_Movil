package net.pubnative.mediation.utils;

import android.view.View;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.base.CommonAdSize;
import com.snaptube.ads_log_v2.AdForm;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.d;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.ca8;
import o.cr3;
import o.i14;
import o.tu2;
import o.uu0;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001b\u0010$\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u001b\u0010*\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#R\u001b\u0010-\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#R\u001b\u00100\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010!\u001a\u0004\b/\u0010#R\u001b\u00103\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010!\u001a\u0004\b2\u0010#R5\u0010:\u001a\u001c\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00040\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000606048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010!\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Lnet/pubnative/mediation/utils/AdFormFilterUtils;", "", "<init>", "()V", "", "placementAlias", "Lcom/snaptube/ads_log_v2/AdForm;", "getAdForm", "(Ljava/lang/String;)Lcom/snaptube/ads_log_v2/AdForm;", "Lnet/pubnative/mediation/adapter/PubnativeNetworkAdapter;", PubnativeInsightCrashModel.ERROR_ADAPTER, "", "isValidAdFormOfAdapter", "(Lnet/pubnative/mediation/adapter/PubnativeNetworkAdapter;)Z", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "adModel", "isValidAdFormOfAdModel", "(Lnet/pubnative/mediation/request/model/PubnativeAdModel;)Z", "Landroid/view/View;", "currentView", "getRealBannerAdForm", "(Landroid/view/View;)Lcom/snaptube/ads_log_v2/AdForm;", "adsPos", "", "getFixedAdLeftRightMargin", "(Ljava/lang/String;)I", "TAG", "Ljava/lang/String;", "", "GAP_ASPECT_RATIO", "F", "FLOAT_GAP", "MIN_GAP_ASPECT_RATIO$delegate", "Lo/i14;", "getMIN_GAP_ASPECT_RATIO", "()F", "MIN_GAP_ASPECT_RATIO", "MAX_GAP_ASPECT_RATIO$delegate", "getMAX_GAP_ASPECT_RATIO", "MAX_GAP_ASPECT_RATIO", "MIN_BANNER_ASPECT_RATIO$delegate", "getMIN_BANNER_ASPECT_RATIO", "MIN_BANNER_ASPECT_RATIO", "MAX_BANNER_ASPECT_RATIO$delegate", "getMAX_BANNER_ASPECT_RATIO", "MAX_BANNER_ASPECT_RATIO", "MIN_MREC_ASPECT_RATIO$delegate", "getMIN_MREC_ASPECT_RATIO", "MIN_MREC_ASPECT_RATIO", "MAX_MREC_ASPECT_RATIO$delegate", "getMAX_MREC_ASPECT_RATIO", "MAX_MREC_ASPECT_RATIO", "", "kotlin.jvm.PlatformType", "", "fixedAdFormOfAdPos$delegate", "getFixedAdFormOfAdPos", "()Ljava/util/Map;", "fixedAdFormOfAdPos", "mediation_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAdFormFilterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdFormFilterUtils.kt\nnet/pubnative/mediation/utils/AdFormFilterUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1#2:130\n1855#3,2:131\n*S KotlinDebug\n*F\n+ 1 AdFormFilterUtils.kt\nnet/pubnative/mediation/utils/AdFormFilterUtils\n*L\n86#1:131,2\n*E\n"})
/* loaded from: classes5.dex */
public final class AdFormFilterUtils {
    private static final float FLOAT_GAP = 1.0E-7f;
    private static final float GAP_ASPECT_RATIO = 0.15f;
    @NotNull
    public static final String TAG = "AdFormFilterUtils";
    @NotNull
    public static final AdFormFilterUtils INSTANCE = new AdFormFilterUtils();
    @NotNull
    private static final i14 MIN_GAP_ASPECT_RATIO$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.utils.AdFormFilterUtils$MIN_GAP_ASPECT_RATIO$2
        @Override // o.tu2
        @NotNull
        public final Float invoke() {
            return Float.valueOf(0.85f);
        }
    });
    @NotNull
    private static final i14 MAX_GAP_ASPECT_RATIO$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.utils.AdFormFilterUtils$MAX_GAP_ASPECT_RATIO$2
        @Override // o.tu2
        @NotNull
        public final Float invoke() {
            return Float.valueOf(1.15f);
        }
    });
    @NotNull
    private static final i14 MIN_BANNER_ASPECT_RATIO$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.utils.AdFormFilterUtils$MIN_BANNER_ASPECT_RATIO$2
        @Override // o.tu2
        @NotNull
        public final Float invoke() {
            CommonAdSize commonAdSize = CommonAdSize.Banner;
            return Float.valueOf(((commonAdSize.getWidth() * 1.0f) / (commonAdSize.getHeight() * AdFormFilterUtils.INSTANCE.getMAX_GAP_ASPECT_RATIO())) - 1.0E-7f);
        }
    });
    @NotNull
    private static final i14 MAX_BANNER_ASPECT_RATIO$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.utils.AdFormFilterUtils$MAX_BANNER_ASPECT_RATIO$2
        @Override // o.tu2
        @NotNull
        public final Float invoke() {
            CommonAdSize commonAdSize = CommonAdSize.Banner;
            return Float.valueOf(((commonAdSize.getWidth() * 1.0f) / (commonAdSize.getHeight() * AdFormFilterUtils.INSTANCE.getMIN_GAP_ASPECT_RATIO())) + 1.0E-7f);
        }
    });
    @NotNull
    private static final i14 MIN_MREC_ASPECT_RATIO$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.utils.AdFormFilterUtils$MIN_MREC_ASPECT_RATIO$2
        @Override // o.tu2
        @NotNull
        public final Float invoke() {
            return Float.valueOf(((CommonAdSize.MREC.getWidth() * 1.0f) / 275.0f) - 1.0E-7f);
        }
    });
    @NotNull
    private static final i14 MAX_MREC_ASPECT_RATIO$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.utils.AdFormFilterUtils$MAX_MREC_ASPECT_RATIO$2
        @Override // o.tu2
        @NotNull
        public final Float invoke() {
            return Float.valueOf(((CommonAdSize.MREC.getWidth() * 1.0f) / 200.0f) + 1.0E-7f);
        }
    });
    @NotNull
    private static final i14 fixedAdFormOfAdPos$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.utils.AdFormFilterUtils$fixedAdFormOfAdPos$2
        @Override // o.tu2
        @NotNull
        public final Map<String, List<AdForm>> invoke() {
            String pos = AdsPos.DOWNLOAD_OUTSIDE_REWARD.pos();
            AdForm adForm = AdForm.REWARDED;
            AdForm adForm2 = AdForm.INTERSTITIAL;
            Pair a = ca8.a(pos, vu0.m(adForm, adForm2));
            Pair a2 = ca8.a(AdsPos.BATCH_DOWNLOAD_REWARD.pos(), vu0.m(adForm, adForm2));
            Pair a3 = ca8.a(AdsPos.START_DOWNLOAD_INTERSTITIAL.pos(), uu0.d(adForm2));
            String pos2 = AdsPos.NATIVE_YOUTUBE_FEEDSTREAM.pos();
            AdForm adForm3 = AdForm.MREC;
            Pair a4 = ca8.a(pos2, uu0.d(adForm3));
            String pos3 = AdsPos.NATIVE_YOUTUBE_DETAILS_TOP_BANNER.pos();
            AdForm adForm4 = AdForm.BANNER;
            return d.j(a, a2, a3, a4, ca8.a(pos3, uu0.d(adForm4)), ca8.a(AdsPos.NATIVE_YOUTUBE_DETAILS_BANNER.pos(), uu0.d(adForm3)), ca8.a(AdsPos.NATIVE_MYFILE_ALL_PLAY_LIST.pos(), uu0.d(adForm4)), ca8.a(AdsPos.SEARCH_VIDEO_RESULT.pos(), uu0.d(adForm4)), ca8.a(AdsPos.AUDIO_PREVIEW.pos(), uu0.d(adForm3)), ca8.a(AdsPos.NATIVE_BROWSER_BANNER.pos(), uu0.d(adForm4)));
        }
    });

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdForm.values().length];
            try {
                iArr[AdForm.MREC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdForm.BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AdFormFilterUtils() {
    }

    @JvmStatic
    @Nullable
    public static final AdForm getAdForm(@NotNull String str) {
        cr3.f(str, "placementAlias");
        List<AdForm> list = INSTANCE.getFixedAdFormOfAdPos().get(AdsPos.adPosToParent(str));
        if (list != null) {
            return (AdForm) CollectionsKt___CollectionsKt.X(list);
        }
        return null;
    }

    private final Map<String, List<AdForm>> getFixedAdFormOfAdPos() {
        return (Map) fixedAdFormOfAdPos$delegate.getValue();
    }

    public final int getFixedAdLeftRightMargin(@NotNull String str) {
        cr3.f(str, "adsPos");
        if (AdsPos.NATIVE_BROWSER_BANNER.pos().equals(str)) {
            return 0;
        }
        return 32;
    }

    public final float getMAX_BANNER_ASPECT_RATIO() {
        return ((Number) MAX_BANNER_ASPECT_RATIO$delegate.getValue()).floatValue();
    }

    public final float getMAX_GAP_ASPECT_RATIO() {
        return ((Number) MAX_GAP_ASPECT_RATIO$delegate.getValue()).floatValue();
    }

    public final float getMAX_MREC_ASPECT_RATIO() {
        return ((Number) MAX_MREC_ASPECT_RATIO$delegate.getValue()).floatValue();
    }

    public final float getMIN_BANNER_ASPECT_RATIO() {
        return ((Number) MIN_BANNER_ASPECT_RATIO$delegate.getValue()).floatValue();
    }

    public final float getMIN_GAP_ASPECT_RATIO() {
        return ((Number) MIN_GAP_ASPECT_RATIO$delegate.getValue()).floatValue();
    }

    public final float getMIN_MREC_ASPECT_RATIO() {
        return ((Number) MIN_MREC_ASPECT_RATIO$delegate.getValue()).floatValue();
    }

    @Nullable
    public final AdForm getRealBannerAdForm(@NotNull View view) {
        cr3.f(view, "currentView");
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        float width = (view.getWidth() * 1.0f) / view.getHeight();
        AdFormFilterUtils adFormFilterUtils = INSTANCE;
        if (width < adFormFilterUtils.getMAX_MREC_ASPECT_RATIO() && width > adFormFilterUtils.getMIN_MREC_ASPECT_RATIO()) {
            return AdForm.MREC;
        }
        if (width >= adFormFilterUtils.getMAX_BANNER_ASPECT_RATIO() || width <= adFormFilterUtils.getMIN_BANNER_ASPECT_RATIO()) {
            return null;
        }
        return AdForm.BANNER;
    }

    public final boolean isValidAdFormOfAdModel(@Nullable PubnativeAdModel pubnativeAdModel) {
        List<AdForm> list;
        String adPos;
        if (pubnativeAdModel != null) {
            String adxBannerHtml = pubnativeAdModel.getAdxBannerHtml();
            pubnativeAdModel = (adxBannerHtml == null || adxBannerHtml.length() == 0 || (adPos = pubnativeAdModel.getAdPos()) == null || adPos.length() == 0) ? null : null;
            if (pubnativeAdModel != null && (list = INSTANCE.getFixedAdFormOfAdPos().get(AdsPos.adPosToParent(pubnativeAdModel.getAdPos()))) != null) {
                int adxBannerWidth = pubnativeAdModel.getAdxBannerWidth();
                int adxBannerHeight = pubnativeAdModel.getAdxBannerHeight();
                for (AdForm adForm : list) {
                    int i = WhenMappings.$EnumSwitchMapping$0[adForm.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            CommonAdSize commonAdSize = CommonAdSize.Banner;
                            if (commonAdSize.getWidth() == adxBannerWidth && commonAdSize.getHeight() == adxBannerHeight) {
                                return true;
                            }
                            return false;
                        }
                    } else {
                        CommonAdSize commonAdSize2 = CommonAdSize.MREC;
                        if (commonAdSize2.getWidth() == adxBannerWidth && commonAdSize2.getHeight() == adxBannerHeight) {
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean isValidAdFormOfAdapter(@NotNull PubnativeNetworkAdapter pubnativeNetworkAdapter) {
        List<AdForm> list;
        cr3.f(pubnativeNetworkAdapter, PubnativeInsightCrashModel.ERROR_ADAPTER);
        AdForm adForm = pubnativeNetworkAdapter.getAdForm();
        if (adForm != null) {
            if (adForm == AdForm.NATIVE) {
                adForm = null;
            }
            if (adForm != null && (list = INSTANCE.getFixedAdFormOfAdPos().get(AdsPos.adPosToParent(pubnativeNetworkAdapter.getPlacementAlias()))) != null) {
                return list.contains(adForm);
            }
            return true;
        }
        return true;
    }
}
