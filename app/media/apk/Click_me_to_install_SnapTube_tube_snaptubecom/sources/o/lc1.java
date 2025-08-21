package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.concurrent.Executor;
/* loaded from: classes2.dex */
public class lc1 {
    public final SharedPreferences a;
    public final rj2 b;
    public final Object c;
    public TaskCompletionSource d;
    public boolean e;
    public boolean f;
    public Boolean g;
    public final TaskCompletionSource h;

    public lc1(rj2 rj2Var) {
        Object obj = new Object();
        this.c = obj;
        this.d = new TaskCompletionSource();
        this.e = false;
        this.f = false;
        this.h = new TaskCompletionSource();
        Context j = rj2Var.j();
        this.b = rj2Var;
        this.a = CommonUtils.r(j);
        Boolean b = b();
        this.g = b == null ? a(j) : b;
        synchronized (obj) {
            try {
                if (d()) {
                    this.d.trySetResult(null);
                    this.e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Boolean f(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            jb4.f().e("Could not read data collection permission from manifest", e);
            return null;
        }
    }

    public static void h(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (bool != null) {
            edit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            edit.remove("firebase_crashlytics_collection_enabled");
        }
        edit.apply();
    }

    public final Boolean a(Context context) {
        Boolean f = f(context);
        if (f == null) {
            this.f = false;
            return null;
        }
        this.f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(f));
    }

    public final Boolean b() {
        if (this.a.contains("firebase_crashlytics_collection_enabled")) {
            this.f = false;
            return Boolean.valueOf(this.a.getBoolean("firebase_crashlytics_collection_enabled", true));
        }
        return null;
    }

    public void c(boolean z) {
        if (z) {
            this.h.trySetResult(null);
            return;
        }
        throw new IllegalStateException("An invalid data collection token was used.");
    }

    public synchronized boolean d() {
        boolean s;
        try {
            Boolean bool = this.g;
            if (bool != null) {
                s = bool.booleanValue();
            } else {
                s = this.b.s();
            }
            e(s);
        } catch (Throwable th) {
            throw th;
        }
        return s;
    }

    public final void e(boolean z) {
        String str;
        String str2;
        if (z) {
            str = "ENABLED";
        } else {
            str = "DISABLED";
        }
        if (this.g == null) {
            str2 = "global Firebase setting";
        } else if (this.f) {
            str2 = "firebase_crashlytics_collection_enabled manifest flag";
        } else {
            str2 = "API";
        }
        jb4.f().b(String.format("Crashlytics automatic data collection %s by %s.", str, str2));
    }

    public synchronized void g(Boolean bool) {
        Boolean a;
        if (bool != null) {
            try {
                this.f = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            a = bool;
        } else {
            a = a(this.b.j());
        }
        this.g = a;
        h(this.a, bool);
        synchronized (this.c) {
            if (d()) {
                if (!this.e) {
                    this.d.trySetResult(null);
                    this.e = true;
                }
            } else if (this.e) {
                this.d = new TaskCompletionSource();
                this.e = false;
            }
        }
    }

    public Task i() {
        Task task;
        synchronized (this.c) {
            task = this.d.getTask();
        }
        return task;
    }

    public Task j(Executor executor) {
        return yi8.j(executor, this.h.getTask(), i());
    }
}
