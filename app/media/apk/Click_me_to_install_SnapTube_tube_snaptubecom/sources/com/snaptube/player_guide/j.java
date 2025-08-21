package com.snaptube.player_guide;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.push_lib.protocol.PushEntityV1;
import com.snaptube.util.ProductionEnv;
import java.util.HashMap;
import java.util.Map;
import o.bo6;
import o.ho3;
import o.l81;
import o.m03;
/* loaded from: classes3.dex */
public final class j {
    public static String a(String str) {
        if (!str.startsWith("start_")) {
            ProductionEnv.throwExceptForDebugging(new Throwable("start pos source should begin with start_"));
            return null;
        }
        return str.substring(6);
    }

    public static void b(String str, String str2) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click").setProperty("position_source", str).setProperty("arg3", str2);
        bo6.K().g(reportPropertyBuilder);
    }

    public static void c(String str, PlayerGuideAdPos playerGuideAdPos, String str2, l81 l81Var, Map map) {
        String e;
        Map g = g(playerGuideAdPos, str2);
        if (l81Var == null) {
            e = "";
        } else {
            e = l81Var.e();
        }
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("PlayerGuideClick").setProperty("action", str).setProperty("arg4", e).b(g).b(map);
        bo6.K().g(reportPropertyBuilder);
    }

    public static void d(PlayerGuideAdPos playerGuideAdPos, l81 l81Var, Map map) {
        String x;
        String e;
        if (map != null && map.containsKey(CampaignEx.JSON_KEY_PACKAGE_NAME)) {
            x = (String) map.get(CampaignEx.JSON_KEY_PACKAGE_NAME);
        } else {
            x = m03.x(playerGuideAdPos);
        }
        Map g = g(playerGuideAdPos, x);
        if (l81Var == null) {
            e = "";
        } else {
            e = l81Var.e();
        }
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("PlayerGuideExposure").setProperty("arg4", e).b(g).b(map);
        bo6.K().g(reportPropertyBuilder);
    }

    public static void e(String str, String str2, String str3, Map map) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        PlayerGuideAdPos i = m03.i(str3);
        if (i != null) {
            reportPropertyBuilder.b(g(i, str));
        }
        reportPropertyBuilder.setEventName("PlayerGuideInstall").setProperty("position_source", str3).setProperty("arg3", str).setProperty("action", str2);
        AdLogV2Event l = AdLogAttributionCache.j().l(str);
        if (l != null && l.getExtras() != null) {
            reportPropertyBuilder.setProperty("trigger_pos", l.getExtras().get("trigger_pos"));
            reportPropertyBuilder.setProperty("type", l.getExtras().get("type"));
        }
        reportPropertyBuilder.b(map);
        bo6.K().g(reportPropertyBuilder);
    }

    public static void f(String str, String str2) {
        ReportPropertyBuilder.e().setEventName("Push").setProperty(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE, str).setProperty("action", str2).reportEvent();
    }

    public static Map g(PlayerGuideAdPos playerGuideAdPos, String str) {
        if (playerGuideAdPos == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        IPlayerGuideConfig.a p = m03.p(playerGuideAdPos);
        String f = h.f(p, IPlayerGuideConfig.Key.TYPE.getName());
        String C = m03.C(playerGuideAdPos);
        hashMap.put("position_source", playerGuideAdPos.getName());
        hashMap.put("arg1", p.b);
        hashMap.put("arg3", str);
        hashMap.put("arg5", String.valueOf(Config.x1()));
        hashMap.put("jump_type", f);
        hashMap.put("guide_type", C);
        hashMap.put("guide_app_installed", Boolean.valueOf(ho3.k(PhoenixApplication.y(), str)));
        return hashMap;
    }
}
