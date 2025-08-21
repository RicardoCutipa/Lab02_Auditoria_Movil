package o;

import android.content.Context;
import javax.inject.Inject;
/* loaded from: classes3.dex */
public class ke {
    public static volatile ke b;
    @Inject
    n83 a;

    /* loaded from: classes3.dex */
    public interface a {
        void n(ke keVar);
    }

    public ke(Context context) {
        ((a) fb1.a(context)).n(this);
    }

    public static n83 a(Context context) {
        if (b == null) {
            synchronized (ke.class) {
                try {
                    if (b == null) {
                        b = new ke(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return b.a;
    }
}
