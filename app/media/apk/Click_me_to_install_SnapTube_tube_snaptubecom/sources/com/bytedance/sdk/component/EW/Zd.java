package com.bytedance.sdk.component.EW;
/* loaded from: classes.dex */
public abstract class Zd<P, R> extends com.bytedance.sdk.component.EW.NP<P, R> {
    private boolean EW = true;
    private EW NP;
    private bTk lc;

    /* loaded from: classes.dex */
    public interface EW {
        void EW(Object obj);

        void EW(Throwable th);
    }

    /* loaded from: classes.dex */
    public interface NP {
        Zd EW();
    }

    private boolean bTk() {
        if (!this.EW) {
            seu.EW(new IllegalStateException("Jsb async call already finished: " + EW() + ", hashcode: " + hashCode()));
            return false;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.EW.NP
    public /* bridge */ /* synthetic */ String EW() {
        return super.EW();
    }

    public abstract void EW(P p, bTk btk) throws Exception;

    public void Zd() {
        this.EW = false;
        this.lc = null;
    }

    public final void lc() {
        EW((Throwable) null);
    }

    public void oA() {
        Zd();
    }

    public final void EW(R r) {
        if (bTk()) {
            this.NP.EW(r);
            Zd();
        }
    }

    public final void EW(Throwable th) {
        if (bTk()) {
            this.NP.EW(th);
            Zd();
        }
    }

    public void EW(P p, bTk btk, EW ew) throws Exception {
        this.lc = btk;
        this.NP = ew;
        EW(p, btk);
    }
}
