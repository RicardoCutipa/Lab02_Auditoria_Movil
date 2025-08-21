package o;

import android.content.Context;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes2.dex */
public class yf6 {
    public static final Clock j = DefaultClock.getInstance();
    public static final Random k = new Random();
    public final Map a;
    public final Context b;
    public final ExecutorService c;
    public final rj2 d;
    public final lk2 e;
    public final FirebaseABTesting f;
    public final b76 g;
    public final String h;
    public Map i;

    public yf6(Context context, rj2 rj2Var, lk2 lk2Var, FirebaseABTesting firebaseABTesting, b76 b76Var) {
        this(context, Executors.newCachedThreadPool(), rj2Var, lk2Var, firebaseABTesting, b76Var, true);
    }

    public static com.google.firebase.remoteconfig.internal.b i(Context context, String str, String str2) {
        return new com.google.firebase.remoteconfig.internal.b(context.getSharedPreferences(String.format("%s_%s_%s_%s", FirebaseABTesting.OriginService.REMOTE_CONFIG, str, str2, "settings"), 0));
    }

    public static so5 j(rj2 rj2Var, String str, b76 b76Var) {
        if (l(rj2Var) && str.equals("firebase")) {
            return new so5(b76Var);
        }
        return null;
    }

    public static boolean k(rj2 rj2Var, String str) {
        if (str.equals("firebase") && l(rj2Var)) {
            return true;
        }
        return false;
    }

    public static boolean l(rj2 rj2Var) {
        return rj2Var.l().equals("[DEFAULT]");
    }

    public static /* synthetic */ lg m() {
        return null;
    }

    public synchronized zl2 b(String str) {
        x01 d;
        x01 d2;
        x01 d3;
        com.google.firebase.remoteconfig.internal.b i;
        e11 h;
        try {
            d = d(str, "fetch");
            d2 = d(str, "activate");
            d3 = d(str, "defaults");
            i = i(this.b, this.h, str);
            h = h(d2, d3);
            final so5 j2 = j(this.d, str, this.g);
            if (j2 != null) {
                h.b(new BiConsumer() { // from class: o.vf6
                    @Override // com.google.android.gms.common.util.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        so5.this.a((String) obj, (com.google.firebase.remoteconfig.internal.a) obj2);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return c(this.d, str, this.e, this.f, this.c, d, d2, d3, f(str, d, i), h, i);
    }

    public synchronized zl2 c(rj2 rj2Var, String str, lk2 lk2Var, FirebaseABTesting firebaseABTesting, Executor executor, x01 x01Var, x01 x01Var2, x01 x01Var3, ConfigFetchHandler configFetchHandler, e11 e11Var, com.google.firebase.remoteconfig.internal.b bVar) {
        FirebaseABTesting firebaseABTesting2;
        try {
            if (!this.a.containsKey(str)) {
                Context context = this.b;
                if (k(rj2Var, str)) {
                    firebaseABTesting2 = firebaseABTesting;
                } else {
                    firebaseABTesting2 = null;
                }
                zl2 zl2Var = new zl2(context, rj2Var, lk2Var, firebaseABTesting2, executor, x01Var, x01Var2, x01Var3, configFetchHandler, e11Var, bVar);
                zl2Var.o();
                this.a.put(str, zl2Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (zl2) this.a.get(str);
    }

    public final x01 d(String str, String str2) {
        return x01.h(Executors.newCachedThreadPool(), j11.c(this.b, String.format("%s_%s_%s_%s.json", FirebaseABTesting.OriginService.REMOTE_CONFIG, this.h, str, str2)));
    }

    public zl2 e() {
        return b("firebase");
    }

    public synchronized ConfigFetchHandler f(String str, x01 x01Var, com.google.firebase.remoteconfig.internal.b bVar) {
        lk2 lk2Var;
        b76 b76Var;
        try {
            lk2Var = this.e;
            if (l(this.d)) {
                b76Var = this.g;
            } else {
                b76Var = new b76() { // from class: o.xf6
                    @Override // o.b76
                    public final Object get() {
                        lg m;
                        m = yf6.m();
                        return m;
                    }
                };
            }
        } catch (Throwable th) {
            throw th;
        }
        return new ConfigFetchHandler(lk2Var, b76Var, this.c, j, k, x01Var, g(this.d.m().b(), str, bVar), bVar, this.i);
    }

    public ConfigFetchHttpClient g(String str, String str2, com.google.firebase.remoteconfig.internal.b bVar) {
        return new ConfigFetchHttpClient(this.b, this.d.m().c(), str, str2, bVar.b(), bVar.b());
    }

    public final e11 h(x01 x01Var, x01 x01Var2) {
        return new e11(this.c, x01Var, x01Var2);
    }

    public yf6(Context context, ExecutorService executorService, rj2 rj2Var, lk2 lk2Var, FirebaseABTesting firebaseABTesting, b76 b76Var, boolean z) {
        this.a = new HashMap();
        this.i = new HashMap();
        this.b = context;
        this.c = executorService;
        this.d = rj2Var;
        this.e = lk2Var;
        this.f = firebaseABTesting;
        this.g = b76Var;
        this.h = rj2Var.m().c();
        if (z) {
            Tasks.call(executorService, new Callable() { // from class: o.wf6
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return yf6.this.e();
                }
            });
        }
    }
}
