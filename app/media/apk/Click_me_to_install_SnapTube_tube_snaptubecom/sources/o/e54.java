package o;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.Vector;
/* loaded from: classes3.dex */
public class e54 {
    public static Vector b = new Vector();
    public final Set a;

    /* loaded from: classes3.dex */
    public static class a {
        public static e54 a = new e54();
    }

    public static e54 b() {
        return a.a;
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.add(str);
            d(str);
        }
    }

    public boolean c(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.a.contains(str);
        }
        return false;
    }

    public void d(String str) {
        Object[] array;
        if (b.size() <= 0) {
            return;
        }
        synchronized (this) {
            array = b.toArray();
        }
        int length = array.length - 1;
        if (length < 0) {
            return;
        }
        j58.a(array[length]);
        throw null;
    }

    public e54() {
        this.a = Collections.synchronizedSet(new HashSet());
    }
}
