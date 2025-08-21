package o;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class vj0 extends WidgetRun {
    public ArrayList k;
    public int l;

    public vj0(ConstraintWidget constraintWidget, int i) {
        super(constraintWidget);
        this.k = new ArrayList();
        this.f = i;
        q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x0400, code lost:
        r7 = r7 - r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e9  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, o.nk1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(o.nk1 r27) {
        /*
            Method dump skipped, instructions count: 1064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.vj0.a(o.nk1):void");
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void d() {
        Iterator it2 = this.k.iterator();
        while (it2.hasNext()) {
            ((WidgetRun) it2.next()).d();
        }
        int size = this.k.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = ((WidgetRun) this.k.get(0)).b;
        ConstraintWidget constraintWidget2 = ((WidgetRun) this.k.get(size - 1)).b;
        if (this.f == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.P;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.R;
            DependencyNode i = i(constraintAnchor, 0);
            int f = constraintAnchor.f();
            ConstraintWidget r = r();
            if (r != null) {
                f = r.P.f();
            }
            if (i != null) {
                b(this.h, i, f);
            }
            DependencyNode i2 = i(constraintAnchor2, 0);
            int f2 = constraintAnchor2.f();
            ConstraintWidget s = s();
            if (s != null) {
                f2 = s.R.f();
            }
            if (i2 != null) {
                b(this.i, i2, -f2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.Q;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.S;
            DependencyNode i3 = i(constraintAnchor3, 1);
            int f3 = constraintAnchor3.f();
            ConstraintWidget r2 = r();
            if (r2 != null) {
                f3 = r2.Q.f();
            }
            if (i3 != null) {
                b(this.h, i3, f3);
            }
            DependencyNode i4 = i(constraintAnchor4, 1);
            int f4 = constraintAnchor4.f();
            ConstraintWidget s2 = s();
            if (s2 != null) {
                f4 = s2.S.f();
            }
            if (i4 != null) {
                b(this.i, i4, -f4);
            }
        }
        this.h.a = this;
        this.i.a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void e() {
        for (int i = 0; i < this.k.size(); i++) {
            ((WidgetRun) this.k.get(i)).e();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void f() {
        this.c = null;
        Iterator it2 = this.k.iterator();
        while (it2.hasNext()) {
            ((WidgetRun) it2.next()).f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public long j() {
        int size = this.k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            WidgetRun widgetRun = (WidgetRun) this.k.get(i);
            j = j + widgetRun.h.f + widgetRun.j() + widgetRun.i.f;
        }
        return j;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean m() {
        int size = this.k.size();
        for (int i = 0; i < size; i++) {
            if (!((WidgetRun) this.k.get(i)).m()) {
                return false;
            }
        }
        return true;
    }

    public final void q() {
        ConstraintWidget constraintWidget;
        int R;
        ConstraintWidget constraintWidget2 = this.b;
        ConstraintWidget N = constraintWidget2.N(this.f);
        while (true) {
            ConstraintWidget constraintWidget3 = N;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            }
            N = constraintWidget2.N(this.f);
        }
        this.b = constraintWidget;
        this.k.add(constraintWidget.P(this.f));
        ConstraintWidget L = constraintWidget.L(this.f);
        while (L != null) {
            this.k.add(L.P(this.f));
            L = L.L(this.f);
        }
        Iterator it2 = this.k.iterator();
        while (it2.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it2.next();
            int i = this.f;
            if (i == 0) {
                widgetRun.b.c = this;
            } else if (i == 1) {
                widgetRun.b.d = this;
            }
        }
        if (this.f == 0 && ((androidx.constraintlayout.core.widgets.d) this.b.M()).M1() && this.k.size() > 1) {
            ArrayList arrayList = this.k;
            this.b = ((WidgetRun) arrayList.get(arrayList.size() - 1)).b;
        }
        if (this.f == 0) {
            R = this.b.B();
        } else {
            R = this.b.R();
        }
        this.l = R;
    }

    public final ConstraintWidget r() {
        for (int i = 0; i < this.k.size(); i++) {
            WidgetRun widgetRun = (WidgetRun) this.k.get(i);
            if (widgetRun.b.U() != 8) {
                return widgetRun.b;
            }
        }
        return null;
    }

    public final ConstraintWidget s() {
        for (int size = this.k.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = (WidgetRun) this.k.get(size);
            if (widgetRun.b.U() != 8) {
                return widgetRun.b;
            }
        }
        return null;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ChainRun ");
        if (this.f == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb.append(str);
        Iterator it2 = this.k.iterator();
        while (it2.hasNext()) {
            sb.append("<");
            sb.append((WidgetRun) it2.next());
            sb.append("> ");
        }
        return sb.toString();
    }
}
