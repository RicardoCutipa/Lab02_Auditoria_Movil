package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class gk {
    private final byte[] a = new byte[10];
    private boolean b;
    private int c;
    private int d;
    private long e;
    private int f;

    public final void a() {
        this.b = false;
    }

    public final void a(fr frVar, int i, int i2) throws IOException, InterruptedException {
        if (!this.b) {
            frVar.c(this.a, 0, 10);
            frVar.a();
            if (da.b(this.a) == 0) {
                return;
            }
            this.b = true;
            this.c = 0;
        }
        if (this.c == 0) {
            this.f = i;
            this.d = 0;
        }
        this.d += i2;
    }

    public final void a(gj gjVar, long j) {
        if (this.b) {
            int i = this.c;
            int i2 = i + 1;
            this.c = i2;
            if (i == 0) {
                this.e = j;
            }
            if (i2 < 16) {
                return;
            }
            gjVar.T.a(this.e, this.f, this.d, 0, gjVar.h);
            this.c = 0;
        }
    }

    public final void a(gj gjVar) {
        if (!this.b || this.c <= 0) {
            return;
        }
        gjVar.T.a(this.e, this.f, this.d, 0, gjVar.h);
        this.c = 0;
    }
}
