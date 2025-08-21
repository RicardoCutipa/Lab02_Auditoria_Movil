package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.sdk.openadsdk.core.bTk;
/* loaded from: classes.dex */
public class oA extends bTk {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile oA EW;

    private oA(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bTk
    public /* bridge */ /* synthetic */ bTk.lc EW() {
        return super.EW();
    }

    public static oA EW(Context context) {
        if (EW == null) {
            synchronized (oA.class) {
                try {
                    if (EW == null) {
                        EW = new oA(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }
}
