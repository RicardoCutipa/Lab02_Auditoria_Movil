package o;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes2.dex */
public class sy3 {
    public final Map a = new HashMap();
    public final int b;
    public final int c;

    public sy3(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public static String c(String str, int i) {
        if (str != null) {
            String trim = str.trim();
            if (trim.length() > i) {
                return trim.substring(0, i);
            }
            return trim;
        }
        return str;
    }

    public synchronized Map a() {
        return Collections.unmodifiableMap(new HashMap(this.a));
    }

    public final String b(String str) {
        if (str != null) {
            return c(str, this.c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public synchronized boolean d(String str, String str2) {
        String b = b(str);
        if (this.a.size() >= this.b && !this.a.containsKey(b)) {
            jb4 f = jb4.f();
            f.k("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.b);
            return false;
        }
        String c = c(str2, this.c);
        if (CommonUtils.A((String) this.a.get(b), c)) {
            return false;
        }
        Map map = this.a;
        if (str2 == null) {
            c = "";
        }
        map.put(b, c);
        return true;
    }

    public synchronized void e(Map map) {
        String c;
        try {
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b = b((String) entry.getKey());
                if (this.a.size() >= this.b && !this.a.containsKey(b)) {
                    i++;
                }
                String str = (String) entry.getValue();
                Map map2 = this.a;
                if (str == null) {
                    c = "";
                } else {
                    c = c(str, this.c);
                }
                map2.put(b, c);
            }
            if (i > 0) {
                jb4 f = jb4.f();
                f.k("Ignored " + i + " entries when adding custom keys. Maximum allowable: " + this.b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
