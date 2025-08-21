package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bytedance.sdk.openadsdk.Zd.oA.NP.Jjt;
import com.bytedance.sdk.openadsdk.core.Wd.Zd.EW;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import o.d02;
import o.d05;
import o.e05;
import o.f02;
import o.ui9;
import o.vz1;
/* loaded from: classes.dex */
public class lc implements ui9 {
    private final EW EW;
    private final UtC bTk;
    private EW.InterfaceC0150EW dZO;
    private boolean oA;
    private final f02 oIF;
    private boolean NP = true;
    private long lc = 0;
    private boolean Zd = false;

    /* loaded from: classes.dex */
    public static class EW implements vz1 {
        private final long EW;
        private long NP;
        private CountDownTimer Zd;
        private long bTk;
        private final com.bytedance.sdk.openadsdk.Zd.oIF dZO;
        private int lc = 0;
        private ui9.a oA;
        private final f02 oIF;

        public EW(long j, f02 f02Var, com.bytedance.sdk.openadsdk.Zd.oIF oif) {
            this.EW = j;
            this.oIF = f02Var;
            this.dZO = oif;
        }

        public void AJB() {
            this.lc = 2;
            this.NP = this.bTk;
            CountDownTimer countDownTimer = this.Zd;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.Zd = null;
            }
        }

        @Override // o.vz1
        public boolean EW() {
            return false;
        }

        public long Jjt() {
            return this.bTk;
        }

        @Override // o.vz1
        public boolean NP() {
            return false;
        }

        public long Wd() {
            return this.EW;
        }

        public void YB() {
            this.lc = 0;
            CountDownTimer countDownTimer = this.Zd;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.Zd = null;
            }
            if (this.oA != null) {
                this.oA = null;
            }
        }

        @Override // o.vz1
        public int Zd() {
            return 0;
        }

        @Override // o.vz1
        public boolean dZO() {
            if (this.lc == 0) {
                return true;
            }
            return false;
        }

        public int dms() {
            return 0;
        }

        @Override // o.vz1
        public boolean lc() {
            return false;
        }

        @Override // o.vz1
        public int oA() {
            return 0;
        }

        @Override // o.vz1
        public boolean oIF() {
            if (this.lc == 2) {
                return true;
            }
            return false;
        }

        public void seu() {
            if (this.lc == 1) {
                return;
            }
            this.lc = 1;
            final long Wd = Wd();
            final long j = Wd - this.NP;
            CountDownTimer countDownTimer = new CountDownTimer(j, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.lc.EW.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    EW.this.lc = 4;
                    EW.this.bTk = Wd;
                    if (EW.this.oA != null) {
                        EW.this.oA.EW(EW.this.Jjt(), 100);
                    }
                    Jjt.EW ew = new Jjt.EW();
                    ew.EW(Wd);
                    ew.lc(Wd);
                    ew.NP(EW.this.ypP());
                    ew.Zd(EW.this.dms());
                    com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.NP(EW.this.oIF, ew, EW.this.dZO);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j2) {
                    long j3 = (j - j2) + EW.this.NP;
                    EW.this.bTk = j3;
                    if (EW.this.oA != null) {
                        EW.this.oA.EW(j3, Wd);
                    }
                }
            };
            this.Zd = countDownTimer;
            countDownTimer.start();
        }

        public long ypP() {
            return 0L;
        }

        @Override // o.vz1
        public boolean bTk() {
            return this.lc == 1;
        }

        public void EW(long j) {
            this.NP = j;
        }

        public void EW(ui9.a aVar) {
            this.oA = aVar;
        }
    }

    public lc(UtC utC, com.bytedance.sdk.openadsdk.Zd.oIF oif) {
        long j;
        f02 f02Var = new f02() { // from class: com.bytedance.sdk.openadsdk.component.reward.lc.1
        };
        this.oIF = f02Var;
        this.bTk = utC;
        e05 kso = utC.kso();
        long j2 = 10;
        if (kso != null) {
            j = (long) kso.u();
        } else {
            j = 10;
        }
        if (j <= 0) {
            kso.d(10.0d);
        } else {
            j2 = j;
        }
        this.EW = new EW(j2 * 1000, f02Var, oif);
    }

    @Override // o.ui9
    public int AJB() {
        return d02.a(this.EW.bTk, this.EW.EW);
    }

    @Override // o.ui9
    public void EW(ui9.c cVar) {
    }

    @Override // o.ui9
    public boolean Jjt() {
        return this.oA;
    }

    @Override // o.ui9
    public boolean Mw() {
        return false;
    }

    @Override // o.ui9
    public void NP(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
    }

    @Override // o.ui9
    public boolean PS() {
        return false;
    }

    public f02 UtC() {
        return this.oIF;
    }

    @Override // o.ui9
    public boolean Wd() {
        return this.Zd;
    }

    @Override // o.ui9
    public boolean YB() {
        return false;
    }

    @Override // o.ui9
    public void Zd(boolean z) {
    }

    @Override // o.ui9
    public long bTk() {
        return 0L;
    }

    @Override // o.ui9
    public long dZO() {
        return this.EW.Wd();
    }

    @Override // o.ui9
    public d05 dms() {
        return null;
    }

    @Override // o.ui9
    public void lc(long j) {
    }

    @Override // o.ui9
    public void oA(boolean z) {
    }

    @Override // o.ui9
    public int oIF() {
        return 0;
    }

    @Override // o.ui9
    public long seu() {
        return oA();
    }

    @Override // o.ui9
    public vz1 ypP() {
        return this.EW;
    }

    @Override // o.ui9
    public void EW() {
        this.EW.AJB();
        Jjt.EW ew = new Jjt.EW();
        ew.EW(oA());
        ew.lc(dZO());
        ew.NP(bTk());
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(this.oIF, ew);
        EW.InterfaceC0150EW interfaceC0150EW = this.dZO;
        if (interfaceC0150EW != null) {
            interfaceC0150EW.EW(2);
        }
    }

    @Override // o.ui9
    public void NP() {
        this.EW.seu();
        Jjt.EW ew = new Jjt.EW();
        ew.EW(oA());
        ew.lc(dZO());
        ew.NP(bTk());
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.NP(this.oIF, ew);
        EW.InterfaceC0150EW interfaceC0150EW = this.dZO;
        if (interfaceC0150EW != null) {
            interfaceC0150EW.EW(1);
        }
    }

    @Override // o.ui9
    public void Zd() {
        lc();
    }

    @Override // o.ui9
    public void lc() {
        this.EW.YB();
    }

    @Override // o.ui9
    public long oA() {
        return this.EW.Jjt();
    }

    @Override // o.ui9
    public void lc(boolean z) {
        this.oA = z;
    }

    @Override // o.ui9
    public void EW(boolean z, int i) {
        lc();
    }

    @Override // o.ui9
    public void NP(long j) {
        this.lc = j;
    }

    @Override // o.ui9
    public boolean EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        this.Zd = lcVar.dZO();
        if (lcVar.oIF() > 0) {
            this.EW.EW(lcVar.oIF());
        }
        com.bytedance.sdk.openadsdk.Zd.oA.EW.EW.EW(this.bTk, this.oIF, lcVar);
        this.EW.seu();
        return true;
    }

    @Override // o.ui9
    public void NP(boolean z) {
        this.Zd = z;
    }

    @Override // o.ui9
    public void EW(long j) {
        this.EW.EW(j);
    }

    @Override // o.ui9
    public void EW(boolean z) {
        this.NP = z;
    }

    @Override // o.ui9
    public void EW(ui9.b bVar) {
    }

    @Override // o.ui9
    public void EW(ui9.a aVar) {
        this.EW.EW(aVar);
    }

    public void EW(EW.InterfaceC0150EW interfaceC0150EW) {
        this.dZO = interfaceC0150EW;
    }
}
