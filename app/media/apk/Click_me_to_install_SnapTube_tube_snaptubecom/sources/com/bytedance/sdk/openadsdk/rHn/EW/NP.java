package com.bytedance.sdk.openadsdk.rHn.EW;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.rHn.EW.oA;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public abstract class NP {
    protected WeakReference<View> EW;
    protected UtC NP;
    private final AtomicLong Zd;
    private final oA.EW bTk;
    private final Integer dZO;
    protected final AtomicBoolean lc;
    private final AtomicBoolean oA;
    private final int oIF;
    private volatile boolean seu = false;

    public NP(Integer num, View view, UtC utC, int i, oA.EW ew) {
        this.dZO = num;
        this.oIF = i;
        this.NP = utC;
        this.bTk = ew;
        EW(view);
        this.lc = new AtomicBoolean(false);
        this.Zd = new AtomicLong(-1L);
        this.oA = new AtomicBoolean(false);
    }

    public static NP EW(boolean z, Integer num, View view, UtC utC, oA.EW ew) {
        return z ? new dZO(num, view, utC, ew) : new lc(num, view, utC, ew);
    }

    public void AJB() {
        this.seu = true;
        oIF.NP(this);
    }

    public int NP() {
        if (seu()) {
            return 1;
        }
        WeakReference<View> weakReference = this.EW;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || this.seu) {
            return 3;
        }
        if (YB().equals(view.getTag(33554433))) {
            return (YB().equals(view.getTag(33554433)) && lc()) ? 1 : 2;
        }
        AJB();
        oA.NP(YB());
        return 3;
    }

    public abstract void NP(int i);

    public Integer YB() {
        return this.dZO;
    }

    public void Zd() {
        if (this.oA.compareAndSet(false, true)) {
            Zd.EW(this.NP, oA(), this.bTk);
        }
    }

    public abstract int bTk();

    public void dZO() {
        this.Zd.set(-1L);
    }

    public void dms() {
        this.lc.set(false);
        dZO();
    }

    public abstract boolean lc();

    public EW oA() {
        WeakReference<View> weakReference = this.EW;
        if (weakReference == null) {
            return new EW(-1, -1, -1.0f);
        }
        View view = weakReference.get();
        if (view == null) {
            return new EW(0, 0, 0.0f);
        }
        return new EW(view.getWidth(), view.getHeight(), view.getAlpha());
    }

    public void oIF() {
        if (seu()) {
            return;
        }
        if (!this.lc.get()) {
            dZO();
        } else if (!this.Zd.compareAndSet(-1L, System.currentTimeMillis()) && System.currentTimeMillis() - this.Zd.get() >= this.oIF) {
            Zd();
        }
    }

    public boolean seu() {
        return this.oA.get();
    }

    public boolean ypP() {
        return this.lc.get();
    }

    public void EW() {
        if (this.lc.compareAndSet(false, true)) {
            oIF.EW(this);
        }
    }

    public void EW(int i) {
        if (i == 4) {
            EW();
        } else if (i == 8) {
            dms();
        } else if (i == 9) {
            Zd();
        } else {
            NP(i);
        }
    }

    public void EW(View view) {
        if (view != null) {
            view.setTag(33554433, YB());
        }
        this.EW = new WeakReference<>(view);
    }
}
