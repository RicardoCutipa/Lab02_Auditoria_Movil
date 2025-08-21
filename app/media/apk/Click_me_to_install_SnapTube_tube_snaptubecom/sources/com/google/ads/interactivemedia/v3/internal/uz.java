package com.google.ads.interactivemedia.v3.internal;

import java.util.Comparator;
/* loaded from: classes2.dex */
final /* synthetic */ class uz implements Comparator {
    static final Comparator a = new uz();

    private uz() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        compare = Float.compare(((va) obj).c, ((va) obj2).c);
        return compare;
    }
}
