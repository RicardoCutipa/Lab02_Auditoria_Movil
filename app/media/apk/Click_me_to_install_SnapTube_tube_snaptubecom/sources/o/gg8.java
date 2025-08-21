package o;

import java.io.InputStream;
import java.net.URL;
import o.cv4;
/* loaded from: classes.dex */
public class gg8 implements cv4 {
    public final cv4 a;

    public gg8(cv4 cv4Var) {
        this.a = cv4Var;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(URL url, int i, int i2, pj5 pj5Var) {
        return this.a.b(new ey2(url), i, i2, pj5Var);
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(URL url) {
        return true;
    }

    /* loaded from: classes.dex */
    public static class a implements dv4 {
        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new gg8(fx4Var.d(ey2.class, InputStream.class));
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
