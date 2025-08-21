package com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW;

import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.bTk;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.dZO;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oA;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oIF;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.seu;
import com.bytedance.sdk.openadsdk.mediation.NP.lc;
import java.util.Map;
/* loaded from: classes.dex */
public class EW {
    public static com.bytedance.sdk.openadsdk.mediation.NP.lc EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np) {
        lc.EW NP = NP(np);
        if (np instanceof dZO) {
            dZO dzo = (dZO) np;
            NP.NP(dzo.EW());
            NP.oA(dzo.NP());
            NP.Zd(dzo.lc());
            NP.bTk(dzo.Zd());
            com.bytedance.sdk.openadsdk.mediation.NP.lc EW = NP.EW();
            EW.Zd(7);
            EW.lc(1);
            return EW;
        } else if (np instanceof Zd) {
            Zd zd = (Zd) np;
            NP.Zd(zd.EW());
            NP.bTk(zd.NP());
            NP.NP(zd.lc());
            NP.oA(zd.Zd());
            com.bytedance.sdk.openadsdk.mediation.NP.lc EW2 = NP.EW();
            EW2.Zd(8);
            EW2.lc(1);
            return EW2;
        } else if (np instanceof bTk) {
            bTk btk = (bTk) np;
            NP.EW(btk.lc(), btk.Zd());
            NP.Zd(btk.Jjt());
            NP.bTk(btk.Mw());
            NP.NP(btk.PS());
            NP.oA(btk.UtC());
            com.bytedance.sdk.openadsdk.mediation.NP.lc EW3 = NP.EW();
            EW3.Zd(10);
            EW3.lc(1);
            return EW3;
        } else if (np instanceof seu) {
            seu seuVar = (seu) np;
            NP.EW(seuVar.EW(), seuVar.NP());
            NP.Zd(seuVar.lc());
            NP.EW(seuVar.Mw());
            NP.oA(seuVar.PS());
            NP.EW(seuVar.UtC());
            com.bytedance.sdk.openadsdk.mediation.NP.lc EW4 = NP.EW();
            EW4.Zd(3);
            EW4.lc(1);
            return EW4;
        } else if (np instanceof oIF) {
            oIF oif = (oIF) np;
            NP.EW(oif.EW(), oif.lc());
            NP.Zd(oif.Zd());
            NP.dZO(oif.Jjt());
            NP.Zd(oif.NP());
            com.bytedance.sdk.openadsdk.mediation.NP.lc EW5 = NP.EW();
            EW5.Zd(5);
            if (EW5.phC() > 3) {
                EW5.lc(3);
            } else if (EW5.phC() <= 0) {
                EW5.lc(1);
            }
            return EW5;
        } else if (!(np instanceof com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.lc)) {
            if (np instanceof com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW) {
                com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW ew = (com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW) np;
                NP.EW(ew.EW(), ew.NP());
                NP.lc(ew.lc());
                com.bytedance.sdk.openadsdk.mediation.NP.lc EW6 = NP.EW();
                EW6.Zd(1);
                EW6.lc(1);
                return EW6;
            } else if (np instanceof oA) {
                oA oAVar = (oA) np;
                NP.EW(oAVar.EW(), oAVar.NP());
                com.bytedance.sdk.openadsdk.mediation.NP.lc EW7 = NP.EW();
                EW7.Zd(2);
                EW7.lc(1);
                return EW7;
            } else {
                return NP.EW();
            }
        } else {
            throw null;
        }
    }

    private static lc.EW NP(com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np) {
        if (np != null) {
            lc.EW ew = new lc.EW();
            ew.NP(np.oA());
            ew.oA(np.YB());
            if (np instanceof seu) {
                ew.EW(np.EW(((seu) np).Zd()));
            } else {
                ew.EW(np.EW(false));
            }
            ew.EW(np.dms());
            ew.NP(np.ypP());
            ew.Zd(true);
            ew.EW(np.Wd());
            return ew;
        }
        return null;
    }

    public static dZO Zd(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        if (lcVar != null) {
            dZO.EW Zd = new dZO.EW().lc(lcVar.oIF()).lc(lcVar.AJB()).Zd(lcVar.seu());
            for (Map.Entry<String, Object> entry : lcVar.dms().EW().entrySet()) {
                Zd.EW(entry.getKey(), entry.getValue());
            }
            com.bytedance.sdk.openadsdk.mediation.NP.bTk ypP = lcVar.ypP();
            if (ypP != null) {
                Zd.EW(ypP.NP());
                Zd.EW(ypP.lc());
                Zd.NP(ypP.EW());
            }
            if (lcVar.PVN() == 2) {
                Zd.NP(2);
            } else {
                Zd.NP(1);
            }
            Zd.NP(lcVar.XiW());
            Zd.EW(lcVar.rkJ());
            Zd.EW(lcVar.rHn());
            Zd.EW(lcVar.Ps());
            return Zd.EW();
        }
        return null;
    }

    public static oA bTk(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        if (lcVar != null) {
            oA.EW EW = new oA.EW().lc(lcVar.oIF()).EW(lcVar.AJB()).EW(lcVar.seu());
            for (Map.Entry<String, Object> entry : lcVar.dms().EW().entrySet()) {
                EW.EW(entry.getKey(), entry.getValue());
            }
            com.bytedance.sdk.openadsdk.mediation.NP.bTk ypP = lcVar.ypP();
            if (ypP != null) {
                EW.EW(ypP.NP());
                EW.EW(ypP.lc());
                EW.NP(ypP.EW());
            }
            EW.EW(lcVar.UtC(), lcVar.du());
            EW.EW(lcVar.rkJ());
            return EW.EW();
        }
        return null;
    }

    public static com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW dZO(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        if (lcVar != null) {
            EW.C0175EW lc = new EW.C0175EW().Zd(lcVar.oIF()).NP(lcVar.AJB()).lc(lcVar.seu());
            for (Map.Entry<String, Object> entry : lcVar.dms().EW().entrySet()) {
                lc.EW(entry.getKey(), entry.getValue());
            }
            com.bytedance.sdk.openadsdk.mediation.NP.bTk ypP = lcVar.ypP();
            if (ypP != null) {
                lc.NP(ypP.NP());
                lc.EW(ypP.lc());
                lc.lc(ypP.EW());
            }
            lc.EW(lcVar.UtC(), lcVar.du());
            lc.EW(lcVar.YB());
            lc.EW(lcVar.XiW());
            lc.EW(lcVar.rkJ());
            return lc.EW();
        }
        return null;
    }

    public static seu lc(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        if (lcVar != null) {
            seu.EW oA = new seu.EW().EW(lcVar.dZO()).EW(lcVar.UtC(), lcVar.du()).EW(lcVar.XiW()).Zd(lcVar.oIF()).NP(lcVar.AJB()).NP(lcVar.seu()).EW(lcVar.NP()).oA(lcVar.bTk());
            for (Map.Entry<String, Object> entry : lcVar.dms().EW().entrySet()) {
                oA.EW(entry.getKey(), entry.getValue());
            }
            com.bytedance.sdk.openadsdk.mediation.NP.bTk ypP = lcVar.ypP();
            if (ypP != null) {
                oA.NP(ypP.NP());
                oA.EW(ypP.lc());
                oA.lc(ypP.EW());
            }
            oA.EW(lcVar.rkJ());
            return oA.EW();
        }
        return null;
    }

    public static oIF oA(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        if (lcVar != null) {
            oIF.EW Zd = new oIF.EW().lc(lcVar.oIF()).NP(lcVar.AJB()).Zd(lcVar.seu());
            for (Map.Entry<String, Object> entry : lcVar.dms().EW().entrySet()) {
                Zd.EW(entry.getKey(), entry.getValue());
            }
            com.bytedance.sdk.openadsdk.mediation.NP.bTk ypP = lcVar.ypP();
            if (ypP != null) {
                Zd.EW(ypP.NP());
                Zd.EW(ypP.lc());
                Zd.NP(ypP.EW());
            }
            Zd.EW(lcVar.UtC(), lcVar.du());
            Zd.EW(lcVar.phC());
            Zd.NP(lcVar.Wd());
            Zd.EW(lcVar.XiW());
            Zd.EW(lcVar.rkJ());
            return Zd.EW();
        }
        return null;
    }

    public static Zd oIF(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        if (lcVar != null) {
            Zd.EW Zd = new Zd.EW().lc(lcVar.oIF()).lc(lcVar.AJB()).Zd(lcVar.seu());
            for (Map.Entry<String, Object> entry : lcVar.dms().EW().entrySet()) {
                Zd.EW(entry.getKey(), entry.getValue());
            }
            com.bytedance.sdk.openadsdk.mediation.NP.bTk ypP = lcVar.ypP();
            if (ypP != null) {
                Zd.EW(ypP.NP());
                Zd.EW(ypP.lc());
                Zd.NP(ypP.EW());
            }
            if (lcVar.PVN() == 2) {
                Zd.NP(2);
            } else {
                Zd.NP(1);
            }
            Zd.NP(lcVar.XiW());
            Zd.EW(lcVar.rkJ());
            Zd.EW(lcVar.rHn());
            Zd.EW(lcVar.Ps());
            return Zd.EW();
        }
        return null;
    }

    public static bTk NP(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        if (lcVar != null) {
            bTk.EW lc = new bTk.EW().lc(lcVar.oIF()).lc(lcVar.AJB()).lc(lcVar.seu());
            for (Map.Entry<String, Object> entry : lcVar.dms().EW().entrySet()) {
                lc.EW(entry.getKey(), entry.getValue());
            }
            com.bytedance.sdk.openadsdk.mediation.NP.bTk ypP = lcVar.ypP();
            if (ypP != null) {
                lc.EW(ypP.NP());
                lc.EW(ypP.lc());
                lc.NP(ypP.EW());
            }
            if (lcVar.PVN() == 2) {
                lc.EW(2);
            } else {
                lc.EW(1);
            }
            lc.EW(lcVar.UtC(), lcVar.du());
            lc.EW(lcVar.XiW());
            lc.EW(lcVar.rkJ());
            lc.NP(lcVar.rHn());
            lc.NP(lcVar.Ps());
            return lc.EW();
        }
        return null;
    }

    public static com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar) {
        int MsH = lcVar.MsH();
        if (MsH != 1) {
            if (MsH != 2) {
                if (MsH != 3) {
                    if (MsH != 5) {
                        if (MsH != 10) {
                            if (MsH != 7) {
                                if (MsH != 8) {
                                    return null;
                                }
                                return oIF(lcVar);
                            }
                            return Zd(lcVar);
                        }
                        return NP(lcVar);
                    }
                    return oA(lcVar);
                }
                return lc(lcVar);
            }
            return bTk(lcVar);
        }
        return dZO(lcVar);
    }
}
