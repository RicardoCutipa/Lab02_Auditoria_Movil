package o;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public class b8 {
    public String a;
    public Map b;

    /* loaded from: classes3.dex */
    public static class a {
        public b8 a;

        public a(String str) {
            b().a = str;
        }

        public b8 a() {
            return b();
        }

        public final b8 b() {
            if (this.a == null) {
                this.a = new b8();
            }
            return this.a;
        }

        public a c(String str, String str2) {
            if (b().b == null) {
                b().b = new HashMap();
            }
            b().b.put(str, str2);
            return this;
        }
    }
}
