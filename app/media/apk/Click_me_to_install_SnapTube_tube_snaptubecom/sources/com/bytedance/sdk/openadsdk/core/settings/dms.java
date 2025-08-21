package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Zd.EW.Mw;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.settings.TTSdkSettings;
import com.bytedance.sdk.openadsdk.core.settings.YB;
import com.bytedance.sdk.openadsdk.core.settings.oA;
import com.bytedance.sdk.openadsdk.core.settings.ypP;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.vungle.ads.internal.model.Cookie;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.uz1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dms implements YB.EW, bTk {
    private final AJB Jjt;
    private oA.NP<JSONObject> KW;
    private final oA.NP<Set<String>> MsH;
    private final AtomicBoolean Mw;
    private volatile boolean PS;
    private final Set<String> PVN;
    private boolean UtC;
    private final com.bytedance.sdk.openadsdk.core.settings.EW Wd;
    private final oA.NP<Map<String, Integer>> XiW;
    private Set<String> YB;
    oA.NP<boolean[]> bTk;
    final oA.NP<ConcurrentHashMap<String, Integer>> dZO;
    private int du;
    private final BroadcastReceiver fH;
    private int fg;
    private boolean phC;
    private final Runnable rkJ;
    oA.NP<Mw> seu;
    public static final String EW = uz1.a("_", new CharSequence[]{"bus_con_collect", WDI.phC()});
    public static final String NP = uz1.a("_", new CharSequence[]{"bus_con", WDI.phC(), WDI.fg(), PubnativeInsightCrashModel.ERROR_TIMEOUT});
    public static final String lc = uz1.a("_", new CharSequence[]{"bus_con", WDI.phC(), WDI.fg(), "alpha"});
    private static final String AJB = WDI.Wd();
    private static final com.bytedance.sdk.component.dZO.dZO ypP = new com.bytedance.sdk.component.dZO.dZO("TemplateReInitTask") { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.1
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.adexpress.EW.NP.oA.NP().seu();
            com.bytedance.sdk.component.adexpress.EW.NP.oA.NP().NP(false);
            com.bytedance.sdk.component.adexpress.EW.NP.NP.NP();
            com.bytedance.sdk.component.adexpress.EW.NP.oA.NP().lc();
        }
    };
    public static String Zd = "";
    public static String oA = Cookie.IABTCF_TC_STRING;
    private static boolean dms = false;
    private static final ConcurrentLinkedQueue<ypP.EW> Ps = new ConcurrentLinkedQueue<>();
    private static final dZO rHn = new dZO();
    static final ConcurrentHashMap<String, Integer> oIF = new ConcurrentHashMap<>();

    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.dms$11  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass11 extends BroadcastReceiver {
        private final Runnable NP = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.11.1
            @Override // java.lang.Runnable
            public void run() {
                MP.NP(new com.bytedance.sdk.component.dZO.dZO("LoadLocalData") { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.11.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            dms.this.NP();
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        };

        public AnonymousClass11() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            if (intent == null) {
                return;
            }
            MP.NP(new com.bytedance.sdk.component.dZO.dZO("setting_receiver") { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.11.2
                @Override // java.lang.Runnable
                public void run() {
                    String action = intent.getAction();
                    if ("_tryFetRemoDat".equals(action)) {
                        dms.this.EW(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                    } else if ("_dataChanged".equals(action)) {
                        com.bytedance.sdk.component.utils.oIF.EW().removeCallbacks(AnonymousClass11.this.NP);
                        com.bytedance.sdk.component.utils.oIF.EW().postDelayed(AnonymousClass11.this.NP, 10000L);
                    }
                }
            });
        }
    }

    /* loaded from: classes.dex */
    public static final class EW {
        static final dms EW = new dms();
    }

    public static boolean HYR() {
        return dms;
    }

    public static void Ig() {
        Context EW2;
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc() && (EW2 = PS.EW()) != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(EW2.getPackageName());
                intent.setAction("_dataChanged");
                EW2.sendBroadcast(intent);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.SdkSettings", "", th);
            }
        }
    }

    private Set<String> QXx() {
        return (Set) this.Jjt.EW("perf_con_applog_send", this.PVN, this.MsH);
    }

    public static bTk YeO() {
        if (PS.EW() == null) {
            IllegalStateException illegalStateException = new IllegalStateException("context is null");
            Log.e("Pangle", "context is null", illegalStateException);
            ApmHelper.reportCustomError("context is null", "context is null", illegalStateException);
            return rHn;
        }
        return EW.EW;
    }

    @Nullable
    private static SharedPreferences Zd(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Exception unused) {
            return null;
        }
    }

    private long eg() {
        return this.Jjt.EW("last_req_time", 0L);
    }

    private static int lc(boolean z) {
        return z ? 20 : 5;
    }

    private String xQO() {
        return this.Jjt.EW("force_language", "");
    }

    private int xS() {
        return this.Jjt.EW("coppa", -99);
    }

    private long yf() {
        long EW2 = this.Jjt.EW("req_inter_min", TTAdConstant.AD_MAX_EVENT_TIME);
        if (EW2 < 0 || EW2 > SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
            return TTAdConstant.AD_MAX_EVENT_TIME;
        }
        return EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String AJB() {
        return this.Jjt.EW("ab_test_version", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean AVU() {
        if (!com.bytedance.sdk.component.adexpress.Zd.NP.EW(PS.EW())) {
            return false;
        }
        return this.Jjt.EW("support_rtl", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String DF() {
        return this.Jjt.EW("app_log_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int Do() {
        return this.Jjt.EW(NP, 10000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int Dz() {
        int EW2 = this.Jjt.EW("bus_con_token_thread_count", 4);
        if (EW2 <= 0 || EW2 > 30) {
            return 4;
        }
        return EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int FEW() {
        int EW2 = this.Jjt.EW("perf_con_webview_cache_count_v3", 0);
        if (EW2 < 0) {
            return 0;
        }
        return EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean Fs() {
        if (this.Jjt.EW("perf_con_use_new_thread_pool", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean Gx() {
        if (this.Jjt.EW("perf_con_adlog_turn_off_retry_stats", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String JWZ() {
        return this.Jjt.EW("bus_con_check_clz", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int Jd() {
        int EW2 = this.Jjt.EW("perf_con_webview_preload_cache", 0);
        if (EW2 < 0) {
            return 0;
        }
        if (EW2 > 5) {
            return 5;
        }
        int eZ = eZ();
        if (EW2 > eZ) {
            return eZ;
        }
        return EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int Jjt() {
        QXx();
        return this.du;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int KW(String str) {
        Integer num;
        Map map = (Map) this.Jjt.EW("perf_con_applog_rate", null, this.XiW);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String MP() {
        return this.Wd.EW("apm_url", "pangolin16.sgsnssdk.com");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean[] Me() {
        boolean[] zArr = (boolean[]) this.Jjt.EW("perf_con_new_applog_switch", null, this.bTk);
        return (zArr == null || zArr.length < 2) ? new boolean[]{false, true} : zArr;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public void MsH() {
        String xQO = xQO();
        if (TextUtils.isEmpty(xQO)) {
            return;
        }
        if (xQO.equals("zh-Hant")) {
            com.bytedance.sdk.component.utils.seu.EW(PS.EW(), "zh", "tw");
        } else {
            com.bytedance.sdk.component.utils.seu.EW(PS.EW(), xQO, null);
        }
        try {
            TTAdDislikeToast.onResourceUpdated();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.SdkSettings", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean Mw() {
        return this.Jjt.EW("allow_blind_mode_request_ad", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public JSONObject OfG() {
        return (JSONObject) this.Jjt.EW("video_cache_config", null, oA.EW);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean PS() {
        return this.Jjt.EW("support_gzip", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int PVN() {
        int EW2 = this.Jjt.EW("fetch_tpl_second", 0);
        if (EW2 <= 0) {
            return 0;
        }
        return EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean Pfm() {
        if (this.Jjt.EW("bus_con_video_keep_screen_on", 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int Prr() {
        int EW2 = this.Jjt.EW("bus_con_auto_click_delay", AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
        if (EW2 <= 0) {
            return AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;
        }
        return EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public long Ps() {
        return this.Jjt.EW(IntentUtil.DURATION, 10000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean QK() {
        if (this.Jjt.EW("perf_con_apm_native", Integer.MAX_VALUE) == 1) {
            return true;
        }
        return false;
    }

    public void Qz() {
        if (!YB.EW()) {
            return;
        }
        Wd.NP().removeCallbacks(this.rkJ);
        Wd.NP().postDelayed(this.rkJ, yf());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean TTc() {
        if (this.Jjt.EW("bus_con_rewardedfull_link", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public Set<String> TgP() {
        return (Set) this.Jjt.EW("perf_con_drop2rt_skip_label_list", Collections.emptySet(), oA.NP);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String Uo() {
        return this.Jjt.EW("dc", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean UtC() {
        return this.Jjt.EW("ad_revenue_enable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int VS() {
        return this.Jjt.EW("perf_con_drawable_code", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int WDI() {
        return this.Jjt.EW("ivrv_downward", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int Wd() {
        QXx();
        return this.fg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int Ws() {
        return this.Jjt.EW("perf_con_close_button_delay_check_time", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean XDO() {
        return this.PS;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean XN() {
        return this.Jjt.EW("bus_con_adshow_check_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public long XS() {
        return this.Jjt.EW("perf_con_adlog_expire_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int XiW() {
        int EW2 = this.Jjt.EW("fetch_tpl_timeout_ctrl", AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS);
        return EW2 <= 0 ? AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS : EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean Xlf() {
        return this.Jjt.EW(EW, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int YB() {
        return this.Jjt.EW("load_callback_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public JSONObject YG() {
        return (JSONObject) this.Jjt.EW("perf_con_thread_pool_config", new JSONObject(), this.KW);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean Yx() {
        return this.Jjt.EW("bus_con_dislike_report_raw", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean ZdT() {
        if (this.Jjt.EW("perf_con_is_new_net_thread", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean Zw() {
        if (this.Jjt.EW("read_video_from_cache", 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public float aKF() {
        return this.Jjt.EW(lc, 1.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public long bTk() {
        return this.Jjt.EW("data_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public long chG() {
        long EW2 = this.Jjt.EW("bus_con_tnc_interval", TTAdConstant.AD_MAX_EVENT_TIME);
        if (EW2 < 10000) {
            return 10000L;
        }
        return EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean dZO() {
        return this.Jjt.EW("if_both_open", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public Set<String> dms() {
        return QXx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int ds() {
        return this.Jjt.EW("bus_con_behavior_count", 300);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int du() {
        return this.Jjt.EW("loadedCallbackOpportunity", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int eUA() {
        return this.Jjt.EW("blank_detect_rate", 30);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int eZ() {
        int EW2 = this.Jjt.EW("perf_con_webview_cache_count", 0);
        if (EW2 < 0) {
            return 0;
        }
        return EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public oIF fH() {
        return (oIF) this.Jjt.EW("insert_js_config", oIF.EW, new oA.NP<oIF>() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.9
            @Override // com.bytedance.sdk.openadsdk.core.settings.oA.NP
            /* renamed from: EW */
            public oIF NP(String str) {
                return new oIF(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String fYV() {
        return this.Jjt.EW("dual_event_url", (String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String fg() {
        return this.Jjt.EW("ab_test_param", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int gJT() {
        return this.Jjt.EW("perf_con_thread_stack_size", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String jio() {
        return this.Jjt.EW("dyn_draw_engine_url", AJB);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int kso() {
        int EW2 = this.Jjt.EW("privacy_personalized_ad", Integer.MAX_VALUE);
        if (EW2 != Integer.MAX_VALUE) {
            return EW2;
        }
        int Mw = WDI.Mw();
        if (Mw == 1 || Mw == 2) {
            return 2;
        }
        if (Mw == 3) {
            return 1;
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean ktR() {
        if (this.Jjt.EW("bus_con_sec_type", Integer.MAX_VALUE) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int ltG() {
        int EW2 = this.Jjt.EW("perf_con_webview_preload_cache_v3", 0);
        if (EW2 < 0) {
            return 0;
        }
        if (EW2 > 5) {
            return 5;
        }
        int FEW = FEW();
        if (EW2 > FEW) {
            return FEW;
        }
        return EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String nY() {
        return this.Jjt.EW("ads_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    @Nullable
    public JSONObject oA() {
        return (JSONObject) this.Jjt.EW("digest", null, oA.EW);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public void oIF() {
        this.Jjt.EW().EW("tt_sdk_settings").EW("ab_test_param").EW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String oKG() {
        return this.Jjt.EW("bus_con_express_host", "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean oKp() {
        if (this.Jjt.EW("privacy_debug_unlock", 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String[] ob() {
        Set<String> set;
        try {
            set = this.YB;
        } catch (Throwable unused) {
        }
        if (set == null || set.size() == 0) {
            JSONArray jSONArray = new JSONArray(this.Jjt.EW("gecko_hosts", (String) null));
            if (jSONArray.length() != 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.YB.add(jSONArray.getString(i));
                }
            }
            Set<String> EW2 = AJB.EW(this.YB);
            this.YB = EW2;
            if (EW2 != null) {
                if (EW2.size() == 0) {
                }
            }
            return null;
        }
        return (String[]) this.YB.toArray(new String[0]);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean phC() {
        return this.Jjt.EW("landingpage_new_style", -1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean pi() {
        int EW2 = this.Wd.EW("perf_con_apm", 100);
        if (EW2 == 0) {
            return false;
        }
        if (EW2 >= 0 && EW2 < 100 && EW2 <= ((int) (Math.random() * 100.0d))) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean qcH() {
        int EW2 = this.Jjt.EW("privacy_ad_enable", Integer.MAX_VALUE);
        if (EW2 == 1) {
            return true;
        }
        if (EW2 == 0) {
            return false;
        }
        int Mw = WDI.Mw();
        if (Mw == 1 || Mw == 2 || Mw == 3) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int rHn() {
        return this.Jjt.EW("max", 50);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String rkJ() {
        return this.Jjt.EW("playableLoadH5Url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public Mw sZ() {
        return (Mw) this.Jjt.EW("perf_con_track_url_strategy", Mw.EW, this.seu);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean seu() {
        return this.Jjt.EW("support_tnc", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int sq() {
        return this.Jjt.EW("bus_con_send_log_type", 1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public long tKy() {
        return this.Jjt.EW("bus_con_obj_ref_max_alive_t", 2147483647L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int uZU() {
        return this.Jjt.EW("vbtt", 5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int vWG() {
        return this.Jjt.EW("isGdprUser", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean vx() {
        if (this.Jjt.EW("global_rate", 1.0f) == 1.0f) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean xPu() {
        if (this.Jjt.EW("bus_con_url_check", 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String xW() {
        return this.Jjt.EW("policy_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean yh() {
        if (this.Jjt.EW("perf_con_adlog_turn_off_retry_ad", 0) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int ypP() {
        return this.Jjt.EW("splash_video_load_strategy", 0);
    }

    private dms() {
        this.YB = Collections.synchronizedSet(new HashSet());
        this.Wd = new com.bytedance.sdk.openadsdk.core.settings.EW();
        this.Jjt = new AJB(new ypP.EW() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.6
            @Override // com.bytedance.sdk.openadsdk.core.settings.ypP.EW
            public void EW() {
                ypP.EW[] ewArr;
                boolean unused = dms.dms = true;
                if (dms.Ps != null && dms.Ps.size() != 0 && (ewArr = (ypP.EW[]) dms.Ps.toArray()) != null) {
                    for (ypP.EW ew : ewArr) {
                        ew.EW();
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.ypP.EW
            public void NP() {
                if (dms.Ps != null && !dms.Ps.isEmpty()) {
                    Iterator it2 = dms.Ps.iterator();
                    while (it2.hasNext()) {
                        ((ypP.EW) it2.next()).NP();
                    }
                }
            }
        });
        this.Mw = new AtomicBoolean(false);
        this.PS = false;
        this.UtC = false;
        this.du = 5000;
        this.fg = 10;
        this.bTk = new oA.NP<boolean[]>() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.10
            @Override // com.bytedance.sdk.openadsdk.core.settings.oA.NP
            /* renamed from: EW */
            public boolean[] NP(String str) {
                boolean z;
                boolean z2;
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.optInt("adn", 0) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (jSONObject.optInt("mediation", 1) == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    return new boolean[]{z, z2};
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.NP(e.getMessage());
                    return null;
                }
            }
        };
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        this.fH = anonymousClass11;
        this.rkJ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.12
            @Override // java.lang.Runnable
            public void run() {
                dms.this.Zd(2);
                dms.this.Qz();
            }
        };
        this.dZO = new oA.NP<ConcurrentHashMap<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.13
            @Override // com.bytedance.sdk.openadsdk.core.settings.oA.NP
            /* renamed from: EW */
            public ConcurrentHashMap<String, Integer> NP(String str) {
                if (TextUtils.isEmpty(str)) {
                    return dms.oIF;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        int optInt = jSONObject.optInt(next, 100);
                        if (!TextUtils.isEmpty(next) && optInt >= 0 && optInt <= 100) {
                            concurrentHashMap.put(next, Integer.valueOf(optInt));
                        }
                    }
                } catch (JSONException e) {
                    Log.i("TTAD.SdkSettings", e.getMessage());
                }
                return concurrentHashMap;
            }
        };
        this.XiW = new oA.NP<Map<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.2
            @Override // com.bytedance.sdk.openadsdk.core.settings.oA.NP
            /* renamed from: EW */
            public Map<String, Integer> NP(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    HashMap hashMap = new HashMap(jSONObject.length());
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        if (!TextUtils.isEmpty(next)) {
                            int optInt = jSONObject.optInt(next, 100);
                            if (optInt >= 0 && optInt <= 100) {
                                hashMap.put(next, Integer.valueOf(optInt));
                            } else {
                                hashMap.put(next, 100);
                            }
                        }
                    }
                    return hashMap;
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.NP("get applog rate from sp failed:" + e.getMessage());
                    return null;
                }
            }
        };
        this.PVN = new HashSet();
        this.MsH = new oA.NP<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.3
            @Override // com.bytedance.sdk.openadsdk.core.settings.oA.NP
            /* renamed from: EW */
            public Set<String> NP(String str) {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int optInt = jSONObject.optInt("applog_count");
                        if (optInt >= 2 && optInt <= 100) {
                            dms.this.fg = optInt;
                        }
                        int optInt2 = jSONObject.optInt("applog_interval");
                        if (optInt2 >= 100 && optInt2 <= 30000) {
                            dms.this.du = optInt2;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("core_label_arr");
                        if (jSONArray != null) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                String string = jSONArray.getString(i);
                                if (!TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                }
                            }
                        }
                    } catch (JSONException e) {
                        Log.i("TTAD.SdkSettings", e.getMessage());
                    }
                }
                if (hashSet.size() == 0) {
                    return new HashSet(Arrays.asList("click", "show", "insight_log", "mrc_show"));
                }
                return hashSet;
            }
        };
        this.KW = new oA.NP<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.4
            @Override // com.bytedance.sdk.openadsdk.core.settings.oA.NP
            /* renamed from: EW */
            public JSONObject NP(String str) {
                JSONObject jSONObject;
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.EW("TTAD.SdkSettings", th.getMessage());
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    return new JSONObject();
                }
                return jSONObject;
            }
        };
        this.seu = new oA.NP<Mw>() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.5
            @Override // com.bytedance.sdk.openadsdk.core.settings.oA.NP
            /* renamed from: EW */
            public Mw NP(String str) {
                Mw mw = new Mw();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    mw.EW(jSONObject.optInt("enable_strategy", 0) == 1);
                    mw.EW(EW(jSONObject.optJSONObject("default")));
                    JSONObject optJSONObject = jSONObject.optJSONObject("adid_configs");
                    if (optJSONObject != null) {
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            mw.EW(next, EW(optJSONObject.getJSONObject(next)));
                        }
                    }
                } catch (Exception unused) {
                }
                return mw;
            }

            private Mw.EW EW(JSONObject jSONObject) {
                if (jSONObject != null) {
                    return new Mw.EW(jSONObject.optInt("retry_times", -1), jSONObject.optInt("time_interval", -1));
                }
                return null;
            }
        };
        try {
            Context EW2 = PS.EW();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("_dataChanged");
            if (Build.VERSION.SDK_INT >= 33) {
                EW2.registerReceiver(anonymousClass11, intentFilter, 4);
            } else {
                EW2.registerReceiver(anonymousClass11, intentFilter);
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.SdkSettings", "", e);
        }
    }

    public static String lc(Context context) {
        SharedPreferences Zd2;
        return (context == null || (Zd2 = Zd(context)) == null) ? "" : Zd2.getString(oA, "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int AJB(String str) {
        return PVN(str).YB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean Mw(String str) {
        return PVN(str).Ps == 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean PS(String str) {
        return str == null || DeviceUtils.dZO(PS.EW()) == 0 || PVN(str).dms == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    @NonNull
    public NP PVN(String str) {
        return lc.EW(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int Ps(String str) {
        return PVN(str).PVN;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public JSONObject UtC(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(this.Jjt.EW("core_settings", ""));
            try {
                jSONObject2.put("ad_slot_setting", PVN(str).ktR);
                return jSONObject2;
            } catch (JSONException e) {
                e = e;
                jSONObject = jSONObject2;
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.SdkSettings", "getCoreSettingJsonObj", e.getMessage());
                return jSONObject;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean XiW(String str) {
        return PS.Zd().PVN(str).Jjt == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int YB(String str) {
        return PVN(str).ypP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int Zd() {
        return this.Jjt.EW("max_tpl_cnts", 100);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean bTk(String str) {
        return PVN(str).oIF == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean dZO(String str) {
        return str == null || PVN(str).Wd == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int dms(String str) {
        return PVN(String.valueOf(str)).dZO;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int du(String str) {
        return PVN(str).fg;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean fH(String str) {
        return PVN(str).DF;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean fg(String str) {
        return PVN(str).phC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean oA(String str) {
        int i = PVN(str).oA;
        if (i != 1) {
            return i == 2 && Jjt.lc(PS.EW()) != 0;
        }
        return Jjt.Zd(PS.EW());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int oIF(String str) {
        return PVN(str).UtC;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int phC(String str) {
        return PVN(str).XiW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int rHn(String str) {
        return PVN(str).MsH;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int rkJ(String str) {
        return PVN(str).MP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int seu(String str) {
        if (str == null) {
            return 1500;
        }
        return PVN(str).Mw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean ypP(String str) {
        try {
            return PVN(str).rHn != null;
        } catch (Exception unused) {
            return false;
        }
    }

    private static void NP(int i, boolean z) {
        Context EW2 = PS.EW();
        if (EW2 != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(EW2.getPackageName());
                intent.setAction("_tryFetRemoDat");
                intent.putExtra("_force", z);
                intent.putExtra("_source", i);
                EW2.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public void EW() {
        File file;
        File dataDir;
        try {
            lc.EW();
            this.Jjt.lc();
            this.Wd.lc();
            Context EW2 = PS.EW();
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                dataDir = EW2.getDataDir();
                file = new File(dataDir, "shared_prefs");
            } else {
                file = new File(EW2.getDatabasePath("1").getParentFile().getParentFile(), "shared_prefs");
            }
            File file2 = new File(file, "tt_sdk_settings.xml");
            if (file2.exists() && file2.isFile()) {
                String replace = file2.getName().replace(".xml", "");
                if (i >= 24) {
                    EW2.deleteSharedPreferences(replace);
                    return;
                }
                EW2.getSharedPreferences(replace, 0).edit().clear().apply();
                com.bytedance.sdk.component.utils.bTk.lc(file2);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int Jjt(String str) {
        return PVN(str).AJB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean Wd(String str) {
        return dms(str) != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean Zd(String str) {
        return PVN(str).KW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean KW() {
        return this.Jjt.NP();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public void Zd(@TTSdkSettings.FETCH_REQUEST_SOURCE int i) {
        EW(i, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public String lc() {
        return this.Jjt.EW("aes_key", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean lc(String str) {
        return PVN(str).lc == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean MsH(@NonNull String str) {
        Set set = (Set) this.Jjt.EW("privacy_fields_allowed", Collections.emptySet(), oA.NP);
        if (set.isEmpty()) {
            int Mw = WDI.Mw();
            if (Mw != 1) {
                if (Mw != 2 && Mw != 3) {
                    return false;
                }
                if (!"mcc".equals(str) && !"mnc".equals(str)) {
                    return false;
                }
            }
            return true;
        }
        return set.contains(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int lc(int i) {
        return PVN(String.valueOf(i)).seu;
    }

    public static int NP(Context context) {
        SharedPreferences Zd2;
        if (context == null || (Zd2 = Zd(context)) == null) {
            return -2;
        }
        int i = Zd2.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE);
        int i2 = Zd2.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE);
        if (i == Integer.MIN_VALUE && i2 == Integer.MIN_VALUE) {
            return -2;
        }
        return Zd2.getInt(Cookie.IABTCF_GDPR_APPLIES, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    @WorkerThread
    public synchronized void NP() {
        SystemClock.elapsedRealtime();
        boolean z = !this.PS;
        this.Wd.EW(this.PS);
        this.Jjt.EW(this.PS);
        lc.EW(z);
        com.bytedance.sdk.openadsdk.core.seu.NP().Zd(xS());
        this.PS = true;
        SystemClock.elapsedRealtime();
        if (z) {
            Wd.NP().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.7
                @Override // java.lang.Runnable
                public void run() {
                    if (YB.EW()) {
                        dms.this.Zd(1);
                        dms.this.Qz();
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW().NP();
                }
            }, 1000L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public void EW(JSONObject jSONObject, oA.EW ew) {
        if (jSONObject == null || !jSONObject.has("dyn_draw_engine_url")) {
            return;
        }
        AJB ajb = this.Jjt;
        String str = AJB;
        String EW2 = ajb.EW("dyn_draw_engine_url", str);
        final String optString = jSONObject.optString("dyn_draw_engine_url", str);
        if (!TextUtils.isEmpty(EW2) && !TextUtils.isEmpty(optString) && !optString.equals(EW2)) {
            Wd.NP().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.dms.8
                @Override // java.lang.Runnable
                public void run() {
                    if (!TextUtils.equals(dms.this.Jjt.EW("dyn_draw_engine_url", dms.AJB), optString)) {
                        return;
                    }
                    com.bytedance.sdk.component.adexpress.EW.NP.oA.NP().lc();
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        ew.EW("dyn_draw_engine_url", optString);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public void NP(JSONObject jSONObject, oA.EW ew) {
        if (jSONObject.has("is_gdpr_user")) {
            int i = -1;
            int optInt = jSONObject.optInt("is_gdpr_user", -1);
            if (optInt == -1 || optInt == 1 || optInt == 0) {
                i = optInt;
            }
            ew.EW("isGdprUser", i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int EW(String str) {
        if (str == null) {
            return 0;
        }
        return PS.Zd().PVN(str).du;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int EW(String str, boolean z) {
        if (str == null) {
            return lc(z);
        }
        int i = PVN(str).rkJ;
        return i != -1 ? i : lc(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int NP(String str) {
        Integer num;
        Map map = (Map) this.Jjt.EW("perf_con_stats_rate", oIF, this.dZO);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int EW(int i) {
        return PVN(String.valueOf(i)).xW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public int NP(int i) {
        return PVN(String.valueOf(i)).NP;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public void EW(long j) {
        this.Jjt.EW().EW("last_req_time", j).EW();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public void EW(@TTSdkSettings.FETCH_REQUEST_SOURCE int i, boolean z) {
        if (!Wd.oA() && i != 1 && i != 2) {
            if (z) {
                this.phC = true;
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.seu.NP().Zd())) {
                return;
            }
            if (this.phC) {
                this.phC = false;
                if (!z) {
                    z = true;
                }
            }
            long eg = eg();
            long currentTimeMillis = System.currentTimeMillis();
            long yf = yf();
            long j = currentTimeMillis - eg;
            if (!z && j < yf) {
                com.bytedance.sdk.openadsdk.core.YB.EW.EW();
            } else if (!YB.EW()) {
                NP(i, z);
            } else if (this.Mw.compareAndSet(false, true)) {
                MP.NP((com.bytedance.sdk.component.dZO.dZO) new YB(this, this.Jjt, this.Wd));
                Wd.NP().removeCallbacks(this.rkJ);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.YB.EW
    public void EW(boolean z) {
        this.Mw.set(false);
        Qz();
        if (z) {
            Ig();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public void EW(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.fH, intentFilter, 4);
            } else {
                context.registerReceiver(this.fH, intentFilter);
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.SdkSettings", "", e);
        }
        if (XDO()) {
            Zd(1);
            Qz();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.bTk
    public boolean EW(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        if (cryptDataScene != PangleEncryptConstant.CryptDataScene.GET_ADS && cryptDataScene != PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN) {
            if (cryptDataScene == PangleEncryptConstant.CryptDataScene.APP_LOG) {
                return this.Jjt.EW("perf_con_crypt_V4_applog", false);
            }
            return this.Jjt.EW("perf_con_crypt_V4", false);
        }
        return this.Jjt.EW("perf_con_crypt_V4_get_ad", false);
    }

    public static void EW(ypP.EW ew) {
        ConcurrentLinkedQueue<ypP.EW> concurrentLinkedQueue = Ps;
        if (concurrentLinkedQueue.contains(ew)) {
            return;
        }
        concurrentLinkedQueue.add(ew);
    }
}
