package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bytedance.adsdk.ugeno.NP.EW;
import com.bytedance.adsdk.ugeno.core.oA;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class seu {
    private dZO AJB;
    private Context EW;
    private JSONObject NP;
    private com.bytedance.adsdk.ugeno.Zd.EW.EW Wd;
    private JSONObject YB;
    private bTk Zd;
    private Jjt bTk;
    private oA dZO;
    private com.bytedance.adsdk.ugeno.NP.lc<View> lc;
    private ypP oA;
    private dms oIF;
    private String seu;
    private boolean ypP = true;
    private boolean dms = false;

    public seu(Context context) {
        this.EW = context;
    }

    public void EW(String str, dZO dzo) {
        this.AJB = dzo;
        this.seu = str;
        if (dzo != null) {
            this.NP = dzo.EW();
        }
    }

    public com.bytedance.adsdk.ugeno.NP.lc<View> NP(oA.EW ew, com.bytedance.adsdk.ugeno.NP.lc<View> lcVar) {
        List<oA.EW> lc;
        EW.C0088EW c0088ew = null;
        if (oA.EW(ew)) {
            String lc2 = ew.lc();
            NP EW = Zd.EW(lc2);
            if (EW == null) {
                Log.d("UGTemplateEngine", "not found component ".concat(String.valueOf(lc2)));
                return null;
            }
            com.bytedance.adsdk.ugeno.NP.lc EW2 = EW.EW(this.EW);
            if (EW2 == null) {
                return null;
            }
            EW2.oA(com.bytedance.adsdk.ugeno.lc.NP.EW(ew.EW(), this.NP));
            EW2.bTk(lc2);
            EW2.NP(ew.Zd());
            EW2.EW(ew);
            EW2.EW(this.AJB);
            if (lcVar instanceof com.bytedance.adsdk.ugeno.NP.EW) {
                com.bytedance.adsdk.ugeno.NP.EW ew2 = (com.bytedance.adsdk.ugeno.NP.EW) lcVar;
                EW2.EW(ew2);
                c0088ew = ew2.lc();
            }
            Iterator<String> keys = ew.Zd().keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String EW3 = com.bytedance.adsdk.ugeno.lc.NP.EW(ew.Zd().optString(next), this.NP);
                EW2.EW(next, EW3);
                if (c0088ew != null) {
                    c0088ew.EW(this.EW, next, EW3);
                }
            }
            if (EW2 instanceof com.bytedance.adsdk.ugeno.NP.EW) {
                List<oA.EW> oA = ew.oA();
                if (oA != null && oA.size() > 0) {
                    if (TextUtils.equals(EW2.DF(), "Swiper") && oA.size() != 1) {
                        Log.e("UGTemplateEngine", "Swiper must be only one widget");
                    }
                    for (oA.EW ew3 : oA) {
                        com.bytedance.adsdk.ugeno.NP.lc<View> NP = NP(ew3, EW2);
                        if (NP != null && NP.WDI()) {
                            ((com.bytedance.adsdk.ugeno.NP.EW) EW2).EW(NP);
                        }
                    }
                } else {
                    if (TextUtils.equals(EW2.DF(), "RecyclerLayout") && (lc = this.dZO.lc()) != null && lc.size() > 0) {
                        for (oA.EW ew4 : lc) {
                            com.bytedance.adsdk.ugeno.NP.lc<View> NP2 = NP(ew4, EW2);
                            if (NP2 != null && NP2.WDI()) {
                                ((com.bytedance.adsdk.ugeno.NP.EW) EW2).EW(NP2);
                            }
                        }
                    }
                    return EW2;
                }
            }
            if (c0088ew != null) {
                EW2.EW(c0088ew.EW());
            }
            this.lc = EW2;
            return EW2;
        }
        return null;
    }

    public com.bytedance.adsdk.ugeno.NP.lc<View> EW(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.NP = jSONObject2;
        Jjt jjt = this.bTk;
        if (jjt != null) {
            jjt.EW();
        }
        this.dZO = new oA(jSONObject, jSONObject2, jSONObject3);
        this.Wd = new com.bytedance.adsdk.ugeno.Zd.EW.EW();
        ypP ypp = this.oA;
        if (ypp instanceof com.bytedance.adsdk.ugeno.core.EW.EW) {
            ((com.bytedance.adsdk.ugeno.core.EW.EW) ypp).EW(this.dZO.NP());
        }
        this.lc = EW(this.dZO.EW(), (com.bytedance.adsdk.ugeno.NP.lc<View>) null);
        Jjt jjt2 = this.bTk;
        if (jjt2 != null) {
            jjt2.NP();
            this.lc.EW(this.bTk);
        }
        EW(this.lc);
        return this.lc;
    }

    public com.bytedance.adsdk.ugeno.NP.lc<View> EW(oA.EW ew, com.bytedance.adsdk.ugeno.NP.lc<View> lcVar) {
        List<oA.EW> lc;
        EW.C0088EW c0088ew = null;
        if (oA.EW(ew)) {
            String lc2 = ew.lc();
            NP EW = Zd.EW(lc2);
            if (EW == null) {
                Log.d("UGTemplateEngine", "not found component ".concat(String.valueOf(lc2)));
                return null;
            }
            com.bytedance.adsdk.ugeno.NP.lc EW2 = EW.EW(this.EW);
            if (EW2 == null) {
                return null;
            }
            JSONObject Zd = ew.Zd();
            EW2.oA(com.bytedance.adsdk.ugeno.lc.NP.EW(ew.EW(), this.NP));
            EW2.bTk(lc2);
            EW2.NP(Zd);
            EW2.EW(ew);
            EW2.EW(this.dZO.Zd());
            EW2.EW(this.AJB);
            EW2.EW(this.Wd);
            Iterator<String> keys = Zd.keys();
            if (lcVar instanceof com.bytedance.adsdk.ugeno.NP.EW) {
                com.bytedance.adsdk.ugeno.NP.EW ew2 = (com.bytedance.adsdk.ugeno.NP.EW) lcVar;
                c0088ew = ew2.lc();
                EW2.EW(ew2);
            }
            while (keys.hasNext()) {
                String next = keys.next();
                String EW3 = com.bytedance.adsdk.ugeno.lc.NP.EW(Zd.optString(next), this.NP);
                EW2.EW(next, EW3);
                if (c0088ew != null) {
                    c0088ew.EW(this.EW, next, EW3);
                }
            }
            if (c0088ew != null) {
                EW2.EW(c0088ew.EW());
            }
            if (EW2 instanceof com.bytedance.adsdk.ugeno.NP.EW) {
                List<oA.EW> oA = ew.oA();
                if (oA != null && oA.size() > 0) {
                    if (TextUtils.equals(EW2.DF(), "Swiper") && oA.size() != 1) {
                        Log.e("UGTemplateEngine", "Swiper must be only one widget");
                    }
                    for (oA.EW ew3 : oA) {
                        com.bytedance.adsdk.ugeno.NP.lc<View> EW4 = EW(ew3, EW2);
                        if (EW4 != null && EW4.WDI()) {
                            ((com.bytedance.adsdk.ugeno.NP.EW) EW2).EW(EW4, EW4.rkJ());
                        }
                    }
                } else {
                    if (TextUtils.equals(EW2.DF(), "RecyclerLayout") && (lc = this.dZO.lc()) != null && lc.size() > 0) {
                        for (oA.EW ew4 : lc) {
                            com.bytedance.adsdk.ugeno.NP.lc<View> EW5 = EW(ew4, EW2);
                            if (EW5 != null && EW5.WDI()) {
                                ((com.bytedance.adsdk.ugeno.NP.EW) EW2).EW(EW5);
                            }
                        }
                    }
                    return EW2;
                }
            }
            this.lc = EW2;
            return EW2;
        }
        return null;
    }

    public void NP(JSONObject jSONObject) {
        Jjt jjt = this.bTk;
        if (jjt != null) {
            jjt.lc();
        }
        this.NP = jSONObject;
        EW(this.lc, jSONObject);
        EW(this.lc);
        if (this.bTk != null) {
            Wd wd = new Wd();
            wd.EW(0);
            wd.EW(this.lc);
            this.bTk.EW(wd);
        }
    }

    private void NP(com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        try {
            if (!lcVar.MsH() || lcVar.PVN() == null || lcVar.PVN().bTk() == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("i18n", lcVar.PVN().bTk());
            this.NP.put("xNode", jSONObject);
        } catch (Exception unused) {
        }
    }

    public com.bytedance.adsdk.ugeno.NP.lc<View> EW(JSONObject jSONObject) {
        Jjt jjt = this.bTk;
        if (jjt != null) {
            jjt.EW();
        }
        oA oAVar = new oA(jSONObject, this.NP);
        this.dZO = oAVar;
        ypP ypp = this.oA;
        if (ypp instanceof com.bytedance.adsdk.ugeno.core.EW.EW) {
            ((com.bytedance.adsdk.ugeno.core.EW.EW) ypp).EW(oAVar.NP());
        }
        this.lc = NP(this.dZO.EW(), null);
        Jjt jjt2 = this.bTk;
        if (jjt2 != null) {
            jjt2.NP();
            this.lc.EW(this.bTk);
        }
        return this.lc;
    }

    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, JSONObject jSONObject) {
        if (lcVar == null) {
            return;
        }
        if (lcVar instanceof com.bytedance.adsdk.ugeno.NP.EW) {
            lcVar.EW(jSONObject);
            List<com.bytedance.adsdk.ugeno.NP.lc<View>> EW = ((com.bytedance.adsdk.ugeno.NP.EW) lcVar).EW();
            if (EW == null || EW.size() <= 0) {
                return;
            }
            for (com.bytedance.adsdk.ugeno.NP.lc<View> lcVar2 : EW) {
                EW(lcVar2, jSONObject);
            }
            return;
        }
        lcVar.EW(jSONObject);
    }

    private void EW(com.bytedance.adsdk.ugeno.NP.lc<View> lcVar) {
        List<com.bytedance.adsdk.ugeno.NP.lc<View>> EW;
        if (lcVar == null) {
            return;
        }
        JSONObject Ps = lcVar.Ps();
        Iterator<String> keys = Ps.keys();
        com.bytedance.adsdk.ugeno.NP.EW KW = lcVar.KW();
        EW.C0088EW lc = KW != null ? KW.lc() : null;
        NP(lcVar);
        while (keys.hasNext()) {
            String next = keys.next();
            String EW2 = com.bytedance.adsdk.ugeno.lc.NP.EW(Ps.optString(next), this.NP);
            lcVar.EW(next, EW2);
            if (lc != null) {
                lc.EW(this.EW, next, EW2);
            }
        }
        lcVar.EW(this.Zd);
        lcVar.EW(this.oA);
        lcVar.EW(this.oIF);
        if ((lcVar instanceof com.bytedance.adsdk.ugeno.NP.EW) && (EW = ((com.bytedance.adsdk.ugeno.NP.EW) lcVar).EW()) != null && EW.size() > 0) {
            for (com.bytedance.adsdk.ugeno.NP.lc<View> lcVar2 : EW) {
                EW(lcVar2);
            }
        }
        if (lc != null) {
            lcVar.EW(lc.EW());
        }
        lcVar.NP();
    }

    public void EW(ypP ypp) {
        com.bytedance.adsdk.ugeno.core.EW.EW ew = new com.bytedance.adsdk.ugeno.core.EW.EW(ypp);
        ew.EW(this.YB);
        ew.EW(this.ypP);
        ew.NP(this.dms);
        oA oAVar = this.dZO;
        if (oAVar != null) {
            ew.EW(oAVar.NP());
        }
        this.oA = ew;
    }

    public void EW(dms dmsVar) {
        this.oIF = dmsVar;
    }
}
