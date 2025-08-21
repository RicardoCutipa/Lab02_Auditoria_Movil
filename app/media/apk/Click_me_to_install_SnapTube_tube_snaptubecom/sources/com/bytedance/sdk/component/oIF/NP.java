package com.bytedance.sdk.component.oIF;

import com.bytedance.sdk.component.NP.EW.AJB;
import java.io.File;
import java.util.Map;
/* loaded from: classes.dex */
public class NP {
    final int EW;
    final String NP;
    final String Zd;
    final long bTk;
    final Map<String, String> lc;
    final long oA;
    AJB oIF;
    private final boolean seu;
    private File dZO = null;
    private byte[] AJB = null;

    public NP(boolean z, int i, String str, Map<String, String> map, String str2, long j, long j2) {
        this.seu = z;
        this.EW = i;
        this.NP = str;
        this.lc = map;
        this.Zd = str2;
        this.oA = j;
        this.bTk = j2;
    }

    public int EW() {
        return this.EW;
    }

    public String NP() {
        return this.NP;
    }

    public String Zd() {
        return this.Zd;
    }

    public boolean bTk() {
        return this.seu;
    }

    public Map<String, String> lc() {
        return this.lc;
    }

    public File oA() {
        return this.dZO;
    }

    public AJB oIF() {
        return this.oIF;
    }

    public void EW(File file) {
        this.dZO = file;
    }

    public void EW(byte[] bArr) {
        this.AJB = bArr;
    }

    public void EW(AJB ajb) {
        this.oIF = ajb;
    }
}
