package o;

import android.graphics.drawable.Drawable;
import android.net.Uri;
/* loaded from: classes.dex */
public class kj6 implements oj6 {
    public final qj6 a;
    public final la0 b;

    public kj6(qj6 qj6Var, la0 la0Var) {
        this.a = qj6Var;
        this.b = la0Var;
    }

    @Override // o.oj6
    /* renamed from: c */
    public jj6 a(Uri uri, int i, int i2, pj5 pj5Var) {
        jj6 a = this.a.a(uri, i, i2, pj5Var);
        if (a == null) {
            return null;
        }
        return ww1.a(this.b, (Drawable) a.get(), i, i2);
    }

    @Override // o.oj6
    /* renamed from: d */
    public boolean b(Uri uri, pj5 pj5Var) {
        return "android.resource".equals(uri.getScheme());
    }
}
