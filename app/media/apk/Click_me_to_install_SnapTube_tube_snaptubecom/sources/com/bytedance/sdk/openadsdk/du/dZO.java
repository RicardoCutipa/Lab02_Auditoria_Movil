package com.bytedance.sdk.openadsdk.du;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dZO {
    private Runnable AJB;
    private int AVU;
    private String BNu;
    private boolean Bp;
    private long DF;
    private Map<String, String> Do;
    private WeakReference<View> Dz;
    public final String EW;
    private ViewTreeObserver.OnGlobalLayoutListener Er;
    private int FEW;
    private lc Fs;
    private Context Gx;
    private int HYR;
    private int Ig;
    private String JWZ;
    private String Jd;
    private NP Jjt;
    private String Jr;
    private volatile boolean KO;
    private long KW;
    private String Kps;
    private long MP;
    private int Me;
    private int MsH;
    private boolean Mw;
    private int NG;
    public final String NP;
    private int OfG;
    private boolean PS;
    private long PVN;
    private float Pfm;
    private int Prr;
    private boolean Ps;
    private long QK;
    private boolean QPg;
    private boolean QXx;
    private int Qz;
    private String TTc;
    private float TgP;
    private long Uo;
    private boolean UtC;
    private volatile boolean VPP;
    private String VS;
    private long WDI;
    private Runnable Wd;
    private String Ws;
    private int XDO;
    private int XN;
    private int XS;
    private long XiW;
    private String Xlf;
    private Runnable YB;
    private String YG;
    private int YeO;
    private int Yx;
    public final String Zd;
    private JSONObject ZdT;
    private int Zw;
    private JSONObject aKF;
    private int av;
    private final String bTk;
    private boolean bfb;
    @Nullable
    private WebView chG;
    private final Handler dZO;
    private Runnable dms;
    private com.bytedance.sdk.openadsdk.du.EW ds;
    private Set<String> du;
    private int eUA;
    private int eZ;
    private String eg;
    private boolean fH;
    private int fYV;
    private String fg;
    private JSONObject gJT;
    private long jio;
    private int ke;
    private String kso;
    private int ktR;
    public final String lc;
    private boolean ltG;
    private boolean ly;
    private long nY;
    private boolean nv;
    public final String oA;
    private final String oIF;
    private bTk oKG;
    private boolean oKp;
    private boolean oO;
    private int ob;
    private String phC;
    private String pi;
    private String qcH;
    private boolean rHn;
    private String rkJ;
    private JSONObject sZ;
    private Runnable seu;
    private long sq;
    private float tKy;
    private List<JSONObject> uF;
    private String uZU;
    private long vWG;
    private boolean vn;
    private int vx;
    private String xPu;
    private int xQO;
    private int xS;
    private boolean xU;
    private long xW;
    private int yf;
    private EW yh;
    private final Handler ypP;
    private String zLM;

    /* loaded from: classes.dex */
    public enum EW {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    private dZO(Context context, WebView webView, lc lcVar, com.bytedance.sdk.openadsdk.du.EW ew, EW ew2) {
        this.bTk = "playable_stuck_check_ping";
        this.oIF = "playable_apply_media_permission_callback";
        this.dZO = new Handler(Looper.getMainLooper());
        this.ypP = new Handler(Looper.getMainLooper());
        this.Mw = true;
        this.PS = true;
        this.UtC = true;
        this.EW = "PL_sdk_playable_global_viewable";
        this.NP = "PL_sdk_page_screen_blank";
        this.lc = "PL_sdk_playable_destroy_analyze_summary";
        this.Zd = "PL_sdk_playable_hardware_dialog_cancel";
        this.oA = "PL_sdk_playable_hardware_dialog_setting";
        this.du = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.fg = null;
        this.phC = "embeded_ad";
        this.Ps = true;
        this.rHn = true;
        this.fH = false;
        this.rkJ = "";
        this.XiW = 10L;
        this.PVN = 10L;
        this.MsH = 700;
        this.KW = 0L;
        this.nY = 0L;
        this.DF = -1L;
        this.MP = -1L;
        this.xW = -1L;
        this.WDI = -1L;
        this.jio = -1L;
        this.Uo = -1L;
        this.vWG = -1L;
        this.uZU = "";
        this.qcH = "";
        this.kso = "";
        this.pi = "";
        this.ktR = 0;
        this.Yx = 0;
        this.oKp = false;
        this.XDO = 0;
        this.vx = -1;
        this.Zw = 0;
        this.eZ = 0;
        this.FEW = 0;
        this.Jd = null;
        this.ltG = false;
        this.ob = 0;
        this.eUA = 0;
        this.OfG = 0;
        this.AVU = 0;
        this.sq = 0L;
        this.QK = 0L;
        this.XN = -2;
        this.XS = 0;
        this.fYV = 0;
        this.Prr = 0;
        this.sZ = new JSONObject();
        this.Do = new HashMap();
        this.aKF = new JSONObject();
        this.Ws = "";
        this.Pfm = 0.0f;
        this.TgP = 0.0f;
        this.bfb = false;
        this.Bp = false;
        this.oO = false;
        this.uF = new ArrayList();
        this.QPg = true;
        this.VPP = true;
        this.KO = true;
        this.Er = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.du.dZO.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) dZO.this.Dz.get();
                    if (view != null) {
                        dZO.this.NP(view);
                    }
                } catch (Throwable th) {
                    oIF.EW("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.NG = -1;
        this.XN = 0;
        this.yh = ew2;
        this.chG = webView;
        seu.EW(webView);
        EW(webView);
        EW(context, lcVar, ew);
    }

    public static /* synthetic */ int dms(dZO dzo) {
        int i = dzo.Yx;
        dzo.Yx = i + 1;
        return i;
    }

    private void kso() {
        Runnable runnable;
        Runnable runnable2;
        this.Jjt.EW(System.currentTimeMillis());
        Handler handler = this.ypP;
        if (handler != null) {
            int i = this.XN;
            if (i == 0 && (runnable2 = this.dms) != null) {
                handler.post(runnable2);
            } else if ((i == 1 || i == 2) && (runnable = this.Wd) != null) {
                handler.post(runnable);
            }
            this.Jjt.EW(500);
        }
    }

    private void qcH() {
        String str;
        if (this.aKF == null || (str = this.TTc) == null || str.contains("/cid_")) {
            return;
        }
        String optString = this.aKF.optString(BidResponsedEx.KEY_CID);
        if (!TextUtils.isEmpty(optString)) {
            String host = Uri.parse(this.TTc).getHost();
            if (TextUtils.isEmpty(host)) {
                this.TTc += "/cid_" + optString;
                return;
            }
            this.TTc = this.TTc.replace(host, host + "/cid_" + optString);
        }
    }

    private void uZU() {
        this.Jjt = new NP(this, this.MsH);
        this.seu = new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.dZO.5
            @Override // java.lang.Runnable
            public void run() {
                if (dZO.this.Ps) {
                    dZO.this.Ps = false;
                    dZO.this.dZO.removeCallbacks(dZO.this.AJB);
                    dZO.this.EW(2, "ContainerLoadTimeOut");
                }
            }
        };
        this.AJB = new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.dZO.6
            @Override // java.lang.Runnable
            public void run() {
                if (dZO.this.Ps) {
                    dZO.this.Ps = false;
                    dZO.this.VPP = false;
                    dZO.this.dZO.removeCallbacks(dZO.this.seu);
                    dZO.this.EW(3, "JSSDKLoadTimeOut");
                }
            }
        };
        this.dms = new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.dZO.7
            @Override // java.lang.Runnable
            public void run() {
                if (dZO.this.chG != null) {
                    dZO.this.chG.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.du.dZO.7.1
                        @Override // android.webkit.ValueCallback
                        /* renamed from: EW */
                        public void onReceiveValue(String str) {
                            if (dZO.this.Jjt != null) {
                                dZO.this.Jjt.EW(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (dZO.this.ypP != null) {
                    dZO.this.ypP.postDelayed(this, 500L);
                }
            }
        };
        this.Wd = new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.dZO.8
            @Override // java.lang.Runnable
            public void run() {
                dZO.this.EW("playable_stuck_check_ping", new JSONObject());
                if (dZO.this.ypP != null) {
                    dZO.this.ypP.postDelayed(this, 500L);
                }
            }
        };
        this.YB = new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.dZO.9
            @Override // java.lang.Runnable
            public void run() {
                if (dZO.this.QK > 0) {
                    if (dZO.this.QK - dZO.this.sq <= dZO.this.MsH) {
                        dZO.this.DF();
                        dZO.this.sq = 0L;
                        dZO.this.QK = 0L;
                        return;
                    }
                    dZO.this.NP(1, "Clicking on the hot zone causes the program to freeze.");
                    return;
                }
                dZO.this.NP(1, "Clicking on the hot zone causes the program to freeze.");
            }
        };
    }

    public static /* synthetic */ int ypP(dZO dzo) {
        int i = dzo.ktR;
        dzo.ktR = i + 1;
        return i;
    }

    public void DF() {
        if (!this.rHn) {
            return;
        }
        this.Uo = System.currentTimeMillis();
        if (this.yh == EW.FEED_AWEME) {
            if (this.nv && this.XS == 3) {
                NP np = this.Jjt;
                if (np != null && np.NP()) {
                    kso();
                } else if (this.Jjt == null) {
                    this.Jjt = new NP(this, this.MsH);
                    kso();
                }
            }
        } else if (this.nv && this.XS == 2) {
            NP np2 = this.Jjt;
            if (np2 != null && np2.NP()) {
                kso();
            } else if (this.Jjt == null) {
                this.Jjt = new NP(this, this.MsH);
                kso();
            }
        }
    }

    public JSONObject Jjt() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.yh.ordinal());
            jSONObject.put("safe_area_top_height", this.Pfm);
            jSONObject.put("safe_area_bottom_height", this.TgP);
            jSONObject.put("playable_enter_from", this.eZ);
            jSONObject.put("playable_retry_count", this.Zw);
            jSONObject.put("playable_card_session", this.uZU);
            jSONObject.put("playable_video_session", this.qcH);
            jSONObject.put("playable_network_type", Mw());
            jSONObject.put("aweme_id", this.pi);
            return jSONObject;
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    public void KW() {
        int i;
        int i2 = this.XN;
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            if (this.VPP) {
                this.dZO.postDelayed(this.seu, this.XiW * 1000);
            }
            if ((this.KO && ypP(this.TTc)) || (i = this.XN) == 1 || i == 2) {
                this.dZO.postDelayed(this.AJB, this.PVN * 1000);
            }
        }
    }

    public void MP() {
        try {
            NP np = this.Jjt;
            if (np != null) {
                np.EW();
            }
            Handler handler = this.ypP;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public void MsH() {
        NP np;
        this.QK = System.currentTimeMillis();
        int i = this.XN;
        if ((i == 1 || i == 2) && (np = this.Jjt) != null) {
            np.EW(System.currentTimeMillis());
        }
    }

    public String Mw() {
        com.bytedance.sdk.openadsdk.du.EW ew;
        if (TextUtils.isEmpty(this.kso) && (ew = this.ds) != null) {
            this.kso = ew.EW().toString();
        }
        return this.kso;
    }

    public com.bytedance.sdk.openadsdk.du.EW PS() {
        return this.ds;
    }

    public void PVN() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.jio > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.jio);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            }
            if (this.xW > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.xW);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            }
            lc("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void Ps() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.jio > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.jio);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0L);
            }
            if (this.xW > 0) {
                long currentTimeMillis = System.currentTimeMillis() - this.xW;
                this.vWG = currentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", currentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            }
            lc("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public String Uo() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    public JSONObject UtC() {
        if (this.sZ.isNull("width")) {
            View view = this.Dz.get();
            if (view == null) {
                return this.sZ;
            }
            NP(view);
        }
        return this.sZ;
    }

    public void WDI() {
        if (this.oO) {
            return;
        }
        this.oO = true;
        this.nY = 0L;
        this.PS = true;
        xW();
        try {
            View view = this.Dz.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.Er);
            }
        } catch (Throwable unused) {
        }
        try {
            this.oKG.NP();
        } catch (Throwable unused2) {
        }
        try {
            NP np = this.Jjt;
            if (np != null) {
                np.EW();
                this.Jjt = null;
            }
            Handler handler = this.ypP;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            th.toString();
        }
        try {
            if (!TextUtils.isEmpty(this.TTc)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.ktR);
                jSONObject.put("playable_hit_times", this.Yx);
                int i = this.ktR;
                if (i > 0) {
                    jSONObject.put("playable_hit_ratio", this.Yx / (i * 1.0d));
                } else {
                    jSONObject.put("playable_hit_ratio", 0);
                }
                lc("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (!TextUtils.isEmpty(this.TTc)) {
                if (this.DF != -1) {
                    this.KW += System.currentTimeMillis() - this.DF;
                    this.DF = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.KW);
                lc("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable unused4) {
        }
        this.VPP = false;
        this.KO = false;
        this.dZO.removeCallbacks(this.seu);
        this.dZO.removeCallbacks(this.AJB);
        this.dZO.removeCallbacksAndMessages(null);
    }

    public JSONObject Wd() {
        boolean EW2;
        boolean EW3;
        try {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 33) {
                EW2 = oA.EW(this.Gx, "android.permission.READ_MEDIA_IMAGES");
                EW3 = true;
            } else {
                EW2 = oA.EW(this.Gx, "android.permission.READ_EXTERNAL_STORAGE");
                EW3 = oA.EW(this.Gx, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", EW2);
            jSONObject.put("isHasWrite", EW3);
            if (!EW2 || !EW3) {
                z = false;
            }
            jSONObject.put(DbParams.KEY_CHANNEL_RESULT, z);
            return jSONObject;
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public void XiW() {
        if (this.ds != null) {
            EW ew = EW.LAND_PAGE;
        }
    }

    public JSONObject du() {
        return this.aKF;
    }

    public void fH() {
        this.ltG = true;
    }

    public JSONObject fg() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.tKy);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.Me);
            jSONObject2.put("height", this.Ig);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(SnapAdConstants.KEY_X, this.Qz);
            jSONObject3.put(SnapAdConstants.KEY_Y, this.YeO);
            jSONObject3.put("width", this.HYR);
            jSONObject3.put("height", this.ke);
            jSONObject.put("webview", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(SnapAdConstants.KEY_X, this.xQO);
            jSONObject4.put(SnapAdConstants.KEY_Y, this.av);
            jSONObject4.put("width", this.xS);
            jSONObject4.put("height", this.yf);
            jSONObject.put("visible", jSONObject4);
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "getViewport error", th);
        }
        return jSONObject;
    }

    public int jio() {
        if (this.MP != -1 && this.nv) {
            return 2;
        }
        return 1;
    }

    public void nY() {
        this.KO = false;
        this.dZO.removeCallbacks(this.AJB);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.xW > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.xW);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            }
            lc("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void phC() {
        com.bytedance.sdk.openadsdk.du.EW ew = this.ds;
        if (ew != null) {
            ew.NP();
        }
    }

    public void rHn() {
        this.vx = 2;
    }

    public void rkJ() {
        if (this.ds != null) {
            EW ew = EW.LAND_PAGE;
        }
    }

    public int vWG() {
        return this.NG;
    }

    public void xW() {
        this.fYV = 0;
        this.Prr = 0;
        this.tKy = 0.0f;
        this.Me = 0;
        this.Ig = 0;
        this.YeO = 0;
        this.Qz = 0;
        this.HYR = 0;
        this.ke = 0;
        this.av = 0;
        this.xQO = 0;
        this.xS = 0;
        this.yf = 0;
    }

    private boolean ypP(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
    }

    public JSONObject AJB() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.ly);
            return jSONObject;
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    public Set<String> YB() {
        return this.oKG.EW();
    }

    public String Zd() {
        return this.YG;
    }

    public String bTk() {
        return this.Xlf;
    }

    public boolean dZO() {
        return this.QXx;
    }

    public JSONObject dms() {
        try {
            boolean EW2 = oA.EW(this.Gx, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(DbParams.KEY_CHANNEL_RESULT, EW2);
            return jSONObject;
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public JSONObject lc() {
        return this.ZdT;
    }

    public String oA() {
        return this.VS;
    }

    public String oIF() {
        return this.eg;
    }

    public boolean seu() {
        return this.nv;
    }

    public void YB(String str) {
        this.dZO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.dZO.3
            @Override // java.lang.Runnable
            public void run() {
                dZO.dms(dZO.this);
            }
        });
    }

    public dZO Zd(String str) {
        this.Xlf = str;
        return this;
    }

    public dZO bTk(String str) {
        this.phC = str;
        return this;
    }

    public JSONObject dZO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int optInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (optInt != 1) {
            if (optInt != 2) {
                if (optInt == 3) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        jSONObject2.put(DbParams.KEY_CHANNEL_RESULT, oA.EW(this.Gx));
                    } else {
                        jSONObject2.put(DbParams.KEY_CHANNEL_RESULT, false);
                    }
                }
                return jSONObject2;
            } else if (Build.VERSION.SDK_INT >= 23) {
                jSONObject2.put(DbParams.KEY_CHANNEL_RESULT, oA.NP(this.Gx, "android.permission.CAMERA"));
            } else {
                jSONObject2.put(DbParams.KEY_CHANNEL_RESULT, false);
            }
        } else if (Build.VERSION.SDK_INT >= 23) {
            jSONObject2.put(DbParams.KEY_CHANNEL_RESULT, oA.NP(this.Gx, "android.permission.RECORD_AUDIO"));
        } else {
            jSONObject2.put(DbParams.KEY_CHANNEL_RESULT, false);
        }
        return jSONObject2;
    }

    public dZO lc(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_style", str);
            this.ZdT = jSONObject;
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "setPlayableStyle error", th);
        }
        return this;
    }

    public dZO oA(String str) {
        this.eg = str;
        return this;
    }

    public dZO oIF(String str) {
        Uri parse;
        String scheme;
        int indexOf;
        String decode;
        this.Ws = str;
        try {
            parse = Uri.parse(str);
            scheme = parse.getScheme();
        } catch (Throwable unused) {
        }
        if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
            String host = parse.getHost();
            if (!"webview".equalsIgnoreCase(host) && (host == null || !host.contains("webview"))) {
                if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                    if (this.XN == -1) {
                        NP(2);
                    } else {
                        NP(1);
                    }
                }
                this.TTc = str;
                return this;
            }
            NP(0);
            String queryParameter = parse.getQueryParameter("url");
            if (!TextUtils.isEmpty(queryParameter) && (decode = Uri.decode(queryParameter)) != null) {
                int indexOf2 = decode.indexOf("?");
                str = indexOf2 != -1 ? decode.substring(0, indexOf2) : decode;
            }
            this.TTc = str;
            return this;
        }
        NP(0);
        if (str != null && (indexOf = str.indexOf("?")) != -1) {
            str = str.substring(0, indexOf);
        }
        this.TTc = str;
        return this;
    }

    public void seu(String str) {
        WebView webView;
        boolean z = this.XS == -1;
        this.XS = 2;
        if (!z) {
            this.JWZ = str;
            JSONObject jSONObject = new JSONObject();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                this.WDI = currentTimeMillis;
                long j = this.xW;
                jSONObject.put("playable_html_load_start_duration", j != -1 ? currentTimeMillis - j : 0L);
                jSONObject.put("playable_has_show", jio());
            } catch (Throwable th) {
                oIF.EW("PlayablePlugin", "reportUrlLoadFinish error", th);
            }
            lc("PL_sdk_html_load_finish", jSONObject);
        }
        this.VPP = false;
        this.dZO.removeCallbacks(this.seu);
        try {
            if (this.XN == 0) {
                if (this.Mw && (webView = this.chG) != null) {
                    this.Mw = false;
                    webView.evaluateJavascript(Uo(), new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.du.dZO.11
                        @Override // android.webkit.ValueCallback
                        public /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                        }
                    });
                }
                DF();
            }
        } catch (Throwable th2) {
            oIF.EW("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    public JSONObject ypP() {
        try {
            boolean EW2 = oA.EW(this.Gx, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(DbParams.KEY_CHANNEL_RESULT, EW2);
            return jSONObject;
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.fYV == view.getWidth() && this.Prr == view.getHeight()) {
                return;
            }
            this.fYV = view.getWidth();
            this.Prr = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.fYV);
            jSONObject.put("height", this.Prr);
            EW("resize", jSONObject);
            this.sZ = jSONObject;
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "resetViewDataJsonByView error", th);
        }
    }

    public dZO Zd(boolean z) {
        this.ly = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.ly);
            EW("change_playable_click", jSONObject);
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "setPlayableClick error", th);
        }
        return this;
    }

    public void bTk(JSONObject jSONObject) {
        NP(2, jSONObject != null ? jSONObject.optString("error_msg", "The material directly invokes the exception pocket mask on the client") : "The material directly invokes the exception pocket mask on the client");
    }

    public void oA(JSONObject jSONObject) {
        this.gJT = jSONObject;
        this.FEW++;
        MP();
        this.dZO.removeCallbacks(this.YB);
        if (this.rHn) {
            this.Uo = System.currentTimeMillis();
            this.sq = System.currentTimeMillis();
            this.QK = 0L;
            int i = this.XN;
            if (i == 0) {
                WebView webView = this.chG;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.du.dZO.10
                        @Override // android.webkit.ValueCallback
                        /* renamed from: EW */
                        public void onReceiveValue(String str) {
                            dZO.this.QK = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i == 1 || i == 2) {
                EW("playable_stuck_check_ping", new JSONObject());
            }
            this.dZO.postDelayed(this.YB, this.MsH);
        }
    }

    private void EW(Context context, lc lcVar, com.bytedance.sdk.openadsdk.du.EW ew) {
        this.fg = UUID.randomUUID().toString();
        this.Gx = context;
        this.ds = ew;
        this.Fs = lcVar;
        AJB.EW(ew);
        this.oKG = new bTk(this);
        uZU();
        if (this.chG == null) {
            this.NG = 4;
            this.dZO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.dZO.4
                @Override // java.lang.Runnable
                public void run() {
                    dZO.this.EW(5, "webview is null");
                }
            });
        }
    }

    public void AJB(String str) {
        this.dZO.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.dZO.2
            @Override // java.lang.Runnable
            public void run() {
                dZO.ypP(dZO.this);
            }
        });
    }

    public void bTk(boolean z) {
        this.xU = z;
    }

    public dZO lc(boolean z) {
        if (this.NG == -1 || this.nv == z) {
            return this;
        }
        this.nv = z;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.nv) {
                jSONObject.put("playable_background_show_type", this.eUA);
            }
        } catch (JSONException unused) {
        }
        lc(this.nv ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
        if (this.MP == -1 && this.nv) {
            this.MP = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("render_type", this.NG == 1 ? 1 : 2);
                int i = this.NG;
                if (i != -1) {
                    jSONObject2.put("webview_state", i);
                }
            } catch (JSONException unused2) {
            }
            lc("PL_sdk_page_show", jSONObject2);
        }
        if (this.MP != -1 && !this.nv && !this.bfb) {
            this.bfb = true;
        }
        if (this.nv) {
            this.DF = System.currentTimeMillis();
        } else if (this.DF != -1) {
            this.KW += System.currentTimeMillis() - this.DF;
            this.DF = -1L;
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("viewStatus", this.nv);
            EW("viewableChange", jSONObject3);
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "setViewable error", th);
        }
        if (this.nv) {
            DF();
        } else {
            MP();
        }
        return this;
    }

    public void Zd(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.Jd = jSONObject.optString("section");
        }
    }

    private String Zd(String str, String str2) {
        String format = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.TTc = format;
        return format;
    }

    public JSONObject Zd(String str, JSONObject jSONObject) {
        if (oIF.EW() && jSONObject != null) {
            jSONObject.toString();
        }
        JSONObject EW2 = this.oKG.EW(str, jSONObject);
        if (oIF.EW() && EW2 != null) {
            EW2.toString();
        }
        return EW2;
    }

    public Map<String, String> NP() {
        return this.Do;
    }

    public dZO NP(String str) {
        this.YG = str;
        return this;
    }

    public void EW(View view) {
        if (view == null) {
            return;
        }
        try {
            this.Dz = new WeakReference<>(view);
            NP(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.Er);
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "setViewForScreenSize error", th);
        }
    }

    public dZO NP(boolean z) {
        this.vn = z;
        return this;
    }

    public dZO NP(long j) {
        if (j <= 0) {
            this.PVN = 10L;
        } else {
            this.PVN = j;
        }
        return this;
    }

    public void dZO(String str) {
        this.XS = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.xW = currentTimeMillis;
            long j = this.MP;
            jSONObject.put("playable_page_show_duration", j != -1 ? currentTimeMillis - j : 0L);
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        lc("PL_sdk_html_load_start", jSONObject);
        this.VPP = true;
        this.KO = true;
        if (this.QPg) {
            KW();
            this.VPP = false;
            this.KO = false;
        }
        if (this.PS) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (oA.EW(this.Gx, oA.ypP)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (oA.NP(this.Gx, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    }
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                if (oA.EW(this.Gx, oA.YB)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                if (oA.EW(this.Gx, oA.AJB)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                if (oA.EW(this.Gx, oA.seu)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                if (oA.EW(this.Gx, oA.dZO)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (oA.NP(this.Gx, "android.permission.CAMERA")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    }
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                if (oA.EW(this.Gx, oA.oIF)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (oA.EW(this.Gx)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    }
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                lc("PL_sdk_hardware_detect", jSONObject2);
                this.PS = false;
            } catch (Throwable th2) {
                oIF.EW("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    private void oA(String str, JSONObject jSONObject) {
        try {
            int i = this.XN;
            if (i == 0) {
                if (this.yh != EW.LAND_PAGE && !ypP(this.TTc)) {
                    qcH();
                }
                jSONObject.put("playable_url", this.TTc);
            } else {
                if (i != 3 && i != 4) {
                    if (i == 1 || i == 2) {
                        jSONObject.put("playable_url", lc(this.BNu, this.Kps));
                    }
                }
                jSONObject.put("playable_url", Zd(this.Jr, this.zLM));
            }
            jSONObject.put("playable_render_type", this.XN);
            if (this.ds != null) {
                if (this.XN == 0 && (this.yh != EW.LAND_PAGE || ypP(this.TTc))) {
                    this.ds.EW(jSONObject);
                } else if (this.XN != 0) {
                    this.ds.EW(jSONObject);
                }
            }
        } catch (JSONException unused) {
        }
    }

    public void NP(JSONObject jSONObject) {
        if (this.ds != null) {
            try {
                jSONObject.optBoolean("isPrevent", false);
            } catch (Exception unused) {
            }
        }
    }

    public Context EW() {
        return this.Gx;
    }

    public dZO EW(String str, String str2) {
        this.Do.put(str, str2);
        return this;
    }

    public void NP(String str, String str2) {
        Bitmap EW2;
        if (TextUtils.isEmpty(str2) || (EW2 = oA.EW(str2)) == null) {
            return;
        }
        MediaStore.Images.Media.insertImage(this.Gx.getContentResolver(), EW2, str, "");
    }

    public dZO EW(String str) {
        this.VS = str;
        return this;
    }

    public dZO EW(boolean z) {
        this.QXx = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.QXx);
            EW("volumeChange", jSONObject);
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "setIsMute error", th);
        }
        return this;
    }

    public void seu(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean optBoolean = jSONObject.optBoolean("success", true);
            if (optBoolean) {
                this.XS = 3;
                DF();
            } else {
                this.XS = -2;
            }
            if (optBoolean || !this.Ps) {
                return;
            }
            this.Ps = false;
            this.VPP = false;
            this.KO = false;
            this.dZO.removeCallbacks(this.seu);
            this.dZO.removeCallbacks(this.AJB);
            EW(4, "CaseRenderFail");
        }
    }

    public dZO NP(int i) {
        this.XN = i;
        return this;
    }

    public JSONObject oIF(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int optInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (optInt != 1) {
            if (optInt != 2) {
                return optInt != 3 ? jSONObject2 : Wd();
            }
            return dms();
        }
        return ypP();
    }

    public void NP(int i, String str) {
        this.vx = i;
        if (this.gJT == null) {
            this.gJT = new JSONObject();
        }
        try {
            this.gJT.put("playable_stuck_type", i);
            this.gJT.put("playable_stuck_reason", str);
            if (this.Uo > 0) {
                this.gJT.put("playable_stuck_duration", System.currentTimeMillis() - this.Uo);
            } else {
                this.gJT.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable unused) {
        }
        lc("PL_sdk_page_stuck", this.gJT);
        MP();
        if (this.ds == null || i != 2) {
            return;
        }
        this.gJT = new JSONObject();
    }

    public dZO EW(long j) {
        if (j <= 0) {
            this.XiW = 10L;
        } else {
            this.XiW = j;
        }
        return this;
    }

    public void EW(int i) {
        this.NG = i;
    }

    public dZO oA(boolean z) {
        this.QPg = z;
        return this;
    }

    public void EW(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.du.EW ew = this.ds;
        if (ew == null || ew.NP(jSONObject) || jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("resource_base64");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        int optInt = jSONObject.optInt("resource_type", -1);
        String optString2 = jSONObject.optString("resource_name", "playable_media");
        if (optInt == 1) {
            NP(optString2, optString);
        }
    }

    public dZO lc(JSONObject jSONObject) {
        this.aKF = jSONObject;
        return this;
    }

    private void lc(int i, String str) {
        com.bytedance.sdk.openadsdk.du.EW ew = this.ds;
        if (ew != null) {
            ew.EW(i, str);
        }
    }

    public void EW(String str, JSONObject jSONObject) {
        if (oIF.EW() && jSONObject != null) {
            jSONObject.toString();
        }
        lc lcVar = this.Fs;
        if (lcVar != null) {
            lcVar.EW(str, jSONObject);
        }
    }

    public void NP(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        oA(str, jSONObject);
    }

    private String lc(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.xPu) && !TextUtils.isEmpty(this.Ws)) {
            Uri parse = Uri.parse(this.Ws);
            String host = parse.getHost();
            if (!"lynxview".equalsIgnoreCase(host) && (host == null || !host.contains("lynxview"))) {
                queryParameter = "";
                queryParameter2 = "";
            } else {
                queryParameter = parse.getQueryParameter("surl");
                queryParameter2 = parse.getQueryParameter("playable_hash");
            }
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme(parse.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                appendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.xPu = appendQueryParameter.toString();
        }
        return this.xPu;
    }

    public dZO EW(float f) {
        this.tKy = f;
        return this;
    }

    public void EW(int i, String str) {
        MP();
        lc(i, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "reportRenderFatal error", th);
        }
        lc("PL_sdk_global_faild", jSONObject);
    }

    public void EW(int i, String str, String str2) {
        this.XS = -1;
        this.JWZ = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
            jSONObject.put("playable_has_show", jio());
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "onWebReceivedError error", th);
        }
        lc("PL_sdk_html_load_error", jSONObject);
        if (this.Ps) {
            this.Ps = false;
            this.VPP = false;
            this.KO = false;
            this.dZO.removeCallbacks(this.seu);
            this.dZO.removeCallbacks(this.AJB);
            EW(1, "ContainerLoadFail");
        }
    }

    public void lc(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.oKp && this.Yx > 0) {
                this.oKp = true;
            }
            if ("PL_sdk_html_load_start".equals(str) || "PL_sdk_html_load_finish".equals(str) || "PL_sdk_html_load_error".equals(str)) {
                jSONObject.put("usecache", this.xU ? 1 : 0);
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.nv);
            jSONObject.put("playable_session_id", this.fg);
            int i = this.XN;
            if (i == 0) {
                if (this.yh != EW.LAND_PAGE && !ypP(this.TTc)) {
                    qcH();
                }
                jSONObject.put("playable_url", this.TTc);
            } else {
                if (i != 3 && i != 4) {
                    if (i == 1 || i == 2) {
                        jSONObject.put("playable_url", lc(this.BNu, this.Kps));
                    }
                }
                jSONObject.put("playable_url", Zd(this.Jr, this.zLM));
            }
            jSONObject.put("playable_full_url", this.Ws);
            jSONObject.put("playable_replay_count", this.XDO);
            jSONObject.put("playable_is_prerender", this.vn);
            jSONObject.put("playable_is_preload", this.oKp);
            jSONObject.put("playable_render_type", this.XN);
            jSONObject.put("playable_scenes_type", this.yh.ordinal());
            String str2 = "";
            jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.BNu) ? "" : this.BNu);
            if (!TextUtils.isEmpty(this.Kps)) {
                str2 = this.Kps;
            }
            jSONObject.put("playable_gecko_channel", str2);
            jSONObject.put("playable_sdk_version", "6.6.0");
            jSONObject.put("playable_minigamelite_id", this.Jr);
            jSONObject.put("playable_minigamelite_schema", this.zLM);
            jSONObject.put("playable_is_debug", this.Bp);
            jSONObject.put("playable_retry_count", this.Zw);
            jSONObject.put("playable_enter_from", this.eZ);
            jSONObject.put("playable_sequence", this.FEW);
            jSONObject.put("playable_current_section", this.Jd);
            jSONObject.put("is_playable_finish", this.ltG);
            jSONObject.put("playable_card_session", this.uZU);
            jSONObject.put("playable_video_session", this.qcH);
            jSONObject.put("playable_network_type", Mw());
            jSONObject.put("playable_lynx_version", this.rkJ);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ad_extra_data", jSONObject);
            jSONObject2.put(Format.Fields.TAG, this.phC);
            jSONObject2.put("nt", 4);
            jSONObject2.put("category", "umeng");
            jSONObject2.put("is_ad_event", "1");
            jSONObject2.put("refer", Format.Fields.PLAYABLE);
            jSONObject2.put("value", this.aKF.opt(BidResponsedEx.KEY_CID));
            jSONObject2.put("log_extra", this.aKF.opt("log_extra"));
            int i2 = this.XN;
            if (i2 != -1 && i2 != -2) {
                if (this.ds != null) {
                    List<JSONObject> list = this.uF;
                    if (list != null && !list.isEmpty()) {
                        for (JSONObject jSONObject3 : this.uF) {
                            JSONObject optJSONObject = jSONObject3.optJSONObject("ad_extra_data");
                            if (optJSONObject != null) {
                                optJSONObject.put("playable_render_type", this.XN);
                                optJSONObject.put("playable_url", this.TTc);
                            }
                            this.ds.EW(optJSONObject);
                        }
                        this.uF.clear();
                    }
                    if (this.XN == 0 && (this.yh != EW.LAND_PAGE || ypP(this.TTc))) {
                        this.ds.EW(jSONObject);
                        return;
                    } else if (this.XN != 0) {
                        this.ds.EW(jSONObject);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (this.uF == null) {
                this.uF = new ArrayList();
            }
            this.uF.add(jSONObject2);
        } catch (Throwable th) {
            oIF.EW("PlayablePlugin", "reportEvent error", th);
        }
    }

    public void EW(boolean z, String str, int i) {
        if (z) {
            this.XS = -1;
            this.JWZ = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
                jSONObject.put("playable_has_show", jio());
            } catch (Throwable th) {
                oIF.EW("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            lc("PL_sdk_html_load_error", jSONObject);
            if (this.Ps) {
                this.Ps = false;
                this.VPP = false;
                this.KO = false;
                this.dZO.removeCallbacks(this.seu);
                this.dZO.removeCallbacks(this.AJB);
                EW(1, "ContainerLoadFail");
            }
        }
    }

    private dZO(Context context, int i, lc lcVar, com.bytedance.sdk.openadsdk.du.EW ew) {
        this.bTk = "playable_stuck_check_ping";
        this.oIF = "playable_apply_media_permission_callback";
        this.dZO = new Handler(Looper.getMainLooper());
        this.ypP = new Handler(Looper.getMainLooper());
        this.Mw = true;
        this.PS = true;
        this.UtC = true;
        this.EW = "PL_sdk_playable_global_viewable";
        this.NP = "PL_sdk_page_screen_blank";
        this.lc = "PL_sdk_playable_destroy_analyze_summary";
        this.Zd = "PL_sdk_playable_hardware_dialog_cancel";
        this.oA = "PL_sdk_playable_hardware_dialog_setting";
        this.du = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.fg = null;
        this.phC = "embeded_ad";
        this.Ps = true;
        this.rHn = true;
        this.fH = false;
        this.rkJ = "";
        this.XiW = 10L;
        this.PVN = 10L;
        this.MsH = 700;
        this.KW = 0L;
        this.nY = 0L;
        this.DF = -1L;
        this.MP = -1L;
        this.xW = -1L;
        this.WDI = -1L;
        this.jio = -1L;
        this.Uo = -1L;
        this.vWG = -1L;
        this.uZU = "";
        this.qcH = "";
        this.kso = "";
        this.pi = "";
        this.ktR = 0;
        this.Yx = 0;
        this.oKp = false;
        this.XDO = 0;
        this.vx = -1;
        this.Zw = 0;
        this.eZ = 0;
        this.FEW = 0;
        this.Jd = null;
        this.ltG = false;
        this.ob = 0;
        this.eUA = 0;
        this.OfG = 0;
        this.AVU = 0;
        this.sq = 0L;
        this.QK = 0L;
        this.XN = -2;
        this.XS = 0;
        this.fYV = 0;
        this.Prr = 0;
        this.sZ = new JSONObject();
        this.Do = new HashMap();
        this.aKF = new JSONObject();
        this.Ws = "";
        this.Pfm = 0.0f;
        this.TgP = 0.0f;
        this.bfb = false;
        this.Bp = false;
        this.oO = false;
        this.uF = new ArrayList();
        this.QPg = true;
        this.VPP = true;
        this.KO = true;
        this.Er = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.du.dZO.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) dZO.this.Dz.get();
                    if (view != null) {
                        dZO.this.NP(view);
                    }
                } catch (Throwable th) {
                    oIF.EW("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.NG = -1;
        this.XN = i;
        this.yh = EW.LAND_PAGE;
        EW(context, lcVar, ew);
    }

    public static dZO EW(Context context, @Nullable WebView webView, lc lcVar, com.bytedance.sdk.openadsdk.du.EW ew) {
        if (lcVar == null || ew == null) {
            return null;
        }
        if (webView == null) {
            return new dZO(context, 0, lcVar, ew);
        }
        return new dZO(context, webView, lcVar, ew, EW.LAND_PAGE);
    }
}
