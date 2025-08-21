package com.bytedance.sdk.openadsdk.core.seu;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.PVN;
import com.bytedance.sdk.openadsdk.core.seu.oA;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class lc {
    com.bytedance.sdk.openadsdk.core.model.UtC EW;
    private final Context NP;
    private com.bytedance.sdk.component.adexpress.NP.Jjt Zd;
    private int bTk;
    private ScheduledFuture<?> dZO;
    private EW lc;
    private du oA;
    private int oIF;
    private int seu;

    /* loaded from: classes.dex */
    public static class EW implements com.bytedance.sdk.component.adexpress.NP.Zd<View>, oA.NP {
        private final int AJB;
        AtomicBoolean EW = new AtomicBoolean(false);
        private PAGExpressAdWrapperListener Jjt;
        private com.bytedance.sdk.openadsdk.lc.lc NP;
        private com.bytedance.sdk.component.adexpress.NP.oIF Wd;
        private String YB;
        private String Zd;
        private final int bTk;
        private FrameLayout dZO;
        private int dms;
        private TTDislikeDialogAbstract lc;
        private final Context oA;
        private final int oIF;
        private com.bytedance.sdk.openadsdk.core.model.UtC seu;
        private oA ypP;

        public EW(Context context, com.bytedance.sdk.openadsdk.core.model.UtC utC, int i, int i2, String str, int i3) {
            this.YB = str;
            if (utC != null && utC.PKB()) {
                this.YB = "fullscreen_interstitial_ad";
            }
            this.oA = context;
            this.bTk = i;
            this.oIF = i2;
            this.seu = utC;
            this.AJB = jio.lc(context, 3.0f);
            this.dms = i3;
            bTk();
        }

        private void bTk() {
            FrameLayout frameLayout = new FrameLayout(this.oA);
            this.dZO = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.bTk, this.oIF);
            }
            layoutParams.width = this.bTk;
            layoutParams.height = this.oIF;
            layoutParams.gravity = 17;
            this.dZO.setLayoutParams(layoutParams);
            oA dZO = dZO();
            this.dZO.addView(dZO);
            View oIF = oIF();
            this.dZO.addView(oIF);
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.seu;
            if (utC != null && utC.PKB()) {
                dZO.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                dZO.EW(((Activity) this.oA).findViewById(com.bytedance.sdk.openadsdk.utils.dms.ztV), FriendlyObstructionPurpose.OTHER);
            }
            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
            dZO.EW(oIF, friendlyObstructionPurpose);
            Context context = this.oA;
            if (context != null && (context instanceof Activity)) {
                View findViewById = ((Activity) context).findViewById(com.bytedance.sdk.openadsdk.utils.dms.MOF);
                if (findViewById != null) {
                    dZO.EW(findViewById, friendlyObstructionPurpose);
                }
                View findViewById2 = ((Activity) this.oA).findViewById(com.bytedance.sdk.openadsdk.utils.dms.PKB);
                if (findViewById2 != null) {
                    dZO.EW(findViewById2, friendlyObstructionPurpose);
                }
            }
        }

        @SuppressLint({"ClickableViewAccessibility"})
        private oA dZO() {
            oA NP = Zd.EW().NP();
            this.ypP = NP;
            if (NP == null) {
                this.ypP = new oA(this.oA);
            }
            Zd.EW().lc(this.ypP);
            this.ypP.EW(this.seu, this, this.YB);
            this.ypP.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.ypP;
        }

        private View oIF() {
            PAGLogoView pAGLogoView = new PAGLogoView(this.oA);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            com.bytedance.sdk.openadsdk.core.model.UtC utC = this.seu;
            if (utC != null && utC.PKB()) {
                layoutParams.leftMargin = jio.lc(this.oA, 20.0f);
                layoutParams.bottomMargin = jio.lc(this.oA, 20.0f);
                layoutParams.gravity = 8388691;
            } else {
                int i = this.AJB;
                layoutParams.topMargin = i;
                layoutParams.leftMargin = i;
            }
            pAGLogoView.setLayoutParams(layoutParams);
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.seu.lc.EW.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.EW(EW.this.oA, EW.this.seu, EW.this.YB);
                }
            });
            return pAGLogoView;
        }

        @Override // com.bytedance.sdk.openadsdk.core.seu.oA.NP
        public View EW() {
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.core.seu.oA.NP
        @SuppressLint({"ClickableViewAccessibility"})
        public void e_() {
            if (this.Wd != null) {
                com.bytedance.sdk.component.adexpress.NP.Wd wd = new com.bytedance.sdk.component.adexpress.NP.Wd();
                wd.EW(true);
                wd.EW(jio.Zd(this.oA, this.bTk));
                wd.NP(jio.Zd(this.oA, this.oIF));
                this.Wd.EW(this.dZO, wd);
            }
        }

        @Override // com.bytedance.sdk.component.adexpress.NP.Zd
        public int lc() {
            return 5;
        }

        @Override // com.bytedance.sdk.component.adexpress.NP.Zd
        public View oA() {
            return this.dZO;
        }

        @Override // com.bytedance.sdk.openadsdk.core.seu.oA.NP
        public View NP() {
            FrameLayout frameLayout = this.dZO;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        public void Zd() {
            this.dZO = null;
            this.NP = null;
            this.lc = null;
            this.Wd = null;
            this.seu = null;
            oA oAVar = this.ypP;
            if (oAVar != null) {
                oAVar.ypP();
                Zd.EW().EW(this.ypP);
            }
            this.EW.set(true);
        }

        @Override // com.bytedance.sdk.component.adexpress.NP.Zd
        public void EW(com.bytedance.sdk.component.adexpress.NP.oIF oif) {
            com.bytedance.sdk.openadsdk.core.model.UtC utC;
            if (this.EW.get()) {
                return;
            }
            if (this.oA != null && (utC = this.seu) != null) {
                this.Wd = oif;
                if (TextUtils.isEmpty(utC.tKy())) {
                    oif.EW(106, "dsp data is null");
                    return;
                } else {
                    this.ypP.Mw();
                    return;
                }
            }
            oif.EW(106, "material null");
        }

        public void EW(PVN pvn) {
            if (pvn instanceof com.bytedance.sdk.openadsdk.lc.lc) {
                this.NP = (com.bytedance.sdk.openadsdk.lc.lc) pvn;
            }
        }

        public void EW(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            com.bytedance.sdk.openadsdk.core.model.UtC utC;
            if (tTDislikeDialogAbstract != null && (utC = this.seu) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(utC.yh(), this.seu.chG());
            }
            this.lc = tTDislikeDialogAbstract;
        }

        public void EW(String str) {
            this.Zd = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.seu.oA.NP
        public void EW(View view, int i) {
            PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.Jjt;
            if (pAGExpressAdWrapperListener != null) {
                pAGExpressAdWrapperListener.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.seu.oA.NP
        public void EW(int i, int i2) {
            com.bytedance.sdk.component.adexpress.NP.oIF oif = this.Wd;
            if (oif != null) {
                oif.EW(i, "render fail");
            }
        }

        public void EW(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
            this.Jjt = pAGExpressAdWrapperListener;
        }
    }

    /* loaded from: classes.dex */
    public static class NP implements Runnable {
        InterfaceC0165lc EW;

        public NP(InterfaceC0165lc interfaceC0165lc) {
            this.EW = interfaceC0165lc;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC0165lc interfaceC0165lc = this.EW;
            if (interfaceC0165lc != null) {
                interfaceC0165lc.EW(107, 107);
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.seu.lc$lc  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0165lc {
        void EW();

        void EW(int i, int i2);

        void EW(String str);

        void NP(String str);
    }

    public lc(Context context, du duVar, com.bytedance.sdk.openadsdk.core.model.UtC utC, String str) {
        this.EW = utC;
        this.NP = context;
        this.oA = duVar;
        EW(duVar);
        this.lc = new EW(context, utC, this.bTk, this.oIF, str, this.seu);
    }

    private void EW(du duVar) {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW;
        if (utC != null && utC.PKB()) {
            this.bTk = -1;
            this.oIF = -1;
            return;
        }
        PS EW2 = com.bytedance.sdk.openadsdk.core.lc.EW.EW(duVar.getExpectExpressWidth(), duVar.getExpectExpressHeight());
        this.seu = EW2.EW;
        if (duVar.getExpectExpressWidth() > 0 && duVar.getExpectExpressHeight() > 0) {
            this.bTk = jio.lc(this.NP, duVar.getExpectExpressWidth());
            this.oIF = jio.lc(this.NP, duVar.getExpectExpressHeight());
        } else {
            int lc = jio.lc(this.NP);
            this.bTk = lc;
            this.oIF = Float.valueOf(lc / EW2.NP).intValue();
        }
        int i = this.bTk;
        if (i <= 0 || i <= jio.lc(this.NP)) {
            return;
        }
        float lc2 = jio.lc(this.NP) / this.bTk;
        this.bTk = jio.lc(this.NP);
        this.oIF = Float.valueOf(this.oIF * lc2).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc() {
        try {
            ScheduledFuture<?> scheduledFuture = this.dZO;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.dZO.cancel(false);
            this.dZO = null;
        } catch (Throwable unused) {
        }
    }

    public void NP() {
        EW ew = this.lc;
        if (ew != null) {
            ew.Zd();
            this.lc = null;
        }
        lc();
        this.Zd = null;
        this.oA = null;
    }

    public void EW(com.bytedance.sdk.component.adexpress.NP.Jjt jjt) {
        this.Zd = jjt;
    }

    public void EW() {
        com.bytedance.sdk.openadsdk.core.model.UtC utC = this.EW;
        if (utC != null && utC.PKB()) {
            this.dZO = MP.EW().schedule(new NP(this.lc.ypP), com.bytedance.sdk.openadsdk.core.PS.Zd().XiW(), TimeUnit.MILLISECONDS);
        }
        EW ew = this.lc;
        if (ew != null) {
            ew.EW(new com.bytedance.sdk.component.adexpress.NP.oIF() { // from class: com.bytedance.sdk.openadsdk.core.seu.lc.1
                @Override // com.bytedance.sdk.component.adexpress.NP.oIF
                public void EW(View view, com.bytedance.sdk.component.adexpress.NP.Wd wd) {
                    if (lc.this.oA == null || view == null) {
                        if (lc.this.Zd != null) {
                            lc.this.Zd.a_(106);
                        }
                    } else if (lc.this.Zd != null) {
                        lc.this.Zd.EW(lc.this.lc, wd);
                    }
                    lc.this.lc();
                }

                @Override // com.bytedance.sdk.component.adexpress.NP.oIF
                public void EW(int i, String str) {
                    if (lc.this.Zd != null) {
                        lc.this.Zd.a_(106);
                    }
                    lc.this.lc();
                }
            });
            View oA = this.lc.oA();
            this.oA.removeView(oA);
            if (oA.getParent() != null) {
                ((ViewGroup) oA.getParent()).removeView(oA);
            }
            this.oA.addView(oA, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        com.bytedance.sdk.component.adexpress.NP.Jjt jjt = this.Zd;
        if (jjt != null) {
            jjt.a_(106);
        }
    }

    public void EW(PVN pvn) {
        EW ew = this.lc;
        if (ew != null) {
            ew.EW(pvn);
        }
    }

    public void EW(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        EW ew = this.lc;
        if (ew != null) {
            ew.EW(tTDislikeDialogAbstract);
        }
    }

    public void EW(String str) {
        EW ew = this.lc;
        if (ew != null) {
            ew.EW(str);
        }
    }

    public void EW(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        EW ew = this.lc;
        if (ew != null) {
            ew.EW(pAGExpressAdWrapperListener);
        }
    }
}
