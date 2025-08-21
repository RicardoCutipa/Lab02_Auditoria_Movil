package com.bytedance.sdk.openadsdk.mediation.Zd.EW;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class dZO {
    private final Handler AJB;
    private int EW;
    private final com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.NP Jjt;
    private final Runnable Mw;
    private final Context NP;
    private final View.OnAttachStateChangeListener Wd;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.NP YB;
    private com.bytedance.sdk.openadsdk.mediation.NP.lc Zd;
    private Zd bTk;
    private com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW dZO;
    private int dms = -1;
    private final String lc;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP oA;
    private Zd oIF;
    private final Handler seu;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.oA ypP;

    /* renamed from: com.bytedance.sdk.openadsdk.mediation.Zd.EW.dZO$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements Runnable {

        /* renamed from: com.bytedance.sdk.openadsdk.mediation.Zd.EW.dZO$3$1  reason: invalid class name */
        /* loaded from: classes.dex */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (dZO.this.EW != 0) {
                    if (dZO.this.dZO == null || (dZO.this.dZO.getWindowVisibility() == 0 && dZO.this.dZO.isShown())) {
                        if (dZO.this.oIF != null && dZO.this.dms == 2) {
                            View NP = dZO.this.oIF.NP();
                            if (NP != null) {
                                dZO.this.dms = -1;
                                if (dZO.this.dZO != null) {
                                    dZO.this.dZO.EW(NP);
                                }
                                dZO.this.AJB.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.dZO.3.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (dZO.this.bTk != null) {
                                            dZO.this.bTk.Zd();
                                        }
                                        dZO dzo = dZO.this;
                                        dzo.bTk = dzo.oIF;
                                        dZO.this.YB();
                                    }
                                }, 250L);
                                return;
                            } else if (dZO.this.oIF != null) {
                                dZO.this.oIF.Zd();
                            }
                        }
                        dZO.this.dms = 0;
                        dZO dzo = dZO.this;
                        dzo.oIF = new Zd(dzo.NP, dZO.this.lc);
                        dZO.this.oIF.EW(dZO.this.Jjt);
                        dZO.this.oIF.EW(dZO.this.ypP);
                        dZO.this.oIF.EW(dZO.this.Zd, dZO.this.oA, new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.dZO.3.1.2
                            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc
                            public void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
                                dZO.this.dms = 1;
                                if (dZO.this.dZO != null && dZO.this.dZO.getWindowVisibility() == 0 && dZO.this.dZO.isShown()) {
                                    dZO.this.YB();
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc
                            public void EW() {
                                dZO.this.dms = 2;
                                if (dZO.this.dZO != null && dZO.this.dZO.getWindowVisibility() == 0 && dZO.this.dZO.isShown()) {
                                    View NP2 = dZO.this.oIF.NP();
                                    if (NP2 != null) {
                                        if (dZO.this.dZO != null) {
                                            dZO.this.dZO.EW(NP2);
                                        }
                                        dZO.this.AJB.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.dZO.3.1.2.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                if (dZO.this.bTk != null) {
                                                    dZO.this.bTk.Zd();
                                                }
                                                dZO dzo2 = dZO.this;
                                                dzo2.bTk = dzo2.oIF;
                                                dZO.this.YB();
                                            }
                                        }, 250L);
                                    } else {
                                        if (dZO.this.oIF != null) {
                                            dZO.this.oIF.Zd();
                                        }
                                        dZO.this.YB();
                                    }
                                    dZO.this.dms = -1;
                                }
                            }
                        });
                    }
                }
            }
        }

        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dZO.this.AJB.post(new AnonymousClass1());
        }
    }

    public dZO(Context context, String str) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA EW;
        this.EW = 0;
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.dZO.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (dZO.this.EW != 0) {
                    dZO.this.YB();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                dZO.this.ypP();
            }
        };
        this.Wd = onAttachStateChangeListener;
        this.Jjt = new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.NP() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.dZO.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (dZO.this.YB != null) {
                    dZO.this.YB.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                dZO.this.ypP();
                if (dZO.this.YB != null) {
                    dZO.this.YB.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> hashMap) {
                if (dZO.this.YB != null) {
                    dZO.this.YB.onAdReturnRevenue(hashMap);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (dZO.this.YB != null) {
                    dZO.this.YB.onAdShowFailed(pAGMErrorModel);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                if (dZO.this.YB != null) {
                    dZO.this.YB.onAdShowed();
                }
            }
        };
        this.Mw = new AnonymousClass3();
        this.NP = context;
        this.lc = str;
        this.bTk = new Zd(context, str);
        if (context != null) {
            com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW ew = new com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW(context);
            this.dZO = ew;
            ew.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.dZO.setVisibilityChangeListener(new EW.InterfaceC0185EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.dZO.4
                @Override // com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW.InterfaceC0185EW
                public void EW(boolean z) {
                    if (!z) {
                        dZO.this.ypP();
                    } else if (dZO.this.EW != 0) {
                        dZO.this.YB();
                    }
                }
            });
        }
        this.seu = new Handler(com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP());
        this.AJB = new Handler(Looper.getMainLooper());
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd lc = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc();
        if (lc != null && (EW = lc.EW(str)) != null) {
            int AJB = EW.AJB();
            if (AJB > 0) {
                if (AJB < 10000) {
                    AJB = 10000;
                } else if (AJB > 300000) {
                    AJB = 300000;
                }
                this.EW = AJB;
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--- == ------ banner Rotation time:" + this.EW);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "---==-----banner Carousel time delivery is not available 10*1000 ～ 300*1000 range: " + AJB + ", prohibit banner rotation ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YB() {
        this.seu.removeCallbacksAndMessages(null);
        this.seu.postDelayed(this.Mw, this.EW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ypP() {
        this.seu.removeCallbacksAndMessages(null);
    }

    public String AJB() {
        Zd zd = this.bTk;
        if (zd != null) {
            return zd.MsH();
        }
        return "";
    }

    public String Zd() {
        Zd zd = this.bTk;
        if (zd != null) {
            return zd.fH();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.mediation.NP.Zd bTk() {
        Zd zd = this.bTk;
        if (zd != null) {
            return zd.rkJ();
        }
        return null;
    }

    public String dZO() {
        Zd zd = this.bTk;
        if (zd != null) {
            return zd.XiW();
        }
        return "undefined";
    }

    @Nullable
    public View lc() {
        com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW ew;
        Zd zd = this.bTk;
        if (zd != null) {
            zd.NP((com.bytedance.sdk.openadsdk.mediation.lc.lc) null);
            View NP = this.bTk.NP();
            if (NP != null && (ew = this.dZO) != null) {
                ew.removeAllViews();
                ViewParent parent = NP.getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(NP);
                }
                this.dZO.addView(NP);
                return this.dZO;
            }
        }
        return null;
    }

    public Map<String, Object> oA() {
        Zd zd = this.bTk;
        if (zd != null) {
            return zd.gJT();
        }
        return new HashMap();
    }

    public com.bytedance.sdk.openadsdk.mediation.NP.Zd oIF() {
        Zd zd = this.bTk;
        if (zd != null) {
            return zd.bTk();
        }
        return null;
    }

    public String seu() {
        Zd zd = this.bTk;
        if (zd != null) {
            return zd.PVN();
        }
        return "";
    }

    public boolean NP() {
        Zd zd = this.bTk;
        if (zd != null) {
            return zd.lc();
        }
        return false;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc lcVar2) {
        this.Zd = lcVar;
        this.oA = np;
        this.bTk.EW(lcVar, np, lcVar2);
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.NP np) {
        this.YB = np;
        Zd zd = this.bTk;
        if (zd != null) {
            zd.EW(this.Jjt);
        }
    }

    public void EW() {
        this.AJB.removeCallbacksAndMessages(null);
        ypP();
        com.bytedance.sdk.openadsdk.mediation.Zd.ypP.EW ew = this.dZO;
        if (ew != null) {
            ew.removeOnAttachStateChangeListener(this.Wd);
        }
        Zd zd = this.bTk;
        if (zd != null) {
            zd.Zd();
        }
        Zd zd2 = this.oIF;
        if (zd2 != null) {
            zd2.Zd();
        }
    }

    public void EW(boolean z) {
        Zd zd = this.bTk;
        if (zd != null) {
            zd.EW(z);
        }
    }
}
