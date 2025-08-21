package com.google.ads.interactivemedia.v3.internal;

import android.view.SurfaceHolder;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class adf implements SurfaceHolder.Callback {
    private final /* synthetic */ ade a;

    public adf(ade adeVar) {
        this.a = adeVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
        if (r0 == com.google.ads.interactivemedia.v3.internal.adh.PAUSED) goto L11;
     */
    @Override // android.view.SurfaceHolder.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void surfaceCreated(android.view.SurfaceHolder r5) {
        /*
            r4 = this;
            com.google.ads.interactivemedia.v3.internal.ade r0 = r4.a
            r1 = 1
            com.google.ads.interactivemedia.v3.internal.ade.a(r0, r1)
            com.google.ads.interactivemedia.v3.internal.ade r0 = r4.a
            com.google.ads.interactivemedia.v3.internal.adh r0 = com.google.ads.interactivemedia.v3.internal.ade.a(r0)
            com.google.ads.interactivemedia.v3.internal.adh r2 = com.google.ads.interactivemedia.v3.internal.adh.PLAYING
            if (r0 == r2) goto L1a
            com.google.ads.interactivemedia.v3.internal.ade r0 = r4.a
            com.google.ads.interactivemedia.v3.internal.adh r0 = com.google.ads.interactivemedia.v3.internal.ade.a(r0)
            com.google.ads.interactivemedia.v3.internal.adh r3 = com.google.ads.interactivemedia.v3.internal.adh.PAUSED
            if (r0 != r3) goto L23
        L1a:
            com.google.ads.interactivemedia.v3.internal.ade r0 = r4.a
            com.google.ads.interactivemedia.v3.internal.cn r0 = com.google.ads.interactivemedia.v3.internal.ade.b(r0)
            r0.a(r5)
        L23:
            com.google.ads.interactivemedia.v3.internal.ade r5 = r4.a
            com.google.ads.interactivemedia.v3.internal.adh r5 = com.google.ads.interactivemedia.v3.internal.ade.a(r5)
            if (r5 != r2) goto L34
            com.google.ads.interactivemedia.v3.internal.ade r5 = r4.a
            com.google.ads.interactivemedia.v3.internal.cn r5 = com.google.ads.interactivemedia.v3.internal.ade.b(r5)
            r5.b(r1)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.adf.surfaceCreated(android.view.SurfaceHolder):void");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        cn cnVar;
        cn cnVar2;
        cnVar = this.a.a;
        cnVar.b(surfaceHolder);
        cnVar2 = this.a.a;
        cnVar2.b(false);
        this.a.k = false;
    }
}
