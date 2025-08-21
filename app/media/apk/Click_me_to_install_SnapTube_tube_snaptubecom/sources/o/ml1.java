package o;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes2.dex */
public class ml1 {
    public static final oh c = oh.e();
    public static ml1 d;
    public volatile SharedPreferences a;
    public final ExecutorService b;

    public ml1(ExecutorService executorService) {
        this.b = executorService;
    }

    public static synchronized ml1 f() {
        ml1 ml1Var;
        synchronized (ml1.class) {
            try {
                if (d == null) {
                    d = new ml1(Executors.newSingleThreadExecutor());
                }
                ml1Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ml1Var;
    }

    public void b(String str) {
        if (str == null) {
            c.a("Key is null. Cannot clear nullable key");
        } else {
            this.a.edit().remove(str).apply();
        }
    }

    public gj5 c(String str) {
        if (str == null) {
            c.a("Key is null when getting boolean value on device cache.");
            return gj5.a();
        }
        if (this.a == null) {
            j(d());
            if (this.a == null) {
                return gj5.a();
            }
        }
        if (!this.a.contains(str)) {
            return gj5.a();
        }
        try {
            return gj5.e(Boolean.valueOf(this.a.getBoolean(str, false)));
        } catch (ClassCastException e) {
            c.b("Key %s from sharedPreferences has type other than long: %s", str, e.getMessage());
            return gj5.a();
        }
    }

    public final Context d() {
        try {
            rj2.k();
            return rj2.k().j();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public gj5 e(String str) {
        if (str == null) {
            c.a("Key is null when getting float value on device cache.");
            return gj5.a();
        }
        if (this.a == null) {
            j(d());
            if (this.a == null) {
                return gj5.a();
            }
        }
        if (!this.a.contains(str)) {
            return gj5.a();
        }
        try {
            return gj5.e(Float.valueOf(this.a.getFloat(str, 0.0f)));
        } catch (ClassCastException e) {
            c.b("Key %s from sharedPreferences has type other than float: %s", str, e.getMessage());
            return gj5.a();
        }
    }

    public gj5 g(String str) {
        if (str == null) {
            c.a("Key is null when getting long value on device cache.");
            return gj5.a();
        }
        if (this.a == null) {
            j(d());
            if (this.a == null) {
                return gj5.a();
            }
        }
        if (!this.a.contains(str)) {
            return gj5.a();
        }
        try {
            return gj5.e(Long.valueOf(this.a.getLong(str, 0L)));
        } catch (ClassCastException e) {
            c.b("Key %s from sharedPreferences has type other than long: %s", str, e.getMessage());
            return gj5.a();
        }
    }

    public gj5 h(String str) {
        if (str == null) {
            c.a("Key is null when getting String value on device cache.");
            return gj5.a();
        }
        if (this.a == null) {
            j(d());
            if (this.a == null) {
                return gj5.a();
            }
        }
        if (!this.a.contains(str)) {
            return gj5.a();
        }
        try {
            return gj5.e(this.a.getString(str, ""));
        } catch (ClassCastException e) {
            c.b("Key %s from sharedPreferences has type other than String: %s", str, e.getMessage());
            return gj5.a();
        }
    }

    public final /* synthetic */ void i(Context context) {
        if (this.a == null && context != null) {
            this.a = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
        }
    }

    public synchronized void j(final Context context) {
        if (this.a == null && context != null) {
            this.b.execute(new Runnable() { // from class: o.ll1
                @Override // java.lang.Runnable
                public final void run() {
                    ml1.this.i(context);
                }
            });
        }
    }

    public boolean k(String str, float f) {
        if (str == null) {
            c.a("Key is null when setting float value on device cache.");
            return false;
        }
        if (this.a == null) {
            j(d());
            if (this.a == null) {
                return false;
            }
        }
        this.a.edit().putFloat(str, f).apply();
        return true;
    }

    public boolean l(String str, long j) {
        if (str == null) {
            c.a("Key is null when setting long value on device cache.");
            return false;
        }
        if (this.a == null) {
            j(d());
            if (this.a == null) {
                return false;
            }
        }
        this.a.edit().putLong(str, j).apply();
        return true;
    }

    public boolean m(String str, String str2) {
        if (str == null) {
            c.a("Key is null when setting String value on device cache.");
            return false;
        }
        if (this.a == null) {
            j(d());
            if (this.a == null) {
                return false;
            }
        }
        if (str2 == null) {
            this.a.edit().remove(str).apply();
            return true;
        }
        this.a.edit().putString(str, str2).apply();
        return true;
    }

    public boolean n(String str, boolean z) {
        if (str == null) {
            c.a("Key is null when setting boolean value on device cache.");
            return false;
        }
        if (this.a == null) {
            j(d());
            if (this.a == null) {
                return false;
            }
        }
        this.a.edit().putBoolean(str, z).apply();
        return true;
    }
}
