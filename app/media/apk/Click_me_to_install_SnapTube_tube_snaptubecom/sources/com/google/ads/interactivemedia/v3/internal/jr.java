package com.google.ads.interactivemedia.v3.internal;

import java.util.Comparator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class jr implements Comparator<jf> {
    private jr() {
    }

    private static int a(jf jfVar) {
        String str = jfVar.a;
        if (!str.startsWith("OMX.google") && !str.startsWith("c2.android")) {
            if (vf.a < 26 && str.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                return 1;
            }
            return 0;
        }
        return -1;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(jf jfVar, jf jfVar2) {
        return a(jfVar) - a(jfVar2);
    }

    public /* synthetic */ jr(byte b) {
        this();
    }
}
