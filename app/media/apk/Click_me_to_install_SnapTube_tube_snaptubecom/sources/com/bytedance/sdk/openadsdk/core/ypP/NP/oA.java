package com.bytedance.sdk.openadsdk.core.ypP.NP;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.NP.AJB;
import com.bytedance.sdk.component.adexpress.NP.Jjt;
import com.bytedance.sdk.component.adexpress.NP.Wd;
import com.bytedance.sdk.component.adexpress.NP.dZO;
import com.bytedance.sdk.component.adexpress.NP.dms;
import com.bytedance.sdk.component.adexpress.NP.oIF;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.utils.MP;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class oA implements AJB {
    private Context EW;
    private com.bytedance.sdk.openadsdk.core.ypP.Zd.lc NP;
    private ScheduledFuture<?> Zd;
    private dms lc;
    private AtomicBoolean oA = new AtomicBoolean(false);

    /* loaded from: classes.dex */
    public class EW implements Runnable {
        AJB.EW EW;
        private int lc;

        public EW(int i, AJB.EW ew) {
            this.lc = i;
            this.EW = ew;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.lc == 1) {
                oA.this.NP.EW(true);
                oA oAVar = oA.this;
                AJB.EW ew = this.EW;
                oAVar.EW(ew, 137, "real time out" + oA.this.lc.bTk());
            }
        }
    }

    public oA(Context context, com.bytedance.sdk.openadsdk.core.ypP.Zd.lc lcVar, dZO dzo, dms dmsVar) {
        this.EW = context;
        this.NP = lcVar;
        this.lc = dmsVar;
        this.NP.EW(dzo);
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB
    public void EW() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP() {
        try {
            ScheduledFuture<?> scheduledFuture = this.Zd;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.Zd.cancel(false);
            this.Zd = null;
        } catch (Throwable th) {
            ypP.EW("RenderInterceptor", "remove ugen time out task fail", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB
    public boolean EW(final AJB.EW ew) {
        int bTk = this.lc.bTk();
        if (bTk < 0) {
            EW(ew, 137, "time is ".concat(String.valueOf(bTk)));
        } else {
            this.Zd = MP.EW().schedule(new EW(1, ew), bTk, TimeUnit.MILLISECONDS);
            this.NP.EW(new oIF() { // from class: com.bytedance.sdk.openadsdk.core.ypP.NP.oA.1
                @Override // com.bytedance.sdk.component.adexpress.NP.oIF
                public void EW(View view, Wd wd) {
                    oA.this.NP();
                    if (ew.lc()) {
                        return;
                    }
                    com.bytedance.adsdk.ugeno.core.Wd wd2 = new com.bytedance.adsdk.ugeno.core.Wd();
                    wd2.EW(0);
                    ((com.bytedance.sdk.openadsdk.core.ypP.Zd.EW) oA.this.lc).KW().EW(wd2);
                    oA.this.lc.oA().AJB();
                    Jjt NP = ew.NP();
                    if (NP == null) {
                        return;
                    }
                    NP.EW(oA.this.NP, wd);
                    ew.EW(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.NP.oIF
                public void EW(int i, String str) {
                    oA.this.EW(ew, i, str);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(AJB.EW ew, int i, String str) {
        Jjt NP;
        if (ew.lc() || this.oA.get()) {
            return;
        }
        NP();
        com.bytedance.adsdk.ugeno.core.Wd wd = new com.bytedance.adsdk.ugeno.core.Wd();
        wd.EW(i);
        wd.EW(str);
        ((com.bytedance.sdk.openadsdk.core.ypP.Zd.EW) this.lc).KW().EW(wd);
        if (ew.NP(this)) {
            ew.EW(this);
        } else if (ew.lc() || (NP = ew.NP()) == null) {
            return;
        } else {
            ew.EW(true);
            NP.a_(i);
        }
        this.oA.getAndSet(true);
    }
}
