package com.bytedance.sdk.openadsdk.mediation.dZO.EW;

import android.annotation.SuppressLint;
import android.content.Context;
/* loaded from: classes.dex */
public class oIF extends dZO {
    @SuppressLint({"StaticFieldLeak"})
    private static volatile oIF EW;

    private oIF(Context context) {
        super(context);
    }

    public static oIF EW(Context context) {
        if (EW == null) {
            synchronized (oIF.class) {
                try {
                    if (EW == null) {
                        EW = new oIF(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }
}
