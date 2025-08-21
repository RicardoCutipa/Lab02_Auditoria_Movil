package o;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import javax.inject.Inject;
import javax.inject.Named;
/* loaded from: classes3.dex */
public class ke5 {
    public static volatile ke5 b;
    @Inject
    @Named(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    ee5 a;

    /* loaded from: classes3.dex */
    public interface a {
        void R(ke5 ke5Var);
    }

    public ke5(Context context) {
        ((a) fb1.a(context.getApplicationContext())).R(this);
    }

    public static ee5 a(Context context) {
        if (b == null) {
            synchronized (ke5.class) {
                try {
                    if (b == null) {
                        b = new ke5(context);
                    }
                } finally {
                }
            }
        }
        return b.a;
    }
}
