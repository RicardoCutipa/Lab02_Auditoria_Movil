package o;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class g67 {
    public final List a;
    public PointF b;
    public boolean c;

    public g67(PointF pointF, boolean z, List list) {
        this.b = pointF;
        this.c = z;
        this.a = new ArrayList(list);
    }

    public List a() {
        return this.a;
    }

    public PointF b() {
        return this.b;
    }

    public void c(g67 g67Var, g67 g67Var2, float f) {
        boolean z;
        if (this.b == null) {
            this.b = new PointF();
        }
        if (!g67Var.d() && !g67Var2.d()) {
            z = false;
        } else {
            z = true;
        }
        this.c = z;
        if (g67Var.a().size() != g67Var2.a().size()) {
            ib4.c("Curves must have the same number of control points. Shape 1: " + g67Var.a().size() + "\tShape 2: " + g67Var2.a().size());
        }
        int min = Math.min(g67Var.a().size(), g67Var2.a().size());
        if (this.a.size() < min) {
            for (int size = this.a.size(); size < min; size++) {
                this.a.add(new t81());
            }
        } else if (this.a.size() > min) {
            for (int size2 = this.a.size() - 1; size2 >= min; size2--) {
                List list = this.a;
                list.remove(list.size() - 1);
            }
        }
        PointF b = g67Var.b();
        PointF b2 = g67Var2.b();
        f(bu4.i(b.x, b2.x, f), bu4.i(b.y, b2.y, f));
        for (int size3 = this.a.size() - 1; size3 >= 0; size3--) {
            t81 t81Var = (t81) g67Var.a().get(size3);
            t81 t81Var2 = (t81) g67Var2.a().get(size3);
            PointF a = t81Var.a();
            PointF b3 = t81Var.b();
            PointF c = t81Var.c();
            PointF a2 = t81Var2.a();
            PointF b4 = t81Var2.b();
            PointF c2 = t81Var2.c();
            ((t81) this.a.get(size3)).d(bu4.i(a.x, a2.x, f), bu4.i(a.y, a2.y, f));
            ((t81) this.a.get(size3)).e(bu4.i(b3.x, b4.x, f), bu4.i(b3.y, b4.y, f));
            ((t81) this.a.get(size3)).f(bu4.i(c.x, c2.x, f), bu4.i(c.y, c2.y, f));
        }
    }

    public boolean d() {
        return this.c;
    }

    public void e(boolean z) {
        this.c = z;
    }

    public void f(float f, float f2) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f, f2);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.a.size() + "closed=" + this.c + '}';
    }

    public g67() {
        this.a = new ArrayList();
    }
}
