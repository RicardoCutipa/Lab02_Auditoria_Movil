package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd implements Runnable {
    private final qe a;

    private qd(qe qeVar) {
        this.a = qeVar;
    }

    public static Runnable a(qe qeVar) {
        return new qd(qeVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.f();
    }
}
