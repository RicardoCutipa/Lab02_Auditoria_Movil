package o;

import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public class in2 {
    public final Set a = new HashSet();

    public boolean a(String str) {
        boolean contains;
        synchronized (this.a) {
            try {
                contains = this.a.contains(str);
                if (!contains) {
                    this.a.add(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return contains;
    }

    public void b(String str) {
        synchronized (this.a) {
            this.a.remove(str);
        }
    }
}
