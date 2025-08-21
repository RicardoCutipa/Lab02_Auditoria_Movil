package com.google.ads.interactivemedia.v3.internal;

import java.util.NoSuchElementException;
/* loaded from: classes2.dex */
final class agi extends agt {
    private boolean a;
    private final /* synthetic */ Object b;

    public agi(Object obj) {
        this.b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.a) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.a) {
            this.a = true;
            return this.b;
        }
        throw new NoSuchElementException();
    }
}
