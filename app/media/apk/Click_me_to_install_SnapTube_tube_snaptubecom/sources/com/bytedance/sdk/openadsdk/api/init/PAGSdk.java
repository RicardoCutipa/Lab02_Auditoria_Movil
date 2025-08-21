package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebView;
import com.bytedance.sdk.component.NP;
import com.bytedance.sdk.component.adexpress.EW.NP.bTk;
import com.bytedance.sdk.component.dZO.AJB;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.seu.Zd;
import com.bytedance.sdk.component.seu.lc;
import com.bytedance.sdk.component.utils.NP;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.Ps.Zd;
import com.bytedance.sdk.openadsdk.api.PAGMPreloadRequestInfo;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.common.oA;
import com.bytedance.sdk.openadsdk.core.Jjt;
import com.bytedance.sdk.openadsdk.core.KW;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.settings.seu;
import com.bytedance.sdk.openadsdk.mediation.oIF.EW;
import com.bytedance.sdk.openadsdk.rHn.EW.oIF;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.PS;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import o.bj9;
import o.hk5;
import o.jk5;
import o.l02;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class PAGSdk {
    private static boolean EW = true;
    public static final int INIT_LOCAL_FAIL_CODE = 4000;
    private static EW NP;
    private static long lc;

    /* loaded from: classes.dex */
    public interface PAGInitCallback {
        void fail(int i, String str);

        void success();
    }

    static {
        try {
            NP.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.1
                @Override // com.bytedance.sdk.component.NP.EW
                public ExecutorService getExecutorService() {
                    return MP.Zd();
                }
            });
            MP.EW(new dZO("tt_init_memory_data") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGInitHelper.initAPM();
                    PAGInitHelper.initMemoryData();
                }
            });
            Wd.EW(System.currentTimeMillis());
            Wd.NP();
            Zd.setWebViewProvider(new Zd.lc() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.3
                @Override // com.bytedance.sdk.component.seu.Zd.lc
                public WebView createWebView(Context context, AttributeSet attributeSet, int i) {
                    if (!(context instanceof MutableContextWrapper)) {
                        context = context.getApplicationContext();
                    }
                    try {
                        if (i == 0) {
                            return new lc(context, attributeSet);
                        }
                        return new lc(context, attributeSet, i);
                    } catch (Exception unused) {
                        if (i == 0) {
                            return new lc(context, attributeSet);
                        }
                        return new lc(context, attributeSet, i);
                    }
                }
            });
        } catch (Throwable th) {
            Log.i("TTAD.PAGSdk", th.getMessage());
        }
        lc = 0L;
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback == null || Wd.Zd() != 0) {
            return;
        }
        PAGInitHelper.CALLBACK_LIST.add(pAGInitCallback);
    }

    private static void bTk(final Context context, final InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        MP.EW(new dZO("init_sync") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9
            @Override // java.lang.Runnable
            public void run() {
                Wd.EW(initConfig.getData());
                com.bytedance.sdk.openadsdk.fg.EW.EW(context, initConfig.getAppId());
                com.bytedance.sdk.openadsdk.fg.EW.EW();
                com.bytedance.sdk.openadsdk.Mw.lc.EW();
                com.bytedance.sdk.openadsdk.Mw.lc.NP();
                new dms();
                bTk.EW(PS.EW() * 10);
                com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(context, initConfig.isSupportMultiProcess());
                Jjt.EW().NP();
                com.bytedance.sdk.openadsdk.core.AJB.lc.EW();
                com.bytedance.sdk.openadsdk.Ps.Zd.EW(new Zd.EW() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9.1
                    public void onGdprChanged(int i) {
                        PAGConfig.setGDPRConsent(i);
                    }
                });
                com.bytedance.sdk.openadsdk.core.settings.dms.Zd = com.bytedance.sdk.openadsdk.core.settings.dms.lc(context);
                oIF.NP();
                l02.d(com.bytedance.sdk.openadsdk.core.PS.Zd().OfG());
                l02.c(CacheDirFactory.getICacheDir(0));
                com.bytedance.sdk.openadsdk.core.settings.bTk Zd = com.bytedance.sdk.openadsdk.core.PS.Zd();
                if (!Zd.XDO()) {
                    synchronized (Zd) {
                        try {
                            if (!Zd.XDO()) {
                                Zd.NP();
                                Zd.MsH();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                DeviceUtils.AJB();
                PAGInitHelper.maybeAsyncInitTask(context);
                PAGSdk.getBiddingToken();
                com.bytedance.sdk.component.dZO.bTk.EW(true);
                com.bytedance.sdk.component.dZO.bTk.EW(new com.bytedance.sdk.openadsdk.Wd.NP.EW());
                DeviceUtils.EW(context);
                DeviceUtils.AJB(context);
                DeviceUtils.YB(context);
                com.bytedance.sdk.openadsdk.Wd.EW.EW();
                com.bytedance.sdk.openadsdk.core.settings.Zd.EW();
                com.bytedance.sdk.openadsdk.Wd.lc.Zd();
                WDI.dms(context);
                com.bytedance.sdk.openadsdk.Zd.lc.EW();
                PAGSdk.oA();
                com.bytedance.sdk.openadsdk.core.AJB.lc.NP();
                com.bytedance.sdk.openadsdk.core.Zd.EW.EW().NP();
                com.bytedance.sdk.component.dZO.lc.lc.EW(Wd.NP());
                com.bytedance.sdk.component.utils.NP.EW(new NP.EW() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9.2
                    @Override // com.bytedance.sdk.component.utils.NP.EW
                    public ExecutorService getAsyncStartActivityThreadPool() {
                        return MP.dZO();
                    }

                    @Override // com.bytedance.sdk.component.utils.NP.EW
                    public boolean isEnableAsyncStartActivity() {
                        if (com.bytedance.sdk.openadsdk.fg.EW.EW("start_activity_async", 0) != 1) {
                            return false;
                        }
                        return true;
                    }
                });
            }
        });
    }

    public static void closeMultiWebViewFileLock() {
        com.bytedance.sdk.openadsdk.multipro.lc.EW();
    }

    public static String getApplicationName(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String getBiddingToken(Context context, String str) {
        if (oA.EW()) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.PS.NP(context);
        return getBiddingToken(str);
    }

    public static String getSDKVersion() {
        if (KW.EW() != null) {
            return KW.EW().Zd();
        }
        return "";
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.13
            @Override // java.lang.Runnable
            public void run() {
                PAGSdk.NP(context, pAGConfig, pAGInitCallback);
            }
        });
        Wd.oIF();
    }

    public static boolean isInitSuccess() {
        if (Wd.Zd() == 1) {
            return true;
        }
        return false;
    }

    private static void oA(Context context, InitConfig initConfig) {
        if (seu.EW()) {
            com.bytedance.sdk.component.dZO.bTk.lc(-1);
            com.bytedance.sdk.component.dZO.oA.EW(new AJB() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7
                @Override // com.bytedance.sdk.component.dZO.AJB
                public com.bytedance.sdk.component.dZO.seu createThreadFactory(int i, String str) {
                    return new com.bytedance.sdk.component.dZO.seu(i, str) { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7.1
                        @Override // com.bytedance.sdk.component.dZO.seu, java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            int gJT = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().gJT();
                            if (gJT >= -524288 && gJT < 0) {
                                Thread thread = new Thread(this.EW, runnable, this.NP, gJT);
                                int i2 = this.lc;
                                if (i2 > 10 || i2 <= 0) {
                                    this.lc = 5;
                                }
                                return thread;
                            }
                            return super.newThread(runnable);
                        }
                    };
                }
            });
            com.bytedance.sdk.openadsdk.multipro.lc.EW(context);
            com.bytedance.sdk.component.oIF.lc.EW.EW(new com.bytedance.sdk.component.oIF.lc.lc() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8
                @Override // com.bytedance.sdk.component.oIF.lc.lc
                public ExecutorService getThreadPool() {
                    return MP.Zd();
                }
            });
            com.bytedance.sdk.openadsdk.oIF.NP.lc();
            Wd.NP.set(true);
            try {
                com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().EW(new com.bytedance.sdk.openadsdk.seu.EW());
            } catch (Exception e) {
                ypP.EW("TTAD.PAGSdk", e.getMessage());
            }
            lc(initConfig);
            lc(context, initConfig);
            bj9.c(context, null);
            bj9.b(2);
            bj9.e(initConfig.isSupportMultiProcess());
            bj9.d(com.bytedance.sdk.openadsdk.PS.lc.EW().NP().oA());
            if (Build.VERSION.SDK_INT < 23) {
                l02.b(context);
            }
        }
    }

    public static boolean onlyVerityPlayable(String str, int i, String str2, String str3, String str4) {
        if (KW.EW() != null) {
            return KW.EW().EW(str, i, str2, str3, str4);
        }
        return false;
    }

    public static void preload(Context context, List<PAGMPreloadRequestInfo> list, int i, int i2) {
        com.bytedance.sdk.openadsdk.mediation.EW.EW(context, list, i, i2);
    }

    public static void setAabPackageName(String str) {
        if (!TextUtils.isEmpty(str)) {
            du.EW(str);
            com.bytedance.adsdk.ugeno.oIF.Zd.EW(str);
        }
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && com.bytedance.sdk.openadsdk.core.PS.Zd().UtC() && isInitSuccess()) {
            com.bytedance.sdk.openadsdk.Wd.lc.EW().EW(jSONObject);
        }
    }

    private static void setSdkDisable(boolean z) {
        oA.EW(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(final Context context, final InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        lc = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.core.PS.NP(context);
        if (pAGInitCallback != null) {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                if (!list.contains(pAGInitCallback)) {
                    list.add(pAGInitCallback);
                    if (Wd.Zd() == 3) {
                        return;
                    }
                }
            }
        }
        if (oA.EW()) {
            NP(-1, "DisableSDK is called, interrupt initialization");
        } else if (isInitSuccess()) {
            bTk();
        } else {
            Wd.EW(3);
            if (context == null) {
                NP(4000, "Context is null, please check. ");
                return;
            }
            if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
                context = applicationContext;
            }
            if (initConfig == null) {
                NP(4000, "PAGConfig is null, please check.");
                return;
            }
            Zd(context, initConfig);
            ApmHelper.initApm(context, initConfig);
            try {
                com.bytedance.sdk.openadsdk.core.seu.EW(new com.bytedance.sdk.openadsdk.core.dms() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.4
                    @Override // com.bytedance.sdk.openadsdk.core.dms
                    public void fail(int i, String str) {
                        PAGSdk.NP(i, str);
                    }

                    public void success() {
                        PAGSdk.bTk();
                    }
                });
                try {
                    du.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), "tt_ad_logo_txt");
                    if (du.Zd(context, "tt_ad_logo") == 0) {
                        EW(initConfig, pAGInitCallback);
                    } else if (isInitSuccess()) {
                        if (pAGInitCallback != null) {
                            bTk();
                        }
                    } else {
                        final com.bytedance.sdk.openadsdk.oA.EW ew = new com.bytedance.sdk.openadsdk.oA.EW();
                        SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.5
                            @Override // com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
                            public IADTypeLoaderFactory createADTypeLoaderFactory(String str, boolean z) {
                                try {
                                    if (com.bytedance.sdk.openadsdk.core.dZO.EW.EW(context) && z && PAGSdk.EW && com.bytedance.sdk.openadsdk.mediation.EW.EW(str)) {
                                        if (PAGSdk.NP == null) {
                                            EW unused = PAGSdk.NP = new EW();
                                        }
                                        return PAGSdk.NP;
                                    }
                                    return ew;
                                } catch (Throwable unused2) {
                                    boolean unused3 = PAGSdk.EW = false;
                                    return ew;
                                }
                            }
                        });
                        if (!initConfig.isSupportMultiProcess()) {
                            NP(context, initConfig);
                            return;
                        }
                        com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW().EW(new com.bytedance.sdk.openadsdk.multipro.aidl.NP() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6
                            @Override // com.bytedance.sdk.openadsdk.multipro.aidl.NP
                            public void onServiceConnected() {
                                Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                        PAGSdk.NP(context, initConfig);
                                    }
                                });
                            }
                        });
                        com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW().lc();
                    }
                } catch (Throwable unused) {
                    EW(initConfig, pAGInitCallback);
                }
            } catch (Throwable unused2) {
                NP(4000, "Internal Error, setting exception. ");
            }
        }
    }

    private static void Zd(Context context, InitConfig initConfig) {
        if (!TextUtils.isEmpty(initConfig.getPackageName())) {
            du.EW(initConfig.getPackageName());
            com.bytedance.adsdk.ugeno.oIF.Zd.EW(initConfig.getPackageName());
        } else {
            du.EW((String) null);
            com.bytedance.adsdk.ugeno.oIF.Zd.EW((String) null);
        }
        com.bytedance.sdk.openadsdk.core.PS.NP(context);
        if (initConfig.isSupportMultiProcess()) {
            com.bytedance.sdk.openadsdk.multipro.NP.EW();
        } else {
            com.bytedance.sdk.openadsdk.multipro.NP.NP();
        }
        com.bytedance.sdk.openadsdk.core.seu.ypP.EW();
        com.bytedance.sdk.openadsdk.core.ypP.NP.EW(context);
        com.bytedance.sdk.openadsdk.core.dZO.EW.EW();
    }

    private static void lc(Context context, InitConfig initConfig) {
        Wd.EW = true;
        KW.EW().EW(initConfig.getAppId()).NP(initConfig.getCoppa()).lc(initConfig.getGdpr()).Zd(initConfig.getCcpa()).bTk(initConfig.getAppIconId()).EW(initConfig.getTitleBarTheme());
        com.bytedance.sdk.openadsdk.core.seu.rHn();
        if (initConfig instanceof PAGConfig) {
            KW.EW().oA(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        try {
            if (NP(initConfig)) {
                KW.EW().EW();
                com.bytedance.sdk.openadsdk.utils.Jjt.EW();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.utils.oIF.EW();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bTk() {
        Wd.EW(1);
        try {
            if (EW) {
                com.bytedance.sdk.openadsdk.mediation.seu.NP.Zd();
            }
        } catch (Throwable unused) {
        }
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                Iterator<PAGInitCallback> it2 = list.iterator();
                while (it2.hasNext()) {
                    PAGInitCallback next = it2.next();
                    if (next != null) {
                        it2.remove();
                        next.success();
                    }
                }
            }
            com.bytedance.sdk.openadsdk.Mw.lc.NP(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.11
                @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                    com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                    ew.NP("init");
                    return ew;
                }
            });
        } catch (Throwable th) {
            ypP.NP(th.getMessage());
        }
    }

    public static void getBiddingToken(final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (oA.EW()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            MP.oA(new dZO("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.14
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
                }
            });
        }
    }

    public static void getBiddingToken(final String str, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (oA.EW()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            MP.oA(new dZO("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.15
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
                }
            });
        }
    }

    private static void EW(InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Wd.EW(2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                NP(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
            } else {
                NP(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
            }
        }
    }

    public static String getBiddingToken(String str) {
        if (oA.EW()) {
            return null;
        }
        return (com.bytedance.sdk.openadsdk.core.PS.EW() == null || KW.EW() == null) ? "" : KW.EW().lc(str);
    }

    private static void EW(final Context context, final boolean z, final InitConfig initConfig, final long j, final long j2) {
        com.bytedance.sdk.openadsdk.Wd.lc.EW();
        com.bytedance.sdk.openadsdk.Wd.lc.EW("pangle_sdk_init", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.10
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean lc2 = com.bytedance.sdk.openadsdk.core.seu.NP().lc();
                    jSONObject.put(IntentUtil.DURATION, j);
                    jSONObject.put("sdk_init_time", j2);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                    jSONObject.put("is_debug", PAGSdk.NP(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", lc2);
                    jSONObject.put("minSdkVersion", WDI.YB(context));
                    jSONObject.put("targetSdkVersion", WDI.AJB(context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z);
                    com.bytedance.sdk.openadsdk.core.seu.NP().NP(false);
                } catch (Exception e) {
                    ypP.EW("TTAD.PAGSdk", "run: ", e);
                }
                return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("pangle_sdk_init").NP(jSONObject.toString());
            }
        });
    }

    public static String getBiddingToken(Context context) {
        if (oA.EW()) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.PS.NP(context);
        return getBiddingToken();
    }

    public static String getBiddingToken() {
        if (oA.EW()) {
            return null;
        }
        return (com.bytedance.sdk.openadsdk.core.PS.EW() == null || KW.EW() == null) ? "" : KW.EW().oA();
    }

    private static void lc(InitConfig initConfig) {
        if (!TextUtils.isEmpty(initConfig.getData())) {
            com.bytedance.sdk.openadsdk.core.seu.NP().lc(initConfig.getData());
        }
        com.bytedance.sdk.openadsdk.core.seu.NP().lc(NP(initConfig));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oA() {
        Object systemService;
        boolean isRequestPinShortcutSupported;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Context EW2 = com.bytedance.sdk.openadsdk.core.PS.EW();
                if (EW2 != null) {
                    systemService = EW2.getSystemService(hk5.a());
                    ShortcutManager a = jk5.a(systemService);
                    if (a != null) {
                        com.bytedance.sdk.openadsdk.core.seu NP2 = com.bytedance.sdk.openadsdk.core.seu.NP();
                        isRequestPinShortcutSupported = a.isRequestPinShortcutSupported();
                        NP2.EW(isRequestPinShortcutSupported);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(Context context, InitConfig initConfig) {
        long elapsedRealtime;
        try {
        } catch (Throwable th) {
            th.getMessage();
            ypP.EW("TTAD.PAGSdk", th.getMessage());
            NP(4000, th.getMessage());
            elapsedRealtime = SystemClock.elapsedRealtime() - lc;
        }
        if (isInitSuccess()) {
            bTk();
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.dZO.EW.EW(context)) {
            com.bytedance.sdk.openadsdk.mediation.EW.EW(context, initConfig);
        }
        oA(context, initConfig);
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - lc;
        bTk();
        bTk(context, initConfig);
        elapsedRealtime = elapsedRealtime2;
        EW(context, isInitSuccess(), initConfig, SystemClock.elapsedRealtime() - lc, elapsedRealtime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean NP(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(int i, String str) {
        Wd.EW(2);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                Iterator<PAGInitCallback> it2 = list.iterator();
                while (it2.hasNext()) {
                    PAGInitCallback next = it2.next();
                    if (next != null) {
                        it2.remove();
                        next.fail(i, str);
                    }
                }
                com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.12
                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                        ew.NP("init");
                        return ew;
                    }
                });
            }
        } catch (Throwable th) {
            ypP.NP(th.getMessage());
        }
    }
}
