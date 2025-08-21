package com.bytedance.sdk.openadsdk.Jjt;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class NP {
    public static int EW = -1;
    public static int NP = 0;
    public static int Zd = 2;
    public static int lc = 1;
    public static int oA = 3;
    private int bTk = EW;
    private long oIF = 0;
    private long dZO = 0;
    private final List<lc> seu = new ArrayList();
    private long AJB = 0;

    public void EW(long j) {
        this.bTk = NP;
        this.oIF = j;
    }

    public void NP(long j) {
        int i;
        int i2 = this.bTk;
        if (i2 != EW && i2 != (i = oA)) {
            this.bTk = i;
            this.dZO = j;
        }
    }

    public void Zd(long j) {
        int i = this.bTk;
        if (i != EW && i == Zd) {
            this.bTk = lc;
            this.seu.add(new lc(this.AJB, j));
            this.AJB = 0L;
        }
    }

    public void lc(long j) {
        int i;
        int i2 = this.bTk;
        if (i2 != EW && i2 != (i = Zd) && i2 != oA) {
            this.bTk = i;
            this.AJB = j;
        }
    }

    public long EW(long j, long j2) {
        long j3;
        long j4;
        long NP2;
        long j5 = this.dZO;
        if (j5 == 0 || j <= j5) {
            int i = 0;
            for (lc lcVar : this.seu) {
                if (lcVar.NP() > j) {
                    if (j < lcVar.EW()) {
                        j4 = i;
                        NP2 = lcVar.NP() - lcVar.EW();
                    } else {
                        j4 = i;
                        NP2 = lcVar.NP() - j;
                    }
                    i = (int) (j4 + NP2);
                }
            }
            long j6 = this.oIF;
            if (j6 < j) {
                long j7 = this.AJB;
                if (j7 == 0) {
                    j7 = this.dZO;
                    if (j7 == 0) {
                        j3 = j2 - j;
                    }
                } else if (j7 <= j) {
                    return 0L;
                }
                return (j7 - j) - i;
            }
            long j8 = this.AJB;
            if (j8 == 0) {
                j8 = this.dZO;
                if (j8 == 0) {
                    j3 = j2 - j6;
                }
            } else if (j8 <= j6) {
                return 0L;
            }
            return (j8 - j6) - i;
            return j3 - i;
        }
        return 0L;
    }

    public int EW() {
        return this.bTk;
    }
}
