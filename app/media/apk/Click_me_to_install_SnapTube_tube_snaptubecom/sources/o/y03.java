package o;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
/* loaded from: classes.dex */
public class y03 extends WidgetRun {
    public y03(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.e.f();
        constraintWidget.f.f();
        this.f = ((androidx.constraintlayout.core.widgets.f) constraintWidget).p1();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, o.nk1
    public void a(nk1 nk1Var) {
        DependencyNode dependencyNode = this.h;
        if (!dependencyNode.c || dependencyNode.j) {
            return;
        }
        this.h.d((int) ((((DependencyNode) dependencyNode.l.get(0)).g * ((androidx.constraintlayout.core.widgets.f) this.b).s1()) + 0.5f));
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) this.b;
        int q1 = fVar.q1();
        int r1 = fVar.r1();
        fVar.s1();
        if (fVar.p1() == 1) {
            if (q1 != -1) {
                this.h.l.add(this.b.b0.e.h);
                this.b.b0.e.h.k.add(this.h);
                this.h.f = q1;
            } else if (r1 != -1) {
                this.h.l.add(this.b.b0.e.i);
                this.b.b0.e.i.k.add(this.h);
                this.h.f = -r1;
            } else {
                DependencyNode dependencyNode = this.h;
                dependencyNode.b = true;
                dependencyNode.l.add(this.b.b0.e.i);
                this.b.b0.e.i.k.add(this.h);
            }
            q(this.b.e.h);
            q(this.b.e.i);
            return;
        }
        if (q1 != -1) {
            this.h.l.add(this.b.b0.f.h);
            this.b.b0.f.h.k.add(this.h);
            this.h.f = q1;
        } else if (r1 != -1) {
            this.h.l.add(this.b.b0.f.i);
            this.b.b0.f.i.k.add(this.h);
            this.h.f = -r1;
        } else {
            DependencyNode dependencyNode2 = this.h;
            dependencyNode2.b = true;
            dependencyNode2.l.add(this.b.b0.f.i);
            this.b.b0.f.i.k.add(this.h);
        }
        q(this.b.f.h);
        q(this.b.f.i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        if (((androidx.constraintlayout.core.widgets.f) this.b).p1() == 1) {
            this.b.j1(this.h.g);
        } else {
            this.b.k1(this.h.g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.h.c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        return false;
    }

    public final void q(DependencyNode dependencyNode) {
        this.h.k.add(dependencyNode);
        dependencyNode.l.add(this.h);
    }
}
