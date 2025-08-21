package o;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class g29 {
    public static int g;
    public int b;
    public int d;
    public ArrayList a = new ArrayList();
    public boolean c = false;
    public ArrayList e = null;
    public int f = -1;

    /* loaded from: classes.dex */
    public class a {
        public WeakReference a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        public a(ConstraintWidget constraintWidget, androidx.constraintlayout.core.c cVar, int i) {
            this.a = new WeakReference(constraintWidget);
            this.b = cVar.x(constraintWidget.P);
            this.c = cVar.x(constraintWidget.Q);
            this.d = cVar.x(constraintWidget.R);
            this.e = cVar.x(constraintWidget.S);
            this.f = cVar.x(constraintWidget.T);
            this.g = i;
        }
    }

    public g29(int i) {
        int i2 = g;
        g = i2 + 1;
        this.b = i2;
        this.d = i;
    }

    public boolean a(ConstraintWidget constraintWidget) {
        if (this.a.contains(constraintWidget)) {
            return false;
        }
        this.a.add(constraintWidget);
        return true;
    }

    public void b(ArrayList arrayList) {
        int size = this.a.size();
        if (this.f != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                g29 g29Var = (g29) arrayList.get(i);
                if (this.f == g29Var.b) {
                    g(this.d, g29Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.d;
    }

    public final String e() {
        int i = this.d;
        if (i == 0) {
            return "Horizontal";
        }
        if (i == 1) {
            return "Vertical";
        }
        if (i == 2) {
            return "Both";
        }
        return "Unknown";
    }

    public int f(androidx.constraintlayout.core.c cVar, int i) {
        if (this.a.size() == 0) {
            return 0;
        }
        return j(cVar, this.a, i);
    }

    public void g(int i, g29 g29Var) {
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            ConstraintWidget constraintWidget = (ConstraintWidget) it2.next();
            g29Var.a(constraintWidget);
            if (i == 0) {
                constraintWidget.Q0 = g29Var.c();
            } else {
                constraintWidget.R0 = g29Var.c();
            }
        }
        this.f = g29Var.b;
    }

    public void h(boolean z) {
        this.c = z;
    }

    public void i(int i) {
        this.d = i;
    }

    public final int j(androidx.constraintlayout.core.c cVar, ArrayList arrayList, int i) {
        int x;
        int x2;
        androidx.constraintlayout.core.widgets.d dVar = (androidx.constraintlayout.core.widgets.d) ((ConstraintWidget) arrayList.get(0)).M();
        cVar.D();
        dVar.g(cVar, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ConstraintWidget) arrayList.get(i2)).g(cVar, false);
        }
        if (i == 0 && dVar.f1 > 0) {
            androidx.constraintlayout.core.widgets.b.b(dVar, cVar, arrayList, 0);
        }
        if (i == 1 && dVar.g1 > 0) {
            androidx.constraintlayout.core.widgets.b.b(dVar, cVar, arrayList, 1);
        }
        try {
            cVar.z();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.e = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.e.add(new a((ConstraintWidget) arrayList.get(i3), cVar, i));
        }
        if (i == 0) {
            x = cVar.x(dVar.P);
            x2 = cVar.x(dVar.R);
            cVar.D();
        } else {
            x = cVar.x(dVar.Q);
            x2 = cVar.x(dVar.S);
            cVar.D();
        }
        return x2 - x;
    }

    public String toString() {
        Iterator it2;
        String str = e() + " [" + this.b + "] <";
        while (this.a.iterator().hasNext()) {
            str = str + " " + ((ConstraintWidget) it2.next()).v();
        }
        return str + " >";
    }
}
