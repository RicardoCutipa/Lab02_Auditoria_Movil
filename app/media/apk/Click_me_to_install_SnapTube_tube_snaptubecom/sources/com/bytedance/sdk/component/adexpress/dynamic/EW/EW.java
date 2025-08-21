package com.bytedance.sdk.component.adexpress.dynamic.EW;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.NP.Wd;
import com.bytedance.sdk.component.adexpress.NP.YB;
import com.bytedance.sdk.component.adexpress.NP.Zd;
import com.bytedance.sdk.component.adexpress.NP.dms;
import com.bytedance.sdk.component.adexpress.NP.oIF;
import com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jio;
import com.bytedance.sdk.component.adexpress.dynamic.oA.dZO;
import com.bytedance.sdk.component.adexpress.lc;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements YB, Zd<DynamicRootView> {
    private DynamicRootView EW;
    private dZO NP;
    private oIF Zd;
    private dms bTk;
    private AtomicBoolean dZO = new AtomicBoolean(false);
    private Context lc;
    private com.bytedance.sdk.component.adexpress.NP.dZO oA;
    private ScheduledFuture<?> oIF;

    /* renamed from: com.bytedance.sdk.component.adexpress.dynamic.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0111EW implements Runnable {
        private int NP;

        public RunnableC0111EW(int i) {
            this.NP = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            if (this.NP == 2) {
                if (EW.this.NP instanceof com.bytedance.sdk.component.adexpress.dynamic.oA.oIF) {
                    i = 127;
                } else {
                    i = 117;
                }
                EW.this.EW.callBackRenderFail(i, null);
            }
        }
    }

    public EW(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, dZO dzo, dms dmsVar, com.bytedance.sdk.component.adexpress.dynamic.bTk.EW ew) {
        this.lc = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z, dmsVar, ew);
        this.EW = dynamicRootView;
        this.NP = dzo;
        this.bTk = dmsVar;
        dynamicRootView.setRenderListener(this);
        this.bTk = dmsVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bTk() {
        int i;
        boolean z;
        this.bTk.oA().NP(lc());
        JSONObject lc = this.bTk.lc();
        if (!com.bytedance.sdk.component.adexpress.EW.NP.NP.EW(lc)) {
            if (this.NP instanceof com.bytedance.sdk.component.adexpress.dynamic.oA.oIF) {
                i = 123;
            } else {
                i = 113;
            }
            DynamicRootView dynamicRootView = this.EW;
            StringBuilder sb = new StringBuilder("data null is ");
            if (lc == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            dynamicRootView.callBackRenderFail(i, sb.toString());
            return;
        }
        this.NP.EW(new com.bytedance.sdk.component.adexpress.dynamic.bTk.NP() { // from class: com.bytedance.sdk.component.adexpress.dynamic.EW.EW.2
            @Override // com.bytedance.sdk.component.adexpress.dynamic.bTk.NP
            public void EW(final com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
                EW.this.dZO();
                EW.this.bTk.oA().lc(EW.this.lc());
                EW.this.EW(dzo);
                EW.this.NP(dzo);
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    EW.this.lc(dzo);
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.EW.EW.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            EW.this.lc(dzo);
                        }
                    });
                }
                if (EW.this.EW != null && dzo != null) {
                    EW.this.EW.setBgColor(dzo.EW());
                    EW.this.EW.setBgMaterialCenterCalcColor(dzo.NP());
                }
            }
        });
        this.NP.EW(this.bTk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dZO() {
        try {
            ScheduledFuture<?> scheduledFuture = this.oIF;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.oIF.cancel(false);
                this.oIF = null;
            }
        } catch (Throwable unused) {
        }
    }

    private boolean oIF() {
        DynamicRootView dynamicRootView = this.EW;
        if (dynamicRootView == null || dynamicRootView.getChildCount() == 0) {
            return false;
        }
        return true;
    }

    public DynamicRootView Zd() {
        return this.EW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        float f;
        float f2;
        List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> YB;
        if (dzo == null) {
            return;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> YB2 = dzo.YB();
        if (YB2 == null || YB2.size() <= 0) {
            f = 0.0f;
        } else {
            f = 0.0f;
            for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo2 : YB2) {
                if (dzo2.oIF() > dzo.oIF() - dzo2.seu() || (YB = dzo2.YB()) == null || YB.size() <= 0) {
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo3 : YB) {
                        if (dzo3.AJB().NP().equals("logo-union")) {
                            f2 = dzo3.AJB().bTk();
                            f = (((-f2) + dzo.oIF()) - dzo2.oIF()) + dzo2.AJB().oA().tKy();
                        }
                    }
                }
                NP(dzo2);
                if (f2 <= -15.0f) {
                    dzo2.bTk(dzo2.seu() - f2);
                    dzo2.Zd(dzo2.oIF() + f2);
                    for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo4 : dzo2.YB()) {
                        dzo4.Zd(dzo4.oIF() - f2);
                    }
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO ypP = dzo.ypP();
        if (ypP == null) {
            return;
        }
        dzo.lc(dzo.bTk() - ypP.bTk());
        dzo.Zd(dzo.oIF() - ypP.oIF());
        if (f > 0.0f) {
            dzo.Zd(dzo.oIF() - f);
            dzo.bTk(dzo.seu() + f);
            for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo5 : dzo.YB()) {
                dzo5.Zd(dzo5.oIF() + f);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    public void EW(oIF oif) {
        this.Zd = oif;
        int bTk = this.bTk.bTk();
        if (bTk < 0) {
            this.EW.callBackRenderFail(this.NP instanceof com.bytedance.sdk.component.adexpress.dynamic.oA.oIF ? 127 : 117, "time is ".concat(String.valueOf(bTk)));
            return;
        }
        this.oIF = com.bytedance.sdk.component.adexpress.Zd.Zd.EW(new RunnableC0111EW(2), bTk, TimeUnit.MILLISECONDS);
        if (Looper.getMainLooper() == Looper.myLooper() && this.bTk.seu() <= 0) {
            bTk();
        } else {
            com.bytedance.sdk.component.utils.oIF.NP().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.EW.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    EW.this.bTk();
                }
            }, this.bTk.seu());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    public int lc() {
        return this.NP instanceof com.bytedance.sdk.component.adexpress.dynamic.oA.oIF ? 3 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        if (dzo == null) {
            this.EW.callBackRenderFail(this.NP instanceof com.bytedance.sdk.component.adexpress.dynamic.oA.oIF ? 123 : 113, "layoutUnit is null");
            return;
        }
        this.bTk.oA().Zd(lc());
        try {
            this.EW.render(dzo, lc());
        } catch (Exception e) {
            int i = this.NP instanceof com.bytedance.sdk.component.adexpress.dynamic.oA.oIF ? 128 : 118;
            DynamicRootView dynamicRootView = this.EW;
            dynamicRootView.callBackRenderFail(i, "exception is " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> YB;
        if (dzo == null || (YB = dzo.YB()) == null || YB.size() <= 0) {
            return;
        }
        Collections.sort(YB, new Comparator<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.EW.EW.3
            @Override // java.util.Comparator
            /* renamed from: EW */
            public int compare(com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo2, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo3) {
                bTk oA = dzo2.AJB().oA();
                bTk oA2 = dzo3.AJB().oA();
                if (oA != null && oA2 != null) {
                    if (oA.sZ() >= oA2.sZ()) {
                        return 1;
                    }
                    return -1;
                }
                return 0;
            }
        });
        for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo2 : YB) {
            if (dzo2 != null) {
                EW(dzo2);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    /* renamed from: EW */
    public DynamicRootView oA() {
        return Zd();
    }

    private void EW(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                EW(viewGroup.getChildAt(i));
                i++;
            }
        }
        if (view instanceof jio) {
            ((jio) view).NP();
        }
    }

    public void EW(com.bytedance.sdk.component.adexpress.NP.dZO dzo) {
        this.oA = dzo;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.YB
    public void EW(Wd wd) {
        if (this.dZO.get()) {
            return;
        }
        this.dZO.set(true);
        if (wd.lc() && oIF()) {
            this.EW.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.Zd.EW(oA(), wd);
            return;
        }
        this.Zd.EW(wd.YB(), wd.AJB());
    }

    public void NP() {
        EW(oA());
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.YB
    public void EW(View view, int i, lc lcVar) {
        com.bytedance.sdk.component.adexpress.NP.dZO dzo = this.oA;
        if (dzo != null) {
            dzo.EW(view, i, lcVar);
        }
    }
}
