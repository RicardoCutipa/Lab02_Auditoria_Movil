package o;

import android.content.Intent;
import com.google.android.gms.tasks.Task;
/* loaded from: classes2.dex */
public abstract class bk2 {
    public static synchronized bk2 b() {
        bk2 c;
        synchronized (bk2.class) {
            c = c(rj2.k());
        }
        return c;
    }

    public static synchronized bk2 c(rj2 rj2Var) {
        bk2 bk2Var;
        synchronized (bk2.class) {
            bk2Var = (bk2) rj2Var.i(bk2.class);
        }
        return bk2Var;
    }

    public abstract Task a(Intent intent);
}
