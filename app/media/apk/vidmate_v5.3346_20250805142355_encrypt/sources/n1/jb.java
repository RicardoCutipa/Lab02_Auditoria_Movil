package n1;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.video.fun.app.R;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
/* loaded from: classes.dex */
public final class jb {

    /* renamed from: f  reason: collision with root package name */
    public static volatile jb f2895f = null;

    /* renamed from: g  reason: collision with root package name */
    public static Boolean f2896g = null;

    /* renamed from: h  reason: collision with root package name */
    public static Boolean f2897h = null;

    /* renamed from: i  reason: collision with root package name */
    public static boolean f2898i = false;

    /* renamed from: j  reason: collision with root package name */
    public static Boolean f2899j;

    /* renamed from: a  reason: collision with root package name */
    public final ThreadPoolExecutor f2900a = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: b  reason: collision with root package name */
    public List<Pair<p1.b5, c>> f2901b;

    /* renamed from: c  reason: collision with root package name */
    public int f2902c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2903d;
    public p7 e;

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
    /* loaded from: classes.dex */
    public abstract class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final long f2904a;

        /* renamed from: b  reason: collision with root package name */
        public final long f2905b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f2906c;

        public a(boolean z5) {
            jb.this.getClass();
            this.f2904a = System.currentTimeMillis();
            this.f2905b = SystemClock.elapsedRealtime();
            this.f2906c = z5;
        }

        public abstract void a();

        public void b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (jb.this.f2903d) {
                b();
                return;
            }
            try {
                a();
            } catch (Exception e) {
                jb.this.b(e, false, this.f2906c);
                b();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
    /* loaded from: classes.dex */
    public class b implements Application.ActivityLifecycleCallbacks {
        public b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            jb.this.c(new u(this, activity, bundle));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            jb.this.c(new z(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            jb.this.c(new v(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            jb.this.c(new w(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            q8 q8Var = new q8();
            jb.this.c(new x(this, activity, q8Var));
            Bundle H = q8Var.H(50L);
            if (H != null) {
                bundle.putAll(H);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            jb.this.c(new t(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            jb.this.c(new y(this, activity));
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.4.0 */
    /* loaded from: classes.dex */
    public static class c extends db {

        /* renamed from: a  reason: collision with root package name */
        public final p1.b5 f2909a;

        public c(p1.b5 b5Var) {
            this.f2909a = b5Var;
        }

        @Override // n1.ab
        public final int a() {
            return System.identityHashCode(this.f2909a);
        }

        @Override // n1.ab
        public final void s(long j6, Bundle bundle, String str, String str2) {
            this.f2909a.a(j6, bundle, str, str2);
        }
    }

    public jb(Context context, Bundle bundle) {
        try {
            a1.n.g(context);
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("google_app_id", "string", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
            if (identifier != 0) {
                resources.getString(identifier);
            }
        } catch (IllegalStateException unused) {
        }
        c(new ib(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w("FA", "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new b());
        }
    }

    public static jb a(Context context, Bundle bundle) {
        a1.n.g(context);
        if (f2895f == null) {
            synchronized (jb.class) {
                if (f2895f == null) {
                    f2895f = new jb(context, bundle);
                }
            }
        }
        return f2895f;
    }

    public static boolean d(Context context) {
        e(context);
        synchronized (jb.class) {
            if (!f2898i) {
                try {
                    String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, "measurement.dynamite.enabled", "");
                    if ("true".equals(str)) {
                        f2899j = Boolean.TRUE;
                    } else if ("false".equals(str)) {
                        f2899j = Boolean.FALSE;
                    } else {
                        f2899j = null;
                    }
                    f2898i = true;
                } catch (Exception unused) {
                    f2899j = null;
                    f2898i = true;
                }
            }
        }
        Boolean bool = f2899j;
        if (bool == null) {
            bool = f2896g;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0031 A[Catch: all -> 0x006c, Exception -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x006e, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x000d, B:12:0x0013, B:14:0x0023, B:17:0x0028, B:22:0x0031, B:25:0x003b), top: B:34:0x0003, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003b A[Catch: all -> 0x006c, Exception -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x006e, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x000d, B:12:0x0013, B:14:0x0023, B:17:0x0028, B:22:0x0031, B:25:0x003b), top: B:34:0x0003, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(android.content.Context r6) {
        /*
            java.lang.Class<n1.jb> r0 = n1.jb.class
            monitor-enter(r0)
            java.lang.Boolean r1 = n1.jb.f2896g     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            if (r1 == 0) goto Ld
            java.lang.Boolean r1 = n1.jb.f2897h     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            if (r1 == 0) goto Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6c
            return
        Ld:
            java.lang.String r1 = "app_measurement_internal_disable_startup_flags"
            a1.n.d(r1)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r2 = 0
            g1.b r3 = g1.c.a(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2d java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.String r4 = r6.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2d java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r5 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r3 = r3.a(r4, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2d java.lang.Throwable -> L6c java.lang.Exception -> L6e
            if (r3 == 0) goto L2e
            android.os.Bundle r3 = r3.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2d java.lang.Throwable -> L6c java.lang.Exception -> L6e
            if (r3 != 0) goto L28
            goto L2e
        L28:
            boolean r1 = r3.getBoolean(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2d java.lang.Throwable -> L6c java.lang.Exception -> L6e
            goto L2f
        L2d:
        L2e:
            r1 = 0
        L2f:
            if (r1 == 0) goto L3b
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            n1.jb.f2896g = r6     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            n1.jb.f2897h = r6     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6c
            return
        L3b:
            java.lang.String r1 = "com.google.android.gms.measurement.prefs"
            android.content.SharedPreferences r6 = r6.getSharedPreferences(r1, r2)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.String r1 = "use_dynamite_api"
            r3 = 1
            boolean r1 = r6.getBoolean(r1, r3)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            n1.jb.f2896g = r1     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.String r1 = "allow_remote_dynamite"
            boolean r1 = r6.getBoolean(r1, r2)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            n1.jb.f2897h = r1     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            android.content.SharedPreferences$Editor r6 = r6.edit()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.String r1 = "use_dynamite_api"
            r6.remove(r1)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            java.lang.String r1 = "allow_remote_dynamite"
            r6.remove(r1)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r6.apply()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            goto L76
        L6c:
            r6 = move-exception
            goto L78
        L6e:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L6c
            n1.jb.f2896g = r6     // Catch: java.lang.Throwable -> L6c
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L6c
            n1.jb.f2897h = r6     // Catch: java.lang.Throwable -> L6c
        L76:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6c
            return
        L78:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6c
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.jb.e(android.content.Context):void");
    }

    public final void b(Exception exc, boolean z5, boolean z6) {
        this.f2903d |= z5;
        if (z5) {
            Log.w("FA", "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z6) {
            c(new l(this, exc));
        }
        Log.w("FA", "Error with data collection. Data lost.", exc);
    }

    public final void c(a aVar) {
        this.f2900a.execute(aVar);
    }
}
