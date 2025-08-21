package o;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes2.dex */
public final class w58 {
    public static WeakReference d;
    public final SharedPreferences a;
    public l87 b;
    public final Executor c;

    public w58(SharedPreferences sharedPreferences, Executor executor) {
        this.c = executor;
        this.a = sharedPreferences;
    }

    public static synchronized w58 a(Context context, Executor executor) {
        w58 w58Var;
        synchronized (w58.class) {
            try {
                WeakReference weakReference = d;
                if (weakReference != null) {
                    w58Var = (w58) weakReference.get();
                } else {
                    w58Var = null;
                }
                if (w58Var == null) {
                    w58Var = new w58(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                    w58Var.c();
                    d = new WeakReference(w58Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return w58Var;
    }

    public synchronized v58 b() {
        return v58.a(this.b.e());
    }

    public final synchronized void c() {
        this.b = l87.c(this.a, "topic_operation_queue", RequestTimeModel.DELIMITER, this.c);
    }

    public synchronized boolean d(v58 v58Var) {
        return this.b.f(v58Var.e());
    }
}
