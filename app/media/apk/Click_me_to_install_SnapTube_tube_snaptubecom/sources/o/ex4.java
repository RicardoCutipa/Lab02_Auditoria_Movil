package o;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o.cv4;
import o.qc1;
/* loaded from: classes.dex */
public class ex4 implements cv4 {
    public final List a;
    public final g06 b;

    /* loaded from: classes.dex */
    public static class a implements qc1, qc1.a {
        public final List a;
        public final g06 b;
        public int c;
        public Priority d;
        public qc1.a e;
        public List f;
        public boolean g;

        public a(List list, g06 g06Var) {
            this.b = g06Var;
            w16.c(list);
            this.a = list;
            this.c = 0;
        }

        @Override // o.qc1
        public Class a() {
            return ((qc1) this.a.get(0)).a();
        }

        @Override // o.qc1
        public void b() {
            List list = this.f;
            if (list != null) {
                this.b.b(list);
            }
            this.f = null;
            for (qc1 qc1Var : this.a) {
                qc1Var.b();
            }
        }

        @Override // o.qc1.a
        public void c(Exception exc) {
            ((List) w16.d(this.f)).add(exc);
            g();
        }

        @Override // o.qc1
        public void cancel() {
            this.g = true;
            for (qc1 qc1Var : this.a) {
                qc1Var.cancel();
            }
        }

        @Override // o.qc1
        public void d(Priority priority, qc1.a aVar) {
            this.d = priority;
            this.e = aVar;
            this.f = (List) this.b.a();
            ((qc1) this.a.get(this.c)).d(priority, this);
            if (this.g) {
                cancel();
            }
        }

        @Override // o.qc1
        public DataSource e() {
            return ((qc1) this.a.get(0)).e();
        }

        @Override // o.qc1.a
        public void f(Object obj) {
            if (obj != null) {
                this.e.f(obj);
            } else {
                g();
            }
        }

        public final void g() {
            if (this.g) {
                return;
            }
            if (this.c < this.a.size() - 1) {
                this.c++;
                d(this.d, this.e);
                return;
            }
            w16.d(this.f);
            this.e.c(new GlideException("Fetch failed", new ArrayList(this.f)));
        }
    }

    public ex4(List list, g06 g06Var) {
        this.a = list;
        this.b = g06Var;
    }

    @Override // o.cv4
    public boolean a(Object obj) {
        for (cv4 cv4Var : this.a) {
            if (cv4Var.a(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // o.cv4
    public cv4.a b(Object obj, int i, int i2, pj5 pj5Var) {
        cv4.a b;
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(size);
        yx3 yx3Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            cv4 cv4Var = (cv4) this.a.get(i3);
            if (cv4Var.a(obj) && (b = cv4Var.b(obj, i, i2, pj5Var)) != null) {
                yx3Var = b.a;
                arrayList.add(b.c);
            }
        }
        if (arrayList.isEmpty() || yx3Var == null) {
            return null;
        }
        return new cv4.a(yx3Var, new a(arrayList, this.b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.a.toArray()) + '}';
    }
}
