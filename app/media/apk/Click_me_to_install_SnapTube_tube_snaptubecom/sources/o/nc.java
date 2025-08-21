package o;

import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.b;
import java.util.HashMap;
import java.util.Map;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
/* loaded from: classes3.dex */
public final class nc {
    public static volatile a b;
    public static final nc a = new nc();
    public static final b.d c = new b.d() { // from class: o.mc
        @Override // com.snaptube.ads_log_v2.b.d
        public final void a(AdLogV2Event adLogV2Event) {
            nc.e(adLogV2Event);
        }
    };

    /* loaded from: classes3.dex */
    public interface a {
        void a(String str, Map map);

        void b(String str, long j);
    }

    /* loaded from: classes3.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AdLogV2Action.values().length];
            try {
                iArr[AdLogV2Action.AD_IMPRESSION_BEGIN_TO_RENDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdLogV2Action.AD_IMPRESSION_DISPLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdLogV2Action.AD_IMPRESSION_VIEWABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdLogV2Action.SPLASH_BLACK_SCREEN_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdLogV2Action.SPLASH_BLACK_SCREEN_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AdLogV2Action.PLAY_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AdLogV2Action.PLAY_END.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AdLogV2Action.PLAY_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AdLogV2Action.AD_CLICK_NETWORK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AdLogV2Action.AD_SKIP_LOADING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AdLogV2Action.AD_CLOSE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            a = iArr;
        }
    }

    public static final void e(AdLogV2Event adLogV2Event) {
        int i;
        if (!cr3.a(adLogV2Event.getAdPosParent(), "interstitial_launch")) {
            return;
        }
        AdLogV2Action action = adLogV2Event.getAction();
        if (action == null) {
            i = -1;
        } else {
            i = b.a[action.ordinal()];
        }
        switch (i) {
            case 1:
                h(a, "ad_splash_ad_begin_to_render", null, 2, null);
                return;
            case 2:
                h(a, "ad_splash_ad_display", null, 2, null);
                return;
            case 3:
                h(a, "ad_splash_ad_viewable", null, 2, null);
                return;
            case 4:
                h(a, "ad_splash_ad_black_screen_start", null, 2, null);
                return;
            case 5:
                nc ncVar = a;
                cr3.e(adLogV2Event, "it");
                ncVar.g("ad_splash_ad_black_screen_end", ncVar.b(adLogV2Event));
                return;
            case 6:
                h(a, "ad_splash_ad_play_start", null, 2, null);
                return;
            case 7:
                h(a, "ad_splash_ad_play_end", null, 2, null);
                return;
            case 8:
                h(a, "ad_splash_ad_play_error", null, 2, null);
                return;
            case 9:
                nc ncVar2 = a;
                cr3.e(adLogV2Event, "it");
                ncVar2.g("ad_splash_ad_click_network", ncVar2.b(adLogV2Event));
                h(ncVar2, "ad_splash_ad_click_network_after_black_screen_start", null, 2, null);
                return;
            case 10:
                h(a, "ad_splash_ad_skip_loading", null, 2, null);
                return;
            case 11:
                nc ncVar3 = a;
                cr3.e(adLogV2Event, "it");
                Map b2 = ncVar3.b(adLogV2Event);
                ncVar3.g("ad_splash_ad_close", b2);
                ncVar3.g("ad_splash_ad_close_after_black_screen_start", b2);
                return;
            default:
                return;
        }
    }

    public static /* synthetic */ void h(nc ncVar, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        ncVar.g(str, map);
    }

    public final Map b(AdLogV2Event adLogV2Event) {
        String str;
        String reportAdPos;
        String str2;
        HashMap hashMap = new HashMap();
        hashMap.put("ad_provider", adLogV2Event.getAdProvider());
        String str3 = null;
        if (adLogV2Event.getAdForm() == null) {
            str = null;
        } else {
            str = adLogV2Event.getAdForm().name;
        }
        hashMap.put("ad_form", str);
        hashMap.put("ad_placement_id", adLogV2Event.getAdPlacementId());
        if (adLogV2Event.getReportAdPos() == null) {
            reportAdPos = adLogV2Event.getAdPos();
        } else {
            reportAdPos = adLogV2Event.getReportAdPos();
        }
        hashMap.put(SnaptubeNetworkAdapter.AD_POS, reportAdPos);
        hashMap.put("real_ad_pos", adLogV2Event.getRealAdPos());
        hashMap.put("ad_pos_parent", adLogV2Event.getAdPosParent());
        if (adLogV2Event.getResourcesType() == null) {
            str2 = null;
        } else {
            str2 = adLogV2Event.getResourcesType().name;
        }
        hashMap.put("resources_type", str2);
        hashMap.put("ad_title", adLogV2Event.getAdTitle());
        hashMap.put("ad_subtitle", adLogV2Event.getAdSubtitle());
        hashMap.put("title", adLogV2Event.getTitle());
        hashMap.put("subtitle", adLogV2Event.getDesc());
        hashMap.put("ad_cta", adLogV2Event.getAdCTA());
        hashMap.put("ad_banner_url", adLogV2Event.getAdBannerUrl());
        hashMap.put("ad_icon_url", adLogV2Event.getAdIconUrl());
        hashMap.put("guide_app_installed", adLogV2Event.getGuideAppInstalled());
        hashMap.put("arg3", adLogV2Event.getPackageName());
        hashMap.put("ad_elapse", adLogV2Event.getAdElapse());
        hashMap.put("interval_time", adLogV2Event.getIntervalTime());
        hashMap.put("is_first_request_in_mediation", adLogV2Event.getFirstRequestInMediation());
        hashMap.put("ad_video_play_count", adLogV2Event.getAdVideoPlayCount());
        hashMap.put("play_duration", adLogV2Event.getPlayDuration());
        hashMap.put("ad_video_duration", adLogV2Event.getAdVideoDuration());
        hashMap.put("type", adLogV2Event.getGuideType());
        hashMap.put("is_virtual_request_direct", adLogV2Event.isVirtualRequest());
        if (adLogV2Event.getAdRequestType() != null) {
            str3 = adLogV2Event.getAdRequestType().name;
        }
        hashMap.put("request_type", str3);
        hashMap.put("layer_index", adLogV2Event.getLayerIndex());
        hashMap.put("number_fill_in_mediation", adLogV2Event.getFilledOrder());
        hashMap.put("server_waterfall_config", adLogV2Event.getWaterfallConfig());
        hashMap.put("exposure_percentage", adLogV2Event.getExposurePercentage());
        hashMap.put("is_rendering_complete", adLogV2Event.isRenderingComplete());
        hashMap.put("rendering_duration", adLogV2Event.getRenderingDuration());
        hashMap.put("click_ad_trigger_action", adLogV2Event.getClickAdTriggerAction());
        return hashMap;
    }

    public final b.d c() {
        return c;
    }

    public final a d() {
        return b;
    }

    public final void f(a aVar) {
        b = aVar;
    }

    public final void g(String str, Map map) {
        cr3.f(str, "nodeName");
        a aVar = b;
        if (aVar != null) {
            aVar.a(str, map);
        }
    }
}
