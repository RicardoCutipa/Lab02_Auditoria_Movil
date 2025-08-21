package o;

import android.content.Context;
import android.net.Uri;
import o.cv4;
/* loaded from: classes.dex */
public class vo4 implements cv4 {
    public final Context a;

    public vo4(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // o.cv4
    /* renamed from: c */
    public cv4.a b(Uri uri, int i, int i2, pj5 pj5Var) {
        if (wo4.d(i, i2)) {
            return new cv4.a(new tc5(uri), f28.f(this.a, uri));
        }
        return null;
    }

    @Override // o.cv4
    /* renamed from: d */
    public boolean a(Uri uri) {
        return wo4.a(uri);
    }

    /* loaded from: classes.dex */
    public static class a implements dv4 {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.dv4
        public cv4 c(fx4 fx4Var) {
            return new vo4(this.a);
        }

        @Override // o.dv4
        public void a() {
        }
    }
}
