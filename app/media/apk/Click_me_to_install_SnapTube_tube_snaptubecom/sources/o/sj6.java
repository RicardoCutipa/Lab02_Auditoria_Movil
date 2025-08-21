package o;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class sj6 {
    public final List a = new ArrayList();

    /* loaded from: classes.dex */
    public static final class a {
        public final Class a;
        public final rj6 b;

        public a(Class cls, rj6 rj6Var) {
            this.a = cls;
            this.b = rj6Var;
        }

        public boolean a(Class cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, rj6 rj6Var) {
        this.a.add(new a(cls, rj6Var));
    }

    public synchronized rj6 b(Class cls) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            a aVar = (a) this.a.get(i);
            if (aVar.a(cls)) {
                return aVar.b;
            }
        }
        return null;
    }
}
