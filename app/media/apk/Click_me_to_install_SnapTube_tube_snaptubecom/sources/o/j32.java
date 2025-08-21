package o;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class j32 {
    public final List a = new ArrayList();

    /* loaded from: classes.dex */
    public static final class a {
        public final Class a;
        public final h32 b;

        public a(Class cls, h32 h32Var) {
            this.a = cls;
            this.b = h32Var;
        }

        public boolean a(Class cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized void a(Class cls, h32 h32Var) {
        this.a.add(new a(cls, h32Var));
    }

    public synchronized h32 b(Class cls) {
        for (a aVar : this.a) {
            if (aVar.a(cls)) {
                return aVar.b;
            }
        }
        return null;
    }
}
