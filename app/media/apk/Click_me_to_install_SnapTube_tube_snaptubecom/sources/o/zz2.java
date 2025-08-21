package o;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class zz2 {
    public static g29 a(ConstraintWidget constraintWidget, int i, ArrayList arrayList, g29 g29Var) {
        int i2;
        int p1;
        if (i == 0) {
            i2 = constraintWidget.Q0;
        } else {
            i2 = constraintWidget.R0;
        }
        int i3 = 0;
        if (i2 != -1 && (g29Var == null || i2 != g29Var.b)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                g29 g29Var2 = (g29) arrayList.get(i4);
                if (g29Var2.c() == i2) {
                    if (g29Var != null) {
                        g29Var.g(i, g29Var2);
                        arrayList.remove(g29Var);
                    }
                    g29Var = g29Var2;
                } else {
                    i4++;
                }
            }
        } else if (i2 != -1) {
            return g29Var;
        }
        if (g29Var == null) {
            if ((constraintWidget instanceof u23) && (p1 = ((u23) constraintWidget).p1(i)) != -1) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList.size()) {
                        break;
                    }
                    g29 g29Var3 = (g29) arrayList.get(i5);
                    if (g29Var3.c() == p1) {
                        g29Var = g29Var3;
                        break;
                    }
                    i5++;
                }
            }
            if (g29Var == null) {
                g29Var = new g29(i);
            }
            arrayList.add(g29Var);
        }
        if (g29Var.a(constraintWidget)) {
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
                ConstraintAnchor o1 = fVar.o1();
                if (fVar.p1() == 0) {
                    i3 = 1;
                }
                o1.c(i3, arrayList, g29Var);
            }
            if (i == 0) {
                constraintWidget.Q0 = g29Var.c();
                constraintWidget.P.c(i, arrayList, g29Var);
                constraintWidget.R.c(i, arrayList, g29Var);
            } else {
                constraintWidget.R0 = g29Var.c();
                constraintWidget.Q.c(i, arrayList, g29Var);
                constraintWidget.T.c(i, arrayList, g29Var);
                constraintWidget.S.c(i, arrayList, g29Var);
            }
            constraintWidget.W.c(i, arrayList, g29Var);
        }
        return g29Var;
    }

    public static g29 b(ArrayList arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            g29 g29Var = (g29) arrayList.get(i2);
            if (i == g29Var.b) {
                return g29Var;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x039d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(androidx.constraintlayout.core.widgets.d r16, o.e80.b r17) {
        /*
            Method dump skipped, instructions count: 932
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.zz2.c(androidx.constraintlayout.core.widgets.d, o.e80$b):boolean");
    }

    public static boolean d(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        boolean z;
        boolean z2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour3 != dimensionBehaviour7 && dimensionBehaviour3 != (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour3 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour == dimensionBehaviour6)) {
            z = false;
        } else {
            z = true;
        }
        if (dimensionBehaviour4 != dimensionBehaviour7 && dimensionBehaviour4 != (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour4 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour2 == dimensionBehaviour5)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z || z2) {
            return true;
        }
        return false;
    }
}
