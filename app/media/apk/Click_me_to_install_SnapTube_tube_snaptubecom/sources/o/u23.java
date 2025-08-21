package o;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
/* loaded from: classes.dex */
public class u23 extends ConstraintWidget implements t23 {
    public ConstraintWidget[] T0 = new ConstraintWidget[4];
    public int U0 = 0;

    @Override // o.t23
    public void a(ConstraintWidget constraintWidget) {
        if (constraintWidget != this && constraintWidget != null) {
            int i = this.U0 + 1;
            ConstraintWidget[] constraintWidgetArr = this.T0;
            if (i > constraintWidgetArr.length) {
                this.T0 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
            }
            ConstraintWidget[] constraintWidgetArr2 = this.T0;
            int i2 = this.U0;
            constraintWidgetArr2[i2] = constraintWidget;
            this.U0 = i2 + 1;
        }
    }

    @Override // o.t23
    public void b() {
        this.U0 = 0;
        Arrays.fill(this.T0, (Object) null);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void n(ConstraintWidget constraintWidget, HashMap hashMap) {
        super.n(constraintWidget, hashMap);
        u23 u23Var = (u23) constraintWidget;
        this.U0 = 0;
        int i = u23Var.U0;
        for (int i2 = 0; i2 < i; i2++) {
            a((ConstraintWidget) hashMap.get(u23Var.T0[i2]));
        }
    }

    public void o1(ArrayList arrayList, int i, g29 g29Var) {
        for (int i2 = 0; i2 < this.U0; i2++) {
            g29Var.a(this.T0[i2]);
        }
        for (int i3 = 0; i3 < this.U0; i3++) {
            zz2.a(this.T0[i3], i, arrayList, g29Var);
        }
    }

    public int p1(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < this.U0; i4++) {
            ConstraintWidget constraintWidget = this.T0[i4];
            if (i == 0 && (i3 = constraintWidget.Q0) != -1) {
                return i3;
            }
            if (i == 1 && (i2 = constraintWidget.R0) != -1) {
                return i2;
            }
        }
        return -1;
    }

    public void c(androidx.constraintlayout.core.widgets.d dVar) {
    }
}
