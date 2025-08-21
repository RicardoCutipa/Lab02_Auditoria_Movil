package com.bytedance.sdk.component.oA.lc;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.oA.PS;
import com.bytedance.sdk.component.oA.UtC;
import com.bytedance.sdk.component.oA.dms;
import com.bytedance.sdk.component.oA.du;
import com.bytedance.sdk.component.oA.phC;
import com.bytedance.sdk.component.oA.ypP;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class bTk {
    private final dms NP;
    private com.bytedance.sdk.component.oA.Zd bTk;
    private ExecutorService dZO;
    private ypP oIF;
    private PS seu;
    private Map<String, List<lc>> EW = new ConcurrentHashMap();
    private Map<String, UtC> lc = new HashMap();
    private Map<String, du> Zd = new HashMap();
    private Map<String, com.bytedance.sdk.component.oA.lc> oA = new HashMap();

    public bTk(Context context, dms dmsVar) {
        this.NP = (dms) dZO.EW(dmsVar);
        com.bytedance.sdk.component.oA.lc.EW.EW.EW(context, dmsVar.seu());
    }

    private ypP AJB() {
        ypP EW = this.NP.EW();
        if (EW != null) {
            return EW;
        }
        return com.bytedance.sdk.component.oA.EW.NP.EW();
    }

    private ExecutorService YB() {
        ExecutorService NP = this.NP.NP();
        if (NP != null) {
            return NP;
        }
        return com.bytedance.sdk.component.oA.EW.lc.EW();
    }

    private UtC Zd(com.bytedance.sdk.component.oA.NP np) {
        UtC oA = this.NP.oA();
        if (oA != null) {
            return com.bytedance.sdk.component.oA.lc.EW.NP.EW.EW(oA);
        }
        return com.bytedance.sdk.component.oA.lc.EW.NP.EW.EW(np.NP());
    }

    private com.bytedance.sdk.component.oA.lc bTk(com.bytedance.sdk.component.oA.NP np) {
        com.bytedance.sdk.component.oA.lc oIF = this.NP.oIF();
        return oIF != null ? oIF : new com.bytedance.sdk.component.oA.lc.EW.EW.NP(np.oA(), np.EW(), bTk());
    }

    private du oA(com.bytedance.sdk.component.oA.NP np) {
        du bTk = this.NP.bTk();
        return bTk != null ? bTk : com.bytedance.sdk.component.oA.lc.EW.NP.oA.EW(np.NP());
    }

    private com.bytedance.sdk.component.oA.Zd seu() {
        com.bytedance.sdk.component.oA.Zd Zd = this.NP.Zd();
        if (Zd == null) {
            return com.bytedance.sdk.component.oA.NP.NP.EW();
        }
        return Zd;
    }

    private PS ypP() {
        PS dZO = this.NP.dZO();
        if (dZO == null) {
            return new oIF();
        }
        return dZO;
    }

    public Collection<UtC> EW() {
        return this.lc.values();
    }

    public Collection<du> NP() {
        return this.Zd.values();
    }

    public PS dZO() {
        if (this.seu == null) {
            this.seu = ypP();
        }
        return this.seu;
    }

    public Collection<com.bytedance.sdk.component.oA.lc> lc() {
        return this.oA.values();
    }

    public Map<String, List<lc>> oIF() {
        return this.EW;
    }

    public UtC EW(com.bytedance.sdk.component.oA.NP np) {
        if (np == null) {
            np = com.bytedance.sdk.component.oA.lc.EW.EW.oIF();
        }
        String file = np.oA().toString();
        UtC utC = this.lc.get(file);
        if (utC == null) {
            UtC Zd = Zd(np);
            this.lc.put(file, Zd);
            return Zd;
        }
        return utC;
    }

    public du NP(com.bytedance.sdk.component.oA.NP np) {
        if (np == null) {
            np = com.bytedance.sdk.component.oA.lc.EW.EW.oIF();
        }
        String file = np.oA().toString();
        du duVar = this.Zd.get(file);
        if (duVar == null) {
            du oA = oA(np);
            this.Zd.put(file, oA);
            return oA;
        }
        return duVar;
    }

    public com.bytedance.sdk.component.oA.lc lc(com.bytedance.sdk.component.oA.NP np) {
        if (np == null) {
            np = com.bytedance.sdk.component.oA.lc.EW.EW.oIF();
        }
        String file = np.oA().toString();
        com.bytedance.sdk.component.oA.lc lcVar = this.oA.get(file);
        if (lcVar == null) {
            com.bytedance.sdk.component.oA.lc bTk = bTk(np);
            this.oA.put(file, bTk);
            return bTk;
        }
        return lcVar;
    }

    public ExecutorService bTk() {
        ExecutorService EW;
        phC lc = this.NP.lc();
        if (lc == null || (EW = lc.EW()) == null) {
            if (this.dZO == null) {
                this.dZO = YB();
            }
            return this.dZO;
        }
        return EW;
    }

    public ypP oA() {
        if (this.oIF == null) {
            this.oIF = AJB();
        }
        return this.oIF;
    }

    public com.bytedance.sdk.component.oA.Zd Zd() {
        if (this.bTk == null) {
            this.bTk = seu();
        }
        return this.bTk;
    }

    public com.bytedance.sdk.component.oA.lc EW(String str) {
        return lc(com.bytedance.sdk.component.oA.lc.EW.EW.EW(new File(str)));
    }

    public com.bytedance.sdk.component.oA.lc.NP.EW EW(lc lcVar) {
        ImageView.ScaleType Zd = lcVar.Zd();
        if (Zd == null) {
            Zd = com.bytedance.sdk.component.oA.lc.NP.EW.EW;
        }
        ImageView.ScaleType scaleType = Zd;
        Bitmap.Config YB = lcVar.YB();
        if (YB == null) {
            YB = com.bytedance.sdk.component.oA.lc.NP.EW.NP;
        }
        return new com.bytedance.sdk.component.oA.lc.NP.EW(lcVar.NP(), lcVar.lc(), scaleType, YB, lcVar.oIF(), lcVar.dZO());
    }
}
