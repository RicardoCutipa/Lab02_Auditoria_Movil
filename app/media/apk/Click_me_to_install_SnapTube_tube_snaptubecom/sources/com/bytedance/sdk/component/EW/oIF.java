package com.bytedance.sdk.component.EW;

import com.bytedance.sdk.component.EW.Zd;
import com.bytedance.sdk.component.EW.du;
import com.bytedance.sdk.component.EW.phC;
import com.bytedance.sdk.component.EW.rHn;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class oIF implements rHn.EW {
    private final com.bytedance.sdk.component.EW.EW AJB;
    private final dZO EW;
    private final fg NP;
    private final boolean dZO;
    private final dms oIF;
    private final boolean seu;
    private final Map<String, NP> lc = new HashMap();
    private final Map<String, Zd.NP> Zd = new HashMap();
    private final List<Mw> oA = new ArrayList();
    private final Set<Zd> bTk = new HashSet();

    /* loaded from: classes.dex */
    public static final class EW {
        boolean EW;
        String NP;

        private EW(boolean z, String str) {
            this.EW = z;
            this.NP = str;
        }
    }

    public oIF(AJB ajb, com.bytedance.sdk.component.EW.EW ew, phC phc) {
        this.AJB = ew;
        this.EW = ajb.Zd;
        fg fgVar = new fg(phc, ajb.ypP, ajb.dms);
        this.NP = fgVar;
        fgVar.EW(this);
        fgVar.EW(ajb.Mw);
        this.oIF = ajb.seu;
        this.dZO = ajb.dZO;
        this.seu = ajb.Jjt;
    }

    private fH NP(String str, NP np) {
        if (this.seu) {
            return fH.PRIVATE;
        }
        return this.NP.EW(this.dZO, str, np);
    }

    public EW EW(Mw mw, bTk btk) throws Exception {
        NP np = this.lc.get(mw.Zd);
        if (np != null) {
            try {
                fH NP = NP(btk.NP, np);
                btk.Zd = NP;
                if (NP != null) {
                    if (np instanceof oA) {
                        mw.toString();
                        return EW(mw, (oA) np, btk);
                    } else if (np instanceof lc) {
                        mw.toString();
                        return EW(mw, (lc) np, NP);
                    }
                } else {
                    mw.toString();
                    throw new UtC(-1);
                }
            } catch (phC.EW unused) {
                mw.toString();
                this.oA.add(mw);
                return new EW(false, rkJ.EW());
            }
        }
        Zd.NP np2 = this.Zd.get(mw.Zd);
        if (np2 != null) {
            Zd EW2 = np2.EW();
            EW2.EW(mw.Zd);
            fH NP2 = NP(btk.NP, EW2);
            btk.Zd = NP2;
            if (NP2 != null) {
                mw.toString();
                return EW(mw, EW2, btk);
            }
            mw.toString();
            EW2.Zd();
            throw new UtC(-1);
        }
        mw.toString();
        return null;
    }

    public void EW(String str, oA<?, ?> oAVar) {
        oAVar.EW(str);
        this.lc.put(str, oAVar);
    }

    public void EW(String str, Zd.NP np) {
        this.Zd.put(str, np);
    }

    public void EW() {
        for (Zd zd : this.bTk) {
            zd.oA();
        }
        this.bTk.clear();
        this.lc.clear();
        this.Zd.clear();
        this.NP.NP(this);
    }

    private EW EW(Mw mw, oA oAVar, bTk btk) throws Exception {
        return new EW(true, rkJ.EW(this.EW.EW((dZO) oAVar.EW(EW(mw.oA, (NP) oAVar), btk))));
    }

    private EW EW(final Mw mw, final Zd zd, bTk btk) throws Exception {
        this.bTk.add(zd);
        zd.EW(EW(mw.oA, zd), btk, new Zd.EW() { // from class: com.bytedance.sdk.component.EW.oIF.1
            @Override // com.bytedance.sdk.component.EW.Zd.EW
            public void EW(Object obj) {
                if (oIF.this.AJB == null) {
                    return;
                }
                oIF.this.AJB.NP(rkJ.EW(oIF.this.EW.EW((dZO) obj)), mw);
                oIF.this.bTk.remove(zd);
            }

            @Override // com.bytedance.sdk.component.EW.Zd.EW
            public void EW(Throwable th) {
                if (oIF.this.AJB == null) {
                    return;
                }
                oIF.this.AJB.NP(rkJ.EW(th), mw);
                oIF.this.bTk.remove(zd);
            }
        });
        return new EW(false, rkJ.EW());
    }

    private EW EW(final Mw mw, lc lcVar, fH fHVar) throws Exception {
        new du(mw.Zd, fHVar, new du.EW() { // from class: com.bytedance.sdk.component.EW.oIF.2
        });
        return new EW(false, rkJ.EW());
    }

    private Object EW(String str, NP np) throws JSONException {
        return this.EW.EW(str, EW(np)[0]);
    }

    private static Type[] EW(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass != null) {
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        }
        throw new IllegalStateException("Method is not parameterized?!");
    }
}
