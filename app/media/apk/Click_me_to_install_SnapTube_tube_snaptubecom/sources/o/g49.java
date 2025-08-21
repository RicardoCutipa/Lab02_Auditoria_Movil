package o;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
/* loaded from: classes4.dex */
public class g49 {
    public static int a;
    public static int b;
    public static int c;
    public static int d;

    public static int a(Context context) {
        if (b == 0) {
            b = jk1.b(context, 8);
        }
        return b;
    }

    public static int b(Context context) {
        if (d == 0) {
            d = jk1.b(context, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE);
        }
        return d;
    }

    public static int c(Context context) {
        if (c == 0) {
            c = jk1.b(context, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE);
        }
        return c;
    }

    public static int d(Context context) {
        if (a == 0) {
            a = jk1.b(context, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE);
        }
        return a;
    }
}
