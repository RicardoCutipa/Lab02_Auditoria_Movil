package o;

import com.snaptube.video.videoextractor.LogLevel;
/* loaded from: classes4.dex */
public class ya4 {
    public static void a(String str, Object... objArr) {
        b(LogLevel.ERROR, str, objArr, null);
    }

    public static void b(LogLevel logLevel, String str, Object[] objArr, Throwable th) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(str, objArr);
        }
        kn8.j().g().b(logLevel, str, th);
    }

    public static void c(String str, Object... objArr) {
        b(LogLevel.INFO, str, objArr, null);
    }

    public static void d(String str, Object... objArr) {
        b(LogLevel.WARN, str, objArr, null);
    }

    public static void e(Throwable th, String str, Object... objArr) {
        b(LogLevel.WARN, str, objArr, th);
    }
}
