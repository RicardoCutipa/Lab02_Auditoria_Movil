package com.snaptube.dataadapter.youtube;

import com.snaptube.plugin.HostConfigType;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.Map;
import o.av3;
import o.di6;
import o.fi6;
import o.fp4;
import o.m73;
import o.nv3;
import o.ou3;
/* loaded from: classes3.dex */
public abstract class AbsWebClientRequest {
    private static final String API_KEY = "AIzaSyAO_FJ2SlqU8Q4STEHLGCilw_Y9_11qcW8";
    protected static final String API_REEL_WATCH_ITEM = "/youtubei/v1/reel/reel_item_watch";
    protected static final String API_REEL_WATCH_SEQUENCE = "/youtubei/v1/reel/reel_watch_sequence";
    private static final String YOUTUBE_HOST = "https://www.youtube.com";
    private final ClientSettings settings;

    public AbsWebClientRequest(ClientSettings clientSettings) {
        this.settings = clientSettings;
    }

    private m73 buildUrl() {
        return m73.m("https://www.youtube.com").k().c(apiPath()).e("key", API_KEY).e("prettyPrint", "false").f();
    }

    private nv3 request() {
        nv3 nv3Var = new nv3();
        nv3Var.q("useSsl", Boolean.TRUE);
        nv3Var.p("internalExperimentFlags", new ou3());
        nv3Var.p("consistencyTokenJars", new ou3());
        return nv3Var;
    }

    private nv3 user() {
        nv3 nv3Var = new nv3();
        nv3Var.q("lockedSafetyMode", Boolean.FALSE);
        return nv3Var;
    }

    public abstract String apiPath();

    public final di6 build() {
        nv3 nv3Var = new nv3();
        nv3 nv3Var2 = new nv3();
        nv3Var.p("context", nv3Var2);
        nv3 nv3Var3 = new nv3();
        buildClient(nv3Var3);
        nv3Var2.p(HostConfigType.CLIENT, nv3Var3);
        nv3Var2.p(AdActivity.REQUEST_KEY_EXTRA, request());
        nv3Var2.p("user", user());
        nv3 extraParams = extraParams();
        if (extraParams != null) {
            for (Map.Entry entry : extraParams.u()) {
                nv3Var.p((String) entry.getKey(), (av3) entry.getValue());
            }
        }
        return new di6.a().t(buildUrl()).k(fi6.create(fp4.h("application/json"), nv3Var.toString())).b();
    }

    public void buildClient(nv3 nv3Var) {
        nv3Var.t("hl", this.settings.getHl());
        nv3Var.t("gl", this.settings.getGl());
        nv3Var.t("visitorData", this.settings.getVisitorData());
        nv3Var.t("deviceMake", "Apple");
        nv3Var.t("deviceModel", "");
        nv3Var.t("userAgent", UserAgents.MAC);
        nv3Var.t("clientName", "WEB");
        nv3Var.t("clientVersion", "2.20230824.06.00");
        nv3Var.t("osName", "Macintosh");
        nv3Var.t("osVersion", "10_6_1");
        nv3Var.s("screenPixelDensity", 2);
        nv3Var.t("platform", "DESKTOP");
        nv3Var.t("clientFormFactor", "UNKNOWN_FORM_FACTOR");
        nv3Var.s("screenDensityFloat", 2);
        nv3Var.t("browserName", "Chrome");
        nv3Var.t("browserVersion", "82.8.3872.136");
        nv3Var.t("acceptHeader", "text\\/html,application\\/xhtml+xml,application\\/xml;q=0.9,image\\/webp,image\\/apng,*\\/*;q=0.8,application\\/signed-exchange;v=b3;q=0.7");
    }

    public abstract nv3 extraParams();
}
