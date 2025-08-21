package o;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class ht0 {
    public static final ht0 e = new a().b();
    public final j38 a;
    public final List b;
    public final my2 c;
    public final String d;

    /* loaded from: classes2.dex */
    public static final class a {
        public j38 a = null;
        public List b = new ArrayList();
        public my2 c = null;
        public String d = "";

        public a a(wa4 wa4Var) {
            this.b.add(wa4Var);
            return this;
        }

        public ht0 b() {
            return new ht0(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
        }

        public a c(String str) {
            this.d = str;
            return this;
        }

        public a d(my2 my2Var) {
            this.c = my2Var;
            return this;
        }

        public a e(j38 j38Var) {
            this.a = j38Var;
            return this;
        }
    }

    public ht0(j38 j38Var, List list, my2 my2Var, String str) {
        this.a = j38Var;
        this.b = list;
        this.c = my2Var;
        this.d = str;
    }

    public static a e() {
        return new a();
    }

    public String a() {
        return this.d;
    }

    public my2 b() {
        return this.c;
    }

    public List c() {
        return this.b;
    }

    public j38 d() {
        return this.a;
    }

    public byte[] f() {
        return o66.a(this);
    }
}
