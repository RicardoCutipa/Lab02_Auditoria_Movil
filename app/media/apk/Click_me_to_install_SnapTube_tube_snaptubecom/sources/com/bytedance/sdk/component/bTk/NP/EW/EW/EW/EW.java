package com.bytedance.sdk.component.bTk.NP.EW.EW.EW;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.sdk.component.bTk.NP.EW.EW.EW.NP;
/* loaded from: classes.dex */
public class EW extends NP {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile EW EW;

    private EW(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.EW.NP
    public /* bridge */ /* synthetic */ NP.C0117NP EW() {
        return super.EW();
    }

    public static EW EW(Context context) {
        if (EW == null) {
            synchronized (EW.class) {
                try {
                    if (EW == null) {
                        EW = new EW(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }
}
