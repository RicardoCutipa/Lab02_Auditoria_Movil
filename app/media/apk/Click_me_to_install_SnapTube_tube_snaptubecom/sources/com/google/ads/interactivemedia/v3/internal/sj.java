package com.google.ads.interactivemedia.v3.internal;

import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes2.dex */
public abstract class sj implements sn {
    private final boolean a;
    private final ArrayList<tz> b = new ArrayList<>(1);
    private int c;
    private sr d;

    public sj(boolean z) {
        this.a = z;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final void a(tz tzVar) {
        if (this.b.contains(tzVar)) {
            return;
        }
        this.b.add(tzVar);
        this.c++;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public Map b() {
        return qi.c();
    }

    public final void c(sr srVar) {
        this.d = srVar;
        for (int i = 0; i < this.c; i++) {
            this.b.get(i).a(this.a);
        }
    }

    public final void d() {
        vf.a(this.d);
        for (int i = 0; i < this.c; i++) {
            this.b.get(i).b(this.a);
        }
        this.d = null;
    }

    public final void b(sr srVar) {
        for (int i = 0; i < this.c; i++) {
            this.b.get(i).c();
        }
    }

    public final void a(int i) {
        vf.a(this.d);
        for (int i2 = 0; i2 < this.c; i2++) {
            this.b.get(i2).a(this.a, i);
        }
    }
}
