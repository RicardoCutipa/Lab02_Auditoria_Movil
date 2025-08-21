package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.List;
import o.nk1;
/* loaded from: classes.dex */
public class DependencyNode implements nk1 {
    public WidgetRun d;
    public int f;
    public int g;
    public nk1 a = null;
    public boolean b = false;
    public boolean c = false;
    public Type e = Type.UNKNOWN;
    public int h = 1;
    public a i = null;
    public boolean j = false;
    public List k = new ArrayList();
    public List l = new ArrayList();

    /* loaded from: classes.dex */
    public enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.d = widgetRun;
    }

    @Override // o.nk1
    public void a(nk1 nk1Var) {
        for (DependencyNode dependencyNode : this.l) {
            if (!dependencyNode.j) {
                return;
            }
        }
        this.c = true;
        nk1 nk1Var2 = this.a;
        if (nk1Var2 != null) {
            nk1Var2.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        DependencyNode dependencyNode2 = null;
        int i = 0;
        for (DependencyNode dependencyNode3 : this.l) {
            if (!(dependencyNode3 instanceof a)) {
                i++;
                dependencyNode2 = dependencyNode3;
            }
        }
        if (dependencyNode2 != null && i == 1 && dependencyNode2.j) {
            a aVar = this.i;
            if (aVar != null) {
                if (aVar.j) {
                    this.f = this.h * aVar.g;
                } else {
                    return;
                }
            }
            d(dependencyNode2.g + this.f);
        }
        nk1 nk1Var3 = this.a;
        if (nk1Var3 != null) {
            nk1Var3.a(this);
        }
    }

    public void b(nk1 nk1Var) {
        this.k.add(nk1Var);
        if (this.j) {
            nk1Var.a(nk1Var);
        }
    }

    public void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (nk1 nk1Var : this.k) {
            nk1Var.a(nk1Var);
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.v());
        sb.append(":");
        sb.append(this.e);
        sb.append("(");
        if (this.j) {
            obj = Integer.valueOf(this.g);
        } else {
            obj = "unresolved";
        }
        sb.append(obj);
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
