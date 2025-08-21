package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
final class lj implements sn {
    private final sn a;
    private final int b;
    private final lk c;
    private final byte[] d;
    private int e;

    public lj(sn snVar, int i, lk lkVar) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        qi.b(z);
        this.a = snVar;
        this.b = i;
        this.c = lkVar;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final void a(tz tzVar) {
        this.a.a(tzVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final Map<String, List<String>> b() {
        return this.a.b();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final void c() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final long a(sr srVar) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final int a(byte[] bArr, int i, int i2) throws IOException {
        if (this.e == 0) {
            int i3 = 0;
            if (this.a.a(this.d, 0, 1) != -1) {
                int i4 = (this.d[0] & 255) << 4;
                if (i4 != 0) {
                    byte[] bArr2 = new byte[i4];
                    int i5 = i4;
                    while (i5 > 0) {
                        int a = this.a.a(bArr2, i3, i5);
                        if (a != -1) {
                            i3 += a;
                            i5 -= a;
                        }
                    }
                    while (i4 > 0 && bArr2[i4 - 1] == 0) {
                        i4--;
                    }
                    if (i4 > 0) {
                        this.c.a(new ut(bArr2, i4));
                    }
                }
                this.e = this.b;
            }
            return -1;
        }
        int a2 = this.a.a(bArr, i, Math.min(this.e, i2));
        if (a2 != -1) {
            this.e -= a2;
        }
        return a2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.sn
    public final Uri a() {
        return this.a.a();
    }
}
