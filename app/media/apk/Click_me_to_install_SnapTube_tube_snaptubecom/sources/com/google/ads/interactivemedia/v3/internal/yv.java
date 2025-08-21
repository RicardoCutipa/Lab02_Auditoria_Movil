package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.io.Writer;
/* loaded from: classes2.dex */
final class yv extends Writer {
    private final Appendable a;
    private final yw b = new yw();

    public yv(Appendable appendable) {
        this.a = appendable;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) throws IOException {
        yw ywVar = this.b;
        ywVar.a = cArr;
        this.a.append(ywVar, i, i2 + i);
    }

    @Override // java.io.Writer
    public final void write(int i) throws IOException {
        this.a.append((char) i);
    }
}
