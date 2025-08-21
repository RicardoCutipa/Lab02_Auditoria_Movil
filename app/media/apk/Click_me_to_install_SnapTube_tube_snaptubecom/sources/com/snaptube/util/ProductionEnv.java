package com.snaptube.util;

import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.wandoujia.base.config.GlobalConfig;
import o.fb1;
import o.fk5;
import o.gg3;
import o.j10;
import o.w3;
/* loaded from: classes4.dex */
public abstract class ProductionEnv {
    public static final boolean IS_DEBUG_ENV = false;
    public static final boolean IS_PERF_ENABLED = true;
    private static final String TAG = "ProductionEnv";
    private static boolean backdoorLoggerEnable = false;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        String message();
    }

    public static void checkBackdoorLoggerEnable() {
        backdoorLoggerEnable = fk5.a();
    }

    public static void d(String str) {
        if (isLoggable()) {
            Log.d(TAG, str);
        }
    }

    public static void debugLog(String str, String str2) {
        if (!isLoggable()) {
            return;
        }
        Log.d(str, str2);
    }

    public static w3 debuggingThrowableAction() {
        return new a();
    }

    public static void errorLog(String str, String str2) {
        if (isLoggable()) {
            Log.e(str, str2);
        }
    }

    @Nullable
    private static gg3 getSnapTubeLoggerTracker() {
        j10 j10Var;
        if (GlobalConfig.getAppContext() != null && (j10Var = (j10) fb1.a(GlobalConfig.getAppContext())) != null && j10Var.G0() != null) {
            return j10Var.G0();
        }
        return null;
    }

    public static String getStackTraceString(Throwable th) {
        if (!isLoggable()) {
            return "";
        }
        return Log.getStackTraceString(th);
    }

    public static void i(String str, String str2) {
        if (!isLoggable()) {
            return;
        }
        Log.i(str, str2);
    }

    public static boolean isLoggable() {
        return backdoorLoggerEnable;
    }

    private static /* synthetic */ void lambda$throwExceptForDebugging$0(Throwable th) {
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        throw new RuntimeException(th);
    }

    public static void logException(@NonNull String str, Throwable th) {
        gg3 snapTubeLoggerTracker;
        String message;
        TextUtils.isEmpty(str);
        printStacktrace(th);
        if ((!(th instanceof SQLiteException) || "VaultLockDbException".equals(str) || (message = th.getMessage()) == null || !message.contains("no such table")) && (snapTubeLoggerTracker = getSnapTubeLoggerTracker()) != null) {
            snapTubeLoggerTracker.logException(str, th);
        }
    }

    public static void printStacktrace(Throwable th) {
        if (!isLoggable()) {
            return;
        }
        th.printStackTrace();
    }

    public static void throwExceptForDebugging(@NonNull String str, Throwable th) {
        TextUtils.isEmpty(str);
        logException(str, th);
    }

    public static void toastExceptionForDebugging(Throwable th) {
        toastExceptionForDebugging(null, th);
    }

    public static void v(String str, String str2) {
        if (isLoggable()) {
            Log.v(str, str2);
        }
    }

    public static void w(String str) {
        if (isLoggable()) {
            Log.w(TAG, str);
        }
    }

    public static void toastExceptionForDebugging(String str, Throwable th) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        logException(str, th);
    }

    public static void d(String str, String str2) {
        if (isLoggable()) {
            Log.d(str, str2);
        }
    }

    public static void errorLog(String str, Throwable th) {
        if (isLoggable()) {
            Log.e(str, th.getMessage(), th);
        }
    }

    @Deprecated
    public static void throwExceptForDebugging(Throwable th) {
        throwExceptForDebugging("HistoryException", th);
    }

    public static void v(String str) {
        if (isLoggable()) {
            Log.v(TAG, str);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if (isLoggable()) {
            Log.w(str, str2, th);
        }
    }

    public static void d(String str, b bVar) {
        if (isLoggable()) {
            Log.d(str, bVar.message());
        }
    }

    public static void errorLog(String str, String str2, Throwable th) {
        if (isLoggable()) {
            Log.e(str, str2, th);
        }
    }

    public static void w(String str, String str2) {
        if (isLoggable()) {
            Log.w(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (isLoggable()) {
            Log.d(str, str2, th);
        }
    }

    public static void w(String str, Throwable th) {
        if (isLoggable()) {
            Log.w(str, th);
        }
    }

    public static void d(String str, String str2, String str3) {
        if (isLoggable()) {
            Log.d(str, str2 + " -> " + str3);
        }
    }
}
