package com.snaptube.premium.ffmpegkit;

import android.util.Log;
import com.snaptube.plugin.PluginId;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import o.fa4;
import o.h15;
import o.il6;
import o.o47;
import o.rc2;
import o.ru;
import o.sc2;
import o.wn7;
import o.xn7;
/* loaded from: classes4.dex */
public class FFmpegKitConfig {
    public static final AtomicInteger a;
    public static Level b;
    public static int c;
    public static final Map d;
    public static final List e;
    public static final Object f;
    public static int g;
    public static ExecutorService h;
    public static xn7 i;
    public static sc2 j;
    public static LogRedirectionStrategy k;

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Level.values().length];
            b = iArr;
            try {
                iArr[Level.AV_LOG_QUIET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Level.AV_LOG_TRACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Level.AV_LOG_DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Level.AV_LOG_INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[Level.AV_LOG_WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[Level.AV_LOG_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[Level.AV_LOG_FATAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[Level.AV_LOG_PANIC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[Level.AV_LOG_STDERR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[Level.AV_LOG_VERBOSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[LogRedirectionStrategy.values().length];
            a = iArr2;
            try {
                iArr2[LogRedirectionStrategy.NEVER_PRINT_LOGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[LogRedirectionStrategy.PRINT_LOGS_WHEN_GLOBAL_CALLBACK_NOT_DEFINED.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[LogRedirectionStrategy.PRINT_LOGS_WHEN_SESSION_CALLBACK_NOT_DEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[LogRedirectionStrategy.PRINT_LOGS_WHEN_NO_CALLBACKS_DEFINED.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[LogRedirectionStrategy.ALWAYS_PRINT_LOGS.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    static {
        System.loadLibrary(PluginId.PLUGIN_FFMPEG);
        a = new AtomicInteger(1);
        b = Level.from(h15.b());
        g = 10;
        h = Executors.newFixedThreadPool(10);
        c = 10;
        d = new LinkedHashMap<Long, o47>() { // from class: com.snaptube.premium.ffmpegkit.FFmpegKitConfig.1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Long, o47> entry) {
                if (size() > FFmpegKitConfig.c) {
                    return true;
                }
                return false;
            }
        };
        e = new LinkedList();
        f = new Object();
        i = null;
        j = null;
        k = LogRedirectionStrategy.PRINT_LOGS_WHEN_NO_CALLBACKS_DEFINED;
    }

    public static void b(o47 o47Var) {
        synchronized (f) {
            try {
                Map map = d;
                if (!map.containsKey(Long.valueOf(o47Var.getSessionId()))) {
                    map.put(Long.valueOf(o47Var.getSessionId()), o47Var);
                    e.add(o47Var);
                    e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String c(String[] strArr) {
        if (strArr == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (i2 > 0) {
                sb.append(" ");
            }
            sb.append(strArr[i2]);
        }
        return sb.toString();
    }

    public static void d(rc2 rc2Var) {
        rc2Var.m(h.submit(new ru(rc2Var)));
    }

    private static native void disableNativeRedirection();

    public static void e() {
        while (true) {
            List list = e;
            if (list.size() > c) {
                try {
                    o47 o47Var = (o47) list.remove(0);
                    if (o47Var != null) {
                        d.remove(Long.valueOf(o47Var.getSessionId()));
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            } else {
                return;
            }
        }
    }

    private static native void enableNativeRedirection();

    public static void f(rc2 rc2Var) {
        rc2Var.n();
        try {
            rc2Var.f(new il6(nativeFFmpegExecute(rc2Var.getSessionId(), rc2Var.j())));
        } catch (Exception e2) {
            rc2Var.g(e2);
            Log.w("ffmpeg-kit", String.format("FFmpeg execute failed: %s.%s", c(rc2Var.j()), e2.toString()));
        }
    }

    public static sc2 g() {
        return j;
    }

    private static native String getNativeFFmpegVersion();

    public static native int getNativeLogLevel();

    private static native String getNativeVersion();

    public static LogRedirectionStrategy h() {
        return k;
    }

    public static o47 i(long j2) {
        o47 o47Var;
        synchronized (f) {
            o47Var = (o47) d.get(Long.valueOf(j2));
        }
        return o47Var;
    }

    private static native void ignoreNativeSignal(int i2);

    public static String[] j(String str) {
        Character ch;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (i2 > 0) {
                ch = Character.valueOf(str.charAt(i2 - 1));
            } else {
                ch = null;
            }
            char charAt = str.charAt(i2);
            if (charAt == ' ') {
                if (!z && !z2) {
                    if (sb.length() > 0) {
                        arrayList.add(sb.toString());
                        sb = new StringBuilder();
                    }
                } else {
                    sb.append(charAt);
                }
            } else if (charAt == '\'' && (ch == null || ch.charValue() != '\\')) {
                if (z) {
                    z = false;
                } else if (z2) {
                    sb.append(charAt);
                } else {
                    z = true;
                }
            } else if (charAt == '\"' && (ch == null || ch.charValue() != '\\')) {
                if (z2) {
                    z2 = false;
                } else if (z) {
                    sb.append(charAt);
                } else {
                    z2 = true;
                }
            } else {
                sb.append(charAt);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static void k(Level level) {
        if (level != null) {
            b = level;
            setNativeLogLevel(level.getValue());
        }
    }

    private static void log(long j2, int i2, byte[] bArr) {
        Level from = Level.from(i2);
        String str = new String(bArr);
        fa4 fa4Var = new fa4(j2, from, str);
        LogRedirectionStrategy logRedirectionStrategy = k;
        if ((b == Level.AV_LOG_QUIET && i2 != Level.AV_LOG_STDERR.getValue()) || i2 > b.getValue()) {
            return;
        }
        o47 i3 = i(j2);
        if (i3 != null) {
            logRedirectionStrategy = i3.a();
            i3.d(fa4Var);
            i3.b();
        }
        if (a.a[logRedirectionStrategy.ordinal()] != 1) {
            switch (a.b[from.ordinal()]) {
                case 1:
                    return;
                case 2:
                case 3:
                    Log.d("ffmpeg-kit", str);
                    return;
                case 4:
                    Log.i("ffmpeg-kit", str);
                    return;
                case 5:
                    Log.w("ffmpeg-kit", str);
                    return;
                case 6:
                case 7:
                case 8:
                    Log.e("ffmpeg-kit", str);
                    return;
                default:
                    Log.v("ffmpeg-kit", str);
                    return;
            }
        }
    }

    public static native int messagesInTransmit(long j2);

    public static native void nativeFFmpegCancel(long j2);

    private static native int nativeFFmpegExecute(long j2, String[] strArr);

    public static native int nativeFFprobeExecute(long j2, String[] strArr);

    private static native int registerNewNativeFFmpegPipe(String str);

    private static native int setNativeEnvironmentVariable(String str, String str2);

    private static native void setNativeLogLevel(int i2);

    private static void statistics(long j2, int i2, float f2, float f3, long j3, double d2, double d3, double d4) {
        wn7 wn7Var = new wn7(j2, i2, f2, f3, j3, d2, d3, d4);
        o47 i3 = i(j2);
        if (i3 != null && i3.c()) {
            rc2 rc2Var = (rc2) i3;
            rc2Var.q(wn7Var);
            if (rc2Var.t() != null) {
                try {
                    rc2Var.t().a(wn7Var);
                } catch (Exception e2) {
                    Log.e("ffmpeg-kit", String.format("Exception thrown inside session statistics callback.%s", e2.toString()));
                }
            }
        }
        xn7 xn7Var = i;
        if (xn7Var != null) {
            try {
                xn7Var.a(wn7Var);
            } catch (Exception e3) {
                Log.e("ffmpeg-kit", String.format("Exception thrown inside global statistics callback.%s", e3.toString()));
            }
        }
    }
}
