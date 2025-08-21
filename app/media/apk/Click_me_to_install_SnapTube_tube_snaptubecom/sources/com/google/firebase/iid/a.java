package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;
import o.mt;
/* loaded from: classes2.dex */
public class a {
    public final Executor a;
    public final Map b = new mt();

    /* renamed from: com.google.firebase.iid.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0266a {
        Task start();
    }

    public a(Executor executor) {
        this.a = executor;
    }

    public synchronized Task a(String str, String str2, InterfaceC0266a interfaceC0266a) {
        final Pair pair = new Pair(str, str2);
        Task task = (Task) this.b.get(pair);
        if (task != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String valueOf = String.valueOf(pair);
                StringBuilder sb = new StringBuilder(valueOf.length() + 29);
                sb.append("Joining ongoing request for: ");
                sb.append(valueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            return task;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String valueOf2 = String.valueOf(pair);
            StringBuilder sb2 = new StringBuilder(valueOf2.length() + 24);
            sb2.append("Making new request for: ");
            sb2.append(valueOf2);
            Log.d("FirebaseInstanceId", sb2.toString());
        }
        Task continueWithTask = interfaceC0266a.start().continueWithTask(this.a, new Continuation(this, pair) { // from class: o.li6
            public final com.google.firebase.iid.a a;
            public final Pair b;

            {
                this.a = this;
                this.b = pair;
            }

            @Override // com.google.android.gms.tasks.Continuation
            public Object then(Task task2) {
                this.a.b(this.b, task2);
                return task2;
            }
        });
        this.b.put(pair, continueWithTask);
        return continueWithTask;
    }

    public final /* synthetic */ Task b(Pair pair, Task task) {
        synchronized (this) {
            this.b.remove(pair);
        }
        return task;
    }
}
