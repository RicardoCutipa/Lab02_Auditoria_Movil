package o;

import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public final class hn2 {
    public final Set a = new HashSet();

    public final boolean a(String str) {
        boolean contains;
        cr3.f(str, "url");
        synchronized (this.a) {
            contains = this.a.contains(str);
            if (!contains) {
                this.a.add(str);
            }
        }
        return contains;
    }

    public final void b(String str) {
        cr3.f(str, "url");
        synchronized (this.a) {
            this.a.remove(str);
        }
    }
}
