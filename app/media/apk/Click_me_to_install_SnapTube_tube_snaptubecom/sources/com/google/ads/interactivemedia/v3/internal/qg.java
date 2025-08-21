package com.google.ads.interactivemedia.v3.internal;

import android.util.SparseArray;
/* loaded from: classes2.dex */
public final class qg {
    private final SparseArray<ve> a = new SparseArray<>();

    public final ve a(int i) {
        ve veVar = this.a.get(i);
        if (veVar == null) {
            ve veVar2 = new ve(Long.MAX_VALUE);
            this.a.put(i, veVar2);
            return veVar2;
        }
        return veVar;
    }

    public final void a() {
        this.a.clear();
    }
}
