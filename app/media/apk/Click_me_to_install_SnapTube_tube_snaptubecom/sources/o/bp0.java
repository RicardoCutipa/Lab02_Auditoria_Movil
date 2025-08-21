package o;

import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public final class bp0 {
    public static final a d = new a(null);
    public final int a;
    public final ArrayList b;
    public int c = -1;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final bp0 a(List list) {
            cr3.f(list, "list");
            bp0 bp0Var = new bp0(list.size());
            for (Object obj : list) {
                bp0Var.a(obj);
            }
            return bp0Var;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public bp0(int i) {
        this.a = i;
        this.b = new ArrayList(i);
    }

    public final void a(Object obj) {
        if (c()) {
            ProductionEnv.d("CircularQueue", "Queue is full. Unable to enqueue item: " + obj);
            return;
        }
        this.b.add(obj);
        ProductionEnv.d("CircularQueue", "Enqueued item: " + obj);
    }

    public final Object b() {
        int i = (this.c + 1) % this.a;
        this.c = i;
        return this.b.get(i);
    }

    public final boolean c() {
        if (this.b.size() == this.a) {
            return true;
        }
        return false;
    }
}
