package o;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
/* loaded from: classes3.dex */
public final class ih8 implements a76 {
    public final bh8 a;
    public final a76 b;
    public final a76 c;
    public final a76 d;
    public final a76 e;
    public final a76 f;
    public final a76 g;

    public ih8(bh8 bh8Var, a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5, a76 a76Var6) {
        this.a = bh8Var;
        this.b = a76Var;
        this.c = a76Var2;
        this.d = a76Var3;
        this.e = a76Var4;
        this.f = a76Var5;
        this.g = a76Var6;
    }

    public static ih8 a(bh8 bh8Var, a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5, a76 a76Var6) {
        return new ih8(bh8Var, a76Var, a76Var2, a76Var3, a76Var4, a76Var5, a76Var6);
    }

    public static p34 c(bh8 bh8Var, ee5 ee5Var, dl dlVar, n34 n34Var, ih3 ih3Var, IYouTubeDataAdapter iYouTubeDataAdapter, l66 l66Var) {
        return (p34) d26.d(bh8Var.m(ee5Var, dlVar, n34Var, ih3Var, iYouTubeDataAdapter, l66Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public p34 get() {
        return c(this.a, (ee5) this.b.get(), (dl) this.c.get(), (n34) this.d.get(), (ih3) this.e.get(), (IYouTubeDataAdapter) this.f.get(), (l66) this.g.get());
    }
}
