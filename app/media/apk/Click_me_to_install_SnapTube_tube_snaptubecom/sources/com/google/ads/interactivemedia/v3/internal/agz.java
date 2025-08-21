package com.google.ads.interactivemedia.v3.internal;

import java.util.List;
/* loaded from: classes2.dex */
final class agz extends agw {
    private final agx a = new agx();

    @Override // com.google.ads.interactivemedia.v3.internal.agw
    public final void a(Throwable th) {
        th.printStackTrace();
        List<Throwable> a = this.a.a(th, false);
        if (a == null) {
            return;
        }
        synchronized (a) {
            try {
                for (Throwable th2 : a) {
                    System.err.print("Suppressed: ");
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
