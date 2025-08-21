package o;

import androidx.lifecycle.LiveData;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public class xp4 extends cz4 {
    public vq6 l = new vq6();

    /* loaded from: classes.dex */
    public static class a implements rd5 {
        public final LiveData a;
        public final rd5 b;
        public int c = -1;

        public a(LiveData liveData, rd5 rd5Var) {
            this.a = liveData;
            this.b = rd5Var;
        }

        public void a() {
            this.a.j(this);
        }

        public void b() {
            this.a.n(this);
        }

        @Override // o.rd5
        public void onChanged(Object obj) {
            if (this.c != this.a.g()) {
                this.c = this.a.g();
                this.b.onChanged(obj);
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void k() {
        Iterator it2 = this.l.iterator();
        while (it2.hasNext()) {
            ((a) ((Map.Entry) it2.next()).getValue()).a();
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void l() {
        Iterator it2 = this.l.iterator();
        while (it2.hasNext()) {
            ((a) ((Map.Entry) it2.next()).getValue()).b();
        }
    }

    public void q(LiveData liveData, rd5 rd5Var) {
        if (liveData != null) {
            a aVar = new a(liveData, rd5Var);
            a aVar2 = (a) this.l.f(liveData, aVar);
            if (aVar2 != null && aVar2.b != rd5Var) {
                throw new IllegalArgumentException("This source was already added with the different observer");
            }
            if (aVar2 == null && h()) {
                aVar.a();
                return;
            }
            return;
        }
        throw new NullPointerException("source cannot be null");
    }

    public void r(LiveData liveData) {
        a aVar = (a) this.l.g(liveData);
        if (aVar != null) {
            aVar.b();
        }
    }
}
