package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.Wd;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.google.firebase.remoteconfig.RemoteConfigConstants$RequestFieldKey;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class DF implements com.bytedance.sdk.component.adexpress.oA.NP, rkJ.EW, com.bytedance.sdk.openadsdk.AJB.NP {
    private static final Map<String, Boolean> dZO;
    private String AJB;
    private List<com.bytedance.sdk.openadsdk.core.model.UtC> DF;
    protected Map<String, Object> EW;
    private int Jjt;
    private com.bytedance.sdk.openadsdk.ypP.seu KW;
    private HashMap<String, AJB> MP;
    private com.bytedance.sdk.openadsdk.ypP.NP MsH;
    boolean NP;
    private com.bytedance.sdk.openadsdk.core.model.UtC PS;
    private com.bytedance.sdk.openadsdk.core.NP.Zd PVN;
    private com.bytedance.sdk.openadsdk.AJB.Zd Ps;
    private com.bytedance.sdk.component.EW.PS Uo;
    private JSONObject UtC;
    private String Wd;
    private EW XDO;
    private JSONObject XiW;
    private WeakReference<View> YB;
    private Context Yx;
    private WeakReference<com.bytedance.sdk.component.seu.Zd> Zd;
    private String bTk;
    private int dms;
    private com.bytedance.sdk.component.adexpress.NP.YB du;
    private com.bytedance.sdk.openadsdk.ypP.oA fH;
    private com.bytedance.sdk.openadsdk.core.seu.Wd fg;
    private com.bytedance.sdk.openadsdk.Zd.Zd.oA jio;
    private com.bytedance.sdk.openadsdk.ypP.bTk kso;
    private boolean ktR;
    private com.bytedance.sdk.openadsdk.core.widget.bTk oIF;
    private com.bytedance.sdk.openadsdk.core.Wd.Zd.NP oKp;
    private JSONObject phC;
    private boolean pi;
    private com.bytedance.sdk.openadsdk.core.widget.EW.EW qcH;
    private com.bytedance.sdk.openadsdk.ypP.EW rHn;
    private com.bytedance.sdk.openadsdk.ypP.Zd rkJ;
    private com.bytedance.sdk.openadsdk.AJB.lc seu;
    private String vWG;
    private lc vx;
    private String ypP;
    private boolean Mw = true;
    private boolean nY = true;
    private boolean xW = false;
    private boolean WDI = false;
    boolean lc = false;
    private boolean uZU = false;
    private final com.bytedance.sdk.component.utils.rkJ oA = new com.bytedance.sdk.component.utils.rkJ(Looper.getMainLooper(), this);

    /* loaded from: classes.dex */
    public interface EW {
        void EW();
    }

    /* loaded from: classes.dex */
    public static class NP {
        public String EW;
        public String NP;
        public JSONObject Zd;
        public String lc;
        public int oA;
    }

    /* loaded from: classes.dex */
    public static class lc implements Runnable {
        private final com.bytedance.sdk.openadsdk.core.seu.Wd EW;
        private final JSONObject NP;

        public lc(com.bytedance.sdk.openadsdk.core.seu.Wd wd, JSONObject jSONObject) {
            this.EW = wd;
            this.NP = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            DF.NP(this.EW, this.NP);
        }
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        dZO = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
    }

    public DF(Context context) {
        this.Yx = context;
    }

    private void AJB(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar;
        if (jSONObject == null || (oAVar = this.jio) == null) {
            return;
        }
        oAVar.NP(jSONObject);
    }

    private static List<String> Jjt() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    private Context Mw() {
        WeakReference<com.bytedance.sdk.component.seu.Zd> weakReference = this.Zd;
        Activity EW2 = (weakReference == null || weakReference.get() == null) ? null : com.bytedance.sdk.component.utils.NP.EW(this.Zd.get());
        return EW2 == null ? this.Yx : EW2;
    }

    private void PS() {
        com.bytedance.sdk.openadsdk.ypP.seu seuVar = this.KW;
        if (seuVar == null) {
            return;
        }
        seuVar.EW();
    }

    private boolean Ps() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.PS;
        if (utC == null || utC.fYV() == null || com.bytedance.sdk.openadsdk.core.model.rHn.NP(this.PS) || this.xW || this.PS.fYV().optInt("parent_type") != 2) {
            return false;
        }
        int Kps = this.PS.Kps();
        if (Kps != 8 && Kps != 7) {
            return false;
        }
        this.xW = true;
        return true;
    }

    private void UtC() {
        com.bytedance.sdk.openadsdk.ypP.seu seuVar = this.KW;
        if (seuVar == null) {
            return;
        }
        seuVar.NP();
    }

    @JProtect
    private JSONObject Wd() {
        View view;
        com.bytedance.sdk.component.seu.Zd zd;
        try {
            view = this.YB.get();
            zd = this.Zd.get();
        } catch (Throwable unused) {
        }
        if (view == null || zd == null) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.AndroidObject", "setCloseButtonInfo error closeButton is null");
            return null;
        }
        int[] NP2 = jio.NP(view);
        int[] NP3 = jio.NP((View) zd);
        if (NP2 != null && NP3 != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SnapAdConstants.KEY_X, jio.Zd(PS.EW(), NP2[0] - NP3[0]));
            jSONObject.put(SnapAdConstants.KEY_Y, jio.Zd(PS.EW(), NP2[1] - NP3[1]));
            jSONObject.put("w", jio.Zd(PS.EW(), view.getWidth()));
            jSONObject.put(h.a, jio.Zd(PS.EW(), view.getHeight()));
            jSONObject.put("isExist", true);
            return jSONObject;
        }
        com.bytedance.sdk.component.utils.ypP.EW("TTAD.AndroidObject", "setCloseButtonInfo error position or webViewPosition is null");
        return null;
    }

    private void YB(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.ypP.NP np = this.MsH;
        if (np == null || jSONObject == null) {
            return;
        }
        np.EW(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString("msg", ""));
    }

    private void dZO(JSONObject jSONObject) throws Exception {
        if (this.pi) {
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.PS;
            if ((utC instanceof com.bytedance.sdk.openadsdk.core.model.du) && ((com.bytedance.sdk.openadsdk.core.model.du) utC).FD()) {
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("adInfos", jSONArray);
                for (com.bytedance.sdk.openadsdk.core.model.UtC utC2 : ((com.bytedance.sdk.openadsdk.core.model.du) this.PS).NS()) {
                    JSONObject jSONObject2 = new JSONObject();
                    EW(jSONObject2, utC2);
                    jSONArray.put(jSONObject2);
                }
                return;
            }
        }
        EW(jSONObject, this.PS);
    }

    private WebView dms() {
        com.bytedance.sdk.component.seu.Zd zd;
        WeakReference<com.bytedance.sdk.component.seu.Zd> weakReference = this.Zd;
        if (weakReference == null || (zd = weakReference.get()) == null) {
            return null;
        }
        return zd.getWebView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void du() {
        com.bytedance.sdk.openadsdk.core.seu.Wd wd = this.fg;
        if (wd != null) {
            wd.EW();
        }
    }

    private void fg() {
        if (this.Yx == null || TextUtils.isEmpty(PS.Zd().xW())) {
            return;
        }
        TTWebsiteActivity.EW(this.Yx, this.PS, this.vWG);
    }

    @JProtect
    private JSONObject phC() {
        return NP(this.PS);
    }

    private void rHn() {
        if (this.seu == null) {
            this.seu = com.bytedance.sdk.openadsdk.AJB.EW.EW(this, this.PS);
        }
    }

    private void seu(JSONObject jSONObject) throws Exception {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.rHn.YB(this.PS))) {
            return;
        }
        jSONObject.put("playable_style", com.bytedance.sdk.openadsdk.core.model.rHn.YB(this.PS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ypP(JSONObject jSONObject) {
        if (this.fg != null && jSONObject != null) {
            try {
                this.fg.EW(jSONObject.optInt("stateType", -1));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            dZO(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            NP(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public void bTk() {
        com.bytedance.sdk.openadsdk.ypP.NP np;
        if (this.ktR && (np = this.MsH) != null) {
            np.EW();
            return;
        }
        Context context = this.Yx;
        if ((context instanceof Activity) && com.bytedance.sdk.openadsdk.utils.du.EW((Activity) context)) {
            ((Activity) this.Yx).finish();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public void changeVideoState(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.openadsdk.utils.MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.DF.2
                @Override // java.lang.Runnable
                public void run() {
                    DF.this.ypP(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public void chooseAdResult(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("video_choose");
            long optLong = jSONObject.optLong("video_choose_duration");
            com.bytedance.sdk.openadsdk.ypP.bTk btk = this.kso;
            if (btk != null) {
                btk.EW(optInt, optLong);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public void clickEvent(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.openadsdk.utils.MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.DF.3
                @Override // java.lang.Runnable
                public void run() {
                    DF.this.Zd(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            Mw(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        dms(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.phC.toString();
        }
        try {
            JSONObject EW2 = com.bytedance.sdk.openadsdk.core.seu.EW.NP.EW(this.phC, new JSONObject(str));
            if (EW2 == null) {
                return this.phC.toString();
            }
            return EW2.toString();
        } catch (Exception unused) {
            return this.phC.toString();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public String getTemplateInfo() {
        EW("getTemplateInfo", true);
        try {
            JSONObject jSONObject = this.phC;
            if (jSONObject != null) {
                jSONObject.put("setting", phC());
                com.bytedance.sdk.openadsdk.core.model.UtC utC = this.PS;
                if (utC != null) {
                    this.phC.put("extension", utC.Ig());
                }
            }
            EW("getTemplateInfo", false);
            return this.phC.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public void initRenderFinish() {
        com.bytedance.sdk.openadsdk.utils.MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.DF.5
            @Override // java.lang.Runnable
            public void run() {
                if (DF.this.qcH != null) {
                    DF.this.qcH.EW();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public void muteVideo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            lc lcVar = this.vx;
            if (lcVar != null) {
                com.bytedance.sdk.openadsdk.utils.MP.NP(lcVar);
            }
            lc lcVar2 = new lc(this.fg, jSONObject);
            this.vx = lcVar2;
            com.bytedance.sdk.openadsdk.utils.MP.EW(lcVar2);
        } catch (Exception unused) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.AndroidObject", "");
        }
    }

    public void oIF() {
        com.bytedance.sdk.openadsdk.core.seu.Wd wd = this.fg;
        if (wd != null) {
            wd.NP();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            Wd(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    @JavascriptInterface
    public void skipVideo() {
        com.bytedance.sdk.openadsdk.utils.MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.DF.4
            @Override // java.lang.Runnable
            public void run() {
                DF.this.du();
            }
        });
    }

    private boolean Jjt(@NonNull JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    public boolean Zd() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.PS;
        return utC != null && utC.rHn();
    }

    public DF oA(String str) {
        this.Wd = str;
        return this;
    }

    private void PS(JSONObject jSONObject) {
        if (jSONObject == null || this.Ps == null) {
            return;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                this.Ps.EW(true, optJSONArray);
            } else {
                this.Ps.EW(false, null);
            }
        } catch (Exception unused) {
            this.Ps.EW(false, null);
        }
    }

    private boolean UtC(JSONObject jSONObject) {
        try {
            jSONObject.put("creatives", NP(this.DF));
        } catch (Exception unused) {
        }
        return true;
    }

    private void du(JSONObject jSONObject) {
        WebView dms;
        if (jSONObject == null || (dms = dms()) == null) {
            return;
        }
        com.bytedance.sdk.component.utils.YB.EW(dms, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject + ")");
    }

    private void oIF(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(str, 2)));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                NP np = new NP();
                try {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        np.EW = optJSONObject.optString("__msg_type", null);
                        np.NP = optJSONObject.optString("__callback_id", null);
                        np.lc = optJSONObject.optString("func");
                        np.Zd = optJSONObject.optJSONObject(SnapAdConstants.KEY_PARAMS);
                        np.oA = optJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(np.EW) && !TextUtils.isEmpty(np.lc)) {
                    Message obtainMessage = this.oA.obtainMessage(11);
                    obtainMessage.obj = np;
                    this.oA.sendMessage(obtainMessage);
                }
            }
        } catch (Exception unused2) {
        }
    }

    public void AJB() {
        Ps();
    }

    public void YB() {
        com.bytedance.sdk.openadsdk.AJB.lc lcVar = this.seu;
        if (lcVar != null) {
            lcVar.EW();
        }
        lc lcVar2 = this.vx;
        if (lcVar2 != null) {
            com.bytedance.sdk.openadsdk.utils.MP.NP(lcVar2);
            this.vx = null;
        }
        this.Yx = null;
        this.oKp = null;
    }

    public DF Zd(String str) {
        this.ypP = str;
        return this;
    }

    public DF lc(String str) {
        this.AJB = str;
        return this;
    }

    public boolean oA() {
        return this.lc;
    }

    public boolean seu() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.PS;
        return utC != null && utC.qcH() == 1;
    }

    private void Mw(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri parse = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(parse.getScheme().toLowerCase())) {
                com.bytedance.sdk.openadsdk.utils.Mw.EW(parse, this);
            }
        } catch (Exception unused) {
        }
    }

    private boolean dms(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.seu.Wd wd = this.fg;
        if (wd != null && jSONObject != null) {
            double lc2 = wd.lc();
            int Zd = this.fg.Zd();
            try {
                jSONObject.put("currentTime", lc2 / 1000.0d);
                jSONObject.put(RemoteConfigConstants$ResponseFieldKey.STATE, Zd);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject fg(JSONObject jSONObject) {
        if (this.EW != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String optString = jSONObject.optString("ad_extra_data", null);
                if (optString != null) {
                    jSONObject2 = new JSONObject(optString);
                }
                for (Map.Entry<String, Object> entry : this.EW.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.NP(e.toString());
            }
        }
        return jSONObject;
    }

    public DF NP(String str) {
        this.bTk = str;
        return this;
    }

    public void Zd(JSONObject jSONObject) {
        String str;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.fg.EW("TTAD.AndroidObject", "trigger Class1 method1");
        try {
            String optString = jSONObject.optString("adId");
            int optInt = jSONObject.optInt("areaType", 1);
            String optString2 = jSONObject.optString("clickAreaType");
            JSONObject optJSONObject = jSONObject.optJSONObject("clickInfo");
            double d10 = 0.0d;
            if (optJSONObject != null) {
                double optDouble = optJSONObject.optDouble("down_x", 0.0d);
                d3 = optJSONObject.optDouble("down_y", 0.0d);
                double optDouble2 = optJSONObject.optDouble("up_x", 0.0d);
                double optDouble3 = optJSONObject.optDouble("up_y", 0.0d);
                double optDouble4 = optJSONObject.optDouble("down_time", 0.0d);
                double optDouble5 = optJSONObject.optDouble("up_time", 0.0d);
                double optDouble6 = optJSONObject.optDouble("button_x", 0.0d);
                double optDouble7 = optJSONObject.optDouble("button_y", 0.0d);
                double optDouble8 = optJSONObject.optDouble("button_width", 0.0d);
                double optDouble9 = optJSONObject.optDouble("button_height", 0.0d);
                jSONObject2 = optJSONObject.optJSONObject("rectInfo");
                d9 = optDouble9;
                d10 = optDouble;
                d2 = optDouble2;
                d4 = optDouble4;
                d5 = optDouble5;
                d6 = optDouble6;
                d7 = optDouble7;
                d8 = optDouble8;
                str = optString;
                d = optDouble3;
            } else {
                str = optString;
                d = 0.0d;
                d2 = 0.0d;
                d3 = 0.0d;
                d4 = 0.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                d7 = 0.0d;
                d8 = 0.0d;
                d9 = 0.0d;
                jSONObject2 = null;
            }
            com.bytedance.sdk.openadsdk.core.model.Wd EW2 = new Wd.EW().Zd((float) d10).lc((float) d3).NP((float) d2).EW((float) d).NP((long) d4).EW((long) d5).lc((int) d6).Zd((int) d7).oA((int) d8).bTk((int) d9).EW(optString2).EW((SparseArray<lc.EW>) null).EW(true).NP(optInt).EW(jSONObject2).EW(jSONObject.optInt("clickAreaCategory", -1)).NP(optJSONObject).EW();
            com.bytedance.sdk.component.adexpress.NP.YB yb = this.du;
            if (yb != null) {
                yb.EW(null, optInt, EW2);
            }
            EW(str, optInt, EW2);
        } catch (Exception unused) {
            com.bytedance.sdk.component.adexpress.NP.YB yb2 = this.du;
            if (yb2 != null) {
                yb2.EW(null, -1, null);
            }
        }
    }

    public com.bytedance.sdk.openadsdk.core.model.UtC lc() {
        return this.PS;
    }

    public void oA(boolean z) {
        this.ktR = z;
    }

    public void ypP() {
        EW ew = this.XDO;
        if (ew != null) {
            ew.EW();
        }
    }

    private void seu(String str) {
        int indexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView dms = dms();
                    if (dms != null) {
                        com.bytedance.sdk.component.utils.YB.EW(dms, "javascript:ToutiaoJSBridge._fetchQueue()");
                    }
                } else if (!str.startsWith("bytedance://private/setresult/") || (indexOf = str.indexOf(38, 30)) <= 0) {
                } else {
                    String substring = str.substring(30, indexOf);
                    String substring2 = str.substring(indexOf + 1);
                    if (!substring.equals("SCENE_FETCHQUEUE") || substring2.length() <= 0) {
                        return;
                    }
                    oIF(substring2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public DF NP(com.bytedance.sdk.component.seu.Zd zd) {
        this.Zd = new WeakReference<>(zd);
        return this;
    }

    public void bTk(String str) {
        this.vWG = str;
    }

    public void lc(JSONObject jSONObject) {
        UtC.EW(Mw(), this.Yx instanceof Activity, jSONObject, this.PS, this.vWG, this.dms, dms(), this.oIF);
    }

    public void oA(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.UtC EW2 = com.bytedance.sdk.openadsdk.core.NP.EW(jSONObject);
        if (EW2 != null) {
            boolean Zd = com.bytedance.sdk.openadsdk.core.model.Mw.Zd(this.PS);
            EW(EW2, Zd ? com.bytedance.sdk.openadsdk.utils.WDI.NP(this.dms) : this.vWG, !Zd);
        }
    }

    public DF NP(boolean z) {
        this.WDI = z;
        return this;
    }

    public JSONObject bTk(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.PS;
            if (utC instanceof com.bytedance.sdk.openadsdk.core.model.du) {
                List<com.bytedance.sdk.openadsdk.core.model.UtC> lc2 = ((com.bytedance.sdk.openadsdk.core.model.du) utC).Ax().lc();
                for (int i = 0; i < lc2.size(); i++) {
                    jSONArray.put(lc(lc2.get(i)));
                }
            }
            jSONObject2.put("creatives", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public DF EW(com.bytedance.sdk.openadsdk.core.widget.EW.EW ew) {
        this.qcH = ew;
        return this;
    }

    public void NP() {
        com.bytedance.sdk.component.EW.PS ps = this.Uo;
        if (ps == null) {
            return;
        }
        ps.EW();
        this.Uo = null;
    }

    public DF EW(com.bytedance.sdk.openadsdk.core.widget.bTk btk) {
        this.oIF = btk;
        return this;
    }

    public DF EW(com.bytedance.sdk.component.seu.Zd zd) {
        WebView webView = zd.getWebView();
        if (webView == null) {
            return this;
        }
        try {
            com.bytedance.sdk.component.EW.PS NP2 = com.bytedance.sdk.component.EW.PS.EW(webView).EW(new com.bytedance.sdk.openadsdk.YB.EW()).EW("ToutiaoJSBridge").EW(new com.bytedance.sdk.component.EW.ypP() { // from class: com.bytedance.sdk.openadsdk.core.DF.1
                @Override // com.bytedance.sdk.component.EW.ypP
                @NonNull
                public <T> T EW(@NonNull String str, @NonNull Type type) {
                    return null;
                }

                @Override // com.bytedance.sdk.component.EW.ypP
                @NonNull
                public <T> String EW(@NonNull T t) {
                    return null;
                }
            }).EW(seu.NP().PS()).NP(true).EW().NP();
            this.Uo = NP2;
            com.bytedance.sdk.openadsdk.YB.EW.bTk.EW(NP2, this);
            com.bytedance.sdk.openadsdk.YB.EW.EW.EW(this.Uo, this);
            com.bytedance.sdk.openadsdk.YB.EW.NP.EW(this.Uo, this);
            com.bytedance.sdk.openadsdk.YB.EW.lc.EW(this.Uo, this);
            com.bytedance.sdk.openadsdk.YB.EW.oA.EW(this.Uo, this);
            com.bytedance.sdk.openadsdk.YB.EW.dZO.EW(this.Uo, this);
            com.bytedance.sdk.openadsdk.YB.EW.AJB.EW(this.Uo, this);
            com.bytedance.sdk.openadsdk.YB.EW.seu.EW(this.Uo, zd);
            com.bytedance.sdk.openadsdk.YB.EW.oIF.EW(this.Uo, this);
            com.bytedance.sdk.openadsdk.YB.EW.Zd.EW(this.Uo, this.phC);
        } catch (Exception unused) {
        }
        return this;
    }

    public boolean dZO() {
        return this.uZU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean dZO(String str) {
        if (!TextUtils.isEmpty(str) && "click_other".equals(str)) {
            return seu();
        }
        return true;
    }

    public DF NP(int i) {
        this.dms = i;
        return this;
    }

    public void lc(boolean z) {
        this.lc = z;
    }

    @JProtect
    public static void NP(JSONObject jSONObject) throws Exception {
        JSONArray jSONArray = new JSONArray();
        for (String str : Jjt()) {
            jSONArray.put(str);
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.common.NP.EW());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.common.NP.oA());
        jSONObject.put("aid", com.bytedance.sdk.openadsdk.common.NP.NP());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.common.NP.lc());
        jSONObject.put(RemoteConfigConstants$RequestFieldKey.APP_VERSION, com.bytedance.sdk.openadsdk.common.NP.Zd());
        jSONObject.put("netType", com.bytedance.sdk.openadsdk.common.NP.bTk());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.common.NP.EW(PS.EW()));
        if (DeviceUtils.NP(PS.EW())) {
            jSONObject.put("device_platform", "Android_Pad");
        } else {
            jSONObject.put("device_platform", "Android");
        }
        jSONObject.put("device_type", Build.VERSION.RELEASE);
    }

    private void lc(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", NotificationCompat.CATEGORY_EVENT);
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            du(jSONObject2);
        } catch (Exception unused) {
        }
    }

    @JProtect
    private void Wd(JSONObject jSONObject) {
        int i;
        double d;
        double d2;
        boolean z;
        double d3;
        com.bytedance.sdk.openadsdk.ypP.bTk btk;
        DF df = this;
        if (df.du == null || jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar = df.jio;
        if (oAVar != null) {
            oAVar.Mw();
        }
        com.bytedance.sdk.component.adexpress.NP.Wd wd = new com.bytedance.sdk.component.adexpress.NP.Wd();
        wd.EW(1);
        try {
            boolean optBoolean = jSONObject.optBoolean("isRenderSuc");
            JSONObject optJSONObject = jSONObject.optJSONObject("AdSize");
            if (optJSONObject != null) {
                d = optJSONObject.optDouble("width");
                d2 = optJSONObject.optDouble("height");
            } else {
                d = 0.0d;
                d2 = 0.0d;
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("videoInfo");
            if (optJSONObject2 != null) {
                try {
                    double optDouble = optJSONObject2.optDouble(SnapAdConstants.KEY_X);
                    double optDouble2 = optJSONObject2.optDouble(SnapAdConstants.KEY_Y);
                    z = optBoolean;
                    double optDouble3 = optJSONObject2.optDouble("width");
                    double optDouble4 = optJSONObject2.optDouble("height");
                    if (df.Jjt(optJSONObject2)) {
                        d3 = d2;
                        wd.EW((float) optJSONObject2.optDouble("borderRadiusTopLeft"));
                        wd.NP((float) optJSONObject2.optDouble("borderRadiusTopRight"));
                        wd.lc((float) optJSONObject2.optDouble("borderRadiusBottomLeft"));
                        wd.Zd((float) optJSONObject2.optDouble("borderRadiusBottomRight"));
                    } else {
                        d3 = d2;
                    }
                    wd.lc(optDouble);
                    wd.Zd(optDouble2);
                    wd.oA(optDouble3);
                    wd.bTk(optDouble4);
                } catch (Exception unused) {
                    i = 101;
                    df = this;
                    wd.NP(i);
                    wd.EW(dZO.EW(i));
                    df.du.EW(wd);
                }
            } else {
                z = optBoolean;
                d3 = d2;
            }
            try {
                String optString = jSONObject.optString("msg", dZO.EW(101));
                int optInt = jSONObject.optInt("code", 101);
                wd.EW(z);
                wd.EW(d);
                wd.NP(d3);
                wd.EW(optString);
                wd.NP(optInt);
                df = this;
                df.du.EW(wd);
                if (optJSONObject2 == null || (btk = df.kso) == null) {
                    return;
                }
                btk.EW(wd);
            } catch (Exception unused2) {
                df = this;
                i = 101;
                wd.NP(i);
                wd.EW(dZO.EW(i));
                df.du.EW(wd);
            }
        } catch (Exception unused3) {
        }
    }

    public void lc(int i) {
        com.bytedance.sdk.openadsdk.core.seu.Wd wd = this.fg;
        if (wd != null) {
            wd.NP(i);
        }
    }

    public void oIF(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.EW Ax;
        if (jSONObject == null) {
            return;
        }
        int optInt = jSONObject.optInt("index");
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.PS;
        if (!(utC instanceof com.bytedance.sdk.openadsdk.core.model.du) || (Ax = ((com.bytedance.sdk.openadsdk.core.model.du) utC).Ax()) == null) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.core.model.UtC> lc2 = Ax.lc();
        if (optInt < 0 || optInt >= lc2.size()) {
            return;
        }
        EW(lc2.get(optInt), this.vWG, false);
        com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np = this.oKp;
        if (np != null) {
            np.Zd();
        }
    }

    private JSONObject lc(com.bytedance.sdk.openadsdk.core.model.UtC utC) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", "1");
        jSONObject2.put(BidResponsedEx.KEY_CID, utC.VdK());
        jSONObject2.put("req_id", utC.xU());
        jSONObject2.put("ad_id", utC.QK());
        jSONObject2.put("log_extra", utC.yh());
        jSONObject2.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.dms.YeO().AVU());
        jSONObject.put("ad_info", jSONObject2);
        jSONObject.put("endcard_creative", utC.Rif());
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(com.bytedance.sdk.openadsdk.core.seu.Wd wd, JSONObject jSONObject) {
        if (wd != null && jSONObject != null) {
            try {
                wd.EW(jSONObject.optBoolean(CampaignEx.JSON_NATIVE_VIDEO_MUTE, false));
            } catch (Exception unused) {
            }
        }
    }

    public com.bytedance.sdk.component.EW.PS EW() {
        return this.Uo;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009c A[Catch: Exception -> 0x00c0, TryCatch #0 {Exception -> 0x00c0, blocks: (B:7:0x000f, B:10:0x0017, B:12:0x001d, B:21:0x005b, B:23:0x0074, B:25:0x008c, B:29:0x0095, B:31:0x009c, B:33:0x00a2, B:35:0x00b2, B:38:0x00bd, B:22:0x0068), top: B:41:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject NP(com.bytedance.sdk.openadsdk.core.model.UtC r10) {
        /*
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            com.bytedance.sdk.openadsdk.core.settings.bTk r1 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            if (r1 != 0) goto Lc
            return r0
        Lc:
            r1 = 0
            if (r10 == 0) goto L14
            int r2 = r10.KO()     // Catch: java.lang.Exception -> Lc0
            goto L15
        L14:
            r2 = 0
        L15:
            if (r10 == 0) goto L1c
            int r3 = r10.Kps()     // Catch: java.lang.Exception -> Lc0
            goto L1d
        L1c:
            r3 = 0
        L1d:
            com.bytedance.sdk.openadsdk.core.settings.bTk r4 = com.bytedance.sdk.openadsdk.core.PS.Zd()     // Catch: java.lang.Exception -> Lc0
            java.lang.String r5 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lc0
            int r4 = r4.AJB(r5)     // Catch: java.lang.Exception -> Lc0
            com.bytedance.sdk.openadsdk.core.settings.bTk r5 = com.bytedance.sdk.openadsdk.core.PS.Zd()     // Catch: java.lang.Exception -> Lc0
            java.lang.String r6 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lc0
            int r5 = r5.du(r6)     // Catch: java.lang.Exception -> Lc0
            com.bytedance.sdk.openadsdk.core.settings.bTk r6 = com.bytedance.sdk.openadsdk.core.PS.Zd()     // Catch: java.lang.Exception -> Lc0
            java.lang.String r7 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lc0
            boolean r6 = r6.bTk(r7)     // Catch: java.lang.Exception -> Lc0
            com.bytedance.sdk.openadsdk.core.settings.bTk r7 = com.bytedance.sdk.openadsdk.core.PS.Zd()     // Catch: java.lang.Exception -> Lc0
            java.lang.String r8 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lc0
            int r7 = r7.dms(r8)     // Catch: java.lang.Exception -> Lc0
            r8 = 1
            if (r7 != r8) goto L52
            r7 = 1
            goto L53
        L52:
            r7 = 0
        L53:
            r9 = 7
            if (r3 == r9) goto L68
            r9 = 8
            if (r3 != r9) goto L5b
            goto L68
        L5b:
            com.bytedance.sdk.openadsdk.core.settings.bTk r3 = com.bytedance.sdk.openadsdk.core.PS.Zd()     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lc0
            boolean r2 = r3.lc(r2)     // Catch: java.lang.Exception -> Lc0
            goto L74
        L68:
            com.bytedance.sdk.openadsdk.core.settings.bTk r3 = com.bytedance.sdk.openadsdk.core.PS.Zd()     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> Lc0
            boolean r2 = r3.PS(r2)     // Catch: java.lang.Exception -> Lc0
        L74:
            java.lang.String r3 = "voice_control"
            r0.put(r3, r2)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = "rv_skip_time"
            r0.put(r2, r4)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = "fv_skip_show"
            r0.put(r2, r6)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = "iv_skip_time"
            r0.put(r2, r5)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = "show_dislike"
            if (r10 == 0) goto L94
            boolean r3 = r10.YG()     // Catch: java.lang.Exception -> Lc0
            if (r3 == 0) goto L94
            r3 = 1
            goto L95
        L94:
            r3 = 0
        L95:
            r0.put(r2, r3)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = "video_adaptation"
            if (r10 == 0) goto La1
            int r3 = r10.MsH()     // Catch: java.lang.Exception -> Lc0
            goto La2
        La1:
            r3 = 0
        La2:
            r0.put(r2, r3)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = "skip_change_to_close"
            r0.put(r2, r7)     // Catch: java.lang.Exception -> Lc0
            java.lang.String r2 = "bar_render_platform"
            boolean r10 = r10.eO()     // Catch: java.lang.Exception -> Lc0
            if (r10 == 0) goto Lbd
            com.bytedance.sdk.openadsdk.core.settings.bTk r10 = com.bytedance.sdk.openadsdk.core.settings.dms.YeO()     // Catch: java.lang.Exception -> Lc0
            boolean r10 = r10.TTc()     // Catch: java.lang.Exception -> Lc0
            if (r10 == 0) goto Lbd
            r1 = 1
        Lbd:
            r0.put(r2, r1)     // Catch: java.lang.Exception -> Lc0
        Lc0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.DF.NP(com.bytedance.sdk.openadsdk.core.model.UtC):org.json.JSONObject");
    }

    public DF EW(com.bytedance.sdk.openadsdk.Zd.Zd.oA oAVar) {
        this.jio = oAVar;
        return this;
    }

    public DF EW(boolean z) {
        this.NP = z;
        return this;
    }

    public DF EW(View view) {
        this.YB = new WeakReference<>(view);
        return this;
    }

    public DF EW(int i) {
        this.Jjt = i;
        return this;
    }

    public DF EW(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        this.PS = utC;
        if (utC != null) {
            this.UtC = utC.fYV();
        }
        return this;
    }

    public DF EW(com.bytedance.sdk.openadsdk.ypP.NP np) {
        this.MsH = np;
        return this;
    }

    public DF EW(com.bytedance.sdk.openadsdk.ypP.seu seuVar) {
        this.KW = seuVar;
        return this;
    }

    public DF EW(Map<String, Object> map) {
        this.EW = map;
        return this;
    }

    public DF EW(com.bytedance.sdk.component.adexpress.NP.YB yb) {
        this.du = yb;
        return this;
    }

    public DF EW(com.bytedance.sdk.openadsdk.core.seu.Wd wd) {
        this.fg = wd;
        return this;
    }

    public DF EW(com.bytedance.sdk.openadsdk.core.NP.Zd zd) {
        this.PVN = zd;
        return this;
    }

    public DF EW(JSONObject jSONObject) {
        this.phC = jSONObject;
        return this;
    }

    public DF EW(com.bytedance.sdk.openadsdk.ypP.EW ew) {
        this.rHn = ew;
        return this;
    }

    public DF EW(com.bytedance.sdk.openadsdk.ypP.oA oAVar) {
        this.fH = oAVar;
        return this;
    }

    public DF EW(com.bytedance.sdk.openadsdk.ypP.Zd zd) {
        this.rkJ = zd;
        return this;
    }

    public DF EW(List<com.bytedance.sdk.openadsdk.core.model.UtC> list) {
        this.DF = list;
        return this;
    }

    public void Zd(boolean z) {
        this.pi = z;
    }

    public DF EW(com.bytedance.sdk.openadsdk.ypP.bTk btk) {
        this.kso = btk;
        return this;
    }

    public static void EW(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.UtC utC) throws Exception {
        String QK = utC.QK();
        if (!TextUtils.isEmpty(QK)) {
            jSONObject.put(BidResponsedEx.KEY_CID, QK);
        }
        String yh = utC.yh();
        if (!TextUtils.isEmpty(yh)) {
            jSONObject.put("log_extra", yh);
        }
        String NG = utC.NG();
        if (!TextUtils.isEmpty(NG)) {
            jSONObject.put(DownloadModel.DOWNLOAD_URL, NG);
        }
        jSONObject.put("dc", TextUtils.isEmpty(PS.Zd().Uo()) ? PS.Zd().Uo() : "SG");
        jSONObject.put("language", ypP.NP());
        jSONObject.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.dms.YeO().AVU());
    }

    public static JSONArray NP(List<com.bytedance.sdk.openadsdk.core.model.UtC> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(list.get(i).Xlf());
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            du(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public void NP(@NonNull final Uri uri) {
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if ("private".equals(host) || "dispatch_message".equals(host)) {
                    seu(uri.toString());
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW(new com.bytedance.sdk.component.dZO.dZO("log_event_handleUri") { // from class: com.bytedance.sdk.openadsdk.core.DF.9
                @Override // java.lang.Runnable
                public void run() {
                    long j;
                    String str;
                    String queryParameter = uri.getQueryParameter("category");
                    String queryParameter2 = uri.getQueryParameter(Format.Fields.TAG);
                    DF.this.vWG = queryParameter2;
                    String queryParameter3 = uri.getQueryParameter("label");
                    if (!DF.this.dZO(queryParameter3)) {
                        return;
                    }
                    long j2 = 0;
                    try {
                        j = Long.parseLong(uri.getQueryParameter("value"));
                    } catch (Exception unused) {
                        j = 0;
                    }
                    try {
                        j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
                    } catch (Exception unused2) {
                    }
                    long j3 = j2;
                    String queryParameter4 = uri.getQueryParameter("extra");
                    JSONObject jSONObject = null;
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(queryParameter4);
                            try {
                                jSONObject2.putOpt("ua_policy", Integer.valueOf(DF.this.Jjt));
                            } catch (Exception unused3) {
                            }
                            jSONObject = jSONObject2;
                        } catch (Exception unused4) {
                        }
                    }
                    if ("click".equals(queryParameter3)) {
                        jSONObject = DF.this.fg(jSONObject);
                    }
                    if (!"landing_perf_error".equals(queryParameter3) && !"landing_perf_stats".equals(queryParameter3)) {
                        str = DF.this.EW(queryParameter2, queryParameter3);
                    } else {
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            for (String str2 : uri.getQueryParameterNames()) {
                                try {
                                    if ("extra".equals(str2)) {
                                        jSONObject3.put("ad_extra_data", new JSONObject(uri.getQueryParameter(str2)).optString("ad_extra_data"));
                                    } else {
                                        jSONObject3.put(str2, uri.getQueryParameter(str2));
                                    }
                                } catch (Exception unused5) {
                                }
                            }
                            str = DF.this.bTk;
                            jSONObject = jSONObject3;
                        } catch (Exception unused6) {
                            return;
                        }
                    }
                    com.bytedance.sdk.openadsdk.Zd.lc.EW(DF.this.PS, queryParameter, str, queryParameter3, j, j3, jSONObject, com.bytedance.sdk.openadsdk.core.model.Mw.Zd(DF.this.PS));
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x034f, code lost:
        if (r3 != null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0351, code lost:
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x039c, code lost:
        if (r3 != null) goto L69;
     */
    @com.bytedance.JProtect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject EW(com.bytedance.sdk.openadsdk.core.DF.NP r23, int r24) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.DF.EW(com.bytedance.sdk.openadsdk.core.DF$NP, int):org.json.JSONObject");
    }

    private void EW(JSONObject jSONObject, boolean z, String str) {
        com.bytedance.sdk.openadsdk.core.widget.bTk btk;
        if (z) {
            try {
                String optString = jSONObject.optString("ad_extra_data");
                if (TextUtils.isEmpty(optString) || new JSONObject(optString).optInt("agg_request_type", -1) != 1 || !"click".equals(str) || (btk = this.oIF) == null) {
                    return;
                }
                btk.EW();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.AndroidObject", "callAggClickListener faile", th);
            }
        }
    }

    private boolean EW(JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        int i;
        String str2;
        if (jSONObject != null) {
            i = jSONObject.optInt("landingStyle");
            str = jSONObject.optString("url");
            str2 = jSONObject.optString("fallback_url");
        } else {
            str = null;
            i = -1;
            str2 = null;
        }
        boolean z = false;
        if (i == 1) {
            if (!com.bytedance.sdk.component.utils.Jjt.EW(str)) {
                try {
                    jSONObject2.put("invalid_url", 1);
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.ypP.EW("TTAD.AndroidObject", "handleUrl, EX1->: ", e);
                }
                return z;
            }
        } else if (i == 2) {
            try {
                if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    jSONObject2.put("empty_url", 1);
                } else if (!com.bytedance.sdk.component.utils.Jjt.EW(str2)) {
                    jSONObject2.put("invalid_url", 1);
                }
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.AndroidObject", "handleUrl, EX2->: ", e2);
            }
            return z;
        }
        z = true;
        return z;
    }

    private void EW(String str, boolean z) {
        if (this.jio == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            this.jio.EW(str);
        } else {
            this.jio.NP(str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oA.NP
    public void EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt(SiteExtractLog.INFO_TIME);
            String optString = jSONObject.optString("flag");
            com.bytedance.sdk.openadsdk.core.seu.Wd wd = this.fg;
            if (wd != null) {
                wd.EW(optInt, optString);
            }
        } catch (JSONException unused) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.AndroidObject", "requestPauseVideo json exception");
        }
    }

    private void EW(final NP np, final JSONObject jSONObject) {
        if (np == null) {
            return;
        }
        try {
            EW(np.Zd, new com.bytedance.sdk.openadsdk.ypP.lc() { // from class: com.bytedance.sdk.openadsdk.core.DF.6
                @Override // com.bytedance.sdk.openadsdk.ypP.lc
                public void EW(boolean z, List<com.bytedance.sdk.openadsdk.core.model.UtC> list) {
                    if (z) {
                        try {
                            jSONObject.put("creatives", DF.NP(list));
                            DF.this.NP(np.NP, jSONObject);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    DF.this.NP(np.NP, jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @JProtect
    private boolean EW(String str, int i, com.bytedance.sdk.openadsdk.core.model.Wd wd) {
        HashMap<String, AJB> hashMap;
        if (TextUtils.isEmpty(str) || (hashMap = this.MP) == null || hashMap.get(str) == null) {
            return false;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:4:0x0003, B:6:0x000c, B:9:0x0015, B:11:0x0031, B:17:0x003f, B:19:0x0043, B:21:0x004a, B:22:0x004e, B:24:0x0054, B:25:0x0062, B:16:0x003c, B:27:0x0071), top: B:31:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:4:0x0003, B:6:0x000c, B:9:0x0015, B:11:0x0031, B:17:0x003f, B:19:0x0043, B:21:0x004a, B:22:0x004e, B:24:0x0054, B:25:0x0062, B:16:0x003c, B:27:0x0071), top: B:31:0x0003 }] */
    @com.bytedance.JProtect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(org.json.JSONObject r8, final com.bytedance.sdk.openadsdk.ypP.lc r9) {
        /*
            r7 = this;
            if (r9 != 0) goto L3
            return
        L3:
            com.bytedance.sdk.openadsdk.core.DF$7 r0 = new com.bytedance.sdk.openadsdk.core.DF$7     // Catch: java.lang.Exception -> L3a
            r0.<init>()     // Catch: java.lang.Exception -> L3a
            com.bytedance.sdk.openadsdk.core.model.UtC r9 = r7.PS     // Catch: java.lang.Exception -> L3a
            if (r9 == 0) goto L71
            java.lang.String r9 = r7.ypP     // Catch: java.lang.Exception -> L3a
            boolean r9 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Exception -> L3a
            if (r9 == 0) goto L15
            goto L71
        L15:
            com.bytedance.sdk.openadsdk.core.model.UtC r9 = r7.PS     // Catch: java.lang.Exception -> L3a
            int r9 = r9.Kps()     // Catch: java.lang.Exception -> L3a
            com.bytedance.sdk.openadsdk.core.model.UtC r1 = r7.PS     // Catch: java.lang.Exception -> L3a
            com.bytedance.sdk.openadsdk.AdSlot r1 = r1.DF()     // Catch: java.lang.Exception -> L3a
            com.bytedance.sdk.openadsdk.core.model.fg r2 = new com.bytedance.sdk.openadsdk.core.model.fg     // Catch: java.lang.Exception -> L3a
            r2.<init>()     // Catch: java.lang.Exception -> L3a
            r3 = 1
            r2.bTk = r3     // Catch: java.lang.Exception -> L3a
            com.bytedance.sdk.openadsdk.core.model.UtC r3 = r7.PS     // Catch: java.lang.Exception -> L3a
            com.bytedance.sdk.openadsdk.core.model.UtC$EW r3 = r3.Uo()     // Catch: java.lang.Exception -> L3a
            if (r3 != 0) goto L3c
            com.bytedance.sdk.openadsdk.core.model.UtC r3 = r7.PS     // Catch: java.lang.Exception -> L3a
            com.bytedance.sdk.openadsdk.core.model.XiW r3 = r3.uZU()     // Catch: java.lang.Exception -> L3a
            if (r3 == 0) goto L3f
            goto L3c
        L3a:
            r8 = move-exception
            goto L77
        L3c:
            r3 = 2
            r2.dZO = r3     // Catch: java.lang.Exception -> L3a
        L3f:
            org.json.JSONObject r3 = r7.UtC     // Catch: java.lang.Exception -> L3a
            if (r3 != 0) goto L48
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3a
            r3.<init>()     // Catch: java.lang.Exception -> L3a
        L48:
            if (r8 == 0) goto L62
            java.util.Iterator r4 = r8.keys()     // Catch: java.lang.Exception -> L3a
        L4e:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Exception -> L3a
            if (r5 == 0) goto L62
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Exception -> L3a
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L3a
            java.lang.Object r6 = r8.opt(r5)     // Catch: java.lang.Exception -> L3a
            r3.put(r5, r6)     // Catch: java.lang.Exception -> L3a
            goto L4e
        L62:
            r2.oIF = r3     // Catch: java.lang.Exception -> L3a
            com.bytedance.sdk.openadsdk.core.du r8 = com.bytedance.sdk.openadsdk.core.PS.lc()     // Catch: java.lang.Exception -> L3a
            com.bytedance.sdk.openadsdk.core.DF$8 r3 = new com.bytedance.sdk.openadsdk.core.DF$8     // Catch: java.lang.Exception -> L3a
            r3.<init>()     // Catch: java.lang.Exception -> L3a
            r8.EW(r1, r2, r9, r3)     // Catch: java.lang.Exception -> L3a
            return
        L71:
            r8 = 0
            r9 = 0
            r0.EW(r8, r9)     // Catch: java.lang.Exception -> L3a
            return
        L77:
            java.lang.String r9 = "TTAD.AndroidObject"
            java.lang.String r0 = "get ads error"
            com.bytedance.sdk.component.utils.ypP.EW(r9, r0, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.DF.EW(org.json.JSONObject, com.bytedance.sdk.openadsdk.ypP.lc):void");
    }

    public boolean EW(Uri uri) {
        if (uri == null) {
            return false;
        }
        if ("bytedance".equals(uri.getScheme())) {
            return dZO.containsKey(uri.getHost());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String EW(String str, String str2) {
        if (com.bytedance.sdk.openadsdk.core.model.Mw.Zd(this.PS)) {
            if ("show".equals(str2)) {
                return com.bytedance.sdk.openadsdk.utils.WDI.EW(this.dms);
            }
            return "aggregate_page";
        } else if (com.bytedance.sdk.openadsdk.core.model.rHn.oA(this.PS)) {
            return this.bTk;
        } else {
            if (this.MsH != null) {
                return com.bytedance.sdk.openadsdk.utils.WDI.EW(this.dms);
            }
            return this.du == null ? com.bytedance.sdk.openadsdk.utils.WDI.NP(this.dms) : str;
        }
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof NP) {
                try {
                    EW((NP) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.AJB.NP
    public void EW(String str, JSONObject jSONObject) {
        lc(str, jSONObject);
    }

    private void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.NP.EW ew = new com.bytedance.sdk.openadsdk.core.NP.EW(PS.EW(), utC, str, this.dms);
        ew.EW(com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF.EW(PS.EW(), utC, str));
        if (!z) {
            ew.EW(false);
        }
        ew.onClick(null);
    }

    public void EW(JSONObject jSONObject, String str) {
        com.bytedance.sdk.openadsdk.core.seu.Wd wd = this.fg;
        if (wd != null) {
            wd.EW(str, jSONObject);
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np) {
        this.oKp = np;
    }

    public void EW(EW ew) {
        this.XDO = ew;
    }
}
