package com.bytedance.sdk.component.oA.lc;

import android.content.Context;
import com.bytedance.sdk.component.oA.PS;
import com.bytedance.sdk.component.oA.UtC;
import com.bytedance.sdk.component.oA.dms;
import com.bytedance.sdk.component.oA.du;
import com.bytedance.sdk.component.oA.phC;
import com.bytedance.sdk.component.oA.ypP;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class oA implements dms {
    private ypP EW;
    private ExecutorService NP;
    private UtC Zd;
    private com.bytedance.sdk.component.oA.lc bTk;
    private com.bytedance.sdk.component.oA.NP dZO;
    private com.bytedance.sdk.component.oA.Zd lc;
    private du oA;
    private PS oIF;
    private phC seu;

    /* loaded from: classes.dex */
    public static class EW {
        private ypP EW;
        private ExecutorService NP;
        private UtC Zd;
        private com.bytedance.sdk.component.oA.lc bTk;
        private com.bytedance.sdk.component.oA.NP dZO;
        private com.bytedance.sdk.component.oA.Zd lc;
        private du oA;
        private PS oIF;
        private phC seu;

        public EW EW(com.bytedance.sdk.component.oA.NP np) {
            this.dZO = np;
            return this;
        }

        public EW EW(phC phc) {
            this.seu = phc;
            return this;
        }

        public EW EW(com.bytedance.sdk.component.oA.Zd zd) {
            this.lc = zd;
            return this;
        }

        public oA EW() {
            return new oA(this);
        }
    }

    @Override // com.bytedance.sdk.component.oA.dms
    public ypP EW() {
        return this.EW;
    }

    @Override // com.bytedance.sdk.component.oA.dms
    public ExecutorService NP() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.oA.dms
    public com.bytedance.sdk.component.oA.Zd Zd() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.component.oA.dms
    public du bTk() {
        return this.oA;
    }

    @Override // com.bytedance.sdk.component.oA.dms
    public PS dZO() {
        return this.oIF;
    }

    @Override // com.bytedance.sdk.component.oA.dms
    public phC lc() {
        return this.seu;
    }

    @Override // com.bytedance.sdk.component.oA.dms
    public UtC oA() {
        return this.Zd;
    }

    @Override // com.bytedance.sdk.component.oA.dms
    public com.bytedance.sdk.component.oA.lc oIF() {
        return this.bTk;
    }

    @Override // com.bytedance.sdk.component.oA.dms
    public com.bytedance.sdk.component.oA.NP seu() {
        return this.dZO;
    }

    private oA(EW ew) {
        this.EW = ew.EW;
        this.NP = ew.NP;
        this.lc = ew.lc;
        this.Zd = ew.Zd;
        this.oA = ew.oA;
        this.bTk = ew.bTk;
        this.dZO = ew.dZO;
        this.oIF = ew.oIF;
        this.seu = ew.seu;
    }

    public static oA EW(Context context) {
        return new EW().EW();
    }
}
