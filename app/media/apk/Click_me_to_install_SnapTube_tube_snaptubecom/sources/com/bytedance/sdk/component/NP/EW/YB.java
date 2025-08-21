package com.bytedance.sdk.component.NP.EW;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class YB implements Cloneable {
    public List<dZO> EW;
    public long NP;
    public long Zd;
    public long bTk;
    public TimeUnit lc;
    public TimeUnit oA;
    public TimeUnit oIF;

    public YB(EW ew) {
        this.NP = ew.NP;
        this.Zd = ew.Zd;
        this.bTk = ew.bTk;
        List<dZO> list = ew.EW;
        this.lc = ew.lc;
        this.oA = ew.oA;
        this.oIF = ew.oIF;
        this.EW = list;
    }

    public abstract NP EW(dms dmsVar);

    public abstract Zd EW();

    public EW NP() {
        return new EW(this);
    }

    /* loaded from: classes.dex */
    public static final class EW {
        public final List<dZO> EW;
        public long NP;
        public long Zd;
        public long bTk;
        public TimeUnit lc;
        public TimeUnit oA;
        public TimeUnit oIF;

        public EW() {
            this.EW = new ArrayList();
            this.NP = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.lc = timeUnit;
            this.Zd = 10000L;
            this.oA = timeUnit;
            this.bTk = 10000L;
            this.oIF = timeUnit;
        }

        public EW EW(long j, TimeUnit timeUnit) {
            this.NP = j;
            this.lc = timeUnit;
            return this;
        }

        public EW NP(long j, TimeUnit timeUnit) {
            this.Zd = j;
            this.oA = timeUnit;
            return this;
        }

        public EW lc(long j, TimeUnit timeUnit) {
            this.bTk = j;
            this.oIF = timeUnit;
            return this;
        }

        public EW EW(dZO dzo) {
            this.EW.add(dzo);
            return this;
        }

        public YB EW() {
            return com.bytedance.sdk.component.NP.EW.EW.EW.EW(this);
        }

        public EW(String str) {
            this.EW = new ArrayList();
            this.NP = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.lc = timeUnit;
            this.Zd = 10000L;
            this.oA = timeUnit;
            this.bTk = 10000L;
            this.oIF = timeUnit;
        }

        public EW(YB yb) {
            this.EW = new ArrayList();
            this.NP = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.lc = timeUnit;
            this.Zd = 10000L;
            this.oA = timeUnit;
            this.bTk = 10000L;
            this.oIF = timeUnit;
            this.NP = yb.NP;
            this.lc = yb.lc;
            this.Zd = yb.Zd;
            this.oA = yb.oA;
            this.bTk = yb.bTk;
            this.oIF = yb.oIF;
        }
    }
}
