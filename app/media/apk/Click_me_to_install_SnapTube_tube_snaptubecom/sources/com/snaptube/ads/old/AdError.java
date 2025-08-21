package com.snaptube.ads.old;
/* loaded from: classes3.dex */
public class AdError extends Exception {
    public AdError(int i, String str) {
        this(i, str, null);
    }

    public AdError(int i, String str, Throwable th) {
        super("[" + i + "]" + str, th);
    }
}
