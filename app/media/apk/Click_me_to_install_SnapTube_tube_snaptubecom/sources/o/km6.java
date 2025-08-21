package o;

import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class km6 {
    public static int h;
    public WidgetRun c;
    public WidgetRun d;
    public int f;
    public int g;
    public int a = 0;
    public boolean b = false;
    public ArrayList e = new ArrayList();

    public km6(WidgetRun widgetRun, int i) {
        this.c = null;
        this.d = null;
        int i2 = h;
        this.f = i2;
        h = i2 + 1;
        this.c = widgetRun;
        this.d = widgetRun;
        this.g = i;
    }

    public void a(WidgetRun widgetRun) {
        this.e.add(widgetRun);
        this.d = widgetRun;
    }

    public long b(androidx.constraintlayout.core.widgets.d dVar, int i) {
        WidgetRun widgetRun;
        WidgetRun widgetRun2;
        WidgetRun widgetRun3;
        long j;
        int i2;
        DependencyNode dependencyNode;
        DependencyNode dependencyNode2;
        WidgetRun widgetRun4;
        WidgetRun widgetRun5 = this.c;
        long j2 = 0;
        if (widgetRun5 instanceof vj0) {
            if (((vj0) widgetRun5).f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(widgetRun5 instanceof androidx.constraintlayout.core.widgets.analyzer.c)) {
                return 0L;
            }
        } else if (!(widgetRun5 instanceof androidx.constraintlayout.core.widgets.analyzer.d)) {
            return 0L;
        }
        if (i == 0) {
            widgetRun = dVar.e;
        } else {
            widgetRun = dVar.f;
        }
        DependencyNode dependencyNode3 = widgetRun.h;
        if (i == 0) {
            widgetRun2 = dVar.e;
        } else {
            widgetRun2 = dVar.f;
        }
        DependencyNode dependencyNode4 = widgetRun2.i;
        boolean contains = widgetRun5.h.l.contains(dependencyNode3);
        boolean contains2 = this.c.i.l.contains(dependencyNode4);
        long j3 = this.c.j();
        if (contains && contains2) {
            long d = d(this.c.h, 0L);
            long c = c(this.c.i, 0L);
            long j4 = d - j3;
            WidgetRun widgetRun6 = this.c;
            int i3 = widgetRun6.i.f;
            if (j4 >= (-i3)) {
                j4 += i3;
            }
            int i4 = widgetRun6.h.f;
            long j5 = ((-c) - j3) - i4;
            if (j5 >= i4) {
                j5 -= i4;
            }
            float s = widgetRun6.b.s(i);
            if (s > 0.0f) {
                j2 = (((float) j5) / s) + (((float) j4) / (1.0f - s));
            }
            float f = (float) j2;
            long j6 = (f * s) + 0.5f + j3 + (f * (1.0f - s)) + 0.5f;
            j = widgetRun4.h.f + j6;
            i2 = this.c.i.f;
        } else if (contains) {
            return Math.max(d(this.c.h, dependencyNode2.f), this.c.h.f + j3);
        } else if (contains2) {
            return Math.max(-c(this.c.i, dependencyNode.f), (-this.c.i.f) + j3);
        } else {
            j = widgetRun3.h.f + this.c.j();
            i2 = this.c.i.f;
        }
        return j - i2;
    }

    public final long c(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.d;
        if (widgetRun instanceof androidx.constraintlayout.core.widgets.analyzer.b) {
            return j;
        }
        int size = dependencyNode.k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            nk1 nk1Var = (nk1) dependencyNode.k.get(i);
            if (nk1Var instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) nk1Var;
                if (dependencyNode2.d != widgetRun) {
                    j2 = Math.min(j2, c(dependencyNode2, dependencyNode2.f + j));
                }
            }
        }
        if (dependencyNode == widgetRun.i) {
            long j3 = j - widgetRun.j();
            return Math.min(Math.min(j2, c(widgetRun.h, j3)), j3 - widgetRun.h.f);
        }
        return j2;
    }

    public final long d(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.d;
        if (widgetRun instanceof androidx.constraintlayout.core.widgets.analyzer.b) {
            return j;
        }
        int size = dependencyNode.k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            nk1 nk1Var = (nk1) dependencyNode.k.get(i);
            if (nk1Var instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) nk1Var;
                if (dependencyNode2.d != widgetRun) {
                    j2 = Math.max(j2, d(dependencyNode2, dependencyNode2.f + j));
                }
            }
        }
        if (dependencyNode == widgetRun.h) {
            long j3 = j + widgetRun.j();
            return Math.max(Math.max(j2, d(widgetRun.i, j3)), j3 - widgetRun.i.f);
        }
        return j2;
    }
}
