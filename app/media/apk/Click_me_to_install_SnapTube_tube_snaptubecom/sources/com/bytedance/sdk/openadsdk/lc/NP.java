package com.bytedance.sdk.openadsdk.lc;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.du;
import java.util.List;
/* loaded from: classes.dex */
public class NP {
    private static volatile NP EW;
    private final du<com.bytedance.sdk.openadsdk.Zd.EW> NP = PS.lc();

    private NP() {
    }

    public static NP EW() {
        if (EW == null) {
            synchronized (NP.class) {
                try {
                    if (EW == null) {
                        EW = new NP();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public void EW(@NonNull String str, List<FilterWord> list, String str2) {
        EW(str, list, null, null, str2);
    }

    public void EW(@NonNull String str, List<FilterWord> list, String str2, String str3, String str4) {
        this.NP.EW(str, list, str2, str3, str4);
    }
}
