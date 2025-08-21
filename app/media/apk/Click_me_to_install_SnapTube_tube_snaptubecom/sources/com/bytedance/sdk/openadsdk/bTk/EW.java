package com.bytedance.sdk.openadsdk.bTk;

import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.lc;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public class EW {
    private static volatile EW EW;
    private boolean AJB;
    private int Jjt;
    private boolean Mw;
    private boolean NP;
    private boolean PS;
    private boolean Wd;
    private boolean YB;
    private boolean Zd;
    private int[] bTk;
    private int[] dZO;
    private boolean dms;
    private boolean lc;
    private int[] oA;
    private int[] oIF;
    private int[] seu;
    private int[] ypP;

    private EW() {
        NP();
    }

    public int[] AJB() {
        return this.bTk;
    }

    public boolean Jjt() {
        return this.YB;
    }

    public int[] Mw() {
        return this.ypP;
    }

    public boolean PS() {
        return this.dms;
    }

    public boolean UtC() {
        return this.PS;
    }

    public boolean Wd() {
        return this.AJB;
    }

    public int[] YB() {
        return this.oIF;
    }

    public int[] dms() {
        return this.seu;
    }

    public int[] ypP() {
        return this.dZO;
    }

    public boolean dZO() {
        return this.Zd;
    }

    public boolean oIF() {
        return this.lc;
    }

    public int[] seu() {
        return this.oA;
    }

    public int Zd() {
        return this.Jjt;
    }

    public boolean bTk() {
        return this.NP;
    }

    public boolean oA() {
        return this.Mw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] lc(String[] strArr) {
        int length = strArr.length;
        int[] iArr = new int[length];
        int i = 0;
        for (String str : strArr) {
            try {
                int parseInt = Integer.parseInt(str);
                iArr[i] = parseInt;
                if (parseInt > 0) {
                    i++;
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (i != length) {
            int[] iArr2 = new int[i];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            return iArr2;
        }
        return iArr;
    }

    public void NP() {
        Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bTk.EW.1
            @Override // java.lang.Runnable
            public void run() {
                EW.this.Wd = com.bytedance.sdk.openadsdk.fg.EW.EW("feature_switch", false);
                if (!EW.this.Wd) {
                    return;
                }
                try {
                    EW.this.PS = com.bytedance.sdk.openadsdk.fg.EW.EW("exclude_banner_native", false);
                    EW.this.Jjt = com.bytedance.sdk.openadsdk.fg.EW.EW("feature_timer_interval", 10000);
                    EW.this.Mw = com.bytedance.sdk.openadsdk.fg.EW.EW("enable_feature_cids", true);
                    String[] split = com.bytedance.sdk.openadsdk.fg.EW.EW("pag_ad_show_cnt", "1,3,5&session").split("&");
                    String[] split2 = com.bytedance.sdk.openadsdk.fg.EW.EW("pag_ad_click_cnt", "1,3,5&session").split("&");
                    String[] split3 = com.bytedance.sdk.openadsdk.fg.EW.EW("pag_video_play_cnt", "1,3,5&session").split("&");
                    String[] split4 = com.bytedance.sdk.openadsdk.fg.EW.EW("pag_dislike_cnt", "1,3,5session").split(RequestTimeModel.DELIMITER);
                    EW ew = EW.this;
                    ew.NP = ew.EW(split);
                    EW ew2 = EW.this;
                    ew2.lc = ew2.EW(split2);
                    EW ew3 = EW.this;
                    ew3.Zd = ew3.EW(split3);
                    EW ew4 = EW.this;
                    ew4.oA = ew4.NP(split);
                    EW ew5 = EW.this;
                    ew5.bTk = ew5.NP(split2);
                    EW ew6 = EW.this;
                    ew6.oIF = ew6.NP(split3);
                    EW ew7 = EW.this;
                    ew7.ypP = ew7.lc(split4);
                    String[] split5 = com.bytedance.sdk.openadsdk.fg.EW.EW("pag_landingPage_stay_time", "1,3,5&session").split("&");
                    String[] split6 = com.bytedance.sdk.openadsdk.fg.EW.EW("pag_video_stay_time", "1,3,5&session").split("&");
                    EW ew8 = EW.this;
                    ew8.AJB = ew8.EW(split5);
                    EW ew9 = EW.this;
                    ew9.YB = ew9.EW(split6);
                    EW ew10 = EW.this;
                    ew10.dZO = ew10.NP(split5);
                    EW ew11 = EW.this;
                    ew11.seu = ew11.NP(split6);
                    EW.this.dms = com.bytedance.sdk.openadsdk.fg.EW.EW("pag_video_30p_session", true);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] NP(String[] strArr) {
        if (strArr.length > 0) {
            return lc(strArr[0].split(RequestTimeModel.DELIMITER));
        }
        return new int[0];
    }

    public static EW EW() {
        if (EW == null) {
            synchronized (lc.class) {
                try {
                    if (EW == null) {
                        EW = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public boolean lc() {
        return this.Wd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean EW(String[] strArr) {
        if (strArr.length == 2) {
            return "session".equals(strArr[1]);
        }
        if (strArr.length == 1) {
            return "session".equals(strArr[0]);
        }
        return false;
    }
}
