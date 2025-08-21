package o;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public class h41 {
    public final Map a = new HashMap();
    public final List b = new ArrayList();

    public static h41 g(h41 h41Var, long j) {
        return h41Var.e("exo_len", j);
    }

    public static h41 h(h41 h41Var, Uri uri) {
        if (uri == null) {
            return h41Var.d("exo_redir");
        }
        return h41Var.f("exo_redir", uri.toString());
    }

    public final h41 a(String str, Object obj) {
        this.a.put((String) ju.e(str), ju.e(obj));
        this.b.remove(str);
        return this;
    }

    public Map b() {
        HashMap hashMap = new HashMap(this.a);
        for (Map.Entry entry : hashMap.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public List c() {
        return Collections.unmodifiableList(new ArrayList(this.b));
    }

    public h41 d(String str) {
        this.b.add(str);
        this.a.remove(str);
        return this;
    }

    public h41 e(String str, long j) {
        return a(str, Long.valueOf(j));
    }

    public h41 f(String str, String str2) {
        return a(str, str2);
    }
}
