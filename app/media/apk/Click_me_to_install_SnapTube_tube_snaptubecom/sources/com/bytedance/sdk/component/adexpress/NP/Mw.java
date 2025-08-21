package com.bytedance.sdk.component.adexpress.NP;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.NP.AJB;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class Mw implements AJB {
    private Context EW;
    private com.bytedance.sdk.component.adexpress.oA.EW NP;
    private dms Zd;
    private AtomicBoolean bTk = new AtomicBoolean(false);
    private dZO lc;
    private ScheduledFuture<?> oA;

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
                Mw.this.NP.EW(true);
                Mw.this.EW(this.EW, 107, null);
            }
        }
    }

    public Mw(Context context, dms dmsVar, com.bytedance.sdk.component.adexpress.oA.EW ew, dZO dzo) {
        this.EW = context;
        this.Zd = dmsVar;
        this.lc = dzo;
        this.NP = ew;
        ew.EW(this.lc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc() {
        try {
            ScheduledFuture<?> scheduledFuture = this.oA;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.oA.cancel(false);
                this.oA = null;
            }
        } catch (Throwable unused) {
        }
    }

    public com.bytedance.sdk.component.adexpress.oA.EW NP() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB
    public boolean EW(final AJB.EW ew) {
        int bTk = this.Zd.bTk();
        if (bTk < 0) {
            EW(ew, 107, "time is ".concat(String.valueOf(bTk)));
        } else {
            this.oA = com.bytedance.sdk.component.adexpress.Zd.Zd.EW(new EW(1, ew), bTk, TimeUnit.MILLISECONDS);
            this.NP.EW(new oIF() { // from class: com.bytedance.sdk.component.adexpress.NP.Mw.1
                @Override // com.bytedance.sdk.component.adexpress.NP.oIF
                public void EW(View view, Wd wd) {
                    Jjt NP;
                    Mw.this.lc();
                    if (ew.lc() || (NP = ew.NP()) == null) {
                        return;
                    }
                    NP.EW(Mw.this.NP, wd);
                    ew.EW(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.NP.oIF
                public void EW(int i, String str) {
                    Mw.this.EW(ew, i, str);
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.AJB
    public void EW() {
        this.NP.Zd();
        lc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(AJB.EW ew, int i, String str) {
        Jjt NP;
        if (ew.lc() || this.bTk.get()) {
            return;
        }
        lc();
        this.Zd.oA().EW(i, str);
        if (ew.NP(this)) {
            ew.EW(this);
        } else if (ew.lc() || (NP = ew.NP()) == null) {
            return;
        } else {
            ew.EW(true);
            NP.a_(i);
        }
        this.bTk.getAndSet(true);
    }
}
