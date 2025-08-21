package o;

import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class x71 {
    public final Map a = new LinkedHashMap();

    /* loaded from: classes.dex */
    public static final class a extends x71 {
        public static final a b = new a();

        @Override // o.x71
        public Object a(b bVar) {
            cr3.f(bVar, "key");
            return null;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    public abstract Object a(b bVar);

    public final Map b() {
        return this.a;
    }
}
