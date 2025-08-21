package o;

import java.util.LinkedList;
import java.util.List;
/* loaded from: classes3.dex */
public class pz0 extends s7 {
    public List b;

    public pz0(gu4 gu4Var) {
        super(gu4Var);
        this.b = new LinkedList();
    }

    @Override // o.s7
    public boolean a() {
        for (s7 s7Var : this.b) {
            if (s7Var.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // o.s7
    public boolean b() {
        boolean z = false;
        for (s7 s7Var : this.b) {
            if (s7Var.a() && s7Var.b()) {
                z = true;
            }
        }
        return z;
    }

    public void d(s7 s7Var) {
        this.b.add(s7Var);
    }
}
