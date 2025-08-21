package com.google.ads.interactivemedia.v3.internal;

import java.nio.ByteBuffer;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class es extends ed {
    private boolean e;
    private int f;
    private int g;
    private int h;
    private boolean i;
    private int j;
    private byte[] k = vf.f;
    private int l;
    private long m;

    public final void a(int i, int i2) {
        this.f = i;
        this.g = i2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed, com.google.ads.interactivemedia.v3.internal.dj
    public final ByteBuffer f() {
        int i;
        if (super.g() && (i = this.l) > 0) {
            a(i).put(this.k, 0, this.l).flip();
            this.l = 0;
        }
        return super.f();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed, com.google.ads.interactivemedia.v3.internal.dj
    public final boolean g() {
        if (super.g() && this.l == 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed
    public final void l() {
        if (this.i) {
            this.j = 0;
        }
        this.l = 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed
    public final void m() {
        this.k = vf.f;
    }

    public final void n() {
        this.m = 0L;
    }

    public final long o() {
        return this.m;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dj
    public final boolean a(int i, int i2, int i3) throws dk {
        int i4;
        if (i3 == 2) {
            if (this.l > 0) {
                this.m += i4 / this.h;
            }
            int b = vf.b(2, i2);
            this.h = b;
            int i5 = this.g;
            this.k = new byte[i5 * b];
            this.l = 0;
            int i6 = this.f;
            this.j = b * i6;
            boolean z = this.e;
            this.e = (i6 == 0 && i5 == 0) ? false : true;
            this.i = false;
            b(i, i2, i3);
            return z != this.e;
        }
        throw new dk(i, i2, i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed, com.google.ads.interactivemedia.v3.internal.dj
    public final boolean a() {
        return this.e;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dj
    public final void a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i == 0) {
            return;
        }
        this.i = true;
        int min = Math.min(i, this.j);
        this.m += min / this.h;
        this.j -= min;
        byteBuffer.position(position + min);
        if (this.j > 0) {
            return;
        }
        int i2 = i - min;
        int length = (this.l + i2) - this.k.length;
        ByteBuffer a = a(length);
        int a2 = vf.a(length, 0, this.l);
        a.put(this.k, 0, a2);
        int a3 = vf.a(length - a2, 0, i2);
        byteBuffer.limit(byteBuffer.position() + a3);
        a.put(byteBuffer);
        byteBuffer.limit(limit);
        int i3 = i2 - a3;
        int i4 = this.l - a2;
        this.l = i4;
        byte[] bArr = this.k;
        System.arraycopy(bArr, a2, bArr, 0, i4);
        byteBuffer.get(this.k, this.l, i3);
        this.l += i3;
        a.flip();
    }
}
