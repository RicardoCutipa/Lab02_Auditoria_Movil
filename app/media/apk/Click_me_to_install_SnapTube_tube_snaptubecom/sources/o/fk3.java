package o;

import android.content.Context;
/* loaded from: classes3.dex */
public class fk3 {
    public nj3 a;

    /* loaded from: classes3.dex */
    public static class b {
        public static fk3 a = new fk3();
    }

    public static fk3 a(Context context) {
        b.a.c(context);
        return b.a;
    }

    public nj3 b() {
        return this.a;
    }

    public final void c(Context context) {
        if (this.a == null) {
            this.a = new ay2();
        }
    }

    public fk3() {
    }
}
