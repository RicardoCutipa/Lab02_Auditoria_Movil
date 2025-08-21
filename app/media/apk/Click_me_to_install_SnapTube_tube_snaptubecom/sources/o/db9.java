package o;

import java.util.LinkedList;
import java.util.List;
/* loaded from: classes3.dex */
public class db9 {
    public final List a = new LinkedList();

    public void a(kd7 kd7Var) {
        this.a.add(kd7Var);
    }

    public kd7 b(String str) {
        for (kd7 kd7Var : this.a) {
            if (kd7Var.isUrlSupported(str)) {
                return kd7Var;
            }
        }
        return null;
    }

    public boolean c(String str) {
        for (kd7 kd7Var : this.a) {
            if (kd7Var.isUrlSupported(str)) {
                return true;
            }
        }
        return false;
    }
}
