package o;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.text.Cue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
/* loaded from: classes2.dex */
public final class uo5 extends sb7 {

    /* renamed from: o  reason: collision with root package name */
    public final em5 f663o;
    public final em5 p;
    public final a q;
    public Inflater r;

    /* loaded from: classes2.dex */
    public static final class a {
        public final em5 a = new em5();
        public final int[] b = new int[256];
        public boolean c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;

        public Cue d() {
            int i;
            int z;
            int i2;
            if (this.d != 0 && this.e != 0 && this.h != 0 && this.i != 0 && this.a.d() != 0 && this.a.c() == this.a.d() && this.c) {
                this.a.M(0);
                int i3 = this.h * this.i;
                int[] iArr = new int[i3];
                int i4 = 0;
                while (i4 < i3) {
                    int z2 = this.a.z();
                    if (z2 != 0) {
                        i = i4 + 1;
                        iArr[i4] = this.b[z2];
                    } else {
                        int z3 = this.a.z();
                        if (z3 != 0) {
                            if ((z3 & 64) == 0) {
                                z = z3 & 63;
                            } else {
                                z = ((z3 & 63) << 8) | this.a.z();
                            }
                            if ((z3 & 128) == 0) {
                                i2 = 0;
                            } else {
                                i2 = this.b[this.a.z()];
                            }
                            i = z + i4;
                            Arrays.fill(iArr, i4, i, i2);
                        }
                    }
                    i4 = i;
                }
                Bitmap createBitmap = Bitmap.createBitmap(iArr, this.h, this.i, Bitmap.Config.ARGB_8888);
                int i5 = this.d;
                float f = this.f / i5;
                int i6 = this.e;
                return new Cue(createBitmap, f, 0, this.g / i6, 0, this.h / i5, this.i / i6);
            }
            return null;
        }

        public final void e(em5 em5Var, int i) {
            boolean z;
            int C;
            if (i < 4) {
                return;
            }
            em5Var.N(3);
            if ((em5Var.z() & 128) != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = i - 4;
            if (z) {
                if (i2 < 7 || (C = em5Var.C()) < 4) {
                    return;
                }
                this.h = em5Var.F();
                this.i = em5Var.F();
                this.a.I(C - 4);
                i2 = i - 11;
            }
            int c = this.a.c();
            int d = this.a.d();
            if (c < d && i2 > 0) {
                int min = Math.min(i2, d - c);
                em5Var.h(this.a.a, c, min);
                this.a.M(c + min);
            }
        }

        public final void f(em5 em5Var, int i) {
            if (i < 19) {
                return;
            }
            this.d = em5Var.F();
            this.e = em5Var.F();
            em5Var.N(11);
            this.f = em5Var.F();
            this.g = em5Var.F();
        }

        public final void g(em5 em5Var, int i) {
            if (i % 5 != 2) {
                return;
            }
            em5Var.N(2);
            Arrays.fill(this.b, 0);
            int i2 = i / 5;
            for (int i3 = 0; i3 < i2; i3++) {
                int z = em5Var.z();
                int z2 = em5Var.z();
                int z3 = em5Var.z();
                int z4 = em5Var.z();
                double d = z2;
                double d2 = z3 - 128;
                double d3 = z4 - 128;
                this.b[z] = (ni8.r((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (em5Var.z() << 24) | (ni8.r((int) ((1.402d * d2) + d), 0, 255) << 16) | ni8.r((int) (d + (d3 * 1.772d)), 0, 255);
            }
            this.c = true;
        }

        public void h() {
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.a.I(0);
            this.c = false;
        }
    }

    public uo5() {
        super("PgsDecoder");
        this.f663o = new em5();
        this.p = new em5();
        this.q = new a();
    }

    public static Cue y(em5 em5Var, a aVar) {
        int d = em5Var.d();
        int z = em5Var.z();
        int F = em5Var.F();
        int c = em5Var.c() + F;
        Cue cue = null;
        if (c > d) {
            em5Var.M(d);
            return null;
        }
        if (z != 128) {
            switch (z) {
                case 20:
                    aVar.g(em5Var, F);
                    break;
                case 21:
                    aVar.e(em5Var, F);
                    break;
                case 22:
                    aVar.f(em5Var, F);
                    break;
            }
        } else {
            cue = aVar.d();
            aVar.h();
        }
        em5Var.M(c);
        return cue;
    }

    @Override // o.sb7
    public es7 v(byte[] bArr, int i, boolean z) {
        this.f663o.K(bArr, i);
        x(this.f663o);
        this.q.h();
        ArrayList arrayList = new ArrayList();
        while (this.f663o.a() >= 3) {
            Cue y = y(this.f663o, this.q);
            if (y != null) {
                arrayList.add(y);
            }
        }
        return new vo5(Collections.unmodifiableList(arrayList));
    }

    public final void x(em5 em5Var) {
        if (em5Var.a() > 0 && em5Var.f() == 120) {
            if (this.r == null) {
                this.r = new Inflater();
            }
            if (ni8.j0(em5Var, this.p, this.r)) {
                em5 em5Var2 = this.p;
                em5Var.K(em5Var2.a, em5Var2.d());
            }
        }
    }
}
