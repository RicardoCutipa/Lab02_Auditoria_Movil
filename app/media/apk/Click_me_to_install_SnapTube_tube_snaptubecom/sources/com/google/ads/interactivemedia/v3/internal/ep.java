package com.google.ads.interactivemedia.v3.internal;

import java.nio.ByteBuffer;
/* loaded from: classes2.dex */
public final class ep extends ed {
    private int e;
    private boolean f;
    private byte[] g;
    private byte[] h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private long m;

    public ep() {
        byte[] bArr = vf.f;
        this.g = bArr;
        this.h = bArr;
    }

    private final int b(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position() + 1; position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.get(position)) > 4) {
                int i = this.e;
                return i * (position / i);
            }
        }
        return byteBuffer.limit();
    }

    public final void a(boolean z) {
        this.f = z;
        h();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed
    public final void k() {
        int i = this.j;
        if (i > 0) {
            a(this.g, i);
        }
        if (!this.l) {
            this.m += this.k / this.e;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed
    public final void l() {
        if (a()) {
            int a = a(150000L) * this.e;
            if (this.g.length != a) {
                this.g = new byte[a];
            }
            int a2 = a(20000L) * this.e;
            this.k = a2;
            if (this.h.length != a2) {
                this.h = new byte[a2];
            }
        }
        this.i = 0;
        this.m = 0L;
        this.j = 0;
        this.l = false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed
    public final void m() {
        this.f = false;
        this.k = 0;
        byte[] bArr = vf.f;
        this.g = bArr;
        this.h = bArr;
    }

    public final long n() {
        return this.m;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dj
    public final boolean a(int i, int i2, int i3) throws dk {
        if (i3 == 2) {
            this.e = i2 << 1;
            return b(i, i2, i3);
        }
        throw new dk(i, i2, i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed, com.google.ads.interactivemedia.v3.internal.dj
    public final boolean a() {
        return super.a() && this.f;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dj
    public final void a(ByteBuffer byteBuffer) {
        int position;
        while (byteBuffer.hasRemaining() && !j()) {
            int i = this.i;
            if (i == 0) {
                int limit = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.g.length));
                int limit2 = byteBuffer.limit() - 1;
                while (true) {
                    if (limit2 >= byteBuffer.position()) {
                        if (Math.abs((int) byteBuffer.get(limit2)) > 4) {
                            int i2 = this.e;
                            position = ((limit2 / i2) * i2) + i2;
                            break;
                        }
                        limit2 -= 2;
                    } else {
                        position = byteBuffer.position();
                        break;
                    }
                }
                if (position == byteBuffer.position()) {
                    this.i = 1;
                } else {
                    byteBuffer.limit(position);
                    int remaining = byteBuffer.remaining();
                    a(remaining).put(byteBuffer).flip();
                    if (remaining > 0) {
                        this.l = true;
                    }
                }
                byteBuffer.limit(limit);
            } else if (i == 1) {
                int limit3 = byteBuffer.limit();
                int b = b(byteBuffer);
                int position2 = b - byteBuffer.position();
                byte[] bArr = this.g;
                int length = bArr.length;
                int i3 = this.j;
                int i4 = length - i3;
                if (b < limit3 && position2 < i4) {
                    a(bArr, i3);
                    this.j = 0;
                    this.i = 0;
                } else {
                    int min = Math.min(position2, i4);
                    byteBuffer.limit(byteBuffer.position() + min);
                    byteBuffer.get(this.g, this.j, min);
                    int i5 = this.j + min;
                    this.j = i5;
                    byte[] bArr2 = this.g;
                    if (i5 == bArr2.length) {
                        if (this.l) {
                            a(bArr2, this.k);
                            this.m += (this.j - (this.k << 1)) / this.e;
                        } else {
                            this.m += (i5 - this.k) / this.e;
                        }
                        a(byteBuffer, this.g, this.j);
                        this.j = 0;
                        this.i = 2;
                    }
                    byteBuffer.limit(limit3);
                }
            } else if (i == 2) {
                int limit4 = byteBuffer.limit();
                int b2 = b(byteBuffer);
                byteBuffer.limit(b2);
                this.m += byteBuffer.remaining() / this.e;
                a(byteBuffer, this.h, this.k);
                if (b2 < limit4) {
                    a(this.h, this.k);
                    this.i = 0;
                    byteBuffer.limit(limit4);
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    private final void a(byte[] bArr, int i) {
        a(i).put(bArr, 0, i).flip();
        if (i > 0) {
            this.l = true;
        }
    }

    private final void a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int min = Math.min(byteBuffer.remaining(), this.k);
        int i2 = this.k - min;
        System.arraycopy(bArr, i - i2, this.h, 0, i2);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.h, i2, min);
    }

    private final int a(long j) {
        return (int) ((j * this.b) / 1000000);
    }
}
