package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
public final class ahm<L, R> extends ahn<L, R> {
    private static final long serialVersionUID = 4954918890077093841L;
    private final L a;
    private final R b;

    static {
        new ahm(null, null);
    }

    public ahm(L l, R r) {
        this.a = l;
        this.b = r;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ahn
    public final L a() {
        return this.a;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ahn
    public final R b() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final R setValue(R r) {
        throw new UnsupportedOperationException();
    }
}
