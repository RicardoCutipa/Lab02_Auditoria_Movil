package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class tq implements Runnable {
    private final tp a;

    public tq(tp tpVar) {
        this.a = tpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.g();
    }
}
