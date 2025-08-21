package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
/* loaded from: classes.dex */
public class g {
    public static boolean[] a = new boolean[3];

    public static void a(d dVar, androidx.constraintlayout.core.c cVar, ConstraintWidget constraintWidget) {
        constraintWidget.s = -1;
        constraintWidget.t = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dVar.a0[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.a0[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i = constraintWidget.P.g;
            int V = dVar.V() - constraintWidget.R.g;
            ConstraintAnchor constraintAnchor = constraintWidget.P;
            constraintAnchor.i = cVar.q(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.R;
            constraintAnchor2.i = cVar.q(constraintAnchor2);
            cVar.f(constraintWidget.P.i, i);
            cVar.f(constraintWidget.R.i, V);
            constraintWidget.s = 2;
            constraintWidget.L0(i, V);
        }
        if (dVar.a0[1] != dimensionBehaviour2 && constraintWidget.a0[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i2 = constraintWidget.Q.g;
            int z = dVar.z() - constraintWidget.S.g;
            ConstraintAnchor constraintAnchor3 = constraintWidget.Q;
            constraintAnchor3.i = cVar.q(constraintAnchor3);
            ConstraintAnchor constraintAnchor4 = constraintWidget.S;
            constraintAnchor4.i = cVar.q(constraintAnchor4);
            cVar.f(constraintWidget.Q.i, i2);
            cVar.f(constraintWidget.S.i, z);
            if (constraintWidget.m0 > 0 || constraintWidget.U() == 8) {
                ConstraintAnchor constraintAnchor5 = constraintWidget.T;
                constraintAnchor5.i = cVar.q(constraintAnchor5);
                cVar.f(constraintWidget.T.i, constraintWidget.m0 + i2);
            }
            constraintWidget.t = 2;
            constraintWidget.c1(i2, z);
        }
    }

    public static final boolean b(int i, int i2) {
        return (i & i2) == i2;
    }
}
