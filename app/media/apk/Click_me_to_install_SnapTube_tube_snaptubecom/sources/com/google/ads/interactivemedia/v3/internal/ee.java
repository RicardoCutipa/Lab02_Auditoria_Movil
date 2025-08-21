package com.google.ads.interactivemedia.v3.internal;

import java.nio.ByteBuffer;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ee extends ed {
    private int[] e;
    private boolean f;
    private int[] g;

    public final void a(int[] iArr) {
        this.e = iArr;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed, com.google.ads.interactivemedia.v3.internal.dj
    public final int b() {
        int[] iArr = this.g;
        if (iArr == null) {
            return this.c;
        }
        return iArr.length;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed
    public final void m() {
        this.g = null;
        this.e = null;
        this.f = false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dj
    public final boolean a(int i, int i2, int i3) throws dk {
        boolean z = !Arrays.equals(this.e, this.g);
        int[] iArr = this.e;
        this.g = iArr;
        if (iArr == null) {
            this.f = false;
            return z;
        } else if (i3 == 2) {
            if (z || b(i, i2, i3)) {
                this.f = i2 != iArr.length;
                int i4 = 0;
                while (i4 < iArr.length) {
                    int i5 = iArr[i4];
                    if (i5 < i2) {
                        this.f = (i5 != i4) | this.f;
                        i4++;
                    } else {
                        throw new dk(i, i2, i3);
                    }
                }
                return true;
            }
            return false;
        } else {
            throw new dk(i, i2, i3);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ed, com.google.ads.interactivemedia.v3.internal.dj
    public final boolean a() {
        return this.f;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dj
    public final void a(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) qi.a(this.g);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer a = a((((limit - position) / (this.c * 2)) * iArr.length) << 1);
        while (position < limit) {
            for (int i : iArr) {
                a.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.c << 1;
        }
        byteBuffer.position(limit);
        a.flip();
    }
}
