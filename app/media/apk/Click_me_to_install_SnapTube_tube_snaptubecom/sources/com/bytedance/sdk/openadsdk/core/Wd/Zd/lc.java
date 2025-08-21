package com.bytedance.sdk.openadsdk.core.Wd.Zd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o.i02;
import o.jd9;
import o.vz1;
/* loaded from: classes.dex */
public class lc extends jd9 {
    private final EW Zd;
    private final List<NP> EW = Collections.synchronizedList(new ArrayList());
    private int NP = 1;
    private int lc = 1;

    /* loaded from: classes.dex */
    public interface NP extends vz1.a {
        void EW(int i, int i2);

        @Override // o.vz1.a
        /* synthetic */ void EW(vz1 vz1Var);

        @Override // o.vz1.a
        /* synthetic */ void EW(vz1 vz1Var, int i);

        @Override // o.vz1.a
        /* synthetic */ void EW(vz1 vz1Var, int i, int i2);

        @Override // o.vz1.a
        /* synthetic */ void EW(vz1 vz1Var, int i, int i2, int i3);

        @Override // o.vz1.a
        /* synthetic */ void EW(vz1 vz1Var, long j);

        @Override // o.vz1.a
        /* synthetic */ void EW(vz1 vz1Var, long j, long j2);

        @Override // o.vz1.a
        /* synthetic */ void EW(vz1 vz1Var, i02 i02Var);

        @Override // o.vz1.a
        /* synthetic */ void EW(vz1 vz1Var, boolean z);

        @Override // o.vz1.a
        /* synthetic */ void NP(vz1 vz1Var);

        @Override // o.vz1.a
        /* synthetic */ void NP(vz1 vz1Var, int i);

        @Override // o.vz1.a
        /* synthetic */ void Zd(vz1 vz1Var);

        @Override // o.vz1.a
        /* synthetic */ void lc(vz1 vz1Var);

        @Override // o.vz1.a
        /* synthetic */ void oA(vz1 vz1Var);
    }

    public lc() {
        EW ew = new EW();
        this.Zd = ew;
        super.EW(ew);
        EW(500);
    }

    public static /* synthetic */ int EW(lc lcVar) {
        int i = lcVar.lc;
        lcVar.lc = i + 1;
        return i;
    }

    @Override // o.jd9
    public long Mw() {
        return super.Mw() * this.NP;
    }

    @Override // o.jd9
    public long PS() {
        return super.PS() + ((this.lc - 1) * super.Mw());
    }

    public int fg() {
        return this.lc;
    }

    /* loaded from: classes.dex */
    public class EW implements vz1.a {
        private EW() {
        }

        @Override // o.vz1.a
        public void EW(vz1 vz1Var) {
            lc.EW(lc.this);
            if (lc.this.lc <= lc.this.NP) {
                for (NP np : lc.this.EW) {
                    np.EW(lc.this.lc, lc.this.NP);
                }
                lc.this.seu();
                return;
            }
            for (NP np2 : lc.this.EW) {
                np2.EW(vz1Var);
            }
        }

        @Override // o.vz1.a
        public void NP(vz1 vz1Var) {
            for (NP np : lc.this.EW) {
                np.NP(vz1Var);
            }
        }

        @Override // o.vz1.a
        public void Zd(vz1 vz1Var) {
            for (NP np : lc.this.EW) {
                np.Zd(vz1Var);
            }
        }

        @Override // o.vz1.a
        public void lc(vz1 vz1Var) {
            for (NP np : lc.this.EW) {
                np.lc(vz1Var);
            }
        }

        @Override // o.vz1.a
        public void oA(vz1 vz1Var) {
            for (NP np : lc.this.EW) {
                np.oA(vz1Var);
            }
        }

        @Override // o.vz1.a
        public void NP(vz1 vz1Var, int i) {
            for (NP np : lc.this.EW) {
                np.NP(vz1Var, i);
            }
        }

        @Override // o.vz1.a
        public void EW(vz1 vz1Var, long j) {
            for (NP np : lc.this.EW) {
                np.EW(vz1Var, j);
            }
        }

        @Override // o.vz1.a
        public void EW(vz1 vz1Var, i02 i02Var) {
            for (NP np : lc.this.EW) {
                np.EW(vz1Var, i02Var);
            }
        }

        @Override // o.vz1.a
        public void EW(vz1 vz1Var, boolean z) {
            for (NP np : lc.this.EW) {
                np.EW(vz1Var, z);
            }
        }

        @Override // o.vz1.a
        public void EW(vz1 vz1Var, int i, int i2) {
            for (NP np : lc.this.EW) {
                np.EW(vz1Var, i, i2);
            }
        }

        @Override // o.vz1.a
        public void EW(vz1 vz1Var, int i, int i2, int i3) {
            for (NP np : lc.this.EW) {
                np.EW(vz1Var, i, i2, i3);
            }
        }

        @Override // o.vz1.a
        public void EW(vz1 vz1Var, int i) {
            for (NP np : lc.this.EW) {
                np.EW(vz1Var, i);
            }
        }

        @Override // o.vz1.a
        public void EW(vz1 vz1Var, long j, long j2) {
            for (NP np : lc.this.EW) {
                np.EW(vz1Var, j, j2);
            }
        }
    }

    @Override // o.jd9
    public void EW(vz1.a aVar) {
        if (aVar instanceof NP) {
            if (this.EW.contains(aVar)) {
                return;
            }
            this.EW.add((NP) aVar);
            return;
        }
        super.EW(aVar);
    }

    public void lc(int i) {
        this.NP = Math.max(1, i);
    }
}
