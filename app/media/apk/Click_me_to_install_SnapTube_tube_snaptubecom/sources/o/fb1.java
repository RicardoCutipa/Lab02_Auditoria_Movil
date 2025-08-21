package o;

import android.content.Context;
/* loaded from: classes4.dex */
public class fb1 {
    public static final String a = "o.fb1";

    public static Object a(Context context) {
        return context.getSystemService(a);
    }

    public static Object b(Context context) {
        return context.getApplicationContext().getSystemService(a);
    }

    public static Object c(Context context) {
        return context.getApplicationContext().getSystemService("user_scope_injector_service");
    }
}
