package com.bytedance.sdk.openadsdk.core.dms;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.dms.NP.EW;
import com.bytedance.sdk.openadsdk.core.dms.NP.NP;
import com.bytedance.sdk.openadsdk.core.dms.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd {
    private long Mw;
    private UtC PS;
    private boolean UtC;
    private final EW dms;
    private boolean du;
    private boolean fg;
    private String phC;
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> EW = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> NP = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> lc = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> Zd = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> oA = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> bTk = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> oIF = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> dZO = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> seu = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> AJB = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.NP> YB = new ArrayList();
    public List<com.bytedance.sdk.openadsdk.core.dms.NP.EW> ypP = new ArrayList();
    private final AtomicBoolean Wd = new AtomicBoolean(false);
    private final AtomicBoolean Jjt = new AtomicBoolean(false);

    public Zd(EW ew) {
        this.dms = ew;
    }

    public void AJB(List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        this.EW.addAll(list);
    }

    public void EW(com.bytedance.sdk.openadsdk.core.dms.EW.EW ew) {
        EW(-1L, this.EW, ew);
    }

    public void NP(long j) {
        EW(j, this.lc, (com.bytedance.sdk.openadsdk.core.dms.EW.EW) null);
    }

    public void YB(List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        this.seu.addAll(list);
    }

    public void Zd(long j) {
        EW(j, this.oA, null, new lc.NP("video_progress", this.PS, 1.0f));
    }

    public void bTk(long j) {
        EW(j, this.oIF, (com.bytedance.sdk.openadsdk.core.dms.EW.EW) null);
    }

    public void dZO(long j) {
        EW(j, this.seu, (com.bytedance.sdk.openadsdk.core.dms.EW.EW) null);
    }

    public void lc(long j) {
        EW(j, this.Zd, (com.bytedance.sdk.openadsdk.core.dms.EW.EW) null);
    }

    public void oA(long j) {
        if (this.Jjt.compareAndSet(false, true)) {
            EW(j, this.bTk, (com.bytedance.sdk.openadsdk.core.dms.EW.EW) null);
        }
    }

    public void oIF(long j) {
        EW(j, this.dZO, null, new lc.NP("click", this.PS));
    }

    public void seu(long j) {
        EW(j, this.AJB, (com.bytedance.sdk.openadsdk.core.dms.EW.EW) null);
    }

    public void ypP(List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        this.AJB.addAll(list);
    }

    private void NP(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, str);
            com.bytedance.sdk.openadsdk.Zd.lc.NP(this.PS, this.phC, "vast_play_track", jSONObject);
        } catch (Throwable unused) {
        }
    }

    public void EW(long j) {
        if (this.Wd.compareAndSet(false, true)) {
            EW(j, this.NP, null, new lc.NP("show_impression", this.PS));
        }
    }

    public void Zd(List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        this.oA.addAll(list);
    }

    public void bTk(List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        this.oIF.addAll(list);
    }

    public void dZO(List<com.bytedance.sdk.openadsdk.core.dms.NP.NP> list) {
        this.YB.addAll(list);
        Collections.sort(this.YB);
    }

    public void lc(List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        this.Zd.addAll(list);
    }

    public void oIF(List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        this.dZO.addAll(list);
    }

    public void seu(List<com.bytedance.sdk.openadsdk.core.dms.NP.EW> list) {
        this.ypP.addAll(list);
        Collections.sort(this.ypP);
    }

    private JSONArray lc() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (com.bytedance.sdk.openadsdk.core.dms.NP.EW ew : this.ypP) {
            jSONArray.put(ew.EW());
        }
        return jSONArray;
    }

    public void oA(List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        this.bTk.addAll(list);
    }

    public void EW(long j, long j2, bTk btk) {
        if (System.currentTimeMillis() - this.Mw >= 1000 && j >= 0 && j2 > 0) {
            this.Mw = System.currentTimeMillis();
            float f = ((float) j) / ((float) j2);
            List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> EW = EW(j, f);
            if (f >= 0.25f && !this.UtC) {
                NP("firstQuartile");
                this.UtC = true;
                if (btk != null) {
                    EW(btk, 6);
                }
                f = 0.25f;
            } else if (f >= 0.5f && !this.du) {
                NP(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
                this.du = true;
                if (btk != null) {
                    EW(btk, 7);
                }
                f = 0.5f;
            } else if (f >= 0.75f && !this.fg) {
                NP("thirdQuartile");
                this.fg = true;
                if (btk != null) {
                    EW(btk, 8);
                }
                f = 0.75f;
            }
            if (f < 0.03f) {
                f = 0.0f;
            }
            EW(j, EW, null, new lc.NP("video_progress", this.PS, f));
        }
    }

    public void NP(List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        this.lc.addAll(list);
    }

    private JSONArray NP() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (com.bytedance.sdk.openadsdk.core.dms.NP.NP np : this.YB) {
            jSONArray.put(np.NP());
        }
        return jSONArray;
    }

    private void EW(final bTk btk, final int i) {
        com.bytedance.sdk.component.utils.oIF.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.Zd.1
            @Override // java.lang.Runnable
            public void run() {
                bTk btk2 = btk;
                if (btk2 != null) {
                    btk2.EW(i);
                }
            }
        });
    }

    private void EW(long j, List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list, com.bytedance.sdk.openadsdk.core.dms.EW.EW ew, lc.NP np) {
        EW ew2 = this.dms;
        com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(list, ew, j, ew2 != null ? ew2.oIF() : null, np);
    }

    private void EW(long j, List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list, com.bytedance.sdk.openadsdk.core.dms.EW.EW ew) {
        EW(j, list, ew, null);
    }

    public List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> EW(long j, float f) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.YB.size(); i++) {
            com.bytedance.sdk.openadsdk.core.dms.NP.NP np = this.YB.get(i);
            if (np.EW(f)) {
                arrayList.add(np);
            }
        }
        for (int i2 = 0; i2 < this.ypP.size(); i2++) {
            com.bytedance.sdk.openadsdk.core.dms.NP.EW ew = this.ypP.get(i2);
            if (ew.EW(j)) {
                arrayList.add(ew);
            }
        }
        return arrayList;
    }

    public void EW(List<com.bytedance.sdk.openadsdk.core.dms.NP.lc> list) {
        this.NP.addAll(list);
    }

    public JSONObject EW() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.EW));
        jSONObject.put("impressionTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.NP));
        jSONObject.put("pauseTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.lc));
        jSONObject.put("resumeTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.Zd));
        jSONObject.put("completeTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.oA));
        jSONObject.put("closeTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.bTk));
        jSONObject.put("skipTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.oIF));
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.dZO));
        jSONObject.put("muteTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.seu));
        jSONObject.put("unMuteTrackers", com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(this.AJB));
        jSONObject.put("fractionalTrackers", NP());
        jSONObject.put("absoluteTrackers", lc());
        return jSONObject;
    }

    public void EW(JSONObject jSONObject) {
        AJB(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(jSONObject.optJSONArray("errorTrackers")));
        EW(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(jSONObject.optJSONArray("impressionTrackers")));
        NP(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(jSONObject.optJSONArray("pauseTrackers"), true));
        lc(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(jSONObject.optJSONArray("resumeTrackers"), true));
        Zd(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(jSONObject.optJSONArray("completeTrackers")));
        oA(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(jSONObject.optJSONArray("closeTrackers")));
        bTk(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(jSONObject.optJSONArray("skipTrackers")));
        oIF(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(jSONObject.optJSONArray("clickTrackers")));
        YB(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(jSONObject.optJSONArray("muteTrackers"), true));
        ypP(com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(jSONObject.optJSONArray("unMuteTrackers"), true));
        dZO(com.bytedance.sdk.openadsdk.core.dms.NP.lc.NP(jSONObject.optJSONArray("fractionalTrackers")));
        seu(com.bytedance.sdk.openadsdk.core.dms.NP.lc.lc(jSONObject.optJSONArray("absoluteTrackers")));
    }

    public void EW(UtC utC) {
        this.PS = utC;
    }

    public void EW(String str) {
        this.phC = str;
    }

    public void EW(String str, long j) {
        if (TextUtils.isEmpty(str) || j < 0) {
            return;
        }
        seu(Collections.singletonList(new EW.C0157EW(str, j).EW()));
    }

    public void EW(String str, float f) {
        if (TextUtils.isEmpty(str) || f < 0.0f) {
            return;
        }
        dZO(Collections.singletonList(new NP.EW(str, f).EW()));
    }

    public void EW(Zd zd) {
        AJB(zd.EW);
        EW(zd.NP);
        NP(zd.lc);
        lc(zd.Zd);
        Zd(zd.oA);
        oA(zd.bTk);
        bTk(zd.oIF);
        oIF(zd.dZO);
        YB(zd.seu);
        ypP(zd.AJB);
        dZO(zd.YB);
        seu(zd.ypP);
    }
}
