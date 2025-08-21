package o;

import androidx.paging.PageEvent;
/* loaded from: classes.dex */
public final class kl5 {
    public static final b c = new b(null);
    public static final nc8 d;
    public static final kl5 e;
    public final io2 a;
    public final nc8 b;

    /* loaded from: classes.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    static {
        a aVar = new a();
        d = aVar;
        e = new kl5(mo2.G(PageEvent.Insert.g.e()), aVar);
    }

    public kl5(io2 io2Var, nc8 nc8Var) {
        cr3.f(io2Var, "flow");
        cr3.f(nc8Var, "receiver");
        this.a = io2Var;
        this.b = nc8Var;
    }

    public final io2 a() {
        return this.a;
    }

    public final nc8 b() {
        return this.b;
    }

    /* loaded from: classes.dex */
    public static final class a implements nc8 {
        @Override // o.nc8
        public void a(uv8 uv8Var) {
            cr3.f(uv8Var, "viewportHint");
        }

        @Override // o.nc8
        public void t() {
        }
    }
}
