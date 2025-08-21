package o;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* loaded from: classes2.dex */
public class fe2 {
    public static final Object c = new Object();
    public static com.google.firebase.messaging.g d;
    public final Context a;
    public final Executor b = new c56();

    public fe2(Context context) {
        this.a = context;
    }

    public static Task d(Context context, Intent intent) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        if (m47.b().e(context)) {
            gx8.f(context, e(context, "com.google.firebase.MESSAGING_EVENT"), intent);
        } else {
            e(context, "com.google.firebase.MESSAGING_EVENT").j(intent);
        }
        return Tasks.forResult(-1);
    }

    public static com.google.firebase.messaging.g e(Context context, String str) {
        com.google.firebase.messaging.g gVar;
        synchronized (c) {
            try {
                if (d == null) {
                    d = new com.google.firebase.messaging.g(context, str);
                }
                gVar = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static /* synthetic */ Integer f(Context context, Intent intent) {
        return Integer.valueOf(m47.b().g(context, intent));
    }

    public static /* synthetic */ Integer g(Task task) {
        return 403;
    }

    public static /* synthetic */ Task h(Context context, Intent intent, Task task) {
        if (PlatformVersion.isAtLeastO() && ((Integer) task.getResult()).intValue() == 402) {
            return d(context, intent).continueWith(new c56(), new Continuation() { // from class: o.ee2
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task2) {
                    Integer g;
                    g = fe2.g(task2);
                    return g;
                }
            });
        }
        return task;
    }

    public Task i(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return j(this.a, intent);
    }

    public Task j(final Context context, final Intent intent) {
        boolean z;
        boolean z2 = false;
        if (PlatformVersion.isAtLeastO() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        } else {
            z = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z2 = true;
        }
        if (z && !z2) {
            return d(context, intent);
        }
        return Tasks.call(this.b, new Callable() { // from class: o.ce2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer f;
                f = fe2.f(context, intent);
                return f;
            }
        }).continueWithTask(this.b, new Continuation() { // from class: o.de2
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                Task h;
                h = fe2.h(context, intent, task);
                return h;
            }
        });
    }
}
