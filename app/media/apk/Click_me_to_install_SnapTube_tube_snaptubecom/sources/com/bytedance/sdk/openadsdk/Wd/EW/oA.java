package com.bytedance.sdk.openadsdk.Wd.EW;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.Wd;
/* loaded from: classes.dex */
public class oA {
    public static int EW = -10;
    private int AJB;
    private final int NP;
    private long Zd;
    private int bTk;
    private boolean dZO;
    private String lc;
    private long oA;
    private int oIF;
    private String seu;

    public oA(int i) {
        this.NP = i;
    }

    public static void lc() {
    }

    public oA EW(String str) {
        this.lc = str;
        return this;
    }

    public oA NP(String str) {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && (bytes = str.getBytes()) != null) {
            this.bTk = bytes.length;
        }
        return this;
    }

    public oA Zd(String str) {
        this.seu = str;
        return this;
    }

    public oA EW(Wd wd) {
        byte[] bArr;
        if (wd != null) {
            if (wd.bTk == Wd.EW.STRING_TYPE && !TextUtils.isEmpty(wd.EW())) {
                this.bTk = wd.EW().getBytes().length;
            }
            if (wd.bTk == Wd.EW.BYTE_ARRAY_TYPE && (bArr = wd.oA) != null) {
                this.bTk = bArr.length;
            }
        }
        return this;
    }

    public oA lc(String str) {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && (bytes = str.getBytes()) != null) {
            this.oIF = bytes.length;
        }
        return this;
    }

    public void NP() {
        this.oA = SystemClock.elapsedRealtime() - this.Zd;
    }

    public void EW() {
        this.Zd = SystemClock.elapsedRealtime();
    }

    public oA EW(int i) {
        this.AJB = i;
        return this;
    }

    public oA EW(boolean z) {
        this.dZO = z;
        return this;
    }
}
