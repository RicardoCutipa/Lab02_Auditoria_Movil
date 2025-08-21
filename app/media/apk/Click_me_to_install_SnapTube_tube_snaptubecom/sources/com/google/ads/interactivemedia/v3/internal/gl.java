package com.google.ads.interactivemedia.v3.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
/* loaded from: classes2.dex */
final class gl {
    private final ut a = new ut(8);
    private int b;

    private final long b(fr frVar) throws IOException, InterruptedException {
        int i = 0;
        frVar.c(this.a.a, 0, 1);
        int i2 = this.a.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        frVar.c(this.a.a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.a.a[i] & 255) + (i5 << 8);
        }
        this.b += i4 + 1;
        return i5;
    }

    public final boolean a(fr frVar) throws IOException, InterruptedException {
        long b;
        int i;
        long d = frVar.d();
        long j = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        int i2 = (d > (-1L) ? 1 : (d == (-1L) ? 0 : -1));
        if (i2 != 0 && d <= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            j = d;
        }
        int i3 = (int) j;
        frVar.c(this.a.a, 0, 4);
        long j2 = this.a.j();
        this.b = 4;
        while (j2 != 440786851) {
            int i4 = this.b + 1;
            this.b = i4;
            if (i4 == i3) {
                return false;
            }
            frVar.c(this.a.a, 0, 1);
            j2 = ((j2 << 8) & (-256)) | (this.a.a[0] & 255);
        }
        long b2 = b(frVar);
        long j3 = this.b;
        if (b2 != Long.MIN_VALUE && (i2 == 0 || j3 + b2 < d)) {
            while (true) {
                int i5 = this.b;
                long j4 = j3 + b2;
                if (i5 < j4) {
                    if (b(frVar) != Long.MIN_VALUE && (b(frVar)) >= 0 && b <= 2147483647L) {
                        if (i != 0) {
                            int i6 = (int) b;
                            frVar.c(i6);
                            this.b += i6;
                        }
                    }
                } else if (i5 == j4) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
