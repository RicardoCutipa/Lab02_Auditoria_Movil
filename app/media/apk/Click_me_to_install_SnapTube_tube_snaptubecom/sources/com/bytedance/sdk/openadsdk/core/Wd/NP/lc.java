package com.bytedance.sdk.openadsdk.core.Wd.NP;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.WorkerThread;
import com.bykv.vk.openvk.EW.EW.EW.bTk.a;
import com.bytedance.sdk.component.utils.Jjt;
import com.bytedance.sdk.component.utils.rHn;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt;
import com.bytedance.sdk.openadsdk.Zd.oIF;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd.NP.bTk;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu.fH;
import com.bytedance.sdk.openadsdk.dms.Wd;
import com.bytedance.sdk.openadsdk.dms.dms;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import o.d02;
import o.d05;
import o.i02;
import o.ui9;
import o.vz1;
/* loaded from: classes.dex */
public class lc extends com.bytedance.sdk.openadsdk.core.Wd.EW.EW {
    private long DF;
    private boolean FEW;
    private long MP;
    private final boolean Uo;
    private final String WDI;
    private int XDO;
    private NP Yx;
    private final rHn.EW Zw;
    private int eZ;
    private final boolean jio;
    private int kso;
    private oIF ktR;
    private final vz1.a oKp;
    private int pi;
    private WeakReference<EW> qcH;
    private WeakReference<ui9.c> uZU;
    private boolean vWG;
    private final Runnable vx;
    private final boolean xW;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(int i);

        void bTk();
    }

    public lc(Context context, ViewGroup viewGroup, UtC utC, String str, boolean z, boolean z2, boolean z3, oIF oif) {
        super(context, utC, viewGroup);
        this.DF = 0L;
        this.MP = 0L;
        this.vWG = true;
        this.kso = 0;
        this.pi = 0;
        this.oKp = new vz1.a() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.1
            @Override // o.vz1.a
            public void EW(vz1 vz1Var) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO, 5);
                            if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH != null) {
                                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH.EW(9);
                            }
                        } catch (Exception unused) {
                        }
                        lc.this.WDI();
                    }
                });
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO.Pfm() == null || ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO.Pfm().EW() == null) {
                    return;
                }
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO.Pfm().EW().Zd(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).seu);
            }

            @Override // o.vz1.a
            public void NP(vz1 vz1Var) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.removeCallbacks(lc.this.vx);
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (lc.this.uZU != null && lc.this.uZU.get() != null) {
                            lc.this.uZU.get();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF != null) {
                            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF.NP();
                        }
                    }
                });
                if (lc.this.xW) {
                    return;
                }
                lc lcVar = lc.this;
                lcVar.EW(lcVar.ktR);
            }

            @Override // o.vz1.a
            public void Zd(vz1 vz1Var) {
                com.bytedance.sdk.openadsdk.core.dms.EW Pfm = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO.Pfm();
                if (Pfm != null && Pfm.EW() != null) {
                    Pfm.EW().NP(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).seu);
                }
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO, 3);
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH != null) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH.EW(0);
                }
            }

            @Override // o.vz1.a
            public void oA(vz1 vz1Var) {
                com.bytedance.sdk.openadsdk.core.dms.EW Pfm = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO.Pfm();
                if (Pfm != null && Pfm.EW() != null) {
                    Pfm.EW().lc(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).seu);
                }
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH != null) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH.EW(1);
                }
            }

            @Override // o.vz1.a
            public void EW(vz1 vz1Var, long j) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).fH = false;
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.removeCallbacks(lc.this.vx);
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF != null) {
                            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF.NP();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).Jjt && lc.this.qcH != null && lc.this.qcH.get() != null) {
                            ((EW) lc.this.qcH.get()).bTk();
                        }
                    }
                });
                lc.this.DF();
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO, 0);
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH != null) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH.lc();
                }
                lc lcVar = lc.this;
                lcVar.EW(lcVar.ktR);
            }

            @Override // o.vz1.a
            public void NP(vz1 vz1Var, int i) {
            }

            @Override // o.vz1.a
            public void EW(vz1 vz1Var, final i02 i02Var) {
                String str2 = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).EW;
                ypP.EW(str2, "onError: " + i02Var.a() + ", " + i02Var.c() + ", " + i02Var.d());
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        int a = i02Var.a();
                        int c = i02Var.c();
                        if (lc.this.XiW() && c != -1004) {
                            return;
                        }
                        if (lc.this.lc(a, c)) {
                            ypP.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).EW, "Play video error，show result page、、、、、、、");
                            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO, (WeakReference<Context>) null, false);
                            lc.this.lc(true);
                            lc.this.Zd();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF != null) {
                            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF.NP();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).PVN != null) {
                            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).PVN.NP(lc.this.MP, d02.a(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).seu, ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).KW));
                        }
                        if (lc.this.uZU != null && lc.this.uZU.get() != null && !lc.this.XiW()) {
                            ((ui9.c) lc.this.uZU.get()).EW(a, c);
                        }
                    }
                });
                lc.this.EW(i02Var);
                com.bytedance.sdk.openadsdk.core.dms.EW Pfm = ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO.Pfm();
                if (Pfm != null && Pfm.EW() != null) {
                    Pfm.EW().EW(com.bytedance.sdk.openadsdk.core.dms.EW.EW.GENERAL_LINEAR_AD_ERROR);
                }
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO, 6);
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH != null) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH.EW(14);
                }
            }

            @Override // o.vz1.a
            public void EW(vz1 vz1Var, boolean z4) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF != null) {
                            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF.NP();
                        }
                    }
                });
            }

            @Override // o.vz1.a
            public void EW(vz1 vz1Var, int i, int i2) {
                com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        lc.this.Uo();
                    }
                });
            }

            @Override // o.vz1.a
            public void EW(vz1 vz1Var, int i, int i2, int i3) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).fH = true;
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF != null) {
                            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF.PS();
                            ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.postDelayed(lc.this.vx, 8000L);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO, 2);
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH != null) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH.EW(4);
                }
            }

            @Override // o.vz1.a
            public void lc(vz1 vz1Var) {
            }

            @Override // o.vz1.a
            public void EW(vz1 vz1Var, int i) {
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).fH = false;
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.removeCallbacks(lc.this.vx);
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF.NP();
                    }
                });
                com.bytedance.sdk.openadsdk.rHn.EW.oA.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO, 0);
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH != null) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).MsH.EW(5);
                }
            }

            @Override // o.vz1.a
            public void EW(vz1 vz1Var, final long j, final long j2) {
                if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).seu) < 50) {
                    return;
                }
                lc lcVar = lc.this;
                lcVar.EW(lcVar.ktR);
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).lc.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        lc.this.EW(j, j2);
                        lc.this.NP(j, j2);
                    }
                });
            }
        };
        this.XDO = 0;
        this.vx = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF != null) {
                    ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).dZO, (WeakReference<Context>) null, false);
                    ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF.NP();
                    lc.this.lc(true);
                    ypP.EW(((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).EW, "Show result page after error.......showAdCard");
                }
            }
        };
        this.Zw = new rHn.EW() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.6
            @Override // com.bytedance.sdk.component.utils.rHn.EW
            @WorkerThread
            public void EW(Context context2, Intent intent, boolean z4, final int i) {
                MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        lc.this.oA(i);
                    }
                });
            }
        };
        this.FEW = false;
        this.eZ = Jjt.lc(context);
        EW(z);
        this.WDI = str;
        try {
            this.kso = viewGroup.getWidth();
            this.pi = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        EW(context);
        this.xW = true;
        this.jio = z2;
        this.Uo = z3;
        if (oif != null) {
            this.ktR = oif;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lc(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
        if (r1 > 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0063, code lost:
        r2 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Uo() {
        /*
            r8 = this;
            com.bykv.vk.openvk.EW.EW.EW.bTk.a r0 = r8.vWG()     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L72
            com.bytedance.sdk.openadsdk.core.Wd.Zd.lc r0 = r8.bTk     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L72
            android.view.ViewGroup r1 = r8.rkJ     // Catch: java.lang.Throwable -> L6f
            if (r1 != 0) goto L10
            goto L72
        L10:
            int r0 = r0.Zd()     // Catch: java.lang.Throwable -> L6f
            com.bytedance.sdk.openadsdk.core.Wd.Zd.lc r1 = r8.bTk     // Catch: java.lang.Throwable -> L6f
            int r1 = r1.oA()     // Catch: java.lang.Throwable -> L6f
            android.view.ViewGroup r2 = r8.rkJ     // Catch: java.lang.Throwable -> L6f
            int r2 = r2.getWidth()     // Catch: java.lang.Throwable -> L6f
            android.view.ViewGroup r3 = r8.rkJ     // Catch: java.lang.Throwable -> L6f
            int r3 = r3.getHeight()     // Catch: java.lang.Throwable -> L6f
            if (r2 <= 0) goto L71
            if (r3 <= 0) goto L71
            if (r1 <= 0) goto L71
            if (r0 > 0) goto L2f
            goto L71
        L2f:
            if (r0 != r1) goto L38
            if (r2 <= r3) goto L36
            r0 = r3
        L34:
            r1 = r0
            goto L58
        L36:
            r0 = r2
            goto L34
        L38:
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r0 <= r1) goto L4b
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L6f
            float r0 = r0 * r6
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L6f
            float r0 = r0 / r1
            double r6 = (double) r2     // Catch: java.lang.Throwable -> L6f
            double r6 = r6 * r4
            double r0 = (double) r0     // Catch: java.lang.Throwable -> L6f
            double r6 = r6 / r0
            int r0 = (int) r6     // Catch: java.lang.Throwable -> L6f
            r1 = r2
            goto L58
        L4b:
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L6f
            float r1 = r1 * r6
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L6f
            float r1 = r1 / r0
            double r6 = (double) r3     // Catch: java.lang.Throwable -> L6f
            double r6 = r6 * r4
            double r0 = (double) r1     // Catch: java.lang.Throwable -> L6f
            double r6 = r6 / r0
            int r0 = (int) r6     // Catch: java.lang.Throwable -> L6f
            r1 = r0
            r0 = r3
        L58:
            if (r0 > r3) goto L5e
            if (r0 > 0) goto L5d
            goto L5e
        L5d:
            r3 = r0
        L5e:
            if (r1 > r2) goto L64
            if (r1 > 0) goto L63
            goto L64
        L63:
            r2 = r1
        L64:
            com.bytedance.sdk.component.utils.rkJ r0 = r8.lc     // Catch: java.lang.Throwable -> L6f
            com.bytedance.sdk.openadsdk.core.Wd.NP.lc$5 r1 = new com.bytedance.sdk.openadsdk.core.Wd.NP.lc$5     // Catch: java.lang.Throwable -> L6f
            r1.<init>()     // Catch: java.lang.Throwable -> L6f
            r0.post(r1)     // Catch: java.lang.Throwable -> L6f
            return
        L6f:
            r0 = move-exception
            goto L7f
        L71:
            return
        L72:
            android.content.Context r0 = r8.YB     // Catch: java.lang.Throwable -> L6f
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L6f
            com.bykv.vk.openvk.EW.EW.EW.bTk.a r0 = r8.vWG()     // Catch: java.lang.Throwable -> L6f
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L6f
            return
        L7f:
            r0.toString()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.Uo():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void WDI() {
        this.XDO++;
        oA oAVar = this.oIF;
        if (oAVar == null) {
            return;
        }
        oAVar.NP();
        ui9.a aVar = this.PVN;
        if (aVar != null) {
            aVar.EW(this.MP, d02.a(this.seu, this.KW));
        }
        this.MP = System.currentTimeMillis() - this.DF;
        if (this.vWG) {
            this.oIF.EW(this.dZO, (WeakReference<Context>) null, true);
        }
        if (!this.phC) {
            this.phC = true;
            long j = this.KW;
            NP(j, j);
            long j2 = this.KW;
            this.seu = j2;
            this.AJB = j2;
            NP(this.ktR);
        }
        if (!this.Jjt && this.du) {
            oA(this.oIF, null);
        }
        this.Wd = true;
    }

    private void jio() {
        com.bytedance.sdk.openadsdk.core.Wd.Zd.lc lcVar = this.bTk;
        if (lcVar != null) {
            if (lcVar.oIF()) {
                if (this.dms) {
                    phC();
                } else {
                    NP(this.nY);
                }
            } else {
                this.bTk.EW(false, this.seu, this.Mw);
            }
        }
        if (this.fg.get()) {
            PVN();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oA(int i) {
        Zd(i);
        if (i == 4) {
            this.PS = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a vWG() {
        oA oAVar;
        if (this.YB.getResources().getConfiguration().orientation != 1 || (oAVar = this.oIF) == null) {
            return null;
        }
        return oAVar.dms();
    }

    public void MP() {
        if (this.FEW && this.Ps) {
            this.FEW = false;
            rHn.EW(this.Zw);
        }
    }

    public void UtC() {
        if (this.FEW || !this.Ps) {
            return;
        }
        Context applicationContext = PS.EW().getApplicationContext();
        this.FEW = true;
        rHn.EW(this.Zw, applicationContext);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public void Zd() {
        com.bytedance.sdk.openadsdk.core.Wd.Zd.lc lcVar = this.bTk;
        if (lcVar != null) {
            lcVar.ypP();
            this.bTk = null;
        }
        if (this.vWG) {
            if (!"embeded_ad".equals(this.WDI)) {
                this.oIF.EW(this.dZO, (WeakReference<Context>) null, true);
            } else {
                this.oIF.fg();
            }
            this.lc.removeCallbacksAndMessages(null);
            this.ypP.clear();
            if (this.Jjt) {
                MP();
            }
        }
    }

    public void dZO(boolean z) {
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.EW();
        }
        oA oAVar2 = this.oIF;
        if (oAVar2 != null && z) {
            oAVar2.UtC();
        }
        jio();
    }

    public void oIF(boolean z) {
        this.vWG = z;
    }

    public void xW() {
        com.bytedance.sdk.openadsdk.core.dms.bTk btk = this.MsH;
        if (btk != null) {
            btk.EW(13);
        }
    }

    private void lc(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        lcVar.lc(0);
        this.bTk.EW(lcVar);
        this.DF = System.currentTimeMillis();
        this.oIF.lc(8);
        this.oIF.lc(0);
        EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).bTk == null) {
                    return;
                }
                lc.this.DF = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).oIF.Zd(0);
                ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).bTk.EW(true, ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).seu, ((com.bytedance.sdk.openadsdk.core.Wd.EW.EW) lc.this).Mw);
            }
        });
        if (this.Jjt) {
            UtC();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public void NP() {
        oA oAVar = this.oIF;
        if (oAVar != null) {
            oAVar.EW();
        }
        oA oAVar2 = this.oIF;
        if (oAVar2 != null) {
            oAVar2.UtC();
        }
        jio();
    }

    public void EW(final bTk.EW ew) {
        oA oAVar;
        if (!this.Jjt || (oAVar = this.oIF) == null) {
            return;
        }
        oAVar.EW(new bTk.EW() { // from class: com.bytedance.sdk.openadsdk.core.Wd.NP.lc.2
            @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk.EW
            public void EW(View view, int i) {
                bTk.EW ew2 = ew;
                if (ew2 != null) {
                    ew2.EW(view, i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(long j, long j2) {
        this.dZO.lc(j);
        this.seu = j;
        this.KW = j2;
        this.oIF.EW(j, j2);
        this.oIF.EW(d02.a(j, j2));
        try {
            ui9.a aVar = this.PVN;
            if (aVar != null) {
                aVar.EW(j, j2);
            }
        } catch (Throwable th) {
            ypP.EW(this.EW, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.dms.EW Pfm = this.dZO.Pfm();
        if (Pfm == null || Pfm.EW() == null) {
            return;
        }
        Pfm.EW().EW(j, j2, this.MsH);
    }

    public void EW(PAGNativeAd pAGNativeAd) {
        oA oAVar;
        if (!this.Jjt || (oAVar = this.oIF) == null) {
            return;
        }
        oAVar.EW(pAGNativeAd);
    }

    private void Zd(int i) {
        if (this.eZ == i) {
            return;
        }
        this.eZ = i;
        if (i != 4 && i != 0) {
            this.UtC = false;
        }
        if (!this.UtC && !Jjt() && this.jio) {
            NP(2, i);
        }
        WeakReference<EW> weakReference = this.qcH;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.qcH.get().EW(this.eZ);
    }

    public void EW(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.kso = i;
        this.pi = i2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public void lc() {
        EW(true, 3);
    }

    public void lc(int i) {
        Zd(i);
        if (i == 4) {
            this.PS = false;
            NP();
        }
    }

    public void EW(NP np) {
        this.Yx = np;
    }

    private void EW(Context context) {
        ViewGroup dmsVar;
        if (this.Jjt) {
            dmsVar = new Wd(context);
        } else {
            dmsVar = new dms(context);
        }
        ViewGroup viewGroup = dmsVar;
        if (this.Jjt) {
            this.oIF = new oA(context, viewGroup, true, 17, this.dZO, this, rHn());
        } else {
            this.oIF = new Zd(context, viewGroup, true, 17, this.dZO, this, false);
        }
        this.oIF.EW(this);
    }

    private boolean NP(int i, int i2) {
        if (i2 == 0) {
            EW();
            this.PS = true;
            oA oAVar = this.oIF;
            if (oAVar != null) {
                oAVar.EW(this.dZO, (WeakReference<Context>) null, false);
            }
        }
        if (i2 != 4 && i2 != 0) {
            oA oAVar2 = this.oIF;
            if (oAVar2 != null) {
                oAVar2.EW();
            }
            EW();
            this.PS = true;
            this.UtC = false;
            oA oAVar3 = this.oIF;
            if (oAVar3 != null) {
                return oAVar3.EW(i, this.dZO.kso(), this.Uo);
            }
        } else if (i2 == 4) {
            this.PS = false;
            oA oAVar4 = this.oIF;
            if (oAVar4 != null) {
                oAVar4.Jjt();
            }
        }
        return true;
    }

    public com.bytedance.sdk.openadsdk.core.dms.bTk EW(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (this.dZO.ZdT()) {
            if (this.MsH == null) {
                this.MsH = com.bytedance.sdk.openadsdk.core.dms.bTk.EW();
            }
            this.MsH.EW(view, this.dZO.Pfm().Wd());
            if (list != null && list.size() > 0) {
                for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                    if (pair != null) {
                        Object obj = pair.second;
                        this.MsH.EW((View) pair.first, obj == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) obj);
                    }
                }
            }
            return this.MsH;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public void EW(ui9.c cVar) {
        this.uZU = new WeakReference<>(cVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public boolean EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        if (this.bTk != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        } else if (TextUtils.isEmpty(lcVar.dms())) {
            ypP.EW(this.EW, "[video] play video stop , because no video info");
            return false;
        } else {
            lc(false);
            lcVar.dms();
            NP(lcVar);
            KW();
            com.bytedance.sdk.openadsdk.core.dms.bTk btk = this.MsH;
            if (btk != null) {
                btk.EW(false, 0.0f);
            }
            if (!fH.NP(this.WDI) || this.seu <= 0) {
                this.seu = lcVar.oIF();
            }
            if (lcVar.oIF() <= 0) {
                this.phC = false;
                this.fg.set(false);
            } else {
                long oIF = lcVar.oIF();
                this.seu = oIF;
                this.AJB = Math.max(this.AJB, oIF);
            }
            oA oAVar = this.oIF;
            if (oAVar != null) {
                oAVar.EW();
                if (this.XDO == 0) {
                    this.oIF.oIF();
                }
                this.oIF.lc(lcVar.oA(), lcVar.bTk());
                this.oIF.lc(this.rkJ);
                this.oIF.EW(lcVar.oA(), lcVar.bTk());
            }
            if (this.bTk == null) {
                com.bytedance.sdk.openadsdk.core.Wd.Zd.lc lcVar2 = new com.bytedance.sdk.openadsdk.core.Wd.Zd.lc();
                this.bTk = lcVar2;
                lcVar2.EW(this.oKp);
            }
            du();
            this.MP = 0L;
            try {
                lc(lcVar);
                return true;
            } catch (Exception e) {
                ypP.EW(this.EW, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e)));
                return false;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, o.ui9
    public void EW(boolean z, int i) {
        if (!this.phC && this.fg.get()) {
            if (z) {
                Jjt.EW ew = new Jjt.EW();
                ew.EW(oA());
                ew.lc(dZO());
                ew.NP(bTk());
                ew.lc(i);
                ew.Zd(oIF());
                com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(this.oIF, ew, this.ktR);
                this.phC = false;
            } else {
                MsH();
            }
        }
        Zd();
        com.bytedance.sdk.openadsdk.core.dms.bTk btk = this.MsH;
        if (btk != null) {
            btk.Zd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW, com.bytedance.sdk.openadsdk.core.Wd.NP.EW
    public void EW(d05 d05Var, View view) {
        com.bytedance.sdk.openadsdk.core.Wd.Zd.lc lcVar = this.bTk;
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
            dZO(false);
            oA oAVar3 = this.oIF;
            if (oAVar3 != null) {
                oAVar3.NP(false, false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.EW.EW
    public void EW(d05 d05Var, View view, boolean z) {
        bTk(!this.du);
        if (this.YB instanceof Activity) {
            oA oAVar = this.oIF;
            if (oAVar != null) {
                oAVar.NP(this.rkJ);
                this.oIF.lc(false);
            }
            EW(1);
            WeakReference<ui9.b> weakReference = this.XiW;
            ui9.b bVar = weakReference != null ? weakReference.get() : null;
            if (bVar != null) {
                bVar.EW(this.du);
            }
        }
    }

    public void EW(EW ew) {
        this.qcH = new WeakReference<>(ew);
    }
}
