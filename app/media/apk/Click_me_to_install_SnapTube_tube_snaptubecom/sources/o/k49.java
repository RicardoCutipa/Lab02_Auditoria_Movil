package o;

import android.content.Context;
import android.view.View;
import androidx.core.view.ViewCompat;
/* loaded from: classes4.dex */
public class k49 {
    public static boolean a(Context context, View view) {
        if (context != null && ViewCompat.isAttachedToWindow(view) && vv7.U(context)) {
            return true;
        }
        return false;
    }
}
