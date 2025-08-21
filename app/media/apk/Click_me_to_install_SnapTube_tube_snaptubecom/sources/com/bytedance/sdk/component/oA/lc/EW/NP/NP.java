package com.bytedance.sdk.component.oA.lc.EW.NP;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.oA.UtC;
/* loaded from: classes.dex */
public class NP implements UtC {
    private int EW;
    private int NP;
    private com.bytedance.sdk.component.oA.lc.EW.lc<String, Bitmap> lc;

    public NP(int i, int i2) {
        this.NP = i;
        this.EW = i2;
        this.lc = new com.bytedance.sdk.component.oA.lc.EW.lc<String, Bitmap>(i) { // from class: com.bytedance.sdk.component.oA.lc.EW.NP.NP.1
            @Override // com.bytedance.sdk.component.oA.lc.EW.lc
            /* renamed from: EW */
            public int NP(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return NP.EW(bitmap);
            }
        };
    }

    @Override // com.bytedance.sdk.component.oA.EW
    public boolean NP(String str) {
        return this.lc.EW((com.bytedance.sdk.component.oA.lc.EW.lc<String, Bitmap>) str) != null;
    }

    @Override // com.bytedance.sdk.component.oA.EW
    public boolean EW(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.lc.EW(str, bitmap);
        return true;
    }

    @Override // com.bytedance.sdk.component.oA.EW
    public Bitmap EW(String str) {
        return this.lc.EW((com.bytedance.sdk.component.oA.lc.EW.lc<String, Bitmap>) str);
    }

    public static int EW(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
