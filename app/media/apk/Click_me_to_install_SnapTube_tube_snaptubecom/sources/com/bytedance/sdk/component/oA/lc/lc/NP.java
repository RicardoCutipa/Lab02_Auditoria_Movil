package com.bytedance.sdk.component.oA.lc.lc;

import java.io.Closeable;
/* loaded from: classes.dex */
public class NP {
    public static void EW(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }
}
