package com.bytedance.sdk.openadsdk.core.seu;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.PVN;
import com.bytedance.sdk.openadsdk.core.Wd.NP.bTk;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public abstract class EW extends com.bytedance.sdk.openadsdk.core.oA.lc {
    protected boolean AJB;
    private com.bytedance.sdk.openadsdk.Zd.oIF EW;
    protected Context NP;
    protected boolean YB;
    protected com.bytedance.sdk.openadsdk.lc.lc Zd;
    protected String bTk;
    protected int dZO;
    protected com.bytedance.sdk.openadsdk.core.model.UtC lc;
    protected TTDislikeDialogAbstract oA;
    protected int oIF;
    protected int seu;
    protected String ypP;

    public EW(@NonNull Context context) {
        super(context);
        this.bTk = "embeded_ad";
        this.AJB = true;
        this.YB = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void EW() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.oA;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.lc.lc lcVar = this.Zd;
        if (lcVar != null) {
            lcVar.EW();
        } else {
            TTDelegateActivity.EW(this.lc, (String) null);
        }
    }

    public abstract void EW(View view, int i, com.bytedance.sdk.openadsdk.core.model.Wd wd);

    public String getDescription() {
        if (!TextUtils.isEmpty(this.lc.OfG())) {
            return this.lc.OfG();
        }
        if (!TextUtils.isEmpty(this.lc.AVU())) {
            return this.lc.AVU();
        }
        return "";
    }

    public String getNameOrSource() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.lc;
        if (utC == null) {
            return "";
        }
        if (utC.XN() != null && !TextUtils.isEmpty(this.lc.XN().NP())) {
            return this.lc.XN().NP();
        }
        if (TextUtils.isEmpty(this.lc.pi())) {
            return "";
        }
        return this.lc.pi();
    }

    public float getRealHeight() {
        return jio.Zd(this.NP, this.dZO);
    }

    public float getRealWidth() {
        return jio.Zd(this.NP, this.oIF);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    public String getTitle() {
        if (this.lc.XN() != null && !TextUtils.isEmpty(this.lc.XN().NP())) {
            return this.lc.XN().NP();
        }
        if (!TextUtils.isEmpty(this.lc.pi())) {
            return this.lc.pi();
        }
        if (!TextUtils.isEmpty(this.lc.OfG())) {
            return this.lc.OfG();
        }
        return "";
    }

    public com.bytedance.sdk.openadsdk.core.Wd.NP.bTk getVideoView() {
        com.bytedance.sdk.openadsdk.core.Wd.NP.bTk btk;
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.lc;
        if (utC != null && this.NP != null) {
            if (com.bytedance.sdk.openadsdk.core.model.UtC.oA(utC)) {
                try {
                    btk = new com.bytedance.sdk.openadsdk.core.Wd.NP.bTk(this.NP, this.lc, this.bTk, true, false, this.EW);
                    btk.setVideoCacheUrl(this.ypP);
                    btk.setControllerStatusCallBack(new bTk.NP() { // from class: com.bytedance.sdk.openadsdk.core.seu.EW.2
                        @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.NP
                        public void EW(boolean z, long j, long j2, long j3, boolean z2) {
                        }
                    });
                    btk.setIsAutoPlay(this.AJB);
                    btk.setIsQuiet(this.YB);
                } catch (Throwable unused) {
                }
                if (!com.bytedance.sdk.openadsdk.core.model.UtC.oA(this.lc) && btk != null && btk.EW(0L, true, false)) {
                    return btk;
                }
            }
            btk = null;
            if (!com.bytedance.sdk.openadsdk.core.model.UtC.oA(this.lc)) {
            }
        }
        return null;
    }

    public void setDislikeInner(PVN pvn) {
        if (pvn instanceof com.bytedance.sdk.openadsdk.lc.lc) {
            this.Zd = (com.bytedance.sdk.openadsdk.lc.lc) pvn;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.model.UtC utC;
        if (tTDislikeDialogAbstract != null && (utC = this.lc) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(utC.yh(), this.lc.chG());
        }
        this.oA = tTDislikeDialogAbstract;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public EW(@NonNull Context context, String str) {
        super(context);
        this.bTk = "embeded_ad";
        this.AJB = true;
        this.YB = true;
        this.ypP = str;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void EW(View view, boolean z) {
        com.bytedance.sdk.openadsdk.core.NP.NP np;
        if (view == null) {
            return;
        }
        if (z) {
            Context context = this.NP;
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.lc;
            String str = this.bTk;
            np = new com.bytedance.sdk.openadsdk.core.NP.EW(context, utC, str, WDI.EW(str));
        } else {
            Context context2 = this.NP;
            com.bytedance.sdk.openadsdk.core.model.UtC utC2 = this.lc;
            String str2 = this.bTk;
            np = new com.bytedance.sdk.openadsdk.core.NP.NP(context2, utC2, str2, WDI.EW(str2));
        }
        view.setOnTouchListener(np);
        view.setOnClickListener(np);
        np.EW(new NP() { // from class: com.bytedance.sdk.openadsdk.core.seu.EW.1
            @Override // com.bytedance.sdk.openadsdk.core.seu.NP
            public void EW(View view2, int i, com.bytedance.sdk.openadsdk.core.model.Wd wd) {
                EW.this.EW(view2, i, wd);
            }
        });
    }

    public void EW(int i) {
        this.YB = com.bytedance.sdk.openadsdk.core.PS.Zd().lc(String.valueOf(this.seu));
        int NP = com.bytedance.sdk.openadsdk.core.PS.Zd().NP(i);
        if (3 == NP) {
            this.AJB = false;
            return;
        }
        int lc = com.bytedance.sdk.component.utils.Jjt.lc(com.bytedance.sdk.openadsdk.core.PS.EW());
        if (1 != NP || !WDI.Zd(lc)) {
            if (2 == NP) {
                if (WDI.oA(lc) || WDI.Zd(lc) || WDI.bTk(lc)) {
                    this.AJB = true;
                    return;
                }
                return;
            } else if (5 != NP) {
                return;
            } else {
                if (!WDI.Zd(lc) && !WDI.bTk(lc)) {
                    return;
                }
            }
        }
        this.AJB = true;
    }

    public void EW(View view) {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.lc;
        if (utC == null || utC.kso() == null || view == null) {
            return;
        }
        boolean z = true;
        EW(view, (this.lc.fH() == 1 && this.AJB) ? false : false);
    }
}
