package o;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes5.dex */
public final class lh {
    public static final lh a = new lh();
    public static final CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public static final Map c;

    static {
        String name;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r2 = ee5.class.getPackage();
        if (r2 == null) {
            name = null;
        } else {
            name = r2.getName();
        }
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = ee5.class.getName();
        cr3.e(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = k63.class.getName();
        cr3.e(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = yy7.class.getName();
        cr3.e(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        c = kotlin.collections.d.q(linkedHashMap);
    }

    public final void a(String str, int i, String str2, Throwable th) {
        int min;
        cr3.f(str, "loggerName");
        cr3.f(str2, "message");
        String d = d(str);
        if (Log.isLoggable(d, i)) {
            if (th != null) {
                str2 = str2 + '\n' + ((Object) Log.getStackTraceString(th));
            }
            int length = str2.length();
            int i2 = 0;
            while (i2 < length) {
                int b0 = StringsKt__StringsKt.b0(str2, '\n', i2, false, 4, null);
                if (b0 == -1) {
                    b0 = length;
                }
                while (true) {
                    min = Math.min(b0, i2 + 4000);
                    String substring = str2.substring(i2, min);
                    cr3.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i, d, substring);
                    if (min >= b0) {
                        break;
                    }
                    i2 = min;
                }
                i2 = min + 1;
            }
        }
    }

    public final void b() {
        for (Map.Entry entry : c.entrySet()) {
            c((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public final void c(String str, String str2) {
        Level level;
        Logger logger = Logger.getLogger(str);
        if (b.add(logger)) {
            logger.setUseParentHandlers(false);
            if (Log.isLoggable(str2, 3)) {
                level = Level.FINE;
            } else if (Log.isLoggable(str2, 4)) {
                level = Level.INFO;
            } else {
                level = Level.WARNING;
            }
            logger.setLevel(level);
            logger.addHandler(mh.a);
        }
    }

    public final String d(String str) {
        String str2 = (String) c.get(str);
        if (str2 == null) {
            return yq7.f1(str, 23);
        }
        return str2;
    }
}
