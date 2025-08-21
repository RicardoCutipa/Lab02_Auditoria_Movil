package com.bytedance.sdk.openadsdk.PS.EW;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.utils.Zd;
import com.bytedance.sdk.component.utils.ypP;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class NP {
    int EW;
    private byte[] NP;
    private Bitmap Zd;
    private Map<String, String> bTk;
    private Bitmap lc;
    private List<Object> oA;

    public NP(byte[] bArr, int i) {
        this.lc = null;
        this.Zd = null;
        this.oA = null;
        this.bTk = null;
        this.NP = bArr;
        this.EW = i;
    }

    public Bitmap EW() {
        return this.lc;
    }

    public Bitmap NP() {
        return this.Zd;
    }

    public boolean Zd() {
        if (this.lc != null) {
            return true;
        }
        byte[] bArr = this.NP;
        if (bArr != null && bArr.length > 0) {
            return true;
        }
        return false;
    }

    public byte[] lc() {
        try {
            if (this.NP == null) {
                this.NP = Zd.EW(this.lc);
            }
        } catch (OutOfMemoryError e) {
            ypP.EW("GifRequestResult", e.getMessage());
        }
        return this.NP;
    }

    public NP(Bitmap bitmap, Bitmap bitmap2, int i) {
        this.NP = null;
        this.oA = null;
        this.bTk = null;
        this.Zd = bitmap2;
        this.lc = bitmap;
        this.EW = i;
    }
}
