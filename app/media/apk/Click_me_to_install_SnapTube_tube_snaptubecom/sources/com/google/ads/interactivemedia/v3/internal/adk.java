package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public enum adk {
    VERBOSE,
    ABRIDGED,
    LIFECYCLE,
    PROD;

    public static boolean a(adk adkVar) {
        if (adkVar.ordinal() >= adj.a.ordinal()) {
            return true;
        }
        return false;
    }
}
