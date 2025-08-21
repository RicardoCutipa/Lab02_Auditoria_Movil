package com.nemo.vidmate;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import c3.a;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.nemo.vidmate.host.WelcomeActivity;
import com.nemo.vidmate.update.a;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import com.tencent.shadow.core.common.StatItem;
import com.tencent.shadow.core.host.HostBridgeHub;
import com.tencent.shadow.core.runtime.MixResources;
import com.tencent.shadow.core.runtime.ShadowApplication;
import com.tencent.shadow.dynamic.host.PluginManager;
import com.tencent.shadow.dynamic.host.PluginManagerImpl;
import com.tencent.shadow.dynamic.impl.ManagerFactoryImpl;
import com.tencent.shadow.dynamic.impl.MyPluginManager;
import e3.a;
import f3.e;
import f4.j;
import g3.c;
import java.io.File;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import me.weishu.reflection.Reflection;
import n1.q2;
import p1.v4;
import s1.k;
import t2.f;
import t2.h;
import x.l;
import y2.d;
import y4.f;
/* loaded from: classes.dex */
public class MyApplication extends Application {

    /* renamed from: g  reason: collision with root package name */
    public static MyApplication f1031g = null;

    /* renamed from: h  reason: collision with root package name */
    public static String f1032h = null;

    /* renamed from: i  reason: collision with root package name */
    public static int f1033i = -1;

    /* renamed from: j  reason: collision with root package name */
    public static long f1034j = 0;

    /* renamed from: k  reason: collision with root package name */
    public static boolean f1035k = true;

    /* renamed from: l  reason: collision with root package name */
    public static WeakReference<Activity> f1036l = null;

    /* renamed from: m  reason: collision with root package name */
    public static PluginManagerImpl f1037m = null;

    /* renamed from: n  reason: collision with root package name */
    public static boolean f1038n = false;

    /* renamed from: a  reason: collision with root package name */
    public MixResources f1039a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1040b = false;

    /* renamed from: c  reason: collision with root package name */
    public c3.a f1041c = new c3.a();

    /* renamed from: d  reason: collision with root package name */
    public boolean f1042d = false;
    public boolean e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1043f = false;

    /* loaded from: classes.dex */
    public class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            MyApplication.f1036l = new WeakReference<>(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }
    }

    /* loaded from: classes.dex */
    public class b extends a2.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Thread.UncaughtExceptionHandler f1044a;

        public b(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f1044a = uncaughtExceptionHandler;
        }

        @Override // a2.a
        public final void j() {
        }

        @Override // a2.a
        public final void k() {
        }

        @Override // a2.a
        public final void n(Throwable th) {
            Thread thread = Looper.getMainLooper().getThread();
            Activity activity = MyApplication.f1036l.get();
            boolean z5 = true;
            if (activity != null && Build.VERSION.SDK_INT >= 24 && activity.isInMultiWindowMode()) {
                c a6 = c.a();
                a6.c("BlackScreenInMutliScreen", "processName", MyApplication.f1032h, "throwable", th);
                a6.d();
                activity.finish();
            } else {
                z5 = false;
            }
            if (!z5) {
                this.f1044a.uncaughtException(thread, new RuntimeException("black screen", th));
            }
        }

        @Override // a2.a
        public final void o(Thread thread, Throwable th) {
            boolean booleanValue;
            boolean z5;
            String throwableToString = StatItem.throwableToString(th);
            if (throwableToString == null) {
                booleanValue = false;
            } else {
                booleanValue = ((Boolean) new f4.c(new j(new Object[]{"RemoteViews", "notification posted from", "MissingWebViewPackageException"}), new d(0, throwableToString)).g()).booleanValue();
            }
            if (booleanValue) {
                Log.w("shadow", "Ignore Exception", th);
                return;
            }
            c a6 = c.a();
            String throwableToString2 = StatItem.throwableToString(th);
            if (!throwableToString2.contains("BaseBundle.unparcel") && (!throwableToString2.contains("ClassNotFoundException") || (!throwableToString2.contains("plugin.runtime") && !throwableToString2.contains("newActivity")))) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                a6.c("ClassNotFound", "processName", MyApplication.f1032h, "throwable", th);
                a6.d();
                Log.w("shadow", "ClassNotFound with plugin.runtime, restart MainActivity to trigger plugin load");
                MyApplication myApplication = MyApplication.this;
                Intent intent = new Intent(myApplication, WelcomeActivity.class);
                intent.addFlags(268435456);
                myApplication.startActivity(intent);
                return;
            }
            if (!e3.d.f1203f) {
                int i6 = e3.d.f1205h.getInt("crashCount", 0);
                if (i6 > 3) {
                    e3.d.f1205h.edit().putInt("crashCount", 0).commit();
                    e3.d.e.delete();
                } else {
                    e3.d.f1205h.edit().putInt("crashCount", i6 + 1).commit();
                }
            } else {
                e3.d.f1205h.edit().remove("crashCount").commit();
            }
            int i7 = a.C0018a.f1194b;
            a6.c(Logger.STAT_EXCEPTION, "processName", MyApplication.f1032h, "throwable", th);
            a6.d();
            this.f1044a.uncaughtException(thread, th);
        }
    }

    public static PluginManager a() {
        if (f1037m == null) {
            f1037m = new ManagerFactoryImpl().buildManager(f1031g);
        }
        return f1037m;
    }

    public static void d(MyApplication myApplication, Intent intent) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                myApplication.startForegroundService(intent);
            } else {
                myApplication.startService(intent);
            }
        } catch (Exception unused) {
        }
    }

    public static String getProcessName() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            return (String) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        u1.a.f4477o = new l1.d(1);
        String processName = getProcessName();
        f1032h = processName;
        if (processName == null) {
            f1032h = "";
        }
        if (!f1032h.endsWith(":vidmate") && !f1032h.equals(getPackageName())) {
            if (f1032h.endsWith(":remote")) {
                f1033i = 1;
            } else if (f1032h.endsWith(":core")) {
                f1033i = 2;
            } else if (f1032h.endsWith(":SparkProcess")) {
                f1033i = 3;
            } else if (f1032h.endsWith("internel")) {
                f1033i = 4;
            }
        } else {
            f1033i = 0;
        }
        File file = e3.d.f1199a;
        File filesDir = getFilesDir();
        e3.d.f1199a = new File(filesDir, "sdnp.apk");
        e3.d.f1200b = new File(filesDir, "sdcf.json");
        e3.d.f1202d = new File(filesDir, "ncsdcf.json");
        new File(filesDir, "bucsdcf.json");
        e3.d.f1201c = new File(filesDir, "dlcsdcf.json");
        e3.d.e = new File(filesDir, "smpr");
        e3.d.f1204g = getSharedPreferences("shadowUpdate", 0);
        e3.d.f1205h = getSharedPreferences("shadow", 0);
        f1031g = this;
    }

    public final void b() {
        b bVar = new b(Thread.getDefaultUncaughtExceptionHandler());
        if (!s3.b.f4409c) {
            try {
                Reflection.a(this);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            s3.b.f4409c = true;
            s3.b.f4408b = bVar;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 28) {
                s3.b.f4407a = new q2(3);
            } else if (i6 >= 26) {
                s3.b.f4407a = new l1.d(5);
            } else if (i6 != 25 && i6 != 24) {
                if (i6 <= 23) {
                    s3.b.f4407a = new l1.d(4);
                }
            } else {
                s3.b.f4407a = new q2(2);
            }
            try {
                s3.b.b();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            Thread.setDefaultUncaughtExceptionHandler(new s3.a());
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f1040b = true;
            try {
                new WebView(this);
            } catch (Throwable th) {
                u1.a.f4477o.getClass();
                FirebaseCrashlytics.getInstance().recordException(th);
                z2.a.f4849a.f(th);
            }
            this.f1040b = false;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final PackageManager getPackageManager() {
        boolean z5;
        StackTraceElement[] stackTrace;
        if (this.e && this.f1042d && this.f1043f) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            StackTraceElement[] stackTrace2 = Thread.currentThread().getStackTrace();
            int min = Math.min(stackTrace2.length, 10);
            for (int i6 = 1; i6 < min; i6++) {
                String className = stackTrace2[i6].getClassName();
                if (className.contains("firebase.crashlytics") || className.contains("firebase.iid")) {
                    if (className.contains("Onboarding")) {
                        this.f1042d = true;
                    } else if (className.contains("AppData")) {
                        this.e = true;
                    } else if (className.contains("firebase.iid")) {
                        this.f1043f = true;
                    }
                    return new c3.c(super.getPackageManager(), null);
                }
            }
        }
        ShadowApplication shadowApplication = ShadowApplication.instance;
        if (shadowApplication == null) {
            if (this.f1040b) {
                this.f1041c.getClass();
                if (c3.a.a()) {
                    if (f1033i == 4) {
                        return new c3.d(super.getPackageManager());
                    }
                    return new c3.c(super.getPackageManager(), super.getPackageName());
                }
            }
            return super.getPackageManager();
        }
        int i7 = 0;
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if ("getPackageManager".equals(stackTraceElement.getMethodName()) && getClass().getName().equals(stackTraceElement.getClassName()) && (i7 = i7 + 1) > 1) {
                return super.getPackageManager();
            }
        }
        return shadowApplication.getPackageManager();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageName() {
        if (this.f1040b) {
            this.f1041c.getClass();
            if (c3.a.a()) {
                int i6 = f1033i;
                if (i6 == 0) {
                    c3.a aVar = this.f1041c;
                    if (aVar.f395b.isEmpty()) {
                        String string = getSharedPreferences("shadow", 0).getString("pkgName4WebView", "");
                        aVar.f395b = string;
                        if (string.isEmpty()) {
                            a.C0010a c0010a = c3.a.f393d;
                            aVar.f395b = c0010a.get(aVar.f394a.nextInt(c0010a.size()));
                        }
                    }
                    String str = aVar.f395b;
                    String str2 = c3.b.f397a;
                    f.f(str, "<set-?>");
                    c3.b.f397a = str;
                    return str;
                } else if (i6 == 4) {
                    c3.a aVar2 = this.f1041c;
                    if (aVar2.f396c.isEmpty()) {
                        aVar2.f396c = getSharedPreferences("shadow_internal", 0).getString("pkgName4InWebView", "");
                    }
                    String str3 = aVar2.f396c;
                    if (!TextUtils.isEmpty(str3)) {
                        String str4 = c3.b.f397a;
                        f.f(str3, "<set-?>");
                        c3.b.f397a = str3;
                        return str3;
                    }
                }
            }
        }
        ShadowApplication shadowApplication = ShadowApplication.instance;
        if (shadowApplication != null) {
            return shadowApplication.getPackageName();
        }
        return super.getPackageName();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources pluginResources;
        ShadowApplication shadowApplication = ShadowApplication.instance;
        if (f1033i == 0 && shadowApplication != null && this.f1039a == null && (pluginResources = shadowApplication.getPluginResources()) != null) {
            MixResources mixResources = new MixResources(pluginResources, super.getResources());
            this.f1039a = mixResources;
            return mixResources;
        }
        return super.getResources();
    }

    @Override // android.app.Application
    public final void onCreate() {
        y.j jVar;
        FirebaseMessaging firebaseMessaging;
        super.onCreate();
        LoggerFactory.setILoggerFactory(new e3.a());
        getSharedPreferences("shadow", 0);
        c a6 = c.a();
        if (a6.f1504a == null) {
            a6.f1504a = new c.a(this);
        }
        m4.a.f2517a = new l.d(1);
        HostBridgeHub.INSTANCE.setHostHandler(new c1.a());
        int i6 = f1033i;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            new com.nemo.vidmate.update.c(this);
                            u1.c.g(this);
                            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
                        } else {
                            u1.c.g(this);
                            FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
                            z2.a.f4849a.a(this, false);
                            b();
                            if (Build.VERSION.SDK_INT >= 28) {
                                WebView.setDataDirectorySuffix("internal");
                            }
                            c();
                            new com.nemo.vidmate.update.c(this);
                        }
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= 28) {
                        WebView.setDataDirectorySuffix("core");
                    }
                    new com.nemo.vidmate.update.c(this);
                    u1.c.g(this);
                    FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
                }
            } else {
                u1.c.g(this);
                FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
                z2.a.f4849a.a(this, false);
                b();
                if (Build.VERSION.SDK_INT >= 28) {
                    WebView.setDataDirectorySuffix("remote");
                }
                c();
                new com.nemo.vidmate.update.c(this);
            }
        } else {
            c.a().c(Logger.STAT_OPEN_APP, new Object[0]);
            try {
                synchronized (FirebaseMessaging.class) {
                    firebaseMessaging = FirebaseMessaging.getInstance(u1.c.c());
                }
                firebaseMessaging.a();
            } catch (Exception unused) {
            }
            e.f1317a = ((h) u1.c.c().b(h.class)).c();
            f.a aVar = new f.a();
            aVar.f4447a = 1800L;
            t2.f fVar = new t2.f(aVar);
            t2.a aVar2 = e.f1317a;
            k.c(aVar2.f4439b, new v4(1, aVar2, fVar));
            z2.a.f4849a.a(this, true);
            b();
            if (Build.VERSION.SDK_INT >= 28) {
                WebView.setDataDirectorySuffix("main");
            }
            c();
            new com.nemo.vidmate.update.b(this, (MyPluginManager) a());
            l.a aVar3 = new l.a(TimeUnit.MILLISECONDS);
            aVar3.f4630b.f1459j = x.b.f4593i;
            aVar3.f4631c.add("vidWorker");
            TimeUnit timeUnit = TimeUnit.SECONDS;
            aVar3.f4630b.f1456g = timeUnit.toMillis(60L);
            if (Long.MAX_VALUE - System.currentTimeMillis() > aVar3.f4630b.f1456g) {
                l a7 = aVar3.a();
                synchronized (y.j.f4713l) {
                    jVar = y.j.f4711j;
                    if (jVar == null) {
                        jVar = y.j.f4712k;
                    }
                }
                if (jVar != null) {
                    new y.f(jVar, "vidWorker", 2, Collections.singletonList(a7)).a();
                } else {
                    throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
                }
            } else {
                throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
            }
        }
        com.nemo.vidmate.update.a aVar4 = a.C0015a.f1061a;
        if (aVar4 != null) {
            aVar4.a();
        }
        String[] strArr = {"ap_host_ver", "47000"};
        FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
        for (int i7 = 0; i7 < 2; i7 += 2) {
            firebaseCrashlytics.setCustomKey(strArr[i7], strArr[i7 + 1]);
        }
        f1034j = System.currentTimeMillis();
        registerActivityLifecycleCallbacks(new a());
    }
}
