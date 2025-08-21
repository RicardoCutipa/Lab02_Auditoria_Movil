package o;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeoutException;
/* loaded from: classes2.dex */
public class cp5 implements Thread.UncaughtExceptionHandler {
    public static SimpleDateFormat c;
    public static final String[] d = {"Id.a", "ok.a", "nU.a", "IF.a", "Gw.a", "IS.a", "Gu.a"};
    public static final String[] e = {"miui.security.ISecurityManager$Stub$Proxy.saveIcon", "miui.content.res.IThemeService$Stub$Proxy.saveCustomizedIcon"};
    public final Thread.UncaughtExceptionHandler a = Thread.getDefaultUncaughtExceptionHandler();
    public final Context b;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public final /* synthetic */ Throwable a;

        public a(Throwable th) {
            this.a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) {
                try {
                    String externalContentDirectoryV30 = GlobalConfig.getExternalContentDirectoryV30(GlobalConfig.ContentDir.DIAGNOSIS);
                    PrintStream printStream = new PrintStream(externalContentDirectoryV30 + "last_crash_log.txt");
                    printStream.println(cp5.a().format(new Date()));
                    this.a.printStackTrace(printStream);
                    printStream.close();
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                } catch (Exception e2) {
                    e2.printStackTrace();
                } catch (OutOfMemoryError unused) {
                }
            }
        }
    }

    public cp5(Context context) {
        this.b = context;
    }

    public static /* bridge */ /* synthetic */ SimpleDateFormat a() {
        return b();
    }

    public static SimpleDateFormat b() {
        if (c == null) {
            c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        }
        return c;
    }

    public final boolean c() {
        int i = Build.VERSION.SDK_INT;
        if (i != 21 && i != 22) {
            return false;
        }
        return true;
    }

    public final boolean d(Thread thread, Throwable th) {
        if ("FinalizerWatchdogDaemon".equals(thread.getName()) && (th instanceof TimeoutException)) {
            return true;
        }
        return false;
    }

    public final boolean e(Throwable th) {
        if (th != null && th.getStackTrace().length > 0 && th.getMessage() != null && th.getMessage().contains("Results have already been set")) {
            String stackTraceElement = th.getStackTrace()[0].toString();
            if (TextUtils.isEmpty(stackTraceElement)) {
                return false;
            }
            if (th.getStackTrace().length > 1) {
                stackTraceElement = stackTraceElement + th.getStackTrace()[1].toString();
            }
            if (stackTraceElement.contains("com.google.android.gms")) {
                return true;
            }
            for (String str : Config.d0()) {
                if (stackTraceElement.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean f(Throwable th) {
        if ((th instanceof IllegalStateException) && th.getMessage() != null && th.getMessage().contains("Can't parcel a recycled bitmap") && th.getStackTrace() != null && th.getStackTrace().length >= 3) {
            String stackTraceElement = th.getStackTrace()[2].toString();
            for (String str : Config.R0()) {
                if (stackTraceElement.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean g(Throwable th) {
        if (Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).contains("motorola") && Build.VERSION.SDK_INT == 30 && th.getMessage() != null && th.getMessage().contains("TaskDisplayArea.getDisplayId")) {
            return true;
        }
        return false;
    }

    public final boolean h(Throwable th) {
        if (Build.MANUFACTURER.toLowerCase(Locale.ENGLISH).contains("samsung") && c() && om7.a(th, "NoSuchFieldException")) {
            return true;
        }
        return false;
    }

    public final void i() {
        if (this.b != null) {
            Config.q5(Config.D() + 1);
        }
    }

    public final void j(Throwable th) {
        o18.h(new a(th));
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        i();
        j(th);
        uu5.r(this.b, th);
        if (o18.c() || !Config.S6() || !e(th)) {
            if (!o18.c() && Config.T6() && f(th)) {
                ProductionEnv.throwExceptForDebugging(th);
            } else if (!o18.c() && d(thread, th)) {
                ProductionEnv.throwExceptForDebugging("ObjectTimeOutException", th);
            } else if (!o18.c() && g(th)) {
                ProductionEnv.throwExceptForDebugging("MotorolaRemoteServiceException", th);
            } else if (!o18.c() && h(th)) {
                ProductionEnv.throwExceptForDebugging("Samsung5NoSuchFieldException", th);
            } else {
                p71.f();
                this.a.uncaughtException(thread, th);
            }
        }
    }
}
