package com.bytedance.sdk.component.oA.lc;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.oA.AJB;
import com.bytedance.sdk.component.oA.Jjt;
import com.bytedance.sdk.component.oA.dms;
import com.bytedance.sdk.component.oA.du;
import com.bytedance.sdk.component.oA.lc.lc;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
/* loaded from: classes.dex */
public class NP implements Jjt {
    private volatile bTk EW;

    private NP() {
    }

    public static Jjt EW(Context context, dms dmsVar) {
        NP np = new NP();
        np.NP(context, dmsVar);
        return np;
    }

    private void NP(Context context, dms dmsVar) {
        if (this.EW != null) {
            Log.w("ImageLoader", "already init!");
        }
        if (dmsVar == null) {
            dmsVar = oA.EW(context);
        }
        this.EW = new bTk(context, dmsVar);
    }

    @Override // com.bytedance.sdk.component.oA.Jjt
    public AJB EW(String str) {
        return new lc.NP(this.EW).lc(str);
    }

    @Override // com.bytedance.sdk.component.oA.Jjt
    public InputStream EW(String str, String str2) {
        if (this.EW != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = com.bytedance.sdk.component.oA.lc.lc.lc.EW(str);
            }
            Collection<du> NP = this.EW.NP();
            if (NP != null) {
                for (du duVar : NP) {
                    byte[] EW = duVar.EW(str2);
                    if (EW != null) {
                        return new ByteArrayInputStream(EW);
                    }
                }
            }
            Collection<com.bytedance.sdk.component.oA.lc> lc = this.EW.lc();
            if (lc != null) {
                for (com.bytedance.sdk.component.oA.lc lcVar : lc) {
                    InputStream EW2 = lcVar.EW(str2);
                    if (EW2 != null) {
                        return EW2;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.oA.Jjt
    public boolean EW(String str, String str2, String str3) {
        if (this.EW == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = com.bytedance.sdk.component.oA.lc.lc.lc.EW(str);
        }
        com.bytedance.sdk.component.oA.lc EW = this.EW.EW(str3);
        if (EW != null) {
            return EW.NP(str2);
        }
        return false;
    }
}
