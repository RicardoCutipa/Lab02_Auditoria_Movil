package o;

import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.strategy.model.AppRes;
/* loaded from: classes3.dex */
public final class hr {
    public static final hr a = new hr();

    public final AppRes a(IPlayerGuideConfig.a aVar) {
        cr3.f(aVar, "configEntry");
        AppRes appRes = new AppRes();
        appRes.setBaseInfo(new AppRes.a());
        appRes.getBaseInfo().a = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.PACKAGE_NAME.getName());
        appRes.getBaseInfo().c = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.APP_ICON_URL.getName());
        appRes.getBaseInfo().b = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.MD5.getName());
        appRes.getBaseInfo().d = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.APP_NAME.getName());
        appRes.setGuideTask(new AppRes.b());
        String f = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.DOWNLOAD_URL.getName());
        String f2 = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.DOWNLOAD_URL_ARM64.getName());
        appRes.getGuideTask().b = c(f, f2);
        appRes.getGuideTask().a = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.TYPE.getName());
        AppRes.b guideTask = appRes.getGuideTask();
        Integer d = com.snaptube.player_guide.h.d(aVar, IPlayerGuideConfig.Key.CLEAN_EXPIRE_DAYS.getName(), 0);
        cr3.e(d, "getConfigInt(configEntry…EXPIRE_DAYS.getName(), 0)");
        guideTask.d = d.intValue();
        appRes.getGuideTask().e = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.CLEAN_EXPIRE_DATE.getName());
        appRes.getGuideTask().f = com.snaptube.player_guide.h.e(aVar, IPlayerGuideConfig.Key.APP_VERSION_CODE.getName());
        appRes.getGuideTask().c = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.INSTALLER.getName());
        appRes.getGuideTask().g = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.WEB_URL.getName());
        appRes.getGuideTask().h = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.WEB_URL_OPEN_TYPE.getName());
        appRes.getGuideTask().i = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.TOAST_TEXT.getName());
        appRes.getGuideTask().k = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.BACKUP_TYPE.getName());
        AppRes.b guideTask2 = appRes.getGuideTask();
        String name = IPlayerGuideConfig.Key.SILENCE_TASK.getName();
        Boolean bool = Boolean.FALSE;
        Boolean b = com.snaptube.player_guide.h.b(aVar, name, bool);
        cr3.e(b, "getConfigBoolean(configE…CE_TASK.getName(), false)");
        guideTask2.l = b.booleanValue();
        AppRes.b guideTask3 = appRes.getGuideTask();
        Boolean b2 = com.snaptube.player_guide.h.b(aVar, IPlayerGuideConfig.Key.DOWNLOAD_ONLY_WIFI.getName(), bool);
        cr3.e(b2, "getConfigBoolean(configE…LY_WIFI.getName(), false)");
        guideTask3.m = b2.booleanValue();
        appRes.getGuideTask().n = com.snaptube.player_guide.h.g(aVar, IPlayerGuideConfig.Key.GP_LINK_PREFIX.getName(), "");
        appRes.getGuideTask().f386o = com.snaptube.player_guide.h.g(aVar, IPlayerGuideConfig.Key.GP_LINK_EXTRA.getName(), "");
        appRes.getGuideTask().p = com.snaptube.player_guide.h.b(aVar, IPlayerGuideConfig.Key.SHOW_GUIDE_ACTIVITY.getName(), bool);
        appRes.getGuideTask().q = aVar.a.getName();
        appRes.setLog(new AppRes.e());
        appRes.getLog().e = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.GP_REFERRER.getName());
        appRes.getLog().b = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.SILENT_REQUEST_URL.getName());
        AppRes.e log = appRes.getLog();
        Boolean b3 = com.snaptube.player_guide.h.b(aVar, IPlayerGuideConfig.Key.BROADCAST_REFERRER_WHEN_INSTALLED.getName(), bool);
        cr3.e(b3, "getConfigBoolean(configE…STALLED.getName(), false)");
        log.c = b3.booleanValue();
        AppRes.e log2 = appRes.getLog();
        Boolean b4 = com.snaptube.player_guide.h.b(aVar, IPlayerGuideConfig.Key.USE_REFERRER_PROVIDER_WHEN_INSTALLED.getName(), bool);
        cr3.e(b4, "getConfigBoolean(configE…STALLED.getName(), false)");
        log2.a = b4.booleanValue();
        AppRes.e log3 = appRes.getLog();
        Integer d2 = com.snaptube.player_guide.h.d(aVar, IPlayerGuideConfig.Key.INSTALL_REFERRER_TIMEOUT_DAYS.getName(), 0);
        cr3.e(d2, "getConfigInt(configEntry…IMEOUT_DAYS.getName(), 0)");
        log3.d = d2.intValue();
        appRes.setLaunch(new AppRes.d());
        AppRes.d launch = appRes.getLaunch();
        String name2 = IPlayerGuideConfig.Key.AUTO_LAUNCH.getName();
        Boolean bool2 = Boolean.TRUE;
        Boolean b5 = com.snaptube.player_guide.h.b(aVar, name2, bool2);
        cr3.e(b5, "getConfigBoolean(configE…O_LAUNCH.getName(), true)");
        launch.d = b5.booleanValue();
        appRes.getLaunch().a = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.DEEPLINK.getName());
        appRes.getLaunch().b = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.INTENT.getName());
        AppRes.d launch2 = appRes.getLaunch();
        Boolean b6 = com.snaptube.player_guide.h.b(aVar, IPlayerGuideConfig.Key.SEND_NOTIFICATION_WHEN_INSTALLED.getName(), bool2);
        cr3.e(b6, "getConfigBoolean(configE…NSTALLED.getName(), true)");
        launch2.e = b6.booleanValue();
        AppRes.d launch3 = appRes.getLaunch();
        Boolean b7 = com.snaptube.player_guide.h.b(aVar, IPlayerGuideConfig.Key.IGNORE_ACTIVATE_LIMIT.getName(), bool);
        cr3.e(b7, "getConfigBoolean(configE…E_LIMIT.getName(), false)");
        launch3.f = b7.booleanValue();
        appRes.setLandingPage(new AppRes.c());
        appRes.getLandingPage().a = com.snaptube.player_guide.h.f(aVar, IPlayerGuideConfig.Key.LANDING_PAGE_URL.getName());
        AppRes.c landingPage = appRes.getLandingPage();
        Boolean b8 = com.snaptube.player_guide.h.b(aVar, IPlayerGuideConfig.Key.ONLY_LANDING_PAGE.getName(), bool);
        cr3.e(b8, "getConfigBoolean(configE…NG_PAGE.getName(), false)");
        landingPage.b = b8.booleanValue();
        return appRes;
    }

    public final AppRes b(PlayerGuideAdPos playerGuideAdPos) {
        cr3.f(playerGuideAdPos, AdFbPostKey.AD_POS);
        IPlayerGuideConfig.a p = m03.p(playerGuideAdPos);
        cr3.e(p, "getConfigEntry(adPos)");
        return a(p);
    }

    public final String c(String str, String str2) {
        if (vv7.W() && str2 != null && str2.length() > 0) {
            return str2;
        }
        return str;
    }
}
