package o;

import android.support.v4.media.session.PlaybackStateCompat;
/* loaded from: classes2.dex */
public final class wg7 {
    public final em5 a = new em5(8);
    public int b;

    public final long a(mb2 mb2Var) {
        int i = 0;
        mb2Var.peekFully(this.a.a, 0, 1);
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
        mb2Var.peekFully(this.a.a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.a.a[i] & 255) + (i5 << 8);
        }
        this.b += i4 + 1;
        return i5;
    }

    public boolean b(mb2 mb2Var) {
        long a;
        int i;
        long length = mb2Var.getLength();
        long j = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        int i2 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        if (i2 != 0 && length <= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            j = length;
        }
        int i3 = (int) j;
        mb2Var.peekFully(this.a.a, 0, 4);
        long B = this.a.B();
        this.b = 4;
        while (B != 440786851) {
            int i4 = this.b + 1;
            this.b = i4;
            if (i4 == i3) {
                return false;
            }
            mb2Var.peekFully(this.a.a, 0, 1);
            B = ((B << 8) & (-256)) | (this.a.a[0] & 255);
        }
        long a2 = a(mb2Var);
        long j2 = this.b;
        if (a2 == Long.MIN_VALUE) {
            return false;
        }
        if (i2 == 0 || j2 + a2 < length) {
            while (true) {
                int i5 = this.b;
                long j3 = j2 + a2;
                if (i5 < j3) {
                    if (a(mb2Var) != Long.MIN_VALUE && (a(mb2Var)) >= 0 && a <= 2147483647L) {
                        if (i != 0) {
                            int i6 = (int) a;
                            mb2Var.advancePeekPosition(i6);
                            this.b += i6;
                        }
                    }
                } else if (i5 != j3) {
                    return false;
                } else {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
