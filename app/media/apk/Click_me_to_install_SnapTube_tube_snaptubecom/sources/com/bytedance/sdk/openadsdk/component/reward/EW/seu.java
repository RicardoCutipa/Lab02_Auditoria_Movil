package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.HomeWatcherReceiver;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.du.oIF;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class seu implements Handler.Callback, com.bytedance.sdk.openadsdk.ypP.oIF {
    private static final oIF.EW AJB = new oIF.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.seu.1
        @Override // com.bytedance.sdk.openadsdk.du.oIF.EW
        public void EW(String str, String str2, Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW(str, str2, th);
        }
    };
    private final EW Jjt;
    private UtC PS;
    private com.bytedance.sdk.openadsdk.du.dZO Ps;
    private final String Wd;
    private boolean XiW;
    private volatile boolean YB;
    private boolean dZO;
    @NonNull
    private final com.bytedance.sdk.openadsdk.core.model.UtC dms;
    private com.bytedance.sdk.openadsdk.core.widget.YB du;
    private volatile boolean fH;
    private HomeWatcherReceiver phC;
    private boolean rHn;
    private boolean rkJ;
    private boolean seu;
    private final Activity ypP;
    protected final AtomicBoolean EW = new AtomicBoolean(false);
    private final Handler Mw = new Handler(this);
    boolean NP = false;
    boolean lc = false;
    long Zd = 0;
    int oA = 0;
    int bTk = 0;
    int oIF = 0;
    private int UtC = 1;
    private boolean fg = true;
    private final com.bytedance.sdk.openadsdk.ypP.Zd PVN = new com.bytedance.sdk.openadsdk.ypP.Zd() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.seu.8
        @Override // com.bytedance.sdk.openadsdk.ypP.Zd
        public void EW(int i) {
        }

        @Override // com.bytedance.sdk.openadsdk.ypP.Zd
        public void NP() {
        }

        @Override // com.bytedance.sdk.openadsdk.ypP.Zd
        public void EW() {
            if (!seu.this.Jjt.uZU.isFinishing() && seu.this.Jjt.NP.Bp() && rHn.Mw(seu.this.Jjt.NP)) {
                seu.this.Mw.removeMessages(800);
                seu.this.Mw.sendMessage(seu.EW(1, 0));
            }
        }
    };

    public seu(EW ew) {
        this.dZO = true;
        this.Jjt = ew;
        this.ypP = ew.uZU;
        this.Wd = ew.oA;
        com.bytedance.sdk.openadsdk.core.model.UtC utC = ew.NP;
        this.dms = utC;
        this.dZO = rHn.oIF(utC);
    }

    private boolean Ps() {
        if (this.du == null) {
            return false;
        }
        if (this.dms.Bp() && rHn.UtC(this.dms)) {
            this.du.NP(this.dms, this.UtC);
            return true;
        }
        this.du.lc();
        return false;
    }

    public static /* synthetic */ com.bytedance.sdk.openadsdk.du.Zd du() {
        return fg();
    }

    @NonNull
    private static com.bytedance.sdk.openadsdk.du.Zd fg() {
        String bTk = com.bytedance.sdk.openadsdk.common.NP.bTk();
        bTk.hashCode();
        char c = 65535;
        switch (bTk.hashCode()) {
            case 1653:
                if (bTk.equals("2g")) {
                    c = 0;
                    break;
                }
                break;
            case 1684:
                if (bTk.equals("3g")) {
                    c = 1;
                    break;
                }
                break;
            case 1715:
                if (bTk.equals("4g")) {
                    c = 2;
                    break;
                }
                break;
            case 1746:
                if (bTk.equals("5g")) {
                    c = 3;
                    break;
                }
                break;
            case 3649301:
                if (bTk.equals("wifi")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return com.bytedance.sdk.openadsdk.du.Zd.TYPE_2G;
            case 1:
                return com.bytedance.sdk.openadsdk.du.Zd.TYPE_3G;
            case 2:
                return com.bytedance.sdk.openadsdk.du.Zd.TYPE_4G;
            case 3:
                return com.bytedance.sdk.openadsdk.du.Zd.TYPE_5G;
            case 4:
                return com.bytedance.sdk.openadsdk.du.Zd.TYPE_WIFI;
            default:
                return com.bytedance.sdk.openadsdk.du.Zd.TYPE_UNKNOWN;
        }
    }

    private void phC() {
        if (!this.dZO) {
            return;
        }
        this.du = (com.bytedance.sdk.openadsdk.core.widget.YB) this.Jjt.vWG.findViewById(com.bytedance.sdk.openadsdk.utils.dms.zFT);
    }

    private String rHn() {
        String str;
        String str2;
        String rkJ = com.bytedance.sdk.openadsdk.core.PS.Zd().rkJ();
        if (!TextUtils.isEmpty(rkJ) && this.dms.XN() != null) {
            String NP = this.dms.XN().NP();
            double Zd = this.dms.XN().Zd();
            int oA = this.dms.XN().oA();
            if (this.dms.vx() != null && !TextUtils.isEmpty(this.dms.vx().EW())) {
                str = this.dms.vx().EW();
            } else {
                str = "";
            }
            String QK = this.dms.QK();
            String lc = this.dms.XN().lc();
            String EW = this.dms.XN().EW();
            String NP2 = this.dms.XN().NP();
            String OfG = this.dms.OfG();
            StringBuilder sb = new StringBuilder();
            sb.append("appname=");
            sb.append(URLEncoder.encode(NP));
            sb.append("&stars=");
            sb.append(Zd);
            sb.append("&comments=");
            sb.append(oA);
            sb.append("&icon=");
            sb.append(URLEncoder.encode(str));
            sb.append("&downloading=true&id=");
            sb.append(URLEncoder.encode(QK));
            sb.append("&packageName=");
            sb.append(URLEncoder.encode(lc));
            sb.append("&downloadUrl=");
            sb.append(URLEncoder.encode(EW));
            sb.append("&name=");
            sb.append(URLEncoder.encode(NP2));
            sb.append("&orientation=");
            if (this.UtC == 1) {
                str2 = SnapAdConstants.VALUE_ORI_PORTRAIT;
            } else {
                str2 = SnapAdConstants.VALUE_ORI_LANDSCAPE;
            }
            sb.append(str2);
            sb.append("&apptitle=");
            sb.append(URLEncoder.encode(OfG));
            return rkJ + "?" + ((Object) sb);
        }
        return rkJ;
    }

    public int AJB() {
        return this.oA;
    }

    public boolean Jjt() {
        return this.fH;
    }

    public boolean Mw() {
        return this.rkJ;
    }

    public boolean PS() {
        com.bytedance.sdk.openadsdk.core.widget.YB yb = this.du;
        if (yb != null && yb.isShown()) {
            return true;
        }
        return false;
    }

    public com.bytedance.sdk.openadsdk.du.dZO UtC() {
        return this.Ps;
    }

    public com.bytedance.sdk.openadsdk.ypP.Zd Wd() {
        return this.PVN;
    }

    public void YB() {
        if (this.dZO && this.Ps != null && jio.Zd(this.Jjt.MP.AJB())) {
            this.Ps.lc(true);
        }
    }

    public boolean dZO() {
        return this.YB;
    }

    public void dms() {
        if (!this.dZO) {
            return;
        }
        this.Mw.removeMessages(900);
        this.Mw.removeMessages(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        com.bytedance.sdk.openadsdk.core.widget.YB yb;
        UtC utC;
        int i = message.what;
        if (i == 900) {
            if (!this.YB || !rHn.UtC(this.Jjt.NP)) {
                return true;
            }
            int i2 = message.arg1;
            if (i2 > 0) {
                this.Jjt.WDI.Zd(true);
                int NP = this.Jjt.rkJ.NP(i2);
                if (NP == i2) {
                    this.Jjt.WDI.EW(String.valueOf(i2), null);
                } else if (NP > 0) {
                    this.Jjt.WDI.EW(String.valueOf(i2), String.format(com.bytedance.sdk.component.utils.du.EW(this.Jjt.uZU.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(NP)));
                } else if (rHn.dZO(this.dms) && !Jjt()) {
                    this.Jjt.WDI.EW(String.valueOf(i2), com.bytedance.sdk.component.utils.du.EW(this.Jjt.uZU.getApplicationContext(), "tt_reward_screen_skip_tx"));
                    this.Jjt.WDI.oA(true);
                } else {
                    this.Jjt.du.set(true);
                    this.Jjt.gJT.Jjt();
                }
                Message obtain = Message.obtain();
                obtain.what = 900;
                obtain.arg1 = i2 - 1;
                this.Mw.sendMessageDelayed(obtain, 1000L);
                oA(i2);
            } else {
                if (rHn.dZO(this.dms) && (!rHn.rHn(this.dms) || !this.Jjt.rkJ.oIF())) {
                    this.Jjt.WDI.lc();
                    this.Jjt.WDI.oA(true);
                } else {
                    this.Jjt.WDI.Zd(false);
                    this.Jjt.du.set(true);
                    this.Jjt.gJT.Jjt();
                }
                if (!this.seu) {
                    this.rkJ = true;
                }
            }
            this.Jjt.qcH.Wd();
        } else if (i != 800 || ((yb = this.du) != null && (!yb.isShown() || this.du.Zd()))) {
            return true;
        } else {
            JSONObject jSONObject = new JSONObject();
            long j = 0;
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i3 = message.arg2;
                if (i3 != 0) {
                    jSONObject.put("remove_loading_page_reason", i3);
                }
                String ypP = rHn.ypP(this.dms);
                EW ew = this.Jjt;
                if (ew != null && (utC = ew.MP) != null) {
                    String rkJ = utC.rkJ();
                    if (!TextUtils.isEmpty(rkJ)) {
                        ypP = rkJ;
                    }
                }
                jSONObject.put("playable_url", ypP);
                com.bytedance.sdk.openadsdk.core.widget.YB yb2 = this.du;
                if (yb2 != null) {
                    j = yb2.getDisplayDuration();
                }
                jSONObject.put(IntentUtil.DURATION, j);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFPM", "handleMessage json error", e);
            }
            long j2 = j;
            EW ew2 = this.Jjt;
            com.bytedance.sdk.openadsdk.Zd.lc.EW(ew2.NP, ew2.oA, "remove_loading_page", jSONObject, j2);
            this.Mw.removeMessages(800);
            if (!this.ypP.isFinishing()) {
                this.Jjt.rkJ.oA();
            }
        }
        return true;
    }

    public void oIF() {
        int i;
        if (!this.dZO || this.du.isShown()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.YB yb = this.du;
        if (yb != null) {
            yb.NP(this.dms, this.UtC);
            if (this.Jjt.MP.AJB() != null) {
                i = this.Jjt.MP.AJB().getProgress();
            } else {
                i = 0;
            }
            this.du.setProgress(i);
        }
        com.bytedance.sdk.openadsdk.du.dZO dzo = this.Ps;
        if (dzo != null) {
            dzo.KW();
        }
    }

    public int seu() {
        return this.bTk;
    }

    public void ypP() {
        if (!this.dZO) {
            return;
        }
        com.bytedance.sdk.openadsdk.du.dZO dzo = this.Ps;
        if (dzo != null) {
            dzo.lc(false);
        }
        this.Mw.removeMessages(900);
    }

    public void NP(int i) {
        if (this.dZO) {
            if (i == 5) {
                this.seu = true;
                if (rHn.rHn(this.dms)) {
                    this.Mw.removeMessages(900);
                    this.Jjt.pi.sendEmptyMessage(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
                }
            }
            this.Mw.sendMessage(EW(i, 0));
        }
    }

    public void Zd() {
        if (this.dZO) {
            try {
                HomeWatcherReceiver homeWatcherReceiver = new HomeWatcherReceiver();
                this.phC = homeWatcherReceiver;
                homeWatcherReceiver.EW(new HomeWatcherReceiver.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.seu.7
                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.EW
                    public void EW() {
                        seu.this.lc = true;
                    }

                    @Override // com.bytedance.sdk.component.utils.HomeWatcherReceiver.EW
                    public void NP() {
                        seu.this.lc = true;
                    }
                });
                this.ypP.getApplicationContext().registerReceiver(this.phC, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            } catch (Throwable unused) {
            }
        }
    }

    public void bTk() {
        com.bytedance.sdk.openadsdk.du.dZO dzo;
        com.bytedance.sdk.openadsdk.utils.YB yb;
        if (this.dZO) {
            if (!rHn.dZO(this.dms) && this.du.isShown() && (yb = this.Jjt.XS) != null) {
                yb.EW(seu() * 1000);
            }
            if (rHn.du(this.dms) && this.du.isShown()) {
                EW ew = this.Jjt;
                ew.jio.NP(ew.gJT);
            }
            com.bytedance.sdk.openadsdk.core.widget.YB yb2 = this.du;
            if (yb2 != null) {
                yb2.lc();
            }
            if (this.EW.getAndSet(true)) {
                return;
            }
            if (this.Jjt.MP.Uo() && (dzo = this.Ps) != null) {
                dzo.EW(1);
            }
            if (rHn.oIF(this.dms) && rHn.rHn(this.dms)) {
                UtC utC = this.Jjt.MP;
                if (utC != null && !utC.Uo()) {
                    int i = !this.Jjt.MP.UtC() ? 2 : 3;
                    com.bytedance.sdk.openadsdk.du.dZO dzo2 = this.Ps;
                    if (dzo2 != null) {
                        dzo2.EW(i);
                    }
                    if (rHn.UtC(this.Jjt.NP)) {
                        EW ew2 = this.Jjt;
                        int i2 = ew2.bTk;
                        com.bytedance.sdk.openadsdk.core.model.UtC utC2 = ew2.NP;
                        EW(i2, utC2, utC2.oO());
                        oA();
                        this.Jjt.qcH.YB();
                    }
                    this.Jjt.jio.EW(false);
                    this.Jjt.MP.jio();
                    this.fH = true;
                    this.Jjt.WDI.lc(false);
                    this.Jjt.DF.EW(true);
                    this.Jjt.oKp = true;
                    if (rHn.du(this.dms)) {
                        this.Mw.removeMessages(900);
                        this.Jjt.WDI.Zd(false);
                        rkJ rkj = this.Jjt.pi;
                        if (rkj != null) {
                            rkj.removeMessages(1);
                            this.Jjt.pi.sendEmptyMessageDelayed(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, 1000L);
                        }
                    }
                    com.bytedance.sdk.openadsdk.du.dZO dzo3 = this.Ps;
                    if (dzo3 != null) {
                        dzo3.lc(true);
                        return;
                    }
                    return;
                }
                EW ew3 = this.Jjt;
                ew3.jio.EW(ew3.gJT);
            }
        }
    }

    public void lc() {
        if (this.dZO && !this.XiW) {
            this.XiW = true;
            lc(false);
            EW(this.ypP.getApplicationContext());
            com.bytedance.sdk.openadsdk.du.dZO dzo = this.Ps;
            if (dzo != null) {
                dzo.WDI();
            }
            this.Mw.removeCallbacksAndMessages(null);
            DeviceUtils.AudioInfoReceiver.NP(this);
        }
    }

    public void oA() {
        if (this.dZO && this.Zd <= 0) {
            this.Zd = System.currentTimeMillis();
            Handler handler = this.Mw;
            handler.sendMessage(handler.obtainMessage(900, seu(), 0));
            lc(true);
        }
    }

    public static Message EW(int i, int i2) {
        Message obtain = Message.obtain();
        obtain.what = 800;
        obtain.arg1 = i;
        if (i == 3) {
            obtain.arg2 = i2;
        }
        return obtain;
    }

    public void EW() {
        if (this.dZO && !this.rHn) {
            this.rHn = true;
            EW ew = this.Jjt;
            this.PS = ew.MP;
            this.UtC = ew.eZ;
            phC();
            if (rHn.oIF(this.dms)) {
                DeviceUtils.AudioInfoReceiver.EW(this);
            }
            if (Ps() && rHn.UtC(this.dms) && rHn.Mw(this.dms)) {
                Handler handler = this.Mw;
                handler.sendMessageDelayed(handler.obtainMessage(800, 2, rHn.EW(2)), rHn.fg(this.dms) * 1000);
            }
        }
    }

    public int Zd(int i) {
        return this.oIF - (this.bTk - i);
    }

    public void oA(int i) {
        this.oA = i - 1;
    }

    public void NP() {
        if (this.dZO && !this.EW.getAndSet(true)) {
            this.PS.WDI();
            if (rHn.dZO(this.dms)) {
                this.PS.oIF();
            }
        }
    }

    public void Zd(boolean z) {
        com.bytedance.sdk.openadsdk.du.dZO dzo;
        if (this.dZO && (dzo = this.Ps) != null) {
            dzo.lc(z);
        }
    }

    public void oA(boolean z) {
        com.bytedance.sdk.openadsdk.du.dZO dzo;
        if (this.dZO && (dzo = this.Ps) != null) {
            dzo.EW(z);
        }
    }

    public void lc(int i) {
        com.bytedance.sdk.openadsdk.core.widget.YB yb;
        if (this.dZO && (yb = this.du) != null) {
            yb.setProgress(i);
        }
    }

    public void NP(boolean z) {
        if (this.dZO) {
            if (z) {
                try {
                    if (!TextUtils.isEmpty(this.PS.rkJ()) && this.PS.rHn() != 0) {
                        com.bytedance.sdk.openadsdk.Wd.lc.EW().EW(this.PS.rkJ(), this.PS.rHn(), this.PS.fH());
                    }
                } catch (Throwable unused) {
                }
            }
            if (z) {
                try {
                    if (TextUtils.isEmpty(this.PS.rkJ())) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.Wd.lc.EW().NP(this.PS.rkJ());
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public void lc(boolean z) {
        if (this.dZO) {
            this.YB = z;
            if (z) {
                return;
            }
            this.Mw.removeMessages(900);
        }
    }

    public void lc(String str) {
        com.bytedance.sdk.openadsdk.du.dZO dzo = this.Ps;
        if (dzo == null || !this.dZO) {
            return;
        }
        dzo.bTk(com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(this.dms));
        this.Ps.dZO(str);
    }

    public void NP(String str) {
        com.bytedance.sdk.openadsdk.du.dZO dzo = this.Ps;
        if (dzo != null) {
            if (!this.dZO) {
                return;
            }
            dzo.bTk(com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(this.dms));
            this.Ps.seu(str);
        }
        if (Jjt()) {
            this.Jjt.MP.Zd(true);
            this.Jjt.DF.EW(true);
            this.Jjt.oKp = true;
        }
    }

    public void EW(final com.bytedance.sdk.openadsdk.ypP.oA oAVar, boolean z) {
        com.bytedance.sdk.openadsdk.Wd.NP np;
        com.bytedance.sdk.component.EW.PS EW;
        com.bytedance.sdk.openadsdk.du.dZO oA;
        if (this.dZO && rHn.oIF(this.dms) && this.Jjt.ktR) {
            if (com.bytedance.sdk.openadsdk.core.seu.NP().PS()) {
                com.bytedance.sdk.openadsdk.du.oIF.EW(AJB);
            }
            com.bytedance.sdk.openadsdk.du.EW ew = new com.bytedance.sdk.openadsdk.du.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.seu.2
                @Override // com.bytedance.sdk.openadsdk.du.EW
                public void EW(int i, String str) {
                    super.EW(i, str);
                    if (seu.this.du == null || !seu.this.du.isShown()) {
                        return;
                    }
                    seu.this.Mw.sendMessage(seu.EW(3, rHn.EW(i)));
                }

                @Override // com.bytedance.sdk.openadsdk.du.EW
                public void NP() {
                    seu.this.Jjt.MP.ypP().lc(true);
                    com.bytedance.sdk.openadsdk.ypP.oA oAVar2 = oAVar;
                    if (oAVar2 != null) {
                        oAVar2.EW();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.du.EW
                public com.bytedance.sdk.openadsdk.du.Zd EW() {
                    return seu.du();
                }

                @Override // com.bytedance.sdk.openadsdk.du.EW
                public void EW(JSONObject jSONObject) {
                    com.bytedance.sdk.openadsdk.Zd.lc.NP(seu.this.dms, seu.this.Wd, "playable_track", jSONObject);
                }
            };
            com.bytedance.sdk.openadsdk.du.lc lcVar = new com.bytedance.sdk.openadsdk.du.lc() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.seu.3
                @Override // com.bytedance.sdk.openadsdk.du.lc
                public void EW(String str, JSONObject jSONObject) {
                    seu.this.Jjt.MP.ypP().EW(str, jSONObject);
                }
            };
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(BidResponsedEx.KEY_CID, this.dms.QK());
                jSONObject.put("log_extra", this.dms.yh());
                oA = com.bytedance.sdk.openadsdk.du.dZO.EW(com.bytedance.sdk.openadsdk.core.PS.EW(), this.Jjt.MP.AJB().getWebView(), lcVar, ew).oIF(this.Jjt.MP.rkJ()).oA(com.bytedance.sdk.openadsdk.common.NP.EW(com.bytedance.sdk.openadsdk.core.PS.EW())).EW(com.bytedance.sdk.openadsdk.common.NP.EW()).lc(jSONObject).EW("sdkEdition", com.bytedance.sdk.openadsdk.common.NP.lc()).NP(com.bytedance.sdk.openadsdk.common.NP.oA()).Zd(com.bytedance.sdk.openadsdk.common.NP.Zd()).Zd(false).EW(z).EW(rHn.fg(this.dms)).NP(rHn.fg(this.dms)).oA(rHn.UtC(this.dms));
                this.Ps = oA;
            } catch (Exception unused) {
                if (this.Ps == null) {
                    np = new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.seu.4
                        @Override // com.bytedance.sdk.openadsdk.Wd.NP
                        public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("PlayablePlugin_init").NP(jSONObject2.toString());
                        }
                    };
                }
            } catch (Throwable th) {
                if (this.Ps == null) {
                    com.bytedance.sdk.openadsdk.Wd.lc.EW("PlayablePlugin_init", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.seu.4
                        @Override // com.bytedance.sdk.openadsdk.Wd.NP
                        public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("PlayablePlugin_is_null", true);
                            return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("PlayablePlugin_init").NP(jSONObject2.toString());
                        }
                    });
                }
                throw th;
            }
            if (oA == null) {
                np = new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.seu.4
                    @Override // com.bytedance.sdk.openadsdk.Wd.NP
                    public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("PlayablePlugin_is_null", true);
                        return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("PlayablePlugin_init").NP(jSONObject2.toString());
                    }
                };
                com.bytedance.sdk.openadsdk.Wd.lc.EW("PlayablePlugin_init", false, np);
            }
            if (this.Ps != null && !TextUtils.isEmpty(rHn.YB(this.dms))) {
                this.Ps.lc(rHn.YB(this.dms));
            }
            com.bytedance.sdk.openadsdk.du.dZO dzo = this.Ps;
            if (dzo != null) {
                Set<String> YB = dzo.YB();
                final WeakReference weakReference = new WeakReference(this.Ps);
                for (String str : YB) {
                    if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (EW = this.Jjt.MP.ypP().EW()) != null) {
                        EW.EW(str, new com.bytedance.sdk.component.EW.oA<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.seu.5
                            @Override // com.bytedance.sdk.component.EW.oA
                            public JSONObject EW(@NonNull JSONObject jSONObject2, @NonNull com.bytedance.sdk.component.EW.bTk btk) {
                                try {
                                    com.bytedance.sdk.openadsdk.du.dZO dzo2 = (com.bytedance.sdk.openadsdk.du.dZO) weakReference.get();
                                    if (dzo2 == null) {
                                        return null;
                                    }
                                    return dzo2.Zd(EW(), jSONObject2);
                                } catch (Throwable unused2) {
                                    return null;
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    public void bTk(int i) {
        this.oA = i;
    }

    public void bTk(boolean z) {
        if (this.dZO && z && !this.Jjt.rkJ.oIF()) {
            com.bytedance.sdk.openadsdk.du.dZO dzo = this.Ps;
            if (dzo != null) {
                dzo.EW(1);
            }
            boolean UtC = rHn.UtC(this.dms);
            if ((UtC || rHn.rHn(this.dms)) && this.dms.Bp() && !rHn.Mw(this.dms)) {
                Handler handler = this.Mw;
                handler.sendMessageDelayed(handler.obtainMessage(800, 0, 0), 1000L);
            }
            if (UtC) {
                this.Jjt.rkJ.dZO();
                this.Jjt.MP.NP(true);
                this.Jjt.MP.lc(true);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), this.Jjt.NP, this.Wd, "py_loading_success");
            }
        }
    }

    public void EW(DownloadListener downloadListener) {
        com.bytedance.sdk.component.seu.Zd YB;
        if (this.dZO && (YB = this.PS.YB()) != null) {
            String rHn = rHn();
            if (TextUtils.isEmpty(rHn)) {
                return;
            }
            YB.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.EW.oA(this.ypP, this.PS.dms(), this.dms.QK(), null, false) { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.seu.6
                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    if (seu.this.fg) {
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(System.currentTimeMillis(), seu.this.dms, seu.this.Wd, "loading_h5_success");
                    }
                    super.onPageFinished(webView, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    seu.this.fg = false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    seu.this.fg = false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.EW.oA, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    super.onReceivedError(webView, i, str, str2);
                    seu.this.fg = false;
                }
            });
            YB.a_(rHn);
            YB.setDisplayZoomControls(false);
            YB.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.EW.Zd(this.PS.dms(), this.PS.Wd()));
            YB.setDownloadListener(downloadListener);
        }
    }

    public void EW(boolean z) {
        if (this.dZO && z) {
            this.PS.AJB().setDomStorageEnabled(true);
        }
    }

    private void EW(Context context) {
        if (this.dZO) {
            try {
                this.phC.EW(null);
                context.getApplicationContext().unregisterReceiver(this.phC);
            } catch (Throwable unused) {
            }
        }
    }

    public void EW(String str) {
        if (this.dZO && this.lc) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IntentUtil.DURATION, System.currentTimeMillis() - this.Zd);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFPM", "sendPlayableEvent error", e);
            }
            com.bytedance.sdk.openadsdk.Zd.lc.NP(this.dms, this.Wd, str, jSONObject);
            if ("return_foreground".equals(str)) {
                this.lc = false;
            }
        }
    }

    public void EW(JSONObject jSONObject) {
        if (this.dZO && jSONObject != null) {
            try {
                jSONObject.put(IntentUtil.DURATION, System.currentTimeMillis() - this.Zd);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFPM", "endShow json error", e);
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void EW(com.bytedance.sdk.openadsdk.core.NP.oA oAVar) {
        com.bytedance.sdk.openadsdk.core.widget.YB yb;
        if (!this.dZO || (yb = this.du) == null || yb.getDownloadButton() == null) {
            return;
        }
        if (rHn.UtC(this.dms) || rHn.rHn(this.dms)) {
            this.du.getDownloadButton().setOnClickListener(oAVar);
            this.du.getDownloadButton().setOnTouchListener(oAVar);
        }
    }

    public void EW(int i, com.bytedance.sdk.openadsdk.core.model.UtC utC, boolean z) {
        if (this.dZO && utC != null) {
            this.bTk = utC.JWZ();
            this.oIF = com.bytedance.sdk.openadsdk.core.PS.Zd().EW(String.valueOf(i), z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ypP.oIF
    public void EW(int i) {
        if (this.dZO) {
            if (!rHn.du(this.Jjt.NP) || this.Jjt.AJB.get()) {
                if (rHn.UtC(this.Jjt.NP) || rHn.du(this.Jjt.NP)) {
                    if (this.Jjt.DF.NP()) {
                        EW ew = this.Jjt;
                        boolean z = ew.oKp;
                        ew.DF.EW();
                        if (i == 0) {
                            this.Jjt.WDI.NP(true);
                            this.Jjt.rHn.NP(true);
                            return;
                        }
                        this.Jjt.WDI.NP(false);
                        this.Jjt.rHn.NP(false);
                        return;
                    }
                    this.Jjt.DF.EW(-1);
                    EW ew2 = this.Jjt;
                    boolean z2 = ew2.oKp;
                    ew2.DF.EW();
                    EW ew3 = this.Jjt;
                    if (ew3.XDO) {
                        if (i == 0) {
                            ew3.oKp = true;
                            ew3.WDI.NP(true);
                            this.Jjt.rHn.NP(true);
                            return;
                        }
                        ew3.oKp = false;
                        ew3.WDI.NP(false);
                        this.Jjt.rHn.NP(false);
                    }
                }
            }
        }
    }

    public void EW(int i, String str, String str2) {
        if (this.dZO) {
            try {
                com.bytedance.sdk.openadsdk.du.dZO dzo = this.Ps;
                if (dzo != null) {
                    dzo.bTk(com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(this.dms));
                    this.Ps.EW(i, str, str2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void EW(boolean z, String str, int i) {
        if (this.dZO) {
            try {
                com.bytedance.sdk.openadsdk.du.dZO dzo = this.Ps;
                if (dzo != null) {
                    dzo.bTk(com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(this.dms));
                    this.Ps.EW(z, str, i);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void EW(long j) {
        if (this.dZO) {
            Message obtain = Message.obtain();
            obtain.what = 900;
            obtain.arg1 = AJB();
            this.Mw.sendMessageDelayed(obtain, j);
        }
    }
}
