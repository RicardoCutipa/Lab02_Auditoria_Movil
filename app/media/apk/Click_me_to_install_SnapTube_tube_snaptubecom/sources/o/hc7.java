package o;

import com.snaptube.util.ProductionEnv;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes3.dex */
public class hc7 extends cz4 {
    public final AtomicBoolean l;
    public final List m;

    /* loaded from: classes3.dex */
    public class a implements rd5 {
        public final /* synthetic */ rd5 a;

        public a(rd5 rd5Var) {
            this.a = rd5Var;
        }

        @Override // o.rd5
        public void onChanged(Object obj) {
            if (hc7.this.l.get()) {
                this.a.onChanged(obj);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public rd5 a;
        public rd5 b;

        public b(rd5 rd5Var, rd5 rd5Var2) {
            this.a = rd5Var;
            this.b = rd5Var2;
        }
    }

    public hc7(Object obj) {
        super(obj);
        this.l = new AtomicBoolean(false);
        this.m = new LinkedList();
    }

    @Override // androidx.lifecycle.LiveData
    public void i(j24 j24Var, rd5 rd5Var) {
        if (h()) {
            ProductionEnv.w("SingleLiveEvent", "Multiple observers registered but only one will be notified of changes.");
        }
        a aVar = new a(rd5Var);
        this.m.add(new b(rd5Var, aVar));
        super.i(j24Var, aVar);
    }

    @Override // androidx.lifecycle.LiveData
    public void n(rd5 rd5Var) {
        b r = r(rd5Var);
        if (r != null) {
            super.n(r.b);
            this.m.remove(r);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void o(j24 j24Var) {
        super.o(j24Var);
        this.m.clear();
    }

    @Override // o.cz4, androidx.lifecycle.LiveData
    public void p(Object obj) {
        this.l.set(true);
        super.p(obj);
        this.l.set(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final o.hc7.b r(o.rd5 r4) {
        /*
            r3 = this;
            java.util.List r0 = r3.m
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r0.next()
            o.hc7$b r1 = (o.hc7.b) r1
            o.rd5 r2 = r1.a
            if (r2 == r4) goto L1a
            o.rd5 r2 = r1.b
            if (r2 != r4) goto L6
        L1a:
            return r1
        L1b:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o.hc7.r(o.rd5):o.hc7$b");
    }

    public hc7() {
        this.l = new AtomicBoolean(false);
        this.m = new LinkedList();
    }
}
