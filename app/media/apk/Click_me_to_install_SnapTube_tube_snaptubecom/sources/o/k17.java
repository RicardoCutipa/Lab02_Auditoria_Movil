package o;

import androidx.fragment.app.FragmentTransaction;
import java.util.Arrays;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
/* loaded from: classes5.dex */
public final class k17 {
    public static final a h = new a(null);
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public k17 f;
    public k17 g;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public k17() {
        this.a = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
        this.e = true;
        this.d = false;
    }

    public final void a() {
        boolean z;
        k17 k17Var = this.g;
        int i = 0;
        if (k17Var != this) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            cr3.c(k17Var);
            if (!k17Var.e) {
                return;
            }
            int i2 = this.c - this.b;
            k17 k17Var2 = this.g;
            cr3.c(k17Var2);
            int i3 = 8192 - k17Var2.c;
            k17 k17Var3 = this.g;
            cr3.c(k17Var3);
            if (!k17Var3.d) {
                k17 k17Var4 = this.g;
                cr3.c(k17Var4);
                i = k17Var4.b;
            }
            if (i2 > i3 + i) {
                return;
            }
            k17 k17Var5 = this.g;
            cr3.c(k17Var5);
            g(k17Var5, i2);
            b();
            p17.b(this);
            return;
        }
        throw new IllegalStateException("cannot compact".toString());
    }

    public final k17 b() {
        k17 k17Var = this.f;
        if (k17Var == this) {
            k17Var = null;
        }
        k17 k17Var2 = this.g;
        cr3.c(k17Var2);
        k17Var2.f = this.f;
        k17 k17Var3 = this.f;
        cr3.c(k17Var3);
        k17Var3.g = this.g;
        this.f = null;
        this.g = null;
        return k17Var;
    }

    public final k17 c(k17 k17Var) {
        cr3.f(k17Var, SnaptubeNetworkAdapter.SEGMENT);
        k17Var.g = this;
        k17Var.f = this.f;
        k17 k17Var2 = this.f;
        cr3.c(k17Var2);
        k17Var2.g = k17Var;
        this.f = k17Var;
        return k17Var;
    }

    public final k17 d() {
        this.d = true;
        return new k17(this.a, this.b, this.c, true, false);
    }

    public final k17 e(int i) {
        boolean z;
        k17 c;
        if (i > 0 && i <= this.c - this.b) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i >= 1024) {
                c = d();
            } else {
                c = p17.c();
                byte[] bArr = this.a;
                byte[] bArr2 = c.a;
                int i2 = this.b;
                ut.f(bArr, bArr2, 0, i2, i2 + i, 2, null);
            }
            c.c = c.b + i;
            this.b += i;
            k17 k17Var = this.g;
            cr3.c(k17Var);
            k17Var.c(c);
            return c;
        }
        throw new IllegalArgumentException("byteCount out of range".toString());
    }

    public final k17 f() {
        byte[] bArr = this.a;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        cr3.e(copyOf, "java.util.Arrays.copyOf(this, size)");
        return new k17(copyOf, this.b, this.c, false, true);
    }

    public final void g(k17 k17Var, int i) {
        cr3.f(k17Var, "sink");
        if (k17Var.e) {
            int i2 = k17Var.c;
            if (i2 + i > 8192) {
                if (!k17Var.d) {
                    int i3 = k17Var.b;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = k17Var.a;
                        ut.f(bArr, bArr, 0, i3, i2, 2, null);
                        k17Var.c -= k17Var.b;
                        k17Var.b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            byte[] bArr2 = this.a;
            byte[] bArr3 = k17Var.a;
            int i4 = k17Var.c;
            int i5 = this.b;
            ut.d(bArr2, bArr3, i4, i5, i5 + i);
            k17Var.c += i;
            this.b += i;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }

    public k17(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        cr3.f(bArr, "data");
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }
}
