package o;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import o.o71;
import o.vn7;
/* loaded from: classes2.dex */
public class p61 {
    public static final FilenameFilter s = new FilenameFilter() { // from class: o.o61
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            boolean L;
            L = p61.L(file, str);
            return L;
        }
    };
    public final Context a;
    public final lc1 b;
    public final s61 c;
    public final zg8 d;
    public final n61 e;
    public final hi3 f;
    public final zh2 g;
    public final tn h;
    public final ma4 i;
    public final t61 j;
    public final rg k;
    public final f57 l;
    public o71 m;
    public x57 n = null;

    /* renamed from: o  reason: collision with root package name */
    public final TaskCompletionSource f629o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();
    public final AtomicBoolean r = new AtomicBoolean(false);

    /* loaded from: classes2.dex */
    public class a implements o71.a {
        public a() {
        }

        @Override // o.o71.a
        public void a(x57 x57Var, Thread thread, Throwable th) {
            p61.this.I(x57Var, thread, th);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Callable {
        public final /* synthetic */ long a;
        public final /* synthetic */ Throwable b;
        public final /* synthetic */ Thread c;
        public final /* synthetic */ x57 d;
        public final /* synthetic */ boolean e;

        /* loaded from: classes2.dex */
        public class a implements SuccessContinuation {
            public final /* synthetic */ Executor a;
            public final /* synthetic */ String b;

            public a(Executor executor, String str) {
                this.a = executor;
                this.b = str;
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            /* renamed from: a */
            public Task then(o57 o57Var) {
                String str = null;
                if (o57Var != null) {
                    Task O = p61.this.O();
                    f57 f57Var = p61.this.l;
                    Executor executor = this.a;
                    if (b.this.e) {
                        str = this.b;
                    }
                    return Tasks.whenAll(O, f57Var.w(executor, str));
                }
                jb4.f().k("Received null app settings, cannot send reports at crash time.");
                return Tasks.forResult(null);
            }
        }

        public b(long j, Throwable th, Thread thread, x57 x57Var, boolean z) {
            this.a = j;
            this.b = th;
            this.c = thread;
            this.d = x57Var;
            this.e = z;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Task call() {
            long H = p61.H(this.a);
            String E = p61.this.E();
            if (E == null) {
                jb4.f().d("Tried to write a fatal exception while no session was open.");
                return Tasks.forResult(null);
            }
            p61.this.c.a();
            p61.this.l.r(this.b, this.c, E, H);
            p61.this.y(this.a);
            p61.this.v(this.d);
            p61.this.x(new df0(p61.this.f).toString());
            if (!p61.this.b.d()) {
                return Tasks.forResult(null);
            }
            Executor c = p61.this.e.c();
            return this.d.a().onSuccessTask(c, new a(c, E));
        }
    }

    /* loaded from: classes2.dex */
    public class c implements SuccessContinuation {
        public c() {
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* renamed from: a */
        public Task then(Void r1) {
            return Tasks.forResult(Boolean.TRUE);
        }
    }

    /* loaded from: classes2.dex */
    public class d implements SuccessContinuation {
        public final /* synthetic */ Task a;

        /* loaded from: classes2.dex */
        public class a implements Callable {
            public final /* synthetic */ Boolean a;

            /* renamed from: o.p61$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public class C0548a implements SuccessContinuation {
                public final /* synthetic */ Executor a;

                public C0548a(Executor executor) {
                    this.a = executor;
                }

                @Override // com.google.android.gms.tasks.SuccessContinuation
                /* renamed from: a */
                public Task then(o57 o57Var) {
                    if (o57Var != null) {
                        p61.this.O();
                        p61.this.l.v(this.a);
                        p61.this.q.trySetResult(null);
                        return Tasks.forResult(null);
                    }
                    jb4.f().k("Received null app settings at app startup. Cannot send cached reports");
                    return Tasks.forResult(null);
                }
            }

            public a(Boolean bool) {
                this.a = bool;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Task call() {
                if (!this.a.booleanValue()) {
                    jb4.f().i("Deleting cached crash reports...");
                    p61.s(p61.this.M());
                    p61.this.l.u();
                    p61.this.q.trySetResult(null);
                    return Tasks.forResult(null);
                }
                jb4.f().b("Sending cached crash reports...");
                p61.this.b.c(this.a.booleanValue());
                Executor c = p61.this.e.c();
                return d.this.a.onSuccessTask(c, new C0548a(c));
            }
        }

        public d(Task task) {
            this.a = task;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* renamed from: a */
        public Task then(Boolean bool) {
            return p61.this.e.i(new a(bool));
        }
    }

    /* loaded from: classes2.dex */
    public class e implements Callable {
        public final /* synthetic */ long a;
        public final /* synthetic */ String b;

        public e(long j, String str) {
            this.a = j;
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            if (!p61.this.K()) {
                p61.this.i.g(this.a, this.b);
                return null;
            }
            return null;
        }
    }

    /* loaded from: classes2.dex */
    public class f implements Runnable {
        public final /* synthetic */ long a;
        public final /* synthetic */ Throwable b;
        public final /* synthetic */ Thread c;

        public f(long j, Throwable th, Thread thread) {
            this.a = j;
            this.b = th;
            this.c = thread;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!p61.this.K()) {
                long H = p61.H(this.a);
                String E = p61.this.E();
                if (E == null) {
                    jb4.f().k("Tried to write a non-fatal exception while no session was open.");
                } else {
                    p61.this.l.s(this.b, this.c, E, H);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g implements Callable {
        public final /* synthetic */ String a;

        public g(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            p61.this.x(this.a);
            return null;
        }
    }

    /* loaded from: classes2.dex */
    public class h implements Callable {
        public final /* synthetic */ long a;

        public h(long j) {
            this.a = j;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong(CampaignEx.JSON_KEY_TIMESTAMP, this.a);
            p61.this.k.a("_ae", bundle);
            return null;
        }
    }

    public p61(Context context, n61 n61Var, hi3 hi3Var, lc1 lc1Var, zh2 zh2Var, s61 s61Var, tn tnVar, zg8 zg8Var, ma4 ma4Var, f57 f57Var, t61 t61Var, rg rgVar) {
        this.a = context;
        this.e = n61Var;
        this.f = hi3Var;
        this.b = lc1Var;
        this.g = zh2Var;
        this.c = s61Var;
        this.h = tnVar;
        this.d = zg8Var;
        this.i = ma4Var;
        this.j = t61Var;
        this.k = rgVar;
        this.l = f57Var;
    }

    public static boolean C() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static long F() {
        return H(System.currentTimeMillis());
    }

    public static List G(l15 l15Var, String str, zh2 zh2Var, byte[] bArr) {
        File n = zh2Var.n(str, "user-data");
        File n2 = zh2Var.n(str, "keys");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new af0("logs_file", "logs", bArr));
        arrayList.add(new ch2("crash_meta_file", TtmlNode.TAG_METADATA, l15Var.c()));
        arrayList.add(new ch2("session_meta_file", "session", l15Var.f()));
        arrayList.add(new ch2("app_meta_file", MBridgeConstans.DYNAMIC_VIEW_WX_APP, l15Var.d()));
        arrayList.add(new ch2("device_meta_file", "device", l15Var.a()));
        arrayList.add(new ch2("os_meta_file", "os", l15Var.e()));
        arrayList.add(new ch2("minidump_file", "minidump", l15Var.b()));
        arrayList.add(new ch2("user_meta_file", "user", n));
        arrayList.add(new ch2("keys_file", "keys", n2));
        return arrayList;
    }

    public static long H(long j) {
        return j / 1000;
    }

    public static /* synthetic */ boolean L(File file, String str) {
        return str.startsWith(".ae");
    }

    public static vn7.a p(hi3 hi3Var, tn tnVar) {
        return vn7.a.b(hi3Var.f(), tnVar.e, tnVar.f, hi3Var.a(), DeliveryMechanism.determineFrom(tnVar.c).getId(), tnVar.g);
    }

    public static vn7.b q(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return vn7.b.c(CommonUtils.l(), Build.MODEL, Runtime.getRuntime().availableProcessors(), CommonUtils.s(), statFs.getBlockCount() * statFs.getBlockSize(), CommonUtils.y(context), CommonUtils.m(context), Build.MANUFACTURER, Build.PRODUCT);
    }

    public static vn7.c r(Context context) {
        return vn7.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, CommonUtils.z(context));
    }

    public static void s(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((File) it2.next()).delete();
        }
    }

    public final void A(String str) {
        jb4 f2 = jb4.f();
        f2.i("Finalizing native report for session " + str);
        l15 a2 = this.j.a(str);
        File b2 = a2.b();
        if (b2 != null && b2.exists()) {
            long lastModified = b2.lastModified();
            ma4 ma4Var = new ma4(this.g, str);
            File h2 = this.g.h(str);
            if (!h2.isDirectory()) {
                jb4.f().k("Couldn't create directory to store native session files, aborting.");
                return;
            }
            y(lastModified);
            List G = G(a2, str, this.g, ma4Var.b());
            k15.b(h2, G);
            jb4.f().b("CrashlyticsController#finalizePreviousNativeSession");
            this.l.h(str, G);
            ma4Var.a();
            return;
        }
        jb4 f3 = jb4.f();
        f3.k("No minidump data found for session " + str);
    }

    public boolean B(x57 x57Var) {
        this.e.b();
        if (K()) {
            jb4.f().k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        jb4.f().i("Finalizing previously open sessions.");
        try {
            w(true, x57Var);
            jb4.f().i("Closed all previously open sessions.");
            return true;
        } catch (Exception e2) {
            jb4.f().e("Unable to finalize previously open sessions.", e2);
            return false;
        }
    }

    public final Context D() {
        return this.a;
    }

    public final String E() {
        SortedSet n = this.l.n();
        if (!n.isEmpty()) {
            return (String) n.first();
        }
        return null;
    }

    public void I(x57 x57Var, Thread thread, Throwable th) {
        J(x57Var, thread, th, false);
    }

    public synchronized void J(x57 x57Var, Thread thread, Throwable th, boolean z) {
        jb4 f2 = jb4.f();
        f2.b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
        try {
            yi8.d(this.e.i(new b(System.currentTimeMillis(), th, thread, x57Var, z)));
        } catch (TimeoutException unused) {
            jb4.f().d("Cannot send reports. Timed out while fetching settings.");
        } catch (Exception e2) {
            jb4.f().e("Error handling uncaught exception", e2);
        }
    }

    public boolean K() {
        o71 o71Var = this.m;
        if (o71Var != null && o71Var.a()) {
            return true;
        }
        return false;
    }

    public List M() {
        return this.g.e(s);
    }

    public final Task N(long j) {
        if (C()) {
            jb4.f().k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return Tasks.forResult(null);
        }
        jb4.f().b("Logging app exception event to Firebase Analytics");
        return Tasks.call(new ScheduledThreadPoolExecutor(1), new h(j));
    }

    public final Task O() {
        ArrayList arrayList = new ArrayList();
        for (File file : M()) {
            try {
                arrayList.add(N(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                jb4 f2 = jb4.f();
                f2.k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    public void P(String str) {
        this.e.h(new g(str));
    }

    public Task Q() {
        this.p.trySetResult(Boolean.TRUE);
        return this.q.getTask();
    }

    public void R(String str, String str2) {
        try {
            this.d.l(str, str2);
        } catch (IllegalArgumentException e2) {
            Context context = this.a;
            if (context != null && CommonUtils.w(context)) {
                throw e2;
            }
            jb4.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    public void S(Map map) {
        this.d.m(map);
    }

    public void T(String str) {
        this.d.n(str);
    }

    public Task U(Task task) {
        if (!this.l.l()) {
            jb4.f().i("No crash reports are available to be sent.");
            this.f629o.trySetResult(Boolean.FALSE);
            return Tasks.forResult(null);
        }
        jb4.f().i("Crash reports are available to be sent.");
        return V().onSuccessTask(new d(task));
    }

    public final Task V() {
        if (this.b.d()) {
            jb4.f().b("Automatic data collection is enabled. Allowing upload.");
            this.f629o.trySetResult(Boolean.FALSE);
            return Tasks.forResult(Boolean.TRUE);
        }
        jb4.f().b("Automatic data collection is disabled.");
        jb4.f().i("Notifying that unsent reports are available.");
        this.f629o.trySetResult(Boolean.TRUE);
        Task onSuccessTask = this.b.i().onSuccessTask(new c());
        jb4.f().b("Waiting for send/deleteUnsentReports to be called.");
        return yi8.i(onSuccessTask, this.p.getTask());
    }

    public final void W(String str) {
        List historicalProcessExitReasons;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons.size() != 0) {
                this.l.t(str, historicalProcessExitReasons, new ma4(this.g, str), zg8.i(str, this.g, this.e));
                return;
            }
            jb4 f2 = jb4.f();
            f2.i("No ApplicationExitInfo available. Session: " + str);
            return;
        }
        jb4 f3 = jb4.f();
        f3.i("ANR feature enabled, but device is API " + i);
    }

    public void X(Thread thread, Throwable th) {
        this.e.g(new f(System.currentTimeMillis(), th, thread));
    }

    public void Y(long j, String str) {
        this.e.h(new e(j, str));
    }

    public Task o() {
        if (!this.r.compareAndSet(false, true)) {
            jb4.f().k("checkForUnsentReports should only be called once per execution.");
            return Tasks.forResult(Boolean.FALSE);
        }
        return this.f629o.getTask();
    }

    public Task t() {
        this.p.trySetResult(Boolean.FALSE);
        return this.q.getTask();
    }

    public boolean u() {
        if (!this.c.c()) {
            String E = E();
            if (E != null && this.j.c(E)) {
                return true;
            }
            return false;
        }
        jb4.f().i("Found previous crash marker.");
        this.c.d();
        return true;
    }

    public void v(x57 x57Var) {
        w(false, x57Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(boolean z, x57 x57Var) {
        String str;
        ArrayList arrayList = new ArrayList(this.l.n());
        if (arrayList.size() <= z) {
            jb4.f().i("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z ? 1 : 0);
        if (x57Var.b().b.b) {
            W(str2);
        } else {
            jb4.f().i("ANR feature disabled.");
        }
        if (this.j.c(str2)) {
            A(str2);
        }
        if (z != 0) {
            str = (String) arrayList.get(0);
        } else {
            str = null;
        }
        this.l.i(F(), str);
    }

    public final void x(String str) {
        long F = F();
        jb4 f2 = jb4.f();
        f2.b("Opening a new session with ID " + str);
        this.j.d(str, String.format(Locale.US, "Crashlytics Android SDK/%s", r61.l()), F, vn7.b(p(this.f, this.h), r(D()), q(D())));
        this.i.e(str);
        this.l.o(str, F);
    }

    public final void y(long j) {
        try {
            zh2 zh2Var = this.g;
            if (!zh2Var.d(".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            jb4.f().l("Could not create app exception marker file.", e2);
        }
    }

    public void z(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, x57 x57Var) {
        this.n = x57Var;
        P(str);
        o71 o71Var = new o71(new a(), x57Var, uncaughtExceptionHandler, this.j);
        this.m = o71Var;
        Thread.setDefaultUncaughtExceptionHandler(o71Var);
    }
}
