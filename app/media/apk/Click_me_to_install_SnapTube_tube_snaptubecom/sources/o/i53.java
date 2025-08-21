package o;

import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class i53 {
    public static final i53 a = new i53();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    public final void a(int i) {
        b.remove(Integer.valueOf(i));
    }

    public final String b(int i) {
        return (String) b.get(Integer.valueOf(i));
    }

    public final void c(int i, String str) {
        if (str != null) {
            b.put(Integer.valueOf(i), str);
        }
    }
}
