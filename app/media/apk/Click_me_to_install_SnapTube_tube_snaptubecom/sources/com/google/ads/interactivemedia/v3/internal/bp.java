package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class bp {
    private cb a;
    private int b;
    private boolean c;
    private int d;

    private bp() {
    }

    public final boolean a(cb cbVar) {
        return cbVar != this.a || this.b > 0 || this.c;
    }

    public final void b(cb cbVar) {
        this.a = cbVar;
        this.b = 0;
        this.c = false;
    }

    public /* synthetic */ bp(byte b) {
        this();
    }

    public final void a(int i) {
        this.b += i;
    }

    public final void b(int i) {
        if (this.c && this.d != 4) {
            qi.b(i == 4);
            return;
        }
        this.c = true;
        this.d = i;
    }
}
