package com.bytedance.sdk.component.EW;

import android.webkit.WebView;
import com.bytedance.sdk.component.EW.Zd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class PS {
    static rHn EW;
    private final EW NP;
    private final AJB Zd;
    private volatile boolean bTk;
    private final WebView lc;
    private final List<Wd> oA;

    public PS(AJB ajb) {
        ArrayList arrayList = new ArrayList();
        this.oA = arrayList;
        this.bTk = false;
        this.Zd = ajb;
        if (ajb.dZO && EW != null) {
            throw null;
        }
        if (ajb.EW != null) {
            EW ew = ajb.NP;
            if (ew == null) {
                this.NP = new XiW();
            } else {
                this.NP = ew;
            }
        } else {
            this.NP = ajb.NP;
        }
        this.NP.EW(ajb, (phC) null);
        this.lc = ajb.EW;
        arrayList.add(ajb.AJB);
        rkJ.EW(ajb.oIF);
    }

    public static AJB EW(WebView webView) {
        return new AJB(webView);
    }

    private void NP() {
        if (this.bTk) {
            seu.EW(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }

    public PS EW(String str, oA<?, ?> oAVar) {
        return EW(str, (String) null, oAVar);
    }

    public PS EW(String str, String str2, oA<?, ?> oAVar) {
        NP();
        this.NP.oIF.EW(str, oAVar);
        return this;
    }

    public PS EW(String str, Zd.NP np) {
        return EW(str, (String) null, np);
    }

    public PS EW(String str, String str2, Zd.NP np) {
        NP();
        this.NP.oIF.EW(str, np);
        return this;
    }

    public void EW() {
        if (this.bTk) {
            return;
        }
        this.NP.NP();
        this.bTk = true;
        Iterator<Wd> it2 = this.oA.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }
}
