package o;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
/* loaded from: classes3.dex */
public final class nh8 implements a76 {
    public final bh8 a;
    public final a76 b;

    public nh8(bh8 bh8Var, a76 a76Var) {
        this.a = bh8Var;
        this.b = a76Var;
    }

    public static nh8 a(bh8 bh8Var, a76 a76Var) {
        return new nh8(bh8Var, a76Var);
    }

    public static IYouTubeDataAdapter c(bh8 bh8Var, n99 n99Var) {
        return (IYouTubeDataAdapter) d26.d(bh8Var.w(n99Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public IYouTubeDataAdapter get() {
        return c(this.a, (n99) this.b.get());
    }
}
