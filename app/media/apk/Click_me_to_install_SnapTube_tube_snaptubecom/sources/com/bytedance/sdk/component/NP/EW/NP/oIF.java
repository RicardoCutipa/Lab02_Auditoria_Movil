package com.bytedance.sdk.component.NP.EW.NP;

import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class oIF extends Zd {
    final transient int[] dZO;
    final transient byte[][] oIF;

    public oIF(EW ew, int i) {
        super(null);
        seu.EW(ew.NP, 0L, i);
        oA oAVar = ew.EW;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = oAVar.lc;
            int i6 = oAVar.NP;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                oAVar = oAVar.bTk;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        this.oIF = new byte[i4];
        this.dZO = new int[i4 * 2];
        oA oAVar2 = ew.EW;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.oIF;
            bArr[i7] = oAVar2.EW;
            int i8 = oAVar2.lc;
            int i9 = oAVar2.NP;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.dZO;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            oAVar2.Zd = true;
            i7++;
            oAVar2 = oAVar2.bTk;
        }
    }

    private Zd oA() {
        return new Zd(Zd());
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public String EW() {
        return oA().EW();
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public String NP() {
        return oA().NP();
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public byte[] Zd() {
        int[] iArr = this.dZO;
        byte[][] bArr = this.oIF;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.dZO;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.oIF[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Zd) {
            Zd zd = (Zd) obj;
            if (zd.lc() == lc() && EW(0, zd, 0, lc())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public int hashCode() {
        int i = this.oA;
        if (i != 0) {
            return i;
        }
        int length = this.oIF.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.oIF[i2];
            int[] iArr = this.dZO;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.oA = i4;
        return i4;
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public int lc() {
        return this.dZO[this.oIF.length - 1];
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public String toString() {
        return oA().toString();
    }

    private int NP(int i) {
        int binarySearch = Arrays.binarySearch(this.dZO, 0, this.oIF.length, i + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public Zd EW(int i, int i2) {
        return oA().EW(i, i2);
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public byte EW(int i) {
        seu.EW(this.dZO[this.oIF.length - 1], i, 1L);
        int NP = NP(i);
        int i2 = NP == 0 ? 0 : this.dZO[NP - 1];
        int[] iArr = this.dZO;
        byte[][] bArr = this.oIF;
        return bArr[NP][(i - i2) + iArr[bArr.length + NP]];
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public boolean EW(int i, Zd zd, int i2, int i3) {
        if (i < 0 || i > lc() - i3) {
            return false;
        }
        int NP = NP(i);
        while (i3 > 0) {
            int i4 = NP == 0 ? 0 : this.dZO[NP - 1];
            int min = Math.min(i3, ((this.dZO[NP] - i4) + i4) - i);
            int[] iArr = this.dZO;
            byte[][] bArr = this.oIF;
            if (!zd.EW(i2, bArr[NP], (i - i4) + iArr[bArr.length + NP], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            NP++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP.Zd
    public boolean EW(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > lc() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int NP = NP(i);
        while (i3 > 0) {
            int i4 = NP == 0 ? 0 : this.dZO[NP - 1];
            int min = Math.min(i3, ((this.dZO[NP] - i4) + i4) - i);
            int[] iArr = this.dZO;
            byte[][] bArr2 = this.oIF;
            if (!seu.EW(bArr2[NP], (i - i4) + iArr[bArr2.length + NP], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            NP++;
        }
        return true;
    }
}
