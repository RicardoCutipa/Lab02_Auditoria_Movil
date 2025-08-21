package o;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class th0 implements o93 {
    public List a = new ArrayList();

    @Override // o.o93
    public void a(boolean z, boolean z2) {
        for (o93 o93Var : this.a) {
            o93Var.a(z, z2);
        }
    }

    public final void b(o93 o93Var) {
        cr3.f(o93Var, "captionMenuViewHolder");
        this.a.add(o93Var);
    }

    @Override // o.o93
    public void setVisible(boolean z) {
        for (o93 o93Var : this.a) {
            o93Var.setVisible(z);
        }
    }
}
