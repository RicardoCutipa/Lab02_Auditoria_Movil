package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.core.settings.ypP;
import com.bytedance.sdk.openadsdk.utils.oA;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.ad.guardian.GuardianManager;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class DeviceUtils {
    private static int AJB = 0;
    public static String EW = "";
    private static int YB;
    private static int dZO;
    private static int dms;
    private static int seu;
    private static int ypP;
    private static volatile long NP = System.currentTimeMillis();
    private static volatile boolean lc = false;
    private static volatile boolean Zd = false;
    private static volatile boolean oA = false;
    private static volatile boolean bTk = true;
    private static long oIF = 0;
    private static AtomicBoolean Wd = new AtomicBoolean(false);

    /* loaded from: classes2.dex */
    public static class AudioInfoReceiver extends BroadcastReceiver {
        static final CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.ypP.oIF> EW = new CopyOnWriteArrayList<>();

        /* JADX INFO: Access modifiers changed from: private */
        public static void NP(Context context) {
            if (!DeviceUtils.Zd && context != null) {
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                    intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                    context.registerReceiver(new AudioInfoReceiver(), intentFilter);
                    boolean unused = DeviceUtils.Zd = true;
                } catch (Throwable unused2) {
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            try {
                if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction())) {
                    if (intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
                        int unused = DeviceUtils.AJB = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0);
                        Iterator<com.bytedance.sdk.openadsdk.ypP.oIF> it2 = EW.iterator();
                        while (it2.hasNext()) {
                            it2.next().EW(DeviceUtils.AJB);
                        }
                        if (DeviceUtils.seu != 0) {
                            int unused2 = DeviceUtils.YB = (int) ((DeviceUtils.AJB / DeviceUtils.seu) * 100.0d);
                        }
                    }
                } else if ("android.intent.action.HEADSET_PLUG".equals(intent.getAction())) {
                    int unused3 = DeviceUtils.ypP = intent.getIntExtra(RemoteConfigConstants$ResponseFieldKey.STATE, 0);
                }
            } catch (Exception unused4) {
            }
        }

        public static void EW(com.bytedance.sdk.openadsdk.ypP.oIF oif) {
            if (oif != null) {
                CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.ypP.oIF> copyOnWriteArrayList = EW;
                if (copyOnWriteArrayList.contains(oif)) {
                    return;
                }
                copyOnWriteArrayList.add(oif);
            }
        }

        public static void NP(com.bytedance.sdk.openadsdk.ypP.oIF oif) {
            if (oif == null) {
                return;
            }
            EW.remove(oif);
        }
    }

    /* loaded from: classes2.dex */
    public static class EW extends BroadcastReceiver {
        private EW() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void NP(Context context) {
            int i = Build.VERSION.SDK_INT;
            if (context != null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                intentFilter.addAction("huawei.intent.action.POWER_MODE_CHANGED_ACTION");
                if (i >= 33) {
                    context.registerReceiver(new EW(), intentFilter, 2);
                } else {
                    context.registerReceiver(new EW(), intentFilter);
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && context != null) {
                if ("android.os.action.POWER_SAVE_MODE_CHANGED".equals(intent.getAction())) {
                    DeviceUtils.du(context);
                } else if ("huawei.intent.action.POWER_MODE_CHANGED_ACTION".equals(intent.getAction())) {
                    int i = 0;
                    if (intent.getIntExtra(RemoteConfigConstants$ResponseFieldKey.STATE, 0) == 1) {
                        i = 1;
                    }
                    int unused = DeviceUtils.dms = i;
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class NP extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                boolean unused = DeviceUtils.bTk = true;
            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                boolean unused2 = DeviceUtils.bTk = false;
            } else if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                long unused3 = DeviceUtils.NP = System.currentTimeMillis();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class lc extends com.bytedance.sdk.component.dZO.dZO {
        public lc() {
            super("gaid_task");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v6, types: [com.bytedance.sdk.openadsdk.core.lc] */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v1, types: [int] */
        /* JADX WARN: Type inference failed for: r3v3 */
        @Override // java.lang.Runnable
        public void run() {
            ?? r3;
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(com.bytedance.sdk.openadsdk.core.PS.EW());
                if (advertisingIdInfo != null) {
                    boolean isLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                    DeviceUtils.NP(advertisingIdInfo, isLimitAdTrackingEnabled);
                    r3 = isLimitAdTrackingEnabled;
                } else {
                    r3 = -1;
                }
                if (r3 != -1) {
                    com.bytedance.sdk.openadsdk.core.lc.EW(com.bytedance.sdk.openadsdk.core.PS.EW()).EW("limit_ad_track", r3);
                }
            } catch (IOException e) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.DeviceUtils", "getLmtTask error : signaling connection to Google Play Services failed.", e);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.DeviceUtils", th.getMessage());
            }
        }
    }

    @JProtect
    public static void AJB() {
        MP.EW((com.bytedance.sdk.component.dZO.dZO) new lc());
        com.bytedance.sdk.openadsdk.core.settings.dms.EW(new ypP.EW() { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.1
            @Override // com.bytedance.sdk.openadsdk.core.settings.ypP.EW
            public void EW() {
                MP.EW((com.bytedance.sdk.component.dZO.dZO) new lc());
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.ypP.EW
            public void NP() {
                MP.EW((com.bytedance.sdk.component.dZO.dZO) new lc());
            }
        });
        Context EW2 = com.bytedance.sdk.openadsdk.core.PS.EW();
        if (EW2 != null) {
            com.bytedance.sdk.openadsdk.core.lc.EW(EW2).EW("cpu_count", oIF.EW());
            com.bytedance.sdk.openadsdk.core.lc.EW(EW2).EW("cpu_max_frequency", oIF.EW(oIF.EW()));
            com.bytedance.sdk.openadsdk.core.lc.EW(EW2).EW("cpu_min_frequency", oIF.NP(oIF.EW()));
            String seu2 = WDI.seu();
            if (seu2 != null) {
                com.bytedance.sdk.openadsdk.core.lc.EW(EW2).EW("total_memory", seu2);
            }
            com.bytedance.sdk.openadsdk.core.lc.EW(EW2).EW("total_internal_storage", WDI.AJB());
            com.bytedance.sdk.openadsdk.core.lc.EW(EW2).EW("free_internal_storage", com.bytedance.sdk.component.utils.dms.EW());
            com.bytedance.sdk.openadsdk.core.lc.EW(EW2).EW("total_sdcard_storage", WDI.YB());
            com.bytedance.sdk.openadsdk.core.lc.EW(EW2).EW("is_root", WDI.ypP() ? 1 : 0);
            if (TextUtils.isEmpty(seu(EW2))) {
                try {
                    Class.forName("com.unity3d.player.UnityPlayer");
                    EW = "unity";
                } catch (ClassNotFoundException unused) {
                    EW = "native";
                }
                com.bytedance.sdk.openadsdk.core.lc.EW(EW2).EW("framework_name", EW);
            }
            YB();
            UtC(EW2);
            dms = fg(EW2);
        }
    }

    private static int Jjt(Context context) {
        return ypP;
    }

    private static float Mw(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    private static int PS(Context context) {
        return dms;
    }

    private static void Ps(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        context.getContentResolver().registerContentObserver(Uri.parse("content://settings/system/POWER_SAVE_MODE_OPEN"), false, new ContentObserver(null) { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.3
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
                DeviceUtils.du(applicationContext);
            }
        });
    }

    private static void UtC(Context context) {
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            seu = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            AJB = streamVolume;
            YB = (int) ((streamVolume / seu) * 100.0d);
        } catch (Throwable unused) {
        }
    }

    public static void YB() {
        try {
            int ringerMode = ((AudioManager) com.bytedance.sdk.openadsdk.core.PS.EW().getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getRingerMode();
            if (ringerMode == 2) {
                dZO = 1;
            } else if (ringerMode == 1) {
                dZO = 2;
            } else {
                dZO = 0;
            }
        } catch (Throwable unused) {
        }
    }

    public static int bTk() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.bytedance.sdk.openadsdk.core.PS.EW().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        return accessibilityManager.isEnabled() ? 1 : 0;
    }

    public static int dZO(Context context) {
        return dZO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void du(Context context) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        MP.NP(new com.bytedance.sdk.component.dZO.dZO("DeviceUtils_get_low_power_mode") { // from class: com.bytedance.sdk.openadsdk.utils.DeviceUtils.2
            @Override // java.lang.Runnable
            public void run() {
                int unused = DeviceUtils.dms = DeviceUtils.fg(applicationContext);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int fg(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            String str = Build.MANUFACTURER;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("HUAWEI")) {
                if (!((PowerManager) context.getSystemService("power")).isPowerSaveMode()) {
                    return 0;
                }
                return 1;
            }
            return phC(context);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static JSONObject oA(Context context) {
        return EW(context, false);
    }

    public static int oIF(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? 1 : 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        if (android.provider.Settings.System.getInt(r4.getContentResolver(), "SmartModeStatus") == 4) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int phC(android.content.Context r4) {
        /*
            java.lang.String r0 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = "XIAOMI"
            boolean r1 = r0.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L33
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1c
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "POWER_SAVE_MODE_OPEN"
            int r4 = android.provider.Settings.System.getInt(r4, r0)     // Catch: java.lang.Throwable -> L33
            if (r4 != r2) goto L19
            goto L1a
        L19:
            r2 = 0
        L1a:
            r3 = r2
            goto L32
        L1c:
            java.lang.String r1 = "HUAWEI"
            boolean r0 = r0.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L32
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "SmartModeStatus"
            int r4 = android.provider.Settings.System.getInt(r4, r0)     // Catch: java.lang.Throwable -> L33
            r0 = 4
            if (r4 != r0) goto L19
            goto L1a
        L32:
            return r3
        L33:
            r4 = -1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.DeviceUtils.phC(android.content.Context):int");
    }

    public static int seu() {
        return seu;
    }

    private static int Wd(Context context) {
        int i;
        try {
            i = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } catch (Throwable unused) {
        }
        if (i == 32) {
            return 1;
        }
        return i == 16 ? 0 : -1;
    }

    public static int Zd(Context context) {
        if (lc(context)) {
            return 3;
        }
        return NP(context) ? 2 : 1;
    }

    public static int dZO() {
        return YB;
    }

    public static boolean lc(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static float oA() {
        int i = -1;
        try {
            Context EW2 = com.bytedance.sdk.openadsdk.core.PS.EW();
            if (EW2 != null) {
                i = Settings.System.getInt(EW2.getContentResolver(), "screen_brightness", -1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.DeviceUtils", th.getMessage());
        }
        if (i < 0) {
            return -1.0f;
        }
        return Math.round((i / 255.0f) * 10.0f) / 10.0f;
    }

    public static int oIF() {
        return AJB;
    }

    public static String seu(Context context) {
        if (TextUtils.isEmpty(EW)) {
            EW = com.bytedance.sdk.openadsdk.core.lc.EW(context).NP("framework_name", "");
        }
        return EW;
    }

    @JProtect
    public static boolean NP() {
        if (SystemClock.elapsedRealtime() - oIF >= 20000) {
            oIF = SystemClock.elapsedRealtime();
            try {
                PowerManager powerManager = (PowerManager) com.bytedance.sdk.openadsdk.core.PS.EW().getSystemService("power");
                if (powerManager != null) {
                    bTk = powerManager.isInteractive();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.DeviceUtils", th.getMessage());
            }
        }
        return bTk;
    }

    public static int bTk(Context context) {
        if (context == null) {
            return -1;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", -1);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.DeviceUtils", th.getMessage());
            return -1;
        }
    }

    public static int lc() {
        return com.bytedance.sdk.openadsdk.core.lc.EW(com.bytedance.sdk.openadsdk.core.PS.EW()).NP("limit_ad_track", -1);
    }

    public static String Zd() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return !TextUtils.isEmpty(languageTag) ? languageTag : "";
    }

    public static void EW(Context context) {
        if (lc) {
            return;
        }
        try {
            NP np = new NP();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            context.getApplicationContext().registerReceiver(np, intentFilter);
            lc = true;
        } catch (Throwable unused) {
        }
    }

    public static void YB(Context context) {
        Context applicationContext;
        if (oA || context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        try {
            if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
                EW.NP(applicationContext);
            } else {
                Ps(applicationContext);
            }
            oA = true;
        } catch (Throwable unused) {
        }
    }

    public static boolean NP(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void NP(JSONObject jSONObject) throws JSONException {
        jSONObject.put(GuardianManager.MODEL, Build.MODEL);
        if (com.bytedance.sdk.openadsdk.core.PS.Zd().MsH("gaid")) {
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.UtC.EW.NP.EW.EW().NP());
        }
    }

    public static long EW() {
        return NP;
    }

    private static void EW(JSONObject jSONObject) throws JSONException {
        NP(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(AdvertisingIdClient.Info info, boolean z) {
        if (z || !com.bytedance.sdk.openadsdk.core.PS.Zd().MsH("gaid")) {
            return;
        }
        String id = info.getId();
        String NP2 = com.bytedance.sdk.openadsdk.UtC.EW.NP.EW.EW().NP();
        if (!TextUtils.isEmpty(id)) {
            com.bytedance.sdk.openadsdk.UtC.EW.NP.EW.EW().EW(id);
            com.bytedance.sdk.openadsdk.core.AJB.lc.EW(id);
        }
        if (NP2.equals(id)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ypP.EW();
    }

    @JProtect
    public static JSONObject EW(Context context, boolean z) {
        String NP2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sys_adb_status", bTk(context));
            EW(jSONObject);
            jSONObject.put("type", Zd(context));
            jSONObject.put("os", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("conn_type", WDI.ypP(context));
            jSONObject.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.Zd.lc());
            jSONObject.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.Zd.NP());
            jSONObject.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.Zd.Zd());
            jSONObject.put("screen_width", jio.lc(context));
            jSONObject.put("screen_height", jio.Zd(context));
            jSONObject.put("sec_did", com.bytedance.sdk.openadsdk.core.AJB.lc.bTk());
            com.bytedance.sdk.openadsdk.core.settings.bTk Zd2 = com.bytedance.sdk.openadsdk.core.PS.Zd();
            if (Zd2.MsH("boot")) {
                jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
                jSONObject.put("power_on_time", String.valueOf(SystemClock.elapsedRealtime()));
            }
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.ypP.lc(context));
            jSONObject.put("rom_version", rkJ.EW());
            jSONObject.put("sys_compiling_time", com.bytedance.sdk.openadsdk.core.ypP.NP(context));
            jSONObject.put("timezone", WDI.UtC());
            jSONObject.put("language", com.bytedance.sdk.openadsdk.core.ypP.NP());
            jSONObject.put("carrier_name", PVN.EW());
            if (z) {
                NP2 = WDI.EW(context);
            } else {
                NP2 = WDI.NP(context);
            }
            jSONObject.put("total_mem", String.valueOf(Long.parseLong(NP2) * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID));
            jSONObject.put("locale_language", Zd());
            jSONObject.put("screen_bright", Math.ceil(oA() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !NP() ? 1 : 0);
            jSONObject.put("cpu_num", oIF.EW(context));
            jSONObject.put("cpu_max_freq", oIF.NP(context));
            jSONObject.put("cpu_min_freq", oIF.lc(context));
            oA.EW EW2 = oA.EW();
            jSONObject.put("battery_remaining_pct", (int) EW2.NP);
            jSONObject.put("is_charging", EW2.EW);
            jSONObject.put("total_space", String.valueOf(WDI.lc(context)));
            jSONObject.put("free_space_in", String.valueOf(WDI.Zd(context)));
            jSONObject.put("sdcard_size", String.valueOf(WDI.oA(context)));
            jSONObject.put("rooted", WDI.bTk(context));
            jSONObject.put("enable_assisted_clicking", bTk());
            jSONObject.put("force_language", com.bytedance.sdk.component.utils.du.EW(context, "tt_choose_language"));
            jSONObject.put("airplane", oIF(context));
            jSONObject.put("darkmode", Wd(context));
            jSONObject.put("headset", Jjt(context));
            jSONObject.put("ringmute", dZO(context));
            jSONObject.put("screenscale", Mw(context));
            jSONObject.put("volume", dZO());
            jSONObject.put("low_power_mode", PS(context));
            if (Zd2.MsH("mnc")) {
                jSONObject.put("mnc", PVN.lc());
            }
            if (Zd2.MsH("mcc")) {
                jSONObject.put("mcc", PVN.NP());
            }
            jSONObject.put("act", com.bytedance.sdk.openadsdk.core.act.EW.NP(context));
            jSONObject.put("act_event", com.bytedance.sdk.openadsdk.core.act.EW.EW());
            String lc2 = com.bytedance.sdk.openadsdk.core.AJB.lc.lc();
            com.bytedance.sdk.openadsdk.core.AJB.lc.Zd();
            if (!TextUtils.isEmpty(lc2)) {
                jSONObject.put("sof_chara", lc2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static void AJB(Context context) {
        AudioInfoReceiver.NP(context);
    }
}
