package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.component.reward.EW.Zd;
import com.bytedance.sdk.openadsdk.core.NP.EW;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.AJB;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.rHn.EW.oA;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class YB {
    private final EW EW;
    private final com.bytedance.sdk.openadsdk.core.NP.NP NP;
    private final com.bytedance.sdk.openadsdk.core.NP.oA lc;

    @DungeonFlag
    public YB(EW ew) {
        int i;
        this.EW = ew;
        this.lc = EW(ew, ew.NP);
        Activity activity = ew.uZU;
        com.bytedance.sdk.openadsdk.core.model.UtC utC = ew.NP;
        String str = ew.oA;
        if (ew.Zd) {
            i = 7;
        } else {
            i = 5;
        }
        this.NP = new com.bytedance.sdk.openadsdk.core.NP.NP(activity, utC, str, i) { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.YB.1
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
            public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
                try {
                    YB.this.EW(view, f, f2, f3, f4, sparseArray, this.KW, this.PVN, this.MsH);
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFReportManager", "onClickReport error :" + e.getMessage());
                }
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(YB.this.EW.NP, 9);
                YB.this.EW.rHn.MP();
            }
        };
    }

    private boolean dZO() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW.NP;
        if (utC == null || utC.qcH() != 1) {
            return false;
        }
        return true;
    }

    private JSONObject seu() {
        try {
            long Mw = this.EW.rHn.Mw();
            int PS = this.EW.rHn.PS();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IntentUtil.DURATION, Mw);
                jSONObject.put("percent", PS);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    @DungeonFlag
    public void NP() {
        boolean z;
        com.bytedance.sdk.openadsdk.activity.bTk btk;
        com.bytedance.sdk.openadsdk.component.reward.view.dZO dzo;
        if (this.EW.dms.get()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.EW.NP.EW() || (dzo = this.EW.XiW) == null) {
                z = false;
            } else {
                jSONObject.put("dynamic_show_type", dzo.seu());
                this.EW.XiW.EW(jSONObject);
                z = true;
            }
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW.NP;
            EW(jSONObject);
            View findViewById = this.EW.uZU.findViewById(16908290);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("width", findViewById.getWidth());
                jSONObject2.put("height", findViewById.getHeight());
                jSONObject2.put("alpha", findViewById.getAlpha());
            } catch (Throwable unused) {
            }
            jSONObject.put("root_view", jSONObject2.toString());
            if (this.EW.dms.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, this.EW.oA, jSONObject);
                this.EW.qcH.bTk();
                oA.EW ew = new oA.EW(z ? this.EW.XiW.seu() : -1);
                EW ew2 = this.EW;
                if (ew2.yh && (btk = ew2.chG) != null) {
                    ew.NP = btk.seu;
                }
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(ew2.uZU.findViewById(16908290), utC, ew);
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", e);
        }
    }

    public com.bytedance.sdk.openadsdk.core.NP.NP Zd() {
        return this.NP;
    }

    public void bTk() {
        JSONObject jSONObject = new JSONObject();
        if (rHn.UtC(this.EW.NP)) {
            this.EW.rkJ.EW(jSONObject);
        }
        int i = 1;
        try {
            if (this.EW.AJB.get()) {
                if (!this.EW.MP.lc()) {
                    if (this.EW.xW.Zd()) {
                        i = 3;
                    } else if (this.EW.MP.Zd()) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                jSONObject.put("endcard_content", i);
            } else {
                jSONObject.put("endCardNotShow", 1);
            }
        } catch (JSONException unused) {
        }
        EW ew = this.EW;
        com.bytedance.sdk.openadsdk.Zd.lc.NP(ew.NP, ew.oA, "click_close", jSONObject);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public com.bytedance.sdk.openadsdk.core.NP.oA lc() {
        this.lc.EW(this.EW.uZU.findViewById(16908290));
        this.lc.NP(this.EW.vWG.findViewById(520093713));
        if (this.EW.fH.lc() != null) {
            this.lc.EW(this.EW.fH.lc());
        }
        this.EW.rkJ.EW(this.lc);
        this.lc.EW(new EW.InterfaceC0146EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.YB.3
            @Override // com.bytedance.sdk.openadsdk.core.NP.EW.InterfaceC0146EW
            public long getVideoProgress() {
                return YB.this.EW.rHn.oIF();
            }
        });
        com.bytedance.sdk.openadsdk.component.reward.view.AJB ajb = this.EW.Uo;
        com.bytedance.sdk.openadsdk.core.NP.oA oAVar = this.lc;
        ajb.EW(oAVar, oAVar, this.NP);
        this.EW.jio.EW(this.lc);
        return this.lc;
    }

    public com.bytedance.sdk.openadsdk.core.NP.oA oA() {
        return this.lc;
    }

    public void oIF() {
        JSONObject jSONObject = new JSONObject();
        EW(jSONObject);
        EW ew = this.EW;
        com.bytedance.sdk.openadsdk.Zd.lc.oA(ew.NP, ew.oA, jSONObject);
    }

    @DungeonFlag
    public void EW() {
        com.bytedance.sdk.openadsdk.activity.bTk btk;
        if (this.EW.dms.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW.NP;
        EW(jSONObject);
        if (this.EW.dms.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, this.EW.oA, jSONObject);
            this.EW.qcH.bTk();
            oA.EW ew = new oA.EW(-1);
            EW ew2 = this.EW;
            if (ew2.yh && (btk = ew2.chG) != null) {
                ew.NP = btk.seu;
            }
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(ew2.uZU.findViewById(16908290), utC, ew);
        }
    }

    public void lc(boolean z) {
        EW ew = this.EW;
        if (ew != null && z && ew.NP.bG() && !this.EW.NP.Fm()) {
            this.EW.NP.oIF(true);
            EW ew2 = this.EW;
            com.bytedance.sdk.openadsdk.core.model.UtC utC = ew2.NP;
            com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, ew2.oA, utC.GQq());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.activity.bTk btk;
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW.NP;
        if ((utC instanceof com.bytedance.sdk.openadsdk.core.model.du) && ((com.bytedance.sdk.openadsdk.core.model.du) utC).UuK()) {
            try {
                jSONObject.put("choose_one_ad_real_show", true);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFReportManager", "reportShow json error", e);
            }
        }
        EW ew = this.EW;
        if (!ew.yh || (btk = ew.chG) == null) {
            return;
        }
        try {
            jSONObject.put("ad_show_order", btk.seu + 1);
        } catch (JSONException unused) {
        }
    }

    @DungeonFlag
    public void EW(final Map<String, Object> map) {
        if (this.EW.dms.get()) {
            return;
        }
        this.EW.dms.set(true);
        final View findViewById = this.EW.uZU.findViewById(16908290);
        if (findViewById == null) {
            findViewById = this.EW.uZU.getWindow().getDecorView();
        }
        findViewById.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.YB.2
            @Override // java.lang.Runnable
            public void run() {
                int i;
                Map map2;
                JSONObject jSONObject;
                boolean z = false;
                if (!YB.this.EW.Wd.compareAndSet(false, true)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.UtC utC = YB.this.EW.NP;
                JSONObject jSONObject2 = null;
                try {
                    if (map != null) {
                        jSONObject = new JSONObject(map);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject2 = jSONObject;
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("width", findViewById.getWidth());
                    jSONObject3.put("height", findViewById.getHeight());
                    jSONObject3.put("alpha", findViewById.getAlpha());
                    jSONObject2.put("root_view", jSONObject3.toString());
                    YB.this.EW(jSONObject2);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFReportManager", "run: ", th);
                }
                com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, YB.this.EW.oA, jSONObject2);
                YB.this.EW.qcH.bTk();
                if (YB.this.EW.XiW != null && (map2 = map) != null && map2.containsKey("dynamic_show_type")) {
                    z = true;
                }
                if (z) {
                    i = YB.this.EW.XiW.seu();
                } else {
                    i = -1;
                }
                oA.EW ew = new oA.EW(i);
                if (YB.this.EW.yh && YB.this.EW.chG != null) {
                    ew.NP = YB.this.EW.chG.seu;
                }
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(YB.this.EW.uZU.findViewById(16908290), utC, ew);
            }
        });
    }

    @DungeonFlag
    public void NP(boolean z) {
        EW ew = this.EW;
        if (ew == null) {
            return;
        }
        if (!z && ew.dms.get() && this.EW.AVU > 0) {
            String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.EW.AVU);
            EW ew2 = this.EW;
            com.bytedance.sdk.openadsdk.Zd.lc.EW(valueOf, ew2.NP, ew2.oA, ew2.rHn.EW());
            this.EW.AVU = 0L;
        } else {
            this.EW.AVU = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(this.EW.NP, z ? 4 : 8);
    }

    public void EW(boolean z) {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW.NP;
        if (utC == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.Wd.EW.Zd oA = com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW(z ? 7 : 8).lc(String.valueOf(utC.KO())).oA(this.EW.NP.xU());
        oA.NP(this.EW.MP.rHn()).bTk(this.EW.MP.fH());
        oA.oIF(this.EW.NP.yh()).Zd(this.EW.NP.QK());
        com.bytedance.sdk.openadsdk.Wd.lc.EW().NP(oA);
    }

    private void NP(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, int i, int i2, int i3) {
        if (!dZO() || this.EW.NP == null || view == null) {
            return;
        }
        int id = view.getId();
        if (id == com.bytedance.sdk.openadsdk.utils.dms.oA || id == com.bytedance.sdk.openadsdk.utils.dms.Zd || id == com.bytedance.sdk.openadsdk.utils.dms.lc || id == com.bytedance.sdk.openadsdk.utils.dms.NP || id == com.bytedance.sdk.openadsdk.utils.dms.ypP || id == com.bytedance.sdk.openadsdk.utils.dms.VS || id == com.bytedance.sdk.openadsdk.utils.dms.PS || id == 520093705 || id == com.bytedance.sdk.openadsdk.utils.dms.YB || id == 520093707 || id == com.bytedance.sdk.openadsdk.utils.dms.oIF) {
            int oIF = jio.oIF(com.bytedance.sdk.openadsdk.core.PS.EW());
            com.bytedance.sdk.openadsdk.core.model.AJB EW = new AJB.EW().bTk(f).oA(f2).Zd(f3).lc(f4).NP(System.currentTimeMillis()).EW(0L).NP(jio.EW(this.EW.Uo.YB())).EW(jio.EW((View) null)).lc(jio.lc(this.EW.Uo.YB())).Zd(jio.lc((View) null)).Zd(i2).oA(i3).bTk(i).EW(sparseArray).NP(com.bytedance.sdk.openadsdk.core.seu.NP().EW() ? 1 : 2).lc(oIF).EW(jio.oA(com.bytedance.sdk.openadsdk.core.PS.EW())).NP(jio.bTk(com.bytedance.sdk.openadsdk.core.PS.EW())).EW();
            HashMap hashMap = new HashMap();
            hashMap.put(IntentUtil.DURATION, Long.valueOf(this.EW.rHn.oIF()));
            EW ew = this.EW;
            com.bytedance.sdk.openadsdk.Zd.lc.EW("click_other", ew.NP, EW, ew.oA, true, (Map<String, Object>) hashMap, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, int i, int i2, int i3) {
        if (view == null) {
            return;
        }
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.dms.oA) {
            EW("click_play_star_level", (JSONObject) null);
        } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.dms.Zd && view.getId() != com.bytedance.sdk.openadsdk.utils.dms.oIF) {
            if (view.getId() == com.bytedance.sdk.openadsdk.utils.dms.lc) {
                EW("click_play_source", (JSONObject) null);
            } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.dms.NP) {
                EW("click_play_logo", (JSONObject) null);
            } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.dms.ypP && view.getId() != com.bytedance.sdk.openadsdk.utils.dms.VS && view.getId() != com.bytedance.sdk.openadsdk.utils.dms.PS) {
                if (view.getId() == 520093705) {
                    EW("click_start_play", seu());
                } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.dms.YB) {
                    EW("click_video", seu());
                } else if (view.getId() == 520093707 || view.getId() == com.bytedance.sdk.openadsdk.utils.dms.dZO) {
                    EW("fallback_endcard_click", seu());
                }
            } else {
                EW("click_start_play_bar", seu());
            }
        } else {
            EW("click_play_star_nums", (JSONObject) null);
        }
        NP(view, f, f2, f3, f4, sparseArray, i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str, JSONObject jSONObject) {
        EW ew = this.EW;
        com.bytedance.sdk.openadsdk.core.model.UtC utC = ew.NP;
        String str2 = ew.oA;
        if (!ew.Zd) {
            jSONObject = null;
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, str2, str, jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.NP.oA EW(final EW ew, final com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        return new com.bytedance.sdk.openadsdk.core.NP.oA(ew.uZU, utC, ew.oA, ew.Zd ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.YB.4
            @Override // com.bytedance.sdk.openadsdk.core.NP.oA
            public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, int i, int i2, int i3, boolean z) {
                if (utC.ZdT() && view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        EW((String) tag);
                    }
                }
                HashMap hashMap = new HashMap();
                hashMap.put(IntentUtil.DURATION, Long.valueOf(ew.rHn.oIF()));
                if (ew.AJB.get()) {
                    hashMap.put("click_scence", 2);
                } else if (rHn.UtC(utC)) {
                    hashMap.put("click_scence", 3);
                } else {
                    hashMap.put("click_scence", 1);
                }
                EW(hashMap);
                ew.qcH.c_();
                if (view.getId() == com.bytedance.sdk.openadsdk.utils.dms.xU && rHn.UtC(utC)) {
                    JSONObject jSONObject = new JSONObject();
                    if (utC.kso() != null) {
                        try {
                            jSONObject.put("playable_url", utC.kso().N());
                        } catch (JSONException e) {
                            com.bytedance.sdk.component.utils.ypP.EW("TTAD.RFReportManager", "onRewardBarClick json error", e);
                        }
                    }
                    com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, ew.oA, "click_playable_download_button_loading", jSONObject);
                }
                ew.fH.EW(view, f, f2, f3, f4, sparseArray, i, i2, i3, new Zd.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.YB.4.1
                    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.Zd.EW
                    public void EW(String str, JSONObject jSONObject2) {
                        YB.this.EW(str, jSONObject2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.EW.Zd.EW
                    public void EW(View view2, float f5, float f6, float f7, float f8, SparseArray<lc.EW> sparseArray2, int i4, int i5, int i6) {
                        YB.this.EW(view2, f5, f6, f7, f8, sparseArray2, i4, i5, i6);
                    }
                });
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(utC, 9);
                ew.rHn.MP();
            }
        };
    }
}
