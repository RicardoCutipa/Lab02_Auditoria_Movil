package com.bytedance.sdk.openadsdk.activity;

import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.EW.PS;
import com.bytedance.sdk.openadsdk.component.reward.view.dZO;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.ypP;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.util.HashMap;
import java.util.Iterator;
import o.ui9;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.core.Wd.Zd.NP
    public boolean EW(long j, boolean z) {
        oIF oif;
        dZO dzo = this.NP.XiW;
        if (dzo != null && dzo.EW() != null) {
            oif = this.NP.XiW.EW().getAdShowTime();
        } else {
            oif = new oIF();
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.NP;
        ew.rHn.EW(ew.XiW.NP(), oif);
        HashMap hashMap = new HashMap();
        dZO dzo2 = this.NP.XiW;
        if (dzo2 != null) {
            hashMap.put("dynamic_show_type", Integer.valueOf(dzo2.seu()));
            JSONObject EW = this.NP.XiW.EW((JSONObject) null);
            if (EW != null) {
                Iterator<String> keys = EW.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        hashMap.put(next, EW.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        this.NP.rHn.EW(new ui9.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.1
            boolean EW;

            @Override // o.ui9.a
            public void EW(long j2, int i) {
                if (this.EW) {
                    return;
                }
                this.EW = true;
                TTRewardExpressVideoActivity.this.Zd.removeMessages(300);
                TTRewardExpressVideoActivity.this.Jjt();
                TTRewardExpressVideoActivity.this.NP.rHn.EW(j2, j2);
                TTRewardExpressVideoActivity.this.NP.XiW.NP(true);
                if (TTRewardExpressVideoActivity.this.NP.NP.Mw() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = TTRewardExpressVideoActivity.this.NP;
                    if (ew2.lc) {
                        ew2.fH.lc().Zd();
                        ypP.NP();
                    }
                }
                if (TTRewardExpressVideoActivity.this.NP.NP.Mw() == 21 && !TTRewardExpressVideoActivity.this.NP.NP.Zd()) {
                    TTRewardExpressVideoActivity.this.NP.NP.NP(true);
                    TTRewardExpressVideoActivity.this.NP.Uo.PS();
                }
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = TTRewardExpressVideoActivity.this.NP;
                if (ew3.lc) {
                    if (ew3.NP.ck()) {
                        if (TTRewardExpressVideoActivity.this.NP.XiW.seu() == 1) {
                            TTRewardExpressVideoActivity.this.NP.WDI.lc();
                        }
                    } else {
                        TTRewardExpressVideoActivity.this.EW(false, 5);
                        if (!UtC.oA(TTRewardExpressVideoActivity.this.NP.NP)) {
                            TTRewardExpressVideoActivity.this.NP.rHn.EW(ActionType.SKIP, true);
                        }
                    }
                } else if (ew3.NP.ck()) {
                    if (TTRewardExpressVideoActivity.this.NP.XiW.seu() == 1) {
                        TTRewardExpressVideoActivity.this.NP.WDI.lc();
                    }
                } else {
                    if (!UtC.oA(TTRewardExpressVideoActivity.this.NP.NP)) {
                        TTRewardExpressVideoActivity.this.NP.rHn.EW(ActionType.SKIP, true);
                    }
                    TTRewardExpressVideoActivity.this.finish();
                }
                ((TTRewardVideoActivity) TTRewardExpressVideoActivity.this).ypP = (int) (System.currentTimeMillis() / 1000);
                TTRewardExpressVideoActivity.this.du();
            }

            @Override // o.ui9.a
            public void NP(long j2, int i) {
                TTRewardExpressVideoActivity.this.Zd.removeMessages(300);
                if (TTRewardExpressVideoActivity.this.NP.rHn.NP()) {
                    TTRewardExpressVideoActivity.this.dms();
                    return;
                }
                TTRewardExpressVideoActivity.this.du();
                TTRewardExpressVideoActivity.this.NP.rHn.dms();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity.NP.lc) {
                    tTRewardExpressVideoActivity.EW(false, 3);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                TTRewardExpressVideoActivity.this.NP.XiW.EW(true);
                PS ps = TTRewardExpressVideoActivity.this.NP.rHn;
                ps.EW(1 ^ ps.PVN(), 2);
            }

            @Override // o.ui9.a
            public void EW() {
                TTRewardExpressVideoActivity.this.Zd.removeMessages(300);
                TTRewardExpressVideoActivity.this.Jjt();
                TTRewardExpressVideoActivity.this.du();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity.NP.lc) {
                    tTRewardExpressVideoActivity.EW(false, 6);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                PS ps = TTRewardExpressVideoActivity.this.NP.rHn;
                ps.EW(!ps.PVN(), !TTRewardExpressVideoActivity.this.NP.rHn.PVN());
                TTRewardExpressVideoActivity.this.NP.rHn.dms();
            }

            @Override // o.ui9.a
            public void EW(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.EW.EW ew2 = TTRewardExpressVideoActivity.this.NP;
                if (!ew2.XDO && ew2.rHn.NP()) {
                    TTRewardExpressVideoActivity.this.NP.rHn.Jjt();
                }
                if (TTRewardExpressVideoActivity.this.NP.AJB.get()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.Zd.removeMessages(300);
                if (j2 != TTRewardExpressVideoActivity.this.NP.rHn.dZO()) {
                    TTRewardExpressVideoActivity.this.Jjt();
                }
                if (TTRewardExpressVideoActivity.this.NP.rHn.NP()) {
                    TTRewardExpressVideoActivity.this.NP.rHn.EW(j2, j3);
                    int AJB = com.bytedance.sdk.openadsdk.core.PS.Zd().AJB(String.valueOf(TTRewardExpressVideoActivity.this.NP.bTk));
                    boolean z2 = TTRewardExpressVideoActivity.this.NP.XiW.dZO() && AJB >= 0;
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                    long j4 = j2 / 1000;
                    tTRewardExpressVideoActivity.bTk = (int) (tTRewardExpressVideoActivity.NP.rHn.MsH() - j4);
                    int i = (int) j4;
                    if ((TTRewardExpressVideoActivity.this.NP.fg.get() || TTRewardExpressVideoActivity.this.NP.YB.get()) && TTRewardExpressVideoActivity.this.NP.rHn.NP()) {
                        TTRewardExpressVideoActivity.this.NP.rHn.Jjt();
                    }
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity2 = TTRewardExpressVideoActivity.this;
                    int i2 = tTRewardExpressVideoActivity2.bTk;
                    if (i2 >= 0) {
                        tTRewardExpressVideoActivity2.NP.WDI.EW(String.valueOf(i2), null);
                    }
                    TTRewardExpressVideoActivity.this.NP.Uo.Zd(i);
                    TTRewardExpressVideoActivity.this.EW(j2, j3);
                    dZO dzo3 = TTRewardExpressVideoActivity.this.NP.XiW;
                    if (dzo3 != null && dzo3.EW() != null) {
                        TTRewardExpressVideoActivity.this.NP.XiW.EW().setTime(String.valueOf(TTRewardExpressVideoActivity.this.bTk), i, 0, false);
                    }
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity3 = TTRewardExpressVideoActivity.this;
                    if (tTRewardExpressVideoActivity3.bTk > 0) {
                        if (z2 && i >= AJB && tTRewardExpressVideoActivity3.NP.NP.Mw() != 5 && TTRewardExpressVideoActivity.this.NP.NP.Mw() != 33) {
                            TTRewardExpressVideoActivity.this.NP.EW(true);
                            TTRewardExpressVideoActivity tTRewardExpressVideoActivity4 = TTRewardExpressVideoActivity.this;
                            tTRewardExpressVideoActivity4.NP.WDI.EW(String.valueOf(tTRewardExpressVideoActivity4.bTk), TTAdDislikeToast.getSkipText());
                            TTRewardExpressVideoActivity.this.NP.WDI.oA(true);
                            return;
                        }
                        TTRewardExpressVideoActivity tTRewardExpressVideoActivity5 = TTRewardExpressVideoActivity.this;
                        tTRewardExpressVideoActivity5.NP.WDI.EW(String.valueOf(tTRewardExpressVideoActivity5.bTk), null);
                    }
                }
            }
        });
        boolean EW2 = this.NP.rHn.EW(j, z, hashMap, this.lc);
        if (EW2 && !z) {
            ((TTRewardVideoActivity) this).YB = (int) (System.currentTimeMillis() / 1000);
        }
        return EW2;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean UtC() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void lc() {
    }
}
