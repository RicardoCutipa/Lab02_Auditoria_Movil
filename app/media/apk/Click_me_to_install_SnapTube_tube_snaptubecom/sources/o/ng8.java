package o;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import o.cv4;
/* loaded from: classes.dex */
public class ng8 implements cv4 {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    public final cv4 a;

    public ng8(cv4 cv4Var) {
        this.a = cv4Var;
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(Uri uri, int i, int i2, pj5 pj5Var) {
        return this.a.b(new ey2(uri.toString()), i, i2, pj5Var);
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(Uri uri) {
        return b.contains(uri.getScheme());
    }

    /* loaded from: classes.dex */
    public static class a implements dv4 {
        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new ng8(fx4Var.d(ey2.class, InputStream.class));
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
