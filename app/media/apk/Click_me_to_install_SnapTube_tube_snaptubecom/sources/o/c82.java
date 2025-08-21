package o;

import java.util.HashSet;
/* loaded from: classes2.dex */
public abstract class c82 {
    public static final HashSet a = new HashSet();
    public static String b = "goog.exo.core";

    public static synchronized void a(String str) {
        synchronized (c82.class) {
            if (a.add(str)) {
                b += ", " + str;
            }
        }
    }

    public static synchronized String b() {
        String str;
        synchronized (c82.class) {
            str = b;
        }
        return str;
    }
}
