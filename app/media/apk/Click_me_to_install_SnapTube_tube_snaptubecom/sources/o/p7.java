package o;

import android.content.Context;
import javax.inject.Inject;
/* loaded from: classes3.dex */
public class p7 {
    public static volatile p7 b;
    @Inject
    o7 a;

    public p7(Context context) {
        j58.a(fb1.a(context));
        throw null;
    }

    public static o7 a(Context context) {
        if (b == null) {
            synchronized (p7.class) {
                try {
                    if (b == null) {
                        b = new p7(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return b.a;
    }
}
