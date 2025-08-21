package com.snaptube.premium.ads;

import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.ads.AdGuideNativeController;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.d;
import net.pubnative.mediation.config.model.PubnativeDeliveryRuleModel;
import net.pubnative.mediation.config.model.PubnativeNetworkModel;
import net.pubnative.mediation.config.model.PubnativePlacementModel;
import net.pubnative.mediation.config.model.PubnativePriorityRuleModel;
import net.pubnative.mediation.utils.WaterfallPlugin;
import o.av0;
import o.ca8;
import o.cr3;
import o.m03;
import o.vu2;
import o.yz3;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class AdGuideNativeController {
    public static final AdGuideNativeController a;
    public static final String[] b;
    public static final PubnativePlacementModel c;
    public static final PubnativeNetworkModel d;
    public static final PubnativePriorityRuleModel e;

    static {
        AdGuideNativeController adGuideNativeController = new AdGuideNativeController();
        a = adGuideNativeController;
        b = new String[]{PlayerGuideAdPos.AD_POS_MUSIC_DETAIL_CONTINUE_PLAY.getName(), PlayerGuideAdPos.AD_POS_AUDIO_FULL_SCREEN_LYRIC.getName(), PlayerGuideAdPos.AD_POS_VIDEO_DETAIL_CONTINUE_PLAY.getName(), PlayerGuideAdPos.AD_POS_VIDEO_FULL_SCREEN.getName(), PlayerGuideAdPos.AD_POS_VIDEO_PLAY_AS_AUDIO.getName(), PlayerGuideAdPos.AD_POS_VIDEO_PLAYBACK_SPEED.getName(), PlayerGuideAdPos.AD_POS_DOWNLOAD_OUTSIDE_REWARD.getName(), PlayerGuideAdPos.AD_POS_BATCH_DOWNLOAD_REWARD.getName(), PlayerGuideAdPos.AD_POS_START_DOWNLOAD_INTERSTITIAL.getName(), PlayerGuideAdPos.AD_POS_LOCAL_PLAY_AUDIO_GP.getName(), PlayerGuideAdPos.AD_POS_LOCAL_PLAY_VIDEO_GP.getName()};
        c = adGuideNativeController.d();
        PubnativeNetworkModel pubnativeNetworkModel = new PubnativeNetworkModel();
        pubnativeNetworkModel.params = d.i(ca8.a("placement_id", "ad_guide_native_network_placement_id"));
        pubnativeNetworkModel.adapter = "AdGuideNetworkAdapter";
        pubnativeNetworkModel.timeout = 30000;
        d = pubnativeNetworkModel;
        PubnativePriorityRuleModel pubnativePriorityRuleModel = new PubnativePriorityRuleModel();
        pubnativePriorityRuleModel.id = Integer.MAX_VALUE;
        pubnativePriorityRuleModel.network_code = "adGuide#ad_guide_native_network_placement_id";
        pubnativePriorityRuleModel.expected_price = 1.0E-4f;
        e = pubnativePriorityRuleModel;
    }

    public static final PubnativeNetworkModel f(PubnativeNetworkModel pubnativeNetworkModel, String str) {
        if (cr3.a("adGuide#ad_guide_native_network_placement_id", str)) {
            return d;
        }
        return pubnativeNetworkModel;
    }

    public static final PubnativePlacementModel h(PubnativePlacementModel pubnativePlacementModel, String str) {
        String x = m03.x(new PlayerGuideAdPos(str, ""));
        if (x == null) {
            x = yz3.a;
        }
        if (m03.W(x)) {
            ProductionEnv.d("AdGuideNativeController" + str, " " + x + " 已安装，不插入兜底");
            a.i(pubnativePlacementModel);
            return pubnativePlacementModel;
        }
        JSONObject c2 = com.snaptube.player_guide.b.a.c();
        if (pubnativePlacementModel == null) {
            if (c2 == null || c2.has(str)) {
                PubnativePlacementModel d2 = a.d();
                d2.priority_rules.add(e);
                return d2;
            }
            return pubnativePlacementModel;
        }
        return pubnativePlacementModel;
    }

    public final PubnativePlacementModel d() {
        PubnativePlacementModel pubnativePlacementModel = new PubnativePlacementModel();
        pubnativePlacementModel.priority_rules = new ArrayList();
        pubnativePlacementModel.delivery_rule = new PubnativeDeliveryRuleModel();
        return pubnativePlacementModel;
    }

    public final WaterfallPlugin.NetworkHandler e() {
        return new WaterfallPlugin.NetworkHandler() { // from class: o.m9
            @Override // net.pubnative.mediation.utils.WaterfallPlugin.NetworkHandler
            public final PubnativeNetworkModel handleNetwork(PubnativeNetworkModel pubnativeNetworkModel, String str) {
                PubnativeNetworkModel f;
                f = AdGuideNativeController.f(pubnativeNetworkModel, str);
                return f;
            }
        };
    }

    public final WaterfallPlugin.PlacementHandler g() {
        return new WaterfallPlugin.PlacementHandler() { // from class: o.l9
            @Override // net.pubnative.mediation.utils.WaterfallPlugin.PlacementHandler
            public final PubnativePlacementModel handlePlacement(PubnativePlacementModel pubnativePlacementModel, String str) {
                PubnativePlacementModel h;
                h = AdGuideNativeController.h(pubnativePlacementModel, str);
                return h;
            }
        };
    }

    public final void i(PubnativePlacementModel pubnativePlacementModel) {
        List<PubnativePriorityRuleModel> list;
        if (pubnativePlacementModel != null && (list = pubnativePlacementModel.priority_rules) != null) {
            av0.E(list, new vu2() { // from class: com.snaptube.premium.ads.AdGuideNativeController$removeGuideRule$1
                @Override // o.vu2
                @NotNull
                public final Boolean invoke(PubnativePriorityRuleModel pubnativePriorityRuleModel) {
                    PubnativePriorityRuleModel pubnativePriorityRuleModel2;
                    pubnativePriorityRuleModel2 = AdGuideNativeController.e;
                    return Boolean.valueOf(cr3.a(pubnativePriorityRuleModel, pubnativePriorityRuleModel2));
                }
            });
        }
    }
}
