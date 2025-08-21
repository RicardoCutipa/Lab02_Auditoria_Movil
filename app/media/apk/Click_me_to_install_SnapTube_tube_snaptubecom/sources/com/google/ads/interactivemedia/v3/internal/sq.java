package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes2.dex */
public final class sq extends InputStream {
    private final sn a;
    private final sr b;
    private long f;
    private boolean d = false;
    private boolean e = false;
    private final byte[] c = new byte[1];

    public sq(sn snVar, sr srVar) {
        this.a = snVar;
        this.b = srVar;
    }

    private final void b() throws IOException {
        if (!this.d) {
            this.a.a(this.b);
            this.d = true;
        }
    }

    public final void a() throws IOException {
        b();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.e) {
            this.a.c();
            this.e = true;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (read(this.c) == -1) {
            return -1;
        }
        return this.c[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        qi.c(!this.e);
        b();
        int a = this.a.a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        this.f += a;
        return a;
    }
}
