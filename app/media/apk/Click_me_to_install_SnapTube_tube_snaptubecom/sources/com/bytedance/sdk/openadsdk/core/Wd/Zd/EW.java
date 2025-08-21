package com.bytedance.sdk.openadsdk.core.Wd.Zd;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.EW.EW.EW.bTk.a;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd.NP.oA;
import com.bytedance.sdk.openadsdk.core.Wd.Zd.lc;
import com.bytedance.sdk.openadsdk.core.dms.bTk;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.dms.Wd;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.Objects;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.d02;
import o.d05;
import o.i02;
import o.ui9;
import o.vz1;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.openadsdk.core.Wd.EW.EW {
    protected long DF;
    protected boolean MP;
    private long Uo;
    private final oIF WDI;
    private long jio;
    private InterfaceC0150EW kso;
    private final Runnable qcH;
    private final int uZU;
    private boolean vWG;
    final lc.NP xW;

    /* renamed from: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0150EW {
        void EW(int i);
    }

    public EW(Context context, ViewGroup viewGroup, UtC utC, oIF oif) {
        super(context, utC, viewGroup);
        this.jio = 0L;
        this.Uo = 0L;
        this.vWG = false;
        this.DF = 0L;
        this.MP = false;
        this.xW = new AnonymousClass1();
        this.qcH = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).PVN != null) {
                    EW.this.UtC();
                    ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).PVN.EW();
                }
            }
        };
        this.WDI = oif;
        this.uZU = utC.KO();
        if (utC.ZdT() && utC.Pfm() != null && this.rkJ != null) {
            if (this.MsH == null) {
                this.MsH = bTk.EW();
            }
            this.MsH.EW(this.rkJ, utC.Pfm().Wd());
        }
        oA oAVar = new oA(context.getApplicationContext(), new Wd(context), true, 17, this.dZO, this);
        this.oIF = oAVar;
        oAVar.EW(this);
    }

    public void UtC() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW
    public boolean fH() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kso() {
        return this.dZO.sZ() == 100.0f;
    }

    private boolean pi() {
        return WDI() == null || this.bTk == null || (!com.bytedance.sdk.openadsdk.core.ypP.lc.EW(this.dZO.rkJ()) ? this.dZO.Uo() != null : this.dZO.uZU() != null) || this.dZO.KW() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qcH() {
        if (this.oIF == null) {
            return;
        }
        this.lc.removeCallbacks(this.qcH);
        this.oIF.NP();
        this.Uo = System.currentTimeMillis() - this.jio;
        if (!this.vWG) {
            this.vWG = true;
            long j = this.KW;
            NP(j, j);
            long j2 = this.KW;
            this.seu = j2;
            this.AJB = j2;
            NP(this.WDI);
        }
        ui9.a aVar = this.PVN;
        if (aVar != null) {
            aVar.EW(this.Uo, d02.a(this.seu, this.KW));
        }
        this.Wd = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uZU() {
        int uZU;
        int i = this.rHn.oA;
        if (i != 2 && i != 1) {
            uZU = i == 4 ? PS.Zd().seu(String.valueOf(this.uZU)) : 5000;
        } else {
            uZU = PS.Zd().uZU() * 1000;
        }
        this.lc.removeCallbacks(this.qcH);
        this.lc.postDelayed(this.qcH, uZU);
    }

    private void vWG() {
        this.bTk.lc(nY());
        this.bTk.EW(this.rHn);
        this.jio = System.currentTimeMillis();
        this.oIF.lc(8);
        this.oIF.lc(0);
        EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.2
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).bTk == null) {
                    return;
                }
                EW.this.jio = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF.Zd(0);
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).bTk.EW(true, ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).seu, ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).Mw);
            }
        });
    }

    public void MP() {
        this.xW.EW((vz1) null, 0, 0);
    }

    public void Uo() {
        bTk btk = this.MsH;
        if (btk != null) {
            btk.EW(13);
        }
    }

    public a WDI() {
        oA oAVar = this.oIF;
        if (oAVar != null) {
            return oAVar.dms();
        }
        return null;
    }

    public void jio() {
        bTk btk = this.MsH;
        if (btk != null) {
            btk.EW(2);
        }
    }

    public void xW() {
        if (this.vWG || !this.fg.get()) {
            return;
        }
        PVN();
        com.bytedance.sdk.openadsdk.core.dms.EW Pfm = this.dZO.Pfm();
        if (Pfm == null || Pfm.EW() == null) {
            return;
        }
        Pfm.EW().lc(oA());
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements lc.NP {
        private boolean NP = true;

        public AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void EW(vz1 vz1Var) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW;
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH != null) {
                        try {
                            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH.EW(9);
                        } catch (Exception unused2) {
                        }
                    }
                    EW.this.qcH();
                }
            });
            com.bytedance.sdk.openadsdk.core.dms.EW Pfm = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO.Pfm();
            if (Pfm != null && Pfm.EW() != null) {
                long oA = EW.this.oA();
                Pfm.EW().Zd(oA);
                Pfm.EW().oA(oA);
            }
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO, 5);
            if (EW.this.kso != null) {
                EW.this.kso.EW(3);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void NP(vz1 vz1Var) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW;
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.removeCallbacks(EW.this.qcH);
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF != null) {
                        ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF.NP();
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void Zd(vz1 vz1Var) {
            com.bytedance.sdk.openadsdk.core.dms.EW Pfm = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO.Pfm();
            if (Pfm != null && Pfm.EW() != null) {
                Pfm.EW().NP(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).seu);
            }
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO, 3);
            if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH != null) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH.EW(0);
            }
            if (EW.this.kso != null) {
                EW.this.kso.EW(2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void lc(vz1 vz1Var) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW;
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void oA(vz1 vz1Var) {
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO, 0);
            if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH != null) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH.EW(1);
            }
            if (EW.this.kso != null) {
                EW.this.kso.EW(1);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void NP(vz1 vz1Var, int i) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void EW(vz1 vz1Var, long j) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW;
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).fH = false;
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.removeCallbacks(EW.this.qcH);
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.1.2
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF != null) {
                        ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF.NP();
                    }
                }
            });
            if (!((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).fg.get()) {
                EW ew = EW.this;
                ew.DF = j;
                ew.EW(ew.WDI);
                EW.this.DF();
            }
            if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH != null) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH.lc();
            }
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO, 0);
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void EW(vz1 vz1Var, i02 i02Var) {
            String str = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW;
            ypP.EW(str, "onError: " + i02Var.a() + RequestTimeModel.DELIMITER + i02Var.c() + RequestTimeModel.DELIMITER + i02Var.d());
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.removeCallbacks(EW.this.qcH);
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF != null) {
                        ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF.NP();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).PVN != null) {
                        ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).PVN.NP(EW.this.Uo, d02.a(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).seu, ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).KW));
                    }
                }
            });
            EW.this.EW(i02Var);
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO, 6);
            if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH != null) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH.EW(14);
            }
            if (EW.this.kso != null) {
                EW.this.kso.EW(4);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void EW(vz1 vz1Var, boolean z) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW;
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.removeCallbacks(EW.this.qcH);
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF != null) {
                        ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF.NP();
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void EW(vz1 vz1Var, int i, int i2) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW;
            com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).bTk == null) {
                        return;
                    }
                    try {
                        final float Zd = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).bTk.Zd();
                        final float oA = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).bTk.oA();
                        if (Zd != 0.0f && oA != 0.0f) {
                            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.1.6.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (!EW.this.kso()) {
                                        EW.this.EW(Zd, oA);
                                    } else if (!Mw.NP(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO) && ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).rHn.oA != 4) {
                                        if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO.MsH() == 3) {
                                            EW.this.EW(true, Zd, oA);
                                        } else if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO.MsH() != 0) {
                                            EW.this.NP(Zd, oA);
                                        } else {
                                            EW.this.lc(Zd, oA);
                                        }
                                    } else {
                                        EW.this.EW(true, Zd, oA);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        ypP.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW, th.getMessage());
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void EW(vz1 vz1Var, int i, int i2, int i3) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW;
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).fH = true;
            EW.this.uZU();
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF != null) {
                        ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF.PS();
                    }
                }
            });
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO, 3);
            if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH != null) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH.EW(4);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void EW(vz1 vz1Var, int i) {
            String unused = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW;
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).fH = false;
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.removeCallbacks(EW.this.qcH);
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF != null) {
                        ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF.NP();
                    }
                }
            });
            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO, 0);
            if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH != null) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH.EW(5);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP, o.vz1.a
        public void EW(vz1 vz1Var, long j, long j2) {
            if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).seu) < 50) {
                return;
            }
            EW ew = EW.this;
            ew.EW(ew.WDI);
            EW.this.EW(j, j2);
            EW.this.NP(j, j2);
            com.bytedance.sdk.openadsdk.core.dms.EW Pfm = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).dZO.Pfm();
            if (Pfm != null && Pfm.EW() != null) {
                Pfm.EW().EW(j, j2, ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).MsH);
            }
            if (!this.NP || j2 - j >= 500) {
                return;
            }
            this.NP = false;
            EW(vz1Var);
        }

        @Override // com.bytedance.sdk.openadsdk.core.Wd.Zd.lc.NP
        public void EW(int i, int i2) {
            EW ew = EW.this;
            ew.NP(ew.WDI);
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).rHn.Zd = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).bTk.fg();
            EW.this.KW();
            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).fg.set(false);
            EW ew2 = EW.this;
            ew2.EW(ew2.WDI);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public void Zd() {
        lc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public void lc() {
        lc lcVar = this.bTk;
        if (lcVar == null) {
            return;
        }
        lcVar.ypP();
        this.bTk = null;
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.seu();
        }
        this.lc.removeCallbacks(this.qcH);
        this.lc.removeCallbacksAndMessages(null);
        bTk btk = this.MsH;
        if (btk != null) {
            btk.Zd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public void NP() {
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.EW();
            this.oIF.Jjt();
            this.oIF.UtC();
        }
        lc lcVar = this.bTk;
        if (lcVar != null) {
            if (lcVar.oIF()) {
                if (this.dms) {
                    if (seu.Ps()) {
                        this.bTk.NP(3);
                        lc lcVar2 = this.bTk;
                        lcVar2.EW(false, lcVar2.PS(), this.Mw);
                    } else {
                        phC();
                    }
                } else {
                    NP(this.nY);
                }
            } else {
                this.bTk.EW(false, this.seu, this.Mw);
            }
        }
        if (this.vWG || !this.fg.get()) {
            return;
        }
        PVN();
        com.bytedance.sdk.openadsdk.core.dms.EW Pfm = this.dZO.Pfm();
        if (Pfm == null || Pfm.EW() == null) {
            return;
        }
        Pfm.EW().lc(oA());
    }

    public void EW(boolean z, float f, float f2) {
        try {
            Objects.toString(this.dZO.DF());
            if (!pi() || z) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (WDI() != null) {
                    if (WDI() instanceof TextureView) {
                        ((TextureView) WDI()).setLayoutParams(layoutParams);
                    } else if (WDI() instanceof SurfaceView) {
                        ((SurfaceView) WDI()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.rkJ.getLayoutParams();
                    if (this.rkJ.getHeight() > 0) {
                        float min = Math.min(this.rkJ.getWidth() / f, this.rkJ.getHeight() / f2);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f * min);
                            layoutParams.height = (int) (f2 * min);
                            if (WDI() instanceof TextureView) {
                                ((TextureView) WDI()).setLayoutParams(layoutParams);
                            } else if (WDI() instanceof SurfaceView) {
                                ((SurfaceView) WDI()).setLayoutParams(layoutParams);
                            }
                            if (this.rHn.oA == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.rkJ.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ypP.EW(this.EW, "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc(float f, float f2) {
        try {
            if (WDI() != null && this.bTk != null) {
                boolean z = this.dZO.Prr() == 1;
                int[] NP = jio.NP(PS.EW());
                EW(NP[0], NP[1], f, f2, z);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008b A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:2:0x0000, B:5:0x0010, B:9:0x0025, B:13:0x0031, B:21:0x0048, B:27:0x005c, B:37:0x0079, B:39:0x008b, B:41:0x0093, B:45:0x00ae, B:47:0x00b6, B:42:0x009d, B:44:0x00a5, B:33:0x006e, B:19:0x0040), top: B:51:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void NP(float r12, float r13) {
        /*
            r11 = this;
            com.bytedance.sdk.openadsdk.core.model.UtC r0 = r11.dZO     // Catch: java.lang.Throwable -> L39
            com.bytedance.sdk.openadsdk.AdSlot r0 = r0.DF()     // Catch: java.lang.Throwable -> L39
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L39
            boolean r0 = r11.pi()     // Catch: java.lang.Throwable -> L39
            if (r0 == 0) goto L10
            return
        L10:
            android.content.Context r0 = com.bytedance.sdk.openadsdk.core.PS.EW()     // Catch: java.lang.Throwable -> L39
            int[] r0 = com.bytedance.sdk.openadsdk.utils.jio.NP(r0)     // Catch: java.lang.Throwable -> L39
            com.bytedance.sdk.openadsdk.core.model.UtC r1 = r11.dZO     // Catch: java.lang.Throwable -> L39
            int r1 = r1.Prr()     // Catch: java.lang.Throwable -> L39
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L24
            r1 = 1
            goto L25
        L24:
            r1 = 0
        L25:
            r4 = r0[r2]     // Catch: java.lang.Throwable -> L39
            float r6 = (float) r4     // Catch: java.lang.Throwable -> L39
            r0 = r0[r3]     // Catch: java.lang.Throwable -> L39
            float r7 = (float) r0     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L3c
            int r0 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r0 <= 0) goto L48
            r10 = 1
            r5 = r11
            r8 = r12
            r9 = r13
            r5.EW(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L39
            return
        L39:
            r12 = move-exception
            goto Lc0
        L3c:
            int r0 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r0 >= 0) goto L48
            r10 = 0
            r5 = r11
            r8 = r12
            r9 = r13
            r5.EW(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L39
            return
        L48:
            float r0 = r12 / r13
            float r4 = r6 / r7
            r5 = 1098907648(0x41800000, float:16.0)
            r8 = 1091567616(0x41100000, float:9.0)
            if (r1 == 0) goto L63
            r1 = 1058013184(0x3f100000, float:0.5625)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 >= 0) goto L74
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L74
            float r8 = r8 * r7
            float r12 = r8 / r5
            r13 = r7
        L61:
            r2 = 1
            goto L74
        L63:
            r1 = 1071877689(0x3fe38e39, float:1.7777778)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 <= 0) goto L74
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L74
            float r8 = r8 * r6
            float r13 = r8 / r5
            r12 = r6
            goto L61
        L74:
            if (r2 != 0) goto L77
            goto L79
        L77:
            r6 = r12
            r7 = r13
        L79:
            android.widget.RelativeLayout$LayoutParams r12 = new android.widget.RelativeLayout$LayoutParams     // Catch: java.lang.Throwable -> L39
            int r13 = (int) r6     // Catch: java.lang.Throwable -> L39
            int r0 = (int) r7     // Catch: java.lang.Throwable -> L39
            r12.<init>(r13, r0)     // Catch: java.lang.Throwable -> L39
            r1 = 13
            r12.addRule(r1)     // Catch: java.lang.Throwable -> L39
            com.bykv.vk.openvk.EW.EW.EW.bTk.a r1 = r11.WDI()     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto Lbf
            com.bykv.vk.openvk.EW.EW.EW.bTk.a r1 = r11.WDI()     // Catch: java.lang.Throwable -> L39
            boolean r1 = r1 instanceof android.view.TextureView     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto L9d
            com.bykv.vk.openvk.EW.EW.EW.bTk.a r1 = r11.WDI()     // Catch: java.lang.Throwable -> L39
            android.view.TextureView r1 = (android.view.TextureView) r1     // Catch: java.lang.Throwable -> L39
            r1.setLayoutParams(r12)     // Catch: java.lang.Throwable -> L39
            goto Lae
        L9d:
            com.bykv.vk.openvk.EW.EW.EW.bTk.a r1 = r11.WDI()     // Catch: java.lang.Throwable -> L39
            boolean r1 = r1 instanceof android.view.SurfaceView     // Catch: java.lang.Throwable -> L39
            if (r1 == 0) goto Lae
            com.bykv.vk.openvk.EW.EW.EW.bTk.a r1 = r11.WDI()     // Catch: java.lang.Throwable -> L39
            android.view.SurfaceView r1 = (android.view.SurfaceView) r1     // Catch: java.lang.Throwable -> L39
            r1.setLayoutParams(r12)     // Catch: java.lang.Throwable -> L39
        Lae:
            android.view.ViewGroup r12 = r11.rkJ     // Catch: java.lang.Throwable -> L39
            android.view.ViewGroup$LayoutParams r12 = r12.getLayoutParams()     // Catch: java.lang.Throwable -> L39
            if (r12 == 0) goto Lbf
            r12.height = r0     // Catch: java.lang.Throwable -> L39
            r12.width = r13     // Catch: java.lang.Throwable -> L39
            android.view.ViewGroup r13 = r11.rkJ     // Catch: java.lang.Throwable -> L39
            r13.setLayoutParams(r12)     // Catch: java.lang.Throwable -> L39
        Lbf:
            return
        Lc0:
            java.lang.String r13 = r11.EW
            java.lang.String r0 = "changeSize error"
            com.bytedance.sdk.component.utils.ypP.EW(r13, r0, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.NP(float, float):void");
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public boolean EW(@NonNull com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        int du;
        View view;
        if (this.bTk != null) {
            ypP.EW(this.EW, "playVideoUrl: already invoked");
            return false;
        }
        lcVar.dms();
        if (TextUtils.isEmpty(lcVar.dms())) {
            ypP.EW(this.EW, "No video info");
            return false;
        }
        NP(lcVar);
        lcVar.lc(1);
        this.MP = !lcVar.dms().startsWith("http");
        if (this.MsH != null) {
            if (this.rHn.oA == 1) {
                du = PS.Zd().AJB(String.valueOf(this.uZU));
            } else {
                du = PS.Zd().du(String.valueOf(this.uZU));
            }
            ViewGroup viewGroup = this.rkJ;
            if (viewGroup != null && (view = (View) viewGroup.getParent()) != null) {
                try {
                    View findViewById = view.findViewById(dms.ypP);
                    View findViewById2 = view.findViewById(dms.MOF);
                    bTk btk = this.MsH;
                    FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                    btk.EW(findViewById2, friendlyObstructionPurpose);
                    this.MsH.EW(findViewById, friendlyObstructionPurpose);
                } catch (Throwable unused) {
                }
            }
            this.MsH.EW(du > 0, du / 1000.0f);
        }
        KW();
        if (lcVar.oIF() > 0) {
            long oIF = lcVar.oIF();
            this.seu = oIF;
            this.AJB = Math.max(this.AJB, oIF);
        }
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.EW();
            this.oIF.oIF();
            this.oIF.lc(lcVar.oA(), lcVar.bTk());
            this.oIF.lc(this.rkJ);
        }
        lc lcVar2 = new lc();
        this.bTk = lcVar2;
        lcVar2.EW(this.xW);
        du();
        this.Uo = 0L;
        vWG();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(final long j, final long j2) {
        this.dZO.lc(j);
        this.seu = j;
        this.KW = j2;
        final int a = d02.a(j, j2);
        this.lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.Zd.EW.4
            @Override // java.lang.Runnable
            public void run() {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF.EW(j, j2);
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).oIF.EW(a);
                try {
                    if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).PVN != null) {
                        ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).PVN.EW(j, j2);
                    }
                } catch (Throwable th) {
                    ypP.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) EW.this).EW, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public void EW(boolean z, int i) {
        lc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(float f, float f2) {
        ViewGroup viewGroup;
        try {
            if (WDI() != null && this.bTk != null && (viewGroup = this.rkJ) != null) {
                float width = viewGroup.getWidth();
                float height = this.rkJ.getHeight();
                if (f / (width * 1.0f) <= f2 / (1.0f * height)) {
                    width = f * (height / f2);
                } else {
                    height = f2 * (width / f);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (WDI() instanceof TextureView) {
                    ((TextureView) WDI()).setLayoutParams(layoutParams);
                } else if (WDI() instanceof SurfaceView) {
                    ((SurfaceView) WDI()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            ypP.EW(this.EW, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void EW(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            try {
                f3 = this.dZO.kso().C();
                f4 = this.dZO.kso().j();
            } catch (Throwable unused) {
                return;
            }
        }
        if (f4 > 0.0f && f3 > 0.0f) {
            if (z) {
                if (f3 < f4) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
            } else if (f3 > f4) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
            }
            layoutParams.addRule(13);
            if (WDI() != null) {
                if (WDI() instanceof TextureView) {
                    ((TextureView) WDI()).setLayoutParams(layoutParams);
                } else if (WDI() instanceof SurfaceView) {
                    ((SurfaceView) WDI()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.rkJ.getLayoutParams();
                if (!com.bytedance.sdk.component.adexpress.Zd.NP.EW(PS.EW()) || this.rkJ.getHeight() <= 0 || layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                this.rkJ.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public void EW(d05 d05Var, View view) {
        lc lcVar = this.bTk;
        if (lcVar == null) {
            return;
        }
        if (lcVar.bTk()) {
            EW();
            this.oIF.NP(true, false);
            this.oIF.bTk();
        } else if (!this.bTk.oIF()) {
            oA oAVar = this.oIF;
            if (oAVar != null) {
                oAVar.lc(this.rkJ);
            }
            Zd(this.seu);
            oA oAVar2 = this.oIF;
            if (oAVar2 != null) {
                oAVar2.NP(false, false);
            }
        } else {
            NP();
            oA oAVar3 = this.oIF;
            if (oAVar3 != null) {
                oAVar3.NP(false, false);
            }
        }
    }

    public void EW(InterfaceC0150EW interfaceC0150EW) {
        this.kso = interfaceC0150EW;
    }
}
