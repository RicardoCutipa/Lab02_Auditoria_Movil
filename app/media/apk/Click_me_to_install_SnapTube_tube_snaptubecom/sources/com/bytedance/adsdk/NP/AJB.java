package com.bytedance.adsdk.NP;

import android.graphics.Bitmap;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.List;
/* loaded from: classes.dex */
public class AJB {
    private Bitmap AJB;
    private final int EW;
    private final int NP;
    private final String Zd;
    private final String bTk;
    private final String dZO;
    private final String lc;
    private final String oA;
    private final List<EW> oIF;
    private final int[][] seu;

    /* loaded from: classes.dex */
    public static class EW {
        public int EW;
        public int NP;
        public String Zd;
        public int bTk;
        public String lc;
        public int oA;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public AJB(int i, int i2, String str, String str2, String str3, String str4, List<EW> list, String str5, int[][] iArr) {
        this.EW = i;
        this.NP = i2;
        this.lc = str;
        this.Zd = str2;
        this.oA = str3;
        this.bTk = str4;
        this.oIF = list;
        this.dZO = str5;
        this.seu = iArr;
    }

    public Bitmap AJB() {
        return this.AJB;
    }

    public int EW() {
        return this.EW;
    }

    public int NP() {
        return this.NP;
    }

    public String Zd() {
        return this.bTk;
    }

    public int[][] bTk() {
        return this.seu;
    }

    public String dZO() {
        return this.Zd;
    }

    public List<EW> lc() {
        return this.oIF;
    }

    public String oA() {
        return this.dZO;
    }

    public String oIF() {
        return this.lc;
    }

    public String seu() {
        return this.oA;
    }

    public void EW(Bitmap bitmap) {
        this.AJB = bitmap;
    }
}
