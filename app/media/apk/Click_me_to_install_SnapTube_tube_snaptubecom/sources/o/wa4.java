package o;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class wa4 {
    public static final wa4 c = new a().a();
    public final String a;
    public final List b;

    /* loaded from: classes2.dex */
    public static final class a {
        public String a = "";
        public List b = new ArrayList();

        public wa4 a() {
            return new wa4(this.a, Collections.unmodifiableList(this.b));
        }

        public a b(List list) {
            this.b = list;
            return this;
        }

        public a c(String str) {
            this.a = str;
            return this;
        }
    }

    public wa4(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public static a c() {
        return new a();
    }

    public List a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }
}
