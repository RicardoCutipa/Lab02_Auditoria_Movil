package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class yw implements CharSequence {
    char[] a;

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.a[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.a.length;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new String(this.a, i, i2 - i);
    }
}
