package o;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.abt.AbtException;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class zl2 {
    public static final byte[] l = new byte[0];
    public final Context a;
    public final rj2 b;
    public final FirebaseABTesting c;
    public final Executor d;
    public final x01 e;
    public final x01 f;
    public final x01 g;
    public final ConfigFetchHandler h;
    public final e11 i;
    public final com.google.firebase.remoteconfig.internal.b j;
    public final lk2 k;

    public zl2(Context context, rj2 rj2Var, lk2 lk2Var, FirebaseABTesting firebaseABTesting, Executor executor, x01 x01Var, x01 x01Var2, x01 x01Var3, ConfigFetchHandler configFetchHandler, e11 e11Var, com.google.firebase.remoteconfig.internal.b bVar) {
        this.a = context;
        this.b = rj2Var;
        this.k = lk2Var;
        this.c = firebaseABTesting;
        this.d = executor;
        this.e = x01Var;
        this.f = x01Var2;
        this.g = x01Var3;
        this.h = configFetchHandler;
        this.i = e11Var;
        this.j = bVar;
    }

    public static boolean j(com.google.firebase.remoteconfig.internal.a aVar, com.google.firebase.remoteconfig.internal.a aVar2) {
        if (aVar2 != null && aVar.e().equals(aVar2.e())) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ Task l(ConfigFetchHandler.FetchResponse fetchResponse) {
        return Tasks.forResult(null);
    }

    public static List p(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
            arrayList.add(hashMap);
        }
        return arrayList;
    }

    public Task e() {
        final Task e = this.e.e();
        final Task e2 = this.f.e();
        return Tasks.whenAllComplete(e, e2).continueWithTask(this.d, new Continuation() { // from class: o.wl2
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                Task k;
                k = zl2.this.k(e, e2, task);
                return k;
            }
        });
    }

    public Task f() {
        return this.h.h().onSuccessTask(new SuccessContinuation() { // from class: o.xl2
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                Task l2;
                l2 = zl2.l((ConfigFetchHandler.FetchResponse) obj);
                return l2;
            }
        });
    }

    public Task g() {
        return f().onSuccessTask(this.d, new SuccessContinuation() { // from class: o.vl2
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                Task m;
                m = zl2.this.m((Void) obj);
                return m;
            }
        });
    }

    public Map h() {
        return this.i.d();
    }

    public am2 i() {
        return this.j.c();
    }

    public final /* synthetic */ Task k(Task task, Task task2, Task task3) {
        if (task.isSuccessful() && task.getResult() != null) {
            com.google.firebase.remoteconfig.internal.a aVar = (com.google.firebase.remoteconfig.internal.a) task.getResult();
            if (task2.isSuccessful() && !j(aVar, (com.google.firebase.remoteconfig.internal.a) task2.getResult())) {
                return Tasks.forResult(Boolean.FALSE);
            }
            return this.f.k(aVar).continueWith(this.d, new Continuation() { // from class: o.yl2
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task4) {
                    boolean n;
                    n = zl2.this.n(task4);
                    return Boolean.valueOf(n);
                }
            });
        }
        return Tasks.forResult(Boolean.FALSE);
    }

    public final /* synthetic */ Task m(Void r1) {
        return e();
    }

    public final boolean n(Task task) {
        if (task.isSuccessful()) {
            this.e.d();
            if (task.getResult() != null) {
                q(((com.google.firebase.remoteconfig.internal.a) task.getResult()).c());
                return true;
            }
            Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            return true;
        }
        return false;
    }

    public void o() {
        this.f.e();
        this.g.e();
        this.e.e();
    }

    public void q(JSONArray jSONArray) {
        if (this.c == null) {
            return;
        }
        try {
            this.c.k(p(jSONArray));
        } catch (AbtException e) {
            Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e);
        } catch (JSONException e2) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e2);
        }
    }
}
