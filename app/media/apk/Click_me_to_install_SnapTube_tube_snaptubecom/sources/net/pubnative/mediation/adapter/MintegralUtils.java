package net.pubnative.mediation.adapter;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.i14;
import o.ke;
import o.tu2;
import o.xh4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J-\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lnet/pubnative/mediation/adapter/MintegralUtils;", "", "<init>", "()V", "", "placementId", "Lnet/pubnative/mediation/adapter/MintegralIdInfo;", "getAdPosIdInfo", "(Ljava/lang/String;)Lnet/pubnative/mediation/adapter/MintegralIdInfo;", "Lcom/mbridge/msdk/foundation/entity/CampaignEx;", "campaignEx", "Lorg/json/JSONObject;", "translateAdInfoToJsonString", "(Lcom/mbridge/msdk/foundation/entity/CampaignEx;)Lorg/json/JSONObject;", "key", "", "isInWhiteList", "(Ljava/lang/String;)Z", "isInBlackList", "", "reportParams", "Lo/dd8;", "fillMtgMetaInfo", "(Lcom/mbridge/msdk/foundation/entity/CampaignEx;Ljava/util/Map;)V", "", "keyWhiteList$delegate", "Lo/i14;", "getKeyWhiteList", "()[Ljava/lang/String;", "keyWhiteList", "keyBlackList$delegate", "getKeyBlackList", "keyBlackList", "ads_mintegral_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMintegralUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MintegralUtils.kt\nnet/pubnative/mediation/adapter/MintegralUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
/* loaded from: classes5.dex */
public final class MintegralUtils {
    @NotNull
    public static final MintegralUtils INSTANCE = new MintegralUtils();
    @NotNull
    private static final i14 keyWhiteList$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.adapter.MintegralUtils$keyWhiteList$2
        @Override // o.tu2
        @NotNull
        public final String[] invoke() {
            return new String[]{"id", CampaignEx.JSON_KEY_CREATIVE_ID, CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "placement_id", "title", CampaignEx.JSON_KEY_ICON_URL, CampaignEx.JSON_KEY_IMAGE_URL, CampaignEx.JSON_KEY_VIDEO_URL, CampaignEx.JSON_KEY_VIDEO_LENGTHL, CampaignEx.JSON_KEY_DEEP_LINK_URL};
        }
    });
    @NotNull
    private static final i14 keyBlackList$delegate = b.b(new tu2() { // from class: net.pubnative.mediation.adapter.MintegralUtils$keyBlackList$2
        @Override // o.tu2
        @NotNull
        public final String[] invoke() {
            return new String[]{CampaignEx.JSON_KEY_FLB, CampaignEx.JSON_KEY_FLB_SKIP_TIME, CampaignEx.JSON_KEY_USE_SKIP_TIME, CampaignEx.JSON_KEY_PROG_BAR, CampaignEx.JSON_KEY_NEW_INTERSTITIAL_CBD, CampaignEx.JSON_KEY_EXT_DATA, com.mbridge.msdk.foundation.entity.b.JSON_KEY_REQ_EXT_DATA, "pv_urls", CampaignEx.JSON_KEY_READY_RATE, CampaignEx.JSON_KEY_DESC, CampaignEx.JSON_KEY_PACKAGE_NAME, CampaignEx.JSON_KEY_RETARGET_TYPE, CampaignEx.JSON_KEY_APP_SIZE, CampaignEx.JSON_KEY_IMAGE_SIZE, CampaignEx.JSON_KEY_IMPRESSION_URL, CampaignEx.JSON_KEY_CLICK_URL, CampaignEx.JSON_KEY_WITHOUT_INSTALL_CHECK, CampaignEx.JSON_KEY_USER_ACTIVATION, CampaignEx.JSON_KEY_NOTICE_URL, "template", CampaignEx.JSON_KEY_AD_SOURCE_ID, CampaignEx.JSON_KEY_FCA, CampaignEx.JSON_KEY_FCB, "rating", CampaignEx.JSON_KEY_NUMBER_RATING, CampaignEx.JSON_KEY_LANDING_TYPE, CampaignEx.JSON_KEY_LINK_TYPE, CampaignEx.JSON_KEY_CLICK_INTERVAL, CampaignEx.JSON_KEY_CTA_TEXT, CampaignEx.JSON_KEY_ENDCARD_CLICK, CampaignEx.JSON_KEY_RETARGET_OFFER, CampaignEx.JSON_KEY_VIDEO_SIZE, CampaignEx.JSON_KEY_VIDEO_RESOLUTION, CampaignEx.JSON_KEY_WATCH_MILE, CampaignEx.JSON_KEY_AD_URL_LIST, com.mbridge.msdk.foundation.entity.b.JSON_KEY_ONLY_IMPRESSION_URL, CampaignEx.JSON_KEY_BTY, CampaignEx.JSON_KEY_T_IMP, CampaignEx.JSON_KEY_ADVIMP, com.mbridge.msdk.foundation.entity.b.JSON_KEY_HTML_URL, com.mbridge.msdk.foundation.entity.b.JSON_KEY_END_SCREEN_URL, CampaignEx.JSON_KEY_GUIDELINES, CampaignEx.JSON_KEY_OFFER_TYPE, CampaignEx.JSON_KEY_REWARD_AMOUNT, CampaignEx.JSON_KEY_REWARD_NAME, CampaignEx.JSON_NATIVE_VIDEO_AD_TRACKING, CampaignEx.VIDEO_END_TYPE, CampaignEx.ENDCARD_URL, CampaignEx.PLAYABLE_ADS_WITHOUT_VIDEO, CampaignEx.JSON_KEY_REWARD_TEMPLATE, CampaignEx.JSON_KEY_REWARD_VIDEO_MD5, CampaignEx.JSON_KEY_CLICK_TIMEOUT_INTERVAL, CampaignEx.JSON_KEY_C_UA, CampaignEx.JSON_KEY_IMP_UA, CampaignEx.JSON_KEY_JM_PD, "ia_icon", "ia_rst", "ia_url", "ia_ori", CampaignEx.KEY_IA_EXT1, CampaignEx.KEY_IA_EXT2, CampaignEx.KEY_IS_DOWNLOAD, CampaignEx.KEY_IA_CACHE, CampaignEx.KEY_OC_TYPE, CampaignEx.KEY_OC_TIME, CampaignEx.KEY_T_LIST, CampaignEx.JSON_KEY_PLCT, CampaignEx.JSON_KEY_PLCTB, CampaignEx.JSON_KEY_C_C_TIME, "cam_html", "cam_tpl_url", CampaignEx.JSON_KEY_TIMESTAMP, CampaignEx.JSON_KEY_HB, CampaignEx.JSON_KEY_MAITVE, CampaignEx.JSON_KEY_MAITVESRC, "vcn", "token_r", "encrypt_p", CampaignEx.JSON_KEY_VIDEO_COMPLETE_TIME, CampaignEx.JSON_KEY_RS_IGNORE_CHECK_RULE, CampaignEx.JSON_KEY_VIDEO_CHECK_TYPE, CampaignEx.JSON_KEY_VIDEO_CTN_TYPE, CampaignEx.JSON_KEY_TP_OFFER, CampaignEx.JSON_KEY_FAC, CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, CampaignEx.JSON_KEY_PRIVACY_URL, CampaignEx.PRIVACY_BUTTON_VIDEO_TEMPLATE_SWITCH, "misk_spt", CampaignEx.JSON_KEY_AAB, CampaignEx.JSON_KEY_VIDEO_CREATIVE_ID, CampaignEx.JSON_KEY_EC_CREATIVE_ID, CampaignEx.JSON_KEY_EC_TEMP_ID, CampaignEx.JSON_KEY_IMP_REPORT_TYPE, com.mbridge.msdk.foundation.entity.b.JSON_KEY_TK_TCP_PORT, CampaignEx.JSON_KEY_AUTO_SHOW_MINI_CARD, CampaignEx.JSON_KEY_SHOW_MINI_CARD_DELAY_TIME, CampaignEx.KEY_SHOW_TYPE, CampaignEx.KEY_CLICK_TEMP_SOURCE, CampaignEx.KEY_TRIGGER_CLICK_SOURCE, CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, CampaignEx.JSON_KEY_NEW_INTERSTITIAL_VST, CampaignEx.JSON_KEY_CLICK_MODE, "ad_type", "misk_spt_det", CampaignEx.KEY_SHOW_INDEX};
        }
    });

    private MintegralUtils() {
    }

    @JvmStatic
    @Nullable
    public static final MintegralIdInfo getAdPosIdInfo(@Nullable String str) {
        List C0;
        if (str == null || (C0 = StringsKt__StringsKt.C0(str, new String[]{"_"}, false, 0, 6, null)) == null) {
            return null;
        }
        if (C0.size() != 2) {
            C0 = null;
        }
        if (C0 == null) {
            return null;
        }
        return new MintegralIdInfo((String) C0.get(0), (String) C0.get(1));
    }

    private final String[] getKeyBlackList() {
        return (String[]) keyBlackList$delegate.getValue();
    }

    private final String[] getKeyWhiteList() {
        return (String[]) keyWhiteList$delegate.getValue();
    }

    private final boolean isInBlackList(String str) {
        if (!ArraysKt___ArraysKt.s(getKeyBlackList(), str) && !ke.a(GlobalConfig.getAppContext()).E().contains(str)) {
            return false;
        }
        return true;
    }

    private final boolean isInWhiteList(String str) {
        if (!ArraysKt___ArraysKt.s(getKeyWhiteList(), str) && !ke.a(GlobalConfig.getAppContext()).C().contains(str)) {
            return false;
        }
        return true;
    }

    private final JSONObject translateAdInfoToJsonString(CampaignEx campaignEx) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_id", campaignEx.getRequestId());
        jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, campaignEx.getCreativeId());
        jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, campaignEx.getPackageName());
        jSONObject.put(CampaignEx.JSON_KEY_IMPRESSION_URL, campaignEx.getImpressionURL());
        jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, campaignEx.getClickURL());
        JSONObject campaignToJsonObject = CampaignEx.campaignToJsonObject(campaignEx);
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = campaignToJsonObject.keys();
        cr3.e(keys, "jsonObject.keys()");
        while (keys.hasNext()) {
            String next = keys.next();
            MintegralUtils mintegralUtils = INSTANCE;
            cr3.e(next, "key");
            if (mintegralUtils.isInWhiteList(next)) {
                jSONObject.putOpt(next, campaignToJsonObject.opt(next));
            } else if (!mintegralUtils.isInBlackList(next)) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() <= 0) {
            arrayList = null;
        }
        if (arrayList != null) {
            jSONObject.put("unknown_keys", arrayList);
        }
        return jSONObject;
    }

    public final void fillMtgMetaInfo(@NotNull CampaignEx campaignEx, @Nullable Map<String, ? extends Object> map) {
        cr3.f(campaignEx, "campaignEx");
        if (map != null) {
            xh4.a(map, "arg3", campaignEx.getPackageName());
            xh4.a(map, "ad_banner_url", campaignEx.getImageUrl());
            JSONObject translateAdInfoToJsonString = INSTANCE.translateAdInfoToJsonString(campaignEx);
            xh4.a(map, CampaignEx.JSON_KEY_VIDEO_URL, translateAdInfoToJsonString.optString(CampaignEx.JSON_KEY_VIDEO_URL));
            xh4.a(map, "arg5", translateAdInfoToJsonString.toString());
        }
    }
}
