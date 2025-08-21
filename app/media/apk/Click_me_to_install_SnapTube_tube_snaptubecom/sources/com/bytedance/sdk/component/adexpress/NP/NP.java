package com.bytedance.sdk.component.adexpress.NP;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.NP.AJB;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
/* loaded from: classes.dex */
public class NP implements AJB {
    private Context EW;
    private com.bytedance.sdk.component.adexpress.dynamic.EW.EW NP;
    private dZO Zd;
    private int bTk;
    private ThemeStatusBroadcastReceiver lc;
    private dms oA;

    public NP(Context context, dms dmsVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.oA.dZO dzo, dZO dzo2, com.bytedance.sdk.component.adexpress.dynamic.bTk.EW ew, com.bytedance.sdk.component.adexpress.dynamic.EW.EW ew2) {
        this.EW = context;
        this.oA = dmsVar;
        this.lc = themeStatusBroadcastReceiver;
        this.Zd = dzo2;
        if (ew2 != null) {
            this.NP = ew2;
        } else {
            this.NP = new com.bytedance.sdk.component.adexpress.dynamic.EW.EW(context, themeStatusBroadcastReceiver, z, dzo, dmsVar, ew);
        }
        this.NP.EW(this.Zd);
        if (dzo instanceof com.bytedance.sdk.component.adexpress.dynamic.oA.oIF) {
            this.bTk = 3;
        } else {
            this.bTk = 2;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB
    public boolean EW(final AJB.EW ew) {
        this.oA.oA().EW(this.bTk);
        this.NP.EW(new oIF() { // from class: com.bytedance.sdk.component.adexpress.NP.NP.1
            @Override // com.bytedance.sdk.component.adexpress.NP.oIF
            public void EW(View view, Wd wd) {
                if (ew.lc()) {
                    return;
                }
                NP.this.oA.oA().oA(NP.this.bTk);
                NP.this.oA.oA().bTk(NP.this.bTk);
                NP.this.oA.oA().AJB();
                Jjt NP = ew.NP();
                if (NP == null) {
                    return;
                }
                NP.EW(NP.this.NP, wd);
                ew.EW(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.NP.oIF
            public void EW(int i, String str) {
                NP.this.oA.oA().EW(NP.this.bTk, i, str, ew.NP(NP.this));
                if (ew.NP(NP.this)) {
                    ew.EW(NP.this);
                    return;
                }
                Jjt NP = ew.NP();
                if (NP == null) {
                    return;
                }
                NP.a_(i);
            }
        });
        return true;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.Zd NP() {
        com.bytedance.sdk.component.adexpress.dynamic.EW.EW ew = this.NP;
        if (ew != null) {
            return ew.Zd();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB
    public void EW() {
        com.bytedance.sdk.component.adexpress.dynamic.EW.EW ew = this.NP;
        if (ew != null) {
            ew.NP();
        }
    }
}
