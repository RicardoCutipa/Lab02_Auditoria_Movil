package o;

import androidx.recyclerview.widget.g;
import java.util.Collection;
import java.util.Iterator;
/* loaded from: classes.dex */
public abstract class gc5 {

    /* loaded from: classes.dex */
    public static final class a extends g.b {
        public final /* synthetic */ fc5 a;
        public final /* synthetic */ fc5 b;
        public final /* synthetic */ g.f c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        public a(fc5 fc5Var, fc5 fc5Var2, g.f fVar, int i, int i2) {
            this.a = fc5Var;
            this.b = fc5Var2;
            this.c = fVar;
            this.d = i;
            this.e = i2;
        }

        @Override // androidx.recyclerview.widget.g.b
        public boolean areContentsTheSame(int i, int i2) {
            Object e = this.a.e(i);
            Object e2 = this.b.e(i2);
            if (e == e2) {
                return true;
            }
            return this.c.areContentsTheSame(e, e2);
        }

        @Override // androidx.recyclerview.widget.g.b
        public boolean areItemsTheSame(int i, int i2) {
            Object e = this.a.e(i);
            Object e2 = this.b.e(i2);
            if (e == e2) {
                return true;
            }
            return this.c.areItemsTheSame(e, e2);
        }

        @Override // androidx.recyclerview.widget.g.b
        public Object getChangePayload(int i, int i2) {
            Object e = this.a.e(i);
            Object e2 = this.b.e(i2);
            if (e == e2) {
                return Boolean.TRUE;
            }
            return this.c.getChangePayload(e, e2);
        }

        @Override // androidx.recyclerview.widget.g.b
        public int getNewListSize() {
            return this.e;
        }

        @Override // androidx.recyclerview.widget.g.b
        public int getOldListSize() {
            return this.d;
        }
    }

    public static final ec5 a(fc5 fc5Var, fc5 fc5Var2, g.f fVar) {
        cr3.f(fc5Var, "<this>");
        cr3.f(fc5Var2, "newList");
        cr3.f(fVar, "diffCallback");
        a aVar = new a(fc5Var, fc5Var2, fVar, fc5Var.b(), fc5Var2.b());
        boolean z = true;
        g.e c = androidx.recyclerview.widget.g.c(aVar, true);
        cr3.e(c, "NullPaddedList<T>.comput…    },\n        true\n    )");
        pp3 p = tb6.p(0, fc5Var.b());
        if (!(p instanceof Collection) || !((Collection) p).isEmpty()) {
            Iterator it2 = p.iterator();
            while (it2.hasNext()) {
                if (c.b(((lp3) it2).a()) != -1) {
                    break;
                }
            }
        }
        z = false;
        return new ec5(c, z);
    }

    public static final void b(fc5 fc5Var, c44 c44Var, fc5 fc5Var2, ec5 ec5Var) {
        cr3.f(fc5Var, "<this>");
        cr3.f(c44Var, "callback");
        cr3.f(fc5Var2, "newList");
        cr3.f(ec5Var, "diffResult");
        if (ec5Var.b()) {
            ck5.a.a(fc5Var, fc5Var2, c44Var, ec5Var);
        } else {
            ko1.a.b(c44Var, fc5Var, fc5Var2);
        }
    }

    public static final int c(fc5 fc5Var, ec5 ec5Var, fc5 fc5Var2, int i) {
        int b;
        cr3.f(fc5Var, "<this>");
        cr3.f(ec5Var, "diffResult");
        cr3.f(fc5Var2, "newList");
        if (!ec5Var.b()) {
            return tb6.k(i, tb6.p(0, fc5Var2.a()));
        }
        int c = i - fc5Var.c();
        int b2 = fc5Var.b();
        if (c >= 0 && c < b2) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                int i4 = i2 / 2;
                int i5 = 1;
                if (i2 % 2 == 1) {
                    i5 = -1;
                }
                int i6 = (i4 * i5) + c;
                if (i6 >= 0 && i6 < fc5Var.b() && (b = ec5Var.a().b(i6)) != -1) {
                    return b + fc5Var2.c();
                }
                if (i3 > 29) {
                    break;
                }
                i2 = i3;
            }
        }
        return tb6.k(i, tb6.p(0, fc5Var2.a()));
    }
}
