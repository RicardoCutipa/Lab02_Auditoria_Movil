package o;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
/* loaded from: classes3.dex */
public final class mh8 implements a76 {
    public final bh8 a;
    public final a76 b;

    public mh8(bh8 bh8Var, a76 a76Var) {
        this.a = bh8Var;
        this.b = a76Var;
    }

    public static mh8 a(bh8 bh8Var, a76 a76Var) {
        return new mh8(bh8Var, a76Var);
    }

    public static e89 c(bh8 bh8Var, IYouTubeDataAdapter iYouTubeDataAdapter) {
        return (e89) d26.d(bh8Var.v(iYouTubeDataAdapter));
    }

    @Override // o.a76
    /* renamed from: b */
    public e89 get() {
        return c(this.a, (IYouTubeDataAdapter) this.b.get());
    }
}
