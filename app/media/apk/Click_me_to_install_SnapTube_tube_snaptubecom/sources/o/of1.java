package o;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes2.dex */
public final class of1 implements g41 {
    public static final of1 c = new of1(Collections.emptyMap());
    public int a;
    public final Map b;

    public of1() {
        this(Collections.emptyMap());
    }

    public static void a(HashMap hashMap, Map map) {
        for (String str : map.keySet()) {
            hashMap.put(str, e(map.get(str)));
        }
    }

    public static Map b(Map map, h41 h41Var) {
        HashMap hashMap = new HashMap(map);
        g(hashMap, h41Var.c());
        a(hashMap, h41Var.b());
        return hashMap;
    }

    public static byte[] e(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(Charset.forName("UTF-8"));
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    public static boolean f(Map map, Map map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!Arrays.equals((byte[]) entry.getValue(), (byte[]) map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static void g(HashMap hashMap, List list) {
        for (int i = 0; i < list.size(); i++) {
            hashMap.remove(list.get(i));
        }
    }

    public of1 c(h41 h41Var) {
        Map b = b(this.b, h41Var);
        if (f(this.b, b)) {
            return this;
        }
        return new of1(b);
    }

    public Set d() {
        return this.b.entrySet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && of1.class == obj.getClass()) {
            return f(this.b, ((of1) obj).b);
        }
        return false;
    }

    @Override // o.g41
    public final String get(String str, String str2) {
        return this.b.containsKey(str) ? new String((byte[]) this.b.get(str), Charset.forName("UTF-8")) : str2;
    }

    public int hashCode() {
        if (this.a == 0) {
            int i = 0;
            for (Map.Entry entry : this.b.entrySet()) {
                i += Arrays.hashCode((byte[]) entry.getValue()) ^ ((String) entry.getKey()).hashCode();
            }
            this.a = i;
        }
        return this.a;
    }

    public of1(Map map) {
        this.b = Collections.unmodifiableMap(map);
    }

    @Override // o.g41
    public final long get(String str, long j) {
        return this.b.containsKey(str) ? ByteBuffer.wrap((byte[]) this.b.get(str)).getLong() : j;
    }
}
