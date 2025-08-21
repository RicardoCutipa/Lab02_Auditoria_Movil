package com.bytedance.sdk.component.NP.EW;
/* loaded from: classes.dex */
public class Wd {
    public String Zd;
    public EW bTk;
    public seu lc;
    public byte[] oA;

    /* loaded from: classes.dex */
    public enum EW {
        STRING_TYPE,
        BYTE_ARRAY_TYPE
    }

    public Wd() {
    }

    public String EW() {
        return this.Zd;
    }

    public Wd(seu seuVar, String str, EW ew) {
        this.lc = seuVar;
        this.Zd = str;
        this.bTk = ew;
    }

    public static Wd EW(seu seuVar, String str) {
        return new Wd(seuVar, str, EW.STRING_TYPE);
    }

    public static Wd EW(seu seuVar, byte[] bArr) {
        return new Wd(seuVar, bArr, EW.BYTE_ARRAY_TYPE);
    }

    public Wd(seu seuVar, byte[] bArr, EW ew) {
        this.lc = seuVar;
        this.oA = bArr;
        this.bTk = ew;
    }
}
