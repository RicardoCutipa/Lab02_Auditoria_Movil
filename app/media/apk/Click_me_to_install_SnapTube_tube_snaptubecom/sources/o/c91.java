package o;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes2.dex */
public class c91 {
    public final Map a;

    /* loaded from: classes2.dex */
    public static class a {
        public Map a = new HashMap();

        public c91 b() {
            return new c91(this);
        }

        public a c(String str, String str2) {
            this.a.put(str, str2);
            return this;
        }
    }

    public c91(a aVar) {
        this.a = aVar.a;
    }
}
