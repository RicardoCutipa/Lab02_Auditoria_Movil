package o;

import android.util.Log;
import com.google.android.gms.common.util.BiConsumer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;
/* loaded from: classes2.dex */
public class e11 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final Pattern f = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
    public static final Pattern g = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    public final Set a = new HashSet();
    public final Executor b;
    public final x01 c;
    public final x01 d;

    public e11(Executor executor, x01 x01Var, x01 x01Var2) {
        this.b = executor;
        this.c = x01Var;
        this.d = x01Var2;
    }

    public static com.google.firebase.remoteconfig.internal.a e(x01 x01Var) {
        return x01Var.f();
    }

    public static Set f(x01 x01Var) {
        HashSet hashSet = new HashSet();
        com.google.firebase.remoteconfig.internal.a e2 = e(x01Var);
        if (e2 == null) {
            return hashSet;
        }
        Iterator<String> keys = e2.d().keys();
        while (keys.hasNext()) {
            hashSet.add(keys.next());
        }
        return hashSet;
    }

    public static String g(x01 x01Var, String str) {
        com.google.firebase.remoteconfig.internal.a e2 = e(x01Var);
        if (e2 == null) {
            return null;
        }
        try {
            return e2.d().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static void j(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    public void b(BiConsumer biConsumer) {
        synchronized (this.a) {
            this.a.add(biConsumer);
        }
    }

    public final void c(final String str, final com.google.firebase.remoteconfig.internal.a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (this.a) {
            try {
                for (final BiConsumer biConsumer : this.a) {
                    this.b.execute(new Runnable() { // from class: o.d11
                        @Override // java.lang.Runnable
                        public final void run() {
                            BiConsumer.this.accept(str, aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Map d() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(f(this.c));
        hashSet.addAll(f(this.d));
        HashMap hashMap = new HashMap();
        for (String str : hashSet) {
            hashMap.put(str, h(str));
        }
        return hashMap;
    }

    public cm2 h(String str) {
        String g2 = g(this.c, str);
        if (g2 != null) {
            c(str, e(this.c));
            return new dm2(g2, 2);
        }
        String g3 = g(this.d, str);
        if (g3 != null) {
            return new dm2(g3, 1);
        }
        j(str, "FirebaseRemoteConfigValue");
        return new dm2("", 0);
    }
}
