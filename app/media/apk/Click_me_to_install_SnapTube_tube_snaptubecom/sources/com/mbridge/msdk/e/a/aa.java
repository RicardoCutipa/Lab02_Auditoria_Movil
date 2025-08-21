package com.mbridge.msdk.e.a;

import android.util.Log;
import java.util.List;
import java.util.Locale;
/* loaded from: classes2.dex */
public class aa {
    public static String a = "TrackManager_Volley";
    private static final String b = "com.mbridge.msdk.e.a.aa";

    /* loaded from: classes2.dex */
    public static class a {
        private final List<C0288a> a;
        private boolean b;

        /* renamed from: com.mbridge.msdk.e.a.aa$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static class C0288a {
            public final String a;
            public final long b;
            public final long c;
        }

        public final void finalize() throws Throwable {
            long j;
            if (!this.b) {
                this.b = true;
                if (this.a.size() == 0) {
                    j = 0;
                } else {
                    long j2 = this.a.get(0).c;
                    List<C0288a> list = this.a;
                    j = list.get(list.size() - 1).c - j2;
                }
                if (j > 0) {
                    long j3 = this.a.get(0).c;
                    aa.b("(%-4d ms) %s", Long.valueOf(j), "Request on the loose");
                    for (C0288a c0288a : this.a) {
                        long j4 = c0288a.c;
                        aa.b("(+%-4d) [%2d] %s", Long.valueOf(j4 - j3), Long.valueOf(c0288a.b), c0288a.a);
                        j3 = j4;
                    }
                }
                aa.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
            }
        }
    }

    public static void a(String str, Object... objArr) {
    }

    public static void b(String str, Object... objArr) {
        Log.d(a, d(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e(a, d(str, objArr));
    }

    private static String d(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i < stackTrace.length) {
                if (!stackTrace[i].getClassName().equals(b)) {
                    String className = stackTrace[i].getClassName();
                    String substring = className.substring(className.lastIndexOf(46) + 1);
                    str2 = substring.substring(substring.lastIndexOf(36) + 1) + "." + stackTrace[i].getMethodName();
                    break;
                }
                i++;
            } else {
                str2 = "<unknown>";
                break;
            }
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    public static void a(Throwable th, String str, Object... objArr) {
        Log.e(a, d(str, objArr), th);
    }
}
