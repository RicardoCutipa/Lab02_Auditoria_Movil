package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.component.bTk;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.dZO;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.fg;
import com.bytedance.sdk.openadsdk.core.settings.dms;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.xW;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class oIF implements rkJ.EW {
    private final Context EW;
    private final du<com.bytedance.sdk.openadsdk.Zd.EW> NP;
    private boolean YB;
    private AdSlot bTk;
    private int dZO;
    private final bTk lc;
    private PAGAppOpenAdLoadListener oIF;
    private final AtomicBoolean Zd = new AtomicBoolean(false);
    private int oA = 0;
    private volatile int seu = 0;
    private final com.bytedance.sdk.openadsdk.core.model.rkJ AJB = new com.bytedance.sdk.openadsdk.core.model.rkJ();

    public oIF(Context context) {
        if (context != null) {
            this.EW = context.getApplicationContext();
        } else {
            this.EW = PS.EW();
        }
        this.NP = PS.lc();
        this.lc = bTk.EW(this.EW);
    }

    private void NP(@NonNull final AdSlot adSlot) {
        final xW EW = xW.EW();
        this.seu = 1;
        fg fgVar = new fg();
        fgVar.AJB = this.AJB;
        fgVar.Zd = 1;
        fgVar.dZO = 2;
        this.NP.EW(adSlot, fgVar, 3, new du.EW() { // from class: com.bytedance.sdk.openadsdk.component.oIF.1
            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(int i, String str) {
                oIF.this.seu = 3;
                oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(2, 100, i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.du.EW
            public void EW(final com.bytedance.sdk.openadsdk.core.model.EW ew, com.bytedance.sdk.openadsdk.core.model.NP np) {
                oIF.this.seu = 2;
                if (ew == null || ew.lc() == null || ew.lc().size() == 0) {
                    oIF.this.seu = 3;
                    oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(2, 100, (int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, dZO.EW(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)));
                    np.EW(-3);
                    com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
                    return;
                }
                final UtC utC = ew.lc().get(0);
                long Wd = utC.Wd();
                oIF.this.AJB.NP = Wd;
                boolean bTk = UtC.bTk(utC);
                if (utC.nt()) {
                    oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 100, utC, ew));
                } else if (bTk) {
                    oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 100, utC, ew));
                    if (UtC.oA(utC)) {
                        oIF.this.EW(utC, adSlot, false, ew);
                    } else {
                        oIF.this.EW(utC, false, ew);
                    }
                } else {
                    if (UtC.oA(utC)) {
                        int ypP = PS.Zd().ypP();
                        if (ypP == 1 || ypP == 3) {
                            oIF.this.AJB.NP = -1L;
                            oIF.this.AJB.EW(3);
                            oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 100, utC, ew));
                            oIF.this.EW(utC, adSlot, false, ew);
                            return;
                        }
                        oIF oif = oIF.this;
                        oif.EW(utC, adSlot, !oif.AJB.EW, ew);
                    } else if (PS.Zd().YB() == 1) {
                        oIF.this.AJB.NP = -1L;
                        oIF.this.AJB.EW(3);
                        oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 100, utC, ew));
                        oIF.this.EW(utC, false, ew);
                        return;
                    } else {
                        oIF oif2 = oIF.this;
                        oif2.EW(utC, !oif2.AJB.EW, ew);
                    }
                    if (oIF.this.AJB.EW) {
                        com.bytedance.sdk.openadsdk.Wd.lc.EW(utC, EW.lc());
                        if (Wd == 0) {
                            oIF.this.AJB.EW(2);
                            oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 100, utC, ew));
                            return;
                        }
                        Wd.NP().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.oIF.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                oIF.this.AJB.EW(2);
                                oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 100, utC, ew));
                            }
                        }, Wd);
                    }
                }
            }
        });
    }

    public static oIF EW(Context context) {
        return new oIF(context);
    }

    public void EW(@NonNull AdSlot adSlot, com.bytedance.sdk.openadsdk.common.bTk btk, int i) {
        if (btk == null) {
            return;
        }
        if (i <= 0) {
            i = 3500;
        }
        this.bTk = adSlot;
        this.AJB.EW = !TextUtils.isEmpty(adSlot.getBidAdm());
        if (btk instanceof PAGAppOpenAdLoadListener) {
            this.oIF = (PAGAppOpenAdLoadListener) btk;
        }
        this.oA = EW(this.bTk);
        this.dZO = i;
        this.AJB.EW(xW.EW());
        if (this.AJB.EW || dms.YeO().rkJ(this.bTk.getCodeId()) == 0) {
            NP(this.bTk);
        }
        if (this.AJB.EW) {
            return;
        }
        new rkJ(Wd.NP().getLooper(), this).sendEmptyMessageDelayed(1, i);
        EW();
    }

    private void EW() {
        MP.NP(new com.bytedance.sdk.component.dZO.dZO("tryGetAppOpenAdFromCache") { // from class: com.bytedance.sdk.openadsdk.component.oIF.2
            @Override // java.lang.Runnable
            public void run() {
                int ypP;
                UtC oA = oIF.this.lc.oA(oIF.this.oA);
                if (oA == null) {
                    oIF.this.EW(false);
                    return;
                }
                if (oA.DF() == null) {
                    oA.EW(oIF.this.bTk);
                }
                boolean oA2 = UtC.oA(oA);
                if (oA.nt()) {
                    oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 101, oA, (com.bytedance.sdk.openadsdk.core.model.EW) null));
                } else if (!oA2 && PS.Zd().YB() == 1) {
                    oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 101, oA, (com.bytedance.sdk.openadsdk.core.model.EW) null));
                } else if (oA2 && ((ypP = PS.Zd().ypP()) == 2 || ypP == 3)) {
                    oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 101, oA, (com.bytedance.sdk.openadsdk.core.model.EW) null));
                } else if (!oIF.this.lc.NP(oIF.this.oA) && !oIF.this.lc.Zd(oIF.this.oA)) {
                    oIF.this.EW(true);
                } else {
                    if (dms.YeO().rkJ(oIF.this.bTk.getCodeId()) == 0) {
                        oIF.this.lc.oIF(oIF.this.oA);
                    }
                    if (oA2) {
                        if (!TextUtils.isEmpty(oIF.this.lc.EW(oA)) || Build.VERSION.SDK_INT < 23) {
                            oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 101, oA, (com.bytedance.sdk.openadsdk.core.model.EW) null));
                            return;
                        }
                        oIF.this.EW(false);
                        com.bytedance.sdk.openadsdk.component.Zd.EW.NP(oA);
                    } else if (oIF.this.lc.NP(oA)) {
                        oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(1, 101, oA, (com.bytedance.sdk.openadsdk.core.model.EW) null));
                    } else {
                        oIF.this.EW(false);
                        com.bytedance.sdk.openadsdk.component.Zd.EW.NP(oA);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(boolean z) {
        if (z) {
            this.lc.oIF(this.oA);
        }
        if (dms.YeO().rkJ(this.bTk.getCodeId()) == 1) {
            NP(this.bTk);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(@NonNull final UtC utC, AdSlot adSlot, final boolean z, final com.bytedance.sdk.openadsdk.core.model.EW ew) {
        this.lc.EW(utC, adSlot, this.AJB, new bTk.lc() { // from class: com.bytedance.sdk.openadsdk.component.oIF.3
            @Override // com.bytedance.sdk.openadsdk.component.bTk.lc
            public void EW() {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: video load success");
                if (z) {
                    oIF.this.seu = 4;
                    com.bytedance.sdk.openadsdk.component.oA.NP np = new com.bytedance.sdk.openadsdk.component.oA.NP(1, 100, utC, ew);
                    np.EW(true);
                    oIF.this.EW(np);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.bTk.lc
            public void EW(int i, String str) {
                if (z) {
                    oIF.this.seu = 5;
                    oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(2, 100, 10003, dZO.EW(10003)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(@NonNull final UtC utC, final boolean z, final com.bytedance.sdk.openadsdk.core.model.EW ew) {
        this.lc.EW(utC, this.AJB, new bTk.NP() { // from class: com.bytedance.sdk.openadsdk.component.oIF.4
            @Override // com.bytedance.sdk.openadsdk.component.bTk.NP
            public void EW(com.bytedance.sdk.openadsdk.PS.EW.NP np) {
                Log.d("TTAppOpenAdLoadManager", "preLoadSuccess: image load success");
                if (z) {
                    oIF.this.seu = 4;
                    com.bytedance.sdk.openadsdk.component.oA.NP np2 = new com.bytedance.sdk.openadsdk.component.oA.NP(1, 100, utC, ew);
                    np2.EW(true);
                    oIF.this.EW(np2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.bTk.NP
            public void EW() {
                Log.d("TTAppOpenAdLoadManager", "preLoadFail: image load fail");
                if (z) {
                    oIF.this.seu = 5;
                    oIF.this.EW(new com.bytedance.sdk.openadsdk.component.oA.NP(2, 100, 10003, dZO.EW(10003)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.openadsdk.component.oA.NP np) {
        int lc = np.lc();
        int Zd = np.Zd();
        if (this.Zd.get()) {
            if (lc == 1 && Zd == 100 && np.NP()) {
                bTk.EW(PS.EW()).EW(new com.bytedance.sdk.openadsdk.component.oA.EW(this.oA, np.oA(), np.EW()));
                if (this.YB) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.Zd.EW.EW(np.oA(), 1, this.AJB);
            }
        } else if (lc != 1) {
            if (lc == 2 || lc == 3) {
                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.oIF;
                if (pAGAppOpenAdLoadListener != null) {
                    pAGAppOpenAdLoadListener.onError(np.bTk(), np.oIF());
                }
                this.Zd.set(true);
                if (lc == 3) {
                    com.bytedance.sdk.openadsdk.component.Zd.EW.EW(this.seu, this.dZO);
                }
            }
        } else {
            if (this.oIF != null) {
                this.oIF.onAdLoaded(new Zd(this.EW, np.oA(), Zd == 101, this.bTk));
            }
            this.Zd.set(true);
            if (Zd == 101) {
                com.bytedance.sdk.openadsdk.component.Zd.EW.EW(np.oA(), this.AJB.EW().lc());
            } else if (Zd == 100) {
                com.bytedance.sdk.openadsdk.component.Zd.EW.EW(np.oA(), 0, this.AJB);
                this.YB = true;
                if (this.AJB.EW || UtC.bTk(np.oA())) {
                    return;
                }
                if (dms.YeO().rkJ(this.bTk.getCodeId()) == 0) {
                    this.lc.EW(this.bTk);
                } else {
                    this.lc.EW(new com.bytedance.sdk.openadsdk.component.oA.EW(this.oA, np.oA(), np.EW()));
                }
            }
        }
    }

    public int EW(@NonNull AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        if (message.what != 1 || this.Zd.get()) {
            return;
        }
        EW(new com.bytedance.sdk.openadsdk.component.oA.NP(3, 102, (int) Sdk.SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE, dZO.EW(Sdk.SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE)));
    }
}
