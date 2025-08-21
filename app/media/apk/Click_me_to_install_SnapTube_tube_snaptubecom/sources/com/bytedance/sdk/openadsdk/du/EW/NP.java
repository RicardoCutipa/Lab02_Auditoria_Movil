package com.bytedance.sdk.openadsdk.du.EW;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.bytedance.sdk.openadsdk.ypP.oA;
/* loaded from: classes.dex */
public class NP extends EW {
    private volatile boolean NP;
    private final FrameLayout Zd;
    private String bTk;
    private oA lc;
    private FrameLayout oA;

    public NP(Context context, UtC utC, int i, boolean z, FrameLayout frameLayout, String str) {
        super(context, utC, i, z, frameLayout);
        this.Zd = frameLayout;
        this.bTk = str;
        NP(false);
        int lc = jio.lc(context);
        int Zd = jio.Zd(context);
        if (i == 1) {
            if (lc <= Zd) {
                this.EW.layout(0, 0, lc, Zd);
                return;
            }
        } else if (i == 2) {
            if (lc > Zd) {
                this.EW.layout(0, 0, lc, Zd);
                return;
            }
        } else {
            return;
        }
        this.EW.layout(0, 0, Zd, lc);
    }

    public String dZO() {
        return this.bTk;
    }

    public void oIF() {
        super.EW(true, new oA() { // from class: com.bytedance.sdk.openadsdk.du.EW.NP.1
            @Override // com.bytedance.sdk.openadsdk.ypP.oA
            public void EW() {
                if (NP.this.lc == null) {
                    NP.this.NP = true;
                } else {
                    NP.this.lc.EW();
                }
            }
        });
    }

    public void EW(FrameLayout frameLayout, oA oAVar) {
        this.oA = frameLayout;
        frameLayout.addView(this.Zd);
        this.lc = oAVar;
        if (this.NP) {
            this.lc.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.du.EW.EW
    public void EW() {
        this.oA.setVisibility(0);
        super.EW();
    }
}
