package o;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class e29 extends ConstraintWidget {
    public ArrayList T0 = new ArrayList();

    public void a(ConstraintWidget constraintWidget) {
        this.T0.add(constraintWidget);
        if (constraintWidget.M() != null) {
            ((e29) constraintWidget.M()).q1(constraintWidget);
        }
        constraintWidget.Z0(this);
    }

    public ArrayList o1() {
        return this.T0;
    }

    public void p1() {
        ArrayList arrayList = this.T0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.T0.get(i);
            if (constraintWidget instanceof e29) {
                ((e29) constraintWidget).p1();
            }
        }
    }

    public void q1(ConstraintWidget constraintWidget) {
        this.T0.remove(constraintWidget);
        constraintWidget.s0();
    }

    public void r1() {
        this.T0.clear();
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void s0() {
        this.T0.clear();
        super.s0();
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void w0(ff0 ff0Var) {
        super.w0(ff0Var);
        int size = this.T0.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintWidget) this.T0.get(i)).w0(ff0Var);
        }
    }
}
