package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class rf {
    private final sh a;
    private final float b;
    private long c;

    public rf(sh shVar, float f) {
        this.a = shVar;
        this.b = f;
    }

    public long a() {
        return Math.max(0L, (((float) this.a.a()) * this.b) - this.c);
    }
}
