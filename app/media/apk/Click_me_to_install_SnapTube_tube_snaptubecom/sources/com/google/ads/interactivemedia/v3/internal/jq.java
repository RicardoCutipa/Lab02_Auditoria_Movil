package com.google.ads.interactivemedia.v3.internal;

import java.util.Comparator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class jq implements Comparator<jf> {
    private jq() {
    }

    private static int a(jf jfVar) {
        if (jfVar.a.startsWith("OMX.google")) {
            return -1;
        }
        return 0;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(jf jfVar, jf jfVar2) {
        return a(jfVar) - a(jfVar2);
    }

    public /* synthetic */ jq(byte b) {
        this();
    }
}
