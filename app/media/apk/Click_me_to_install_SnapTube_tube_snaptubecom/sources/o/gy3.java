package o;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class gy3 {
    public static final gy3 c = new gy3("COMPOSITION");
    public final List a;
    public hy3 b;

    public gy3(String... strArr) {
        this.a = Arrays.asList(strArr);
    }

    public gy3 a(String str) {
        gy3 gy3Var = new gy3(this);
        gy3Var.a.add(str);
        return gy3Var;
    }

    public final boolean b() {
        List list = this.a;
        return ((String) list.get(list.size() - 1)).equals("**");
    }

    public boolean c(String str, int i) {
        boolean z;
        boolean z2;
        if (i >= this.a.size()) {
            return false;
        }
        if (i == this.a.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        String str2 = (String) this.a.get(i);
        if (!str2.equals("**")) {
            if (!str2.equals(str) && !str2.equals("*")) {
                z2 = false;
            } else {
                z2 = true;
            }
            if ((!z && (i != this.a.size() - 2 || !b())) || !z2) {
                return false;
            }
            return true;
        } else if (!z && ((String) this.a.get(i + 1)).equals(str)) {
            if (i != this.a.size() - 2 && (i != this.a.size() - 3 || !b())) {
                return false;
            }
            return true;
        } else if (z) {
            return true;
        } else {
            int i2 = i + 1;
            if (i2 < this.a.size() - 1) {
                return false;
            }
            return ((String) this.a.get(i2)).equals(str);
        }
    }

    public hy3 d() {
        return this.b;
    }

    public int e(String str, int i) {
        if (f(str)) {
            return 0;
        }
        if (!((String) this.a.get(i)).equals("**")) {
            return 1;
        }
        if (i == this.a.size() - 1 || !((String) this.a.get(i + 1)).equals(str)) {
            return 0;
        }
        return 2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        gy3 gy3Var = (gy3) obj;
        if (!this.a.equals(gy3Var.a)) {
            return false;
        }
        hy3 hy3Var = this.b;
        hy3 hy3Var2 = gy3Var.b;
        if (hy3Var != null) {
            return hy3Var.equals(hy3Var2);
        }
        if (hy3Var2 == null) {
            return true;
        }
        return false;
    }

    public final boolean f(String str) {
        return "__container".equals(str);
    }

    public boolean g(String str, int i) {
        if (f(str)) {
            return true;
        }
        if (i >= this.a.size()) {
            return false;
        }
        if (((String) this.a.get(i)).equals(str) || ((String) this.a.get(i)).equals("**") || ((String) this.a.get(i)).equals("*")) {
            return true;
        }
        return false;
    }

    public boolean h(String str, int i) {
        if ("__container".equals(str) || i < this.a.size() - 1 || ((String) this.a.get(i)).equals("**")) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = this.a.hashCode() * 31;
        hy3 hy3Var = this.b;
        if (hy3Var != null) {
            i = hy3Var.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    public gy3 i(hy3 hy3Var) {
        gy3 gy3Var = new gy3(this);
        gy3Var.b = hy3Var;
        return gy3Var;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.a);
        sb.append(",resolved=");
        if (this.b != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append('}');
        return sb.toString();
    }

    public gy3(gy3 gy3Var) {
        this.a = new ArrayList(gy3Var.a);
        this.b = gy3Var.b;
    }
}
