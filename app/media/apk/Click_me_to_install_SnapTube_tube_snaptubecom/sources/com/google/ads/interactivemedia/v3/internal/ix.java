package com.google.ads.interactivemedia.v3.internal;

import android.util.SparseArray;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ix implements ip {
    private final us a = new us(new byte[4]);
    private final /* synthetic */ iw b;

    public ix(iw iwVar) {
        this.b = iwVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ip
    public final void a(ve veVar, fs fsVar, jd jdVar) {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ip
    public final void a(ut utVar) {
        int i;
        SparseArray sparseArray;
        SparseArray sparseArray2;
        if (utVar.e() != 0) {
            return;
        }
        utVar.d(7);
        int b = utVar.b() / 4;
        for (int i2 = 0; i2 < b; i2++) {
            utVar.a(this.a, 4);
            int c = this.a.c(16);
            this.a.b(3);
            if (c == 0) {
                this.a.b(13);
            } else {
                int c2 = this.a.c(13);
                sparseArray2 = this.b.i;
                sparseArray2.put(c2, new iq(new iy(this.b, c2)));
                iw.b(this.b);
            }
        }
        i = this.b.d;
        if (i != 2) {
            sparseArray = this.b.i;
            sparseArray.remove(0);
        }
    }
}
