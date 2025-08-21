package com.bytedance.adsdk.EW.EW;
/* loaded from: classes.dex */
public class NP extends RuntimeException {
    public NP(String str, Throwable th) {
        super("Unable to parse expression:".concat(String.valueOf(str)), th);
    }
}
