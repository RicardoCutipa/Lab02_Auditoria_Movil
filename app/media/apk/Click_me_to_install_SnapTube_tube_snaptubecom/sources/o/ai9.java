package o;

import android.content.Context;
/* loaded from: classes2.dex */
public class ai9 {
    public static ai9 b = new ai9();
    public Context a;

    public static ai9 c() {
        return b;
    }

    public Context a() {
        return this.a;
    }

    public void b(Context context) {
        Context context2;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.a = context2;
    }
}
