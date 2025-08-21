package o;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class zd5 {
    public final ae5 a = new ae5();
    public final em5 b = new em5(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            ae5 ae5Var = this.a;
            if (i5 >= ae5Var.g) {
                break;
            }
            int[] iArr = ae5Var.j;
            this.d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public ae5 b() {
        return this.a;
    }

    public em5 c() {
        return this.b;
    }

    public boolean d(mb2 mb2Var) {
        boolean z;
        boolean z2;
        int i;
        if (mb2Var != null) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        if (this.e) {
            this.e = false;
            this.b.H();
        }
        while (!this.e) {
            if (this.c < 0) {
                if (!this.a.a(mb2Var, true)) {
                    return false;
                }
                ae5 ae5Var = this.a;
                int i2 = ae5Var.h;
                if ((ae5Var.b & 1) == 1 && this.b.d() == 0) {
                    i2 += a(0);
                    i = this.d;
                } else {
                    i = 0;
                }
                mb2Var.skipFully(i2);
                this.c = i;
            }
            int a = a(this.c);
            int i3 = this.c + this.d;
            if (a > 0) {
                if (this.b.b() < this.b.d() + a) {
                    em5 em5Var = this.b;
                    em5Var.a = Arrays.copyOf(em5Var.a, em5Var.d() + a);
                }
                em5 em5Var2 = this.b;
                mb2Var.readFully(em5Var2.a, em5Var2.d(), a);
                em5 em5Var3 = this.b;
                em5Var3.L(em5Var3.d() + a);
                if (this.a.j[i3 - 1] != 255) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.e = z2;
            }
            if (i3 == this.a.g) {
                i3 = -1;
            }
            this.c = i3;
        }
        return true;
    }

    public void e() {
        this.a.b();
        this.b.H();
        this.c = -1;
        this.e = false;
    }

    public void f() {
        em5 em5Var = this.b;
        byte[] bArr = em5Var.a;
        if (bArr.length == 65025) {
            return;
        }
        em5Var.a = Arrays.copyOf(bArr, Math.max((int) OggPageHeader.MAX_PAGE_PAYLOAD, em5Var.d()));
    }
}
