package com.bytedance.sdk.component.NP.EW.NP;

import androidx.fragment.app.FragmentTransaction;
/* loaded from: classes.dex */
final class oA {
    final byte[] EW;
    int NP;
    boolean Zd;
    oA bTk;
    int lc;
    boolean oA;
    oA oIF;

    public oA() {
        this.EW = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
        this.oA = true;
        this.Zd = false;
    }

    public final oA EW() {
        this.Zd = true;
        return new oA(this.EW, this.NP, this.lc, true, false);
    }

    public final oA NP() {
        oA oAVar;
        oA oAVar2 = this.bTk;
        if (oAVar2 != this) {
            oAVar = oAVar2;
        } else {
            oAVar = null;
        }
        oA oAVar3 = this.oIF;
        if (oAVar3 != null) {
            oAVar3.bTk = oAVar2;
        }
        oA oAVar4 = this.bTk;
        if (oAVar4 != null) {
            oAVar4.oIF = oAVar3;
        }
        this.bTk = null;
        this.oIF = null;
        return oAVar;
    }

    public final oA EW(oA oAVar) {
        oAVar.oIF = this;
        oAVar.bTk = this.bTk;
        this.bTk.oIF = oAVar;
        this.bTk = oAVar;
        return oAVar;
    }

    public oA(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.EW = bArr;
        this.NP = i;
        this.lc = i2;
        this.Zd = z;
        this.oA = z2;
    }
}
