package o;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
/* loaded from: classes2.dex */
public class d51 {
    public static Activity a(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }
}
