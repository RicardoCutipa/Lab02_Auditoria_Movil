package o;

import android.content.Context;
import android.os.AsyncTask;
/* loaded from: classes3.dex */
public class qi8 {
    public static boolean a(Context context) {
        if ((context.getApplicationContext().getApplicationInfo().flags & 2) != 0) {
            return true;
        }
        return false;
    }

    public static boolean b(AsyncTask asyncTask) {
        if (asyncTask != null && !asyncTask.isCancelled() && asyncTask.cancel(true)) {
            return true;
        }
        return false;
    }
}
