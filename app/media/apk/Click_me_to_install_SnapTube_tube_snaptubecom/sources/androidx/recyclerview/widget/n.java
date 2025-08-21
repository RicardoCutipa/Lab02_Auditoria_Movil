package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.g;
import java.util.List;
/* loaded from: classes.dex */
public abstract class n extends RecyclerView.Adapter {
    public final d a;
    public final d.b b;

    /* loaded from: classes.dex */
    public class a implements d.b {
        public a() {
        }

        @Override // androidx.recyclerview.widget.d.b
        public void onCurrentListChanged(List list, List list2) {
            n.this.j(list, list2);
        }
    }

    public n(g.f fVar) {
        a aVar = new a();
        this.b = aVar;
        d dVar = new d(new b(this), new c.a(fVar).a());
        this.a = dVar;
        dVar.a(aVar);
    }

    public Object getItem(int i) {
        return this.a.b().get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.b().size();
    }

    public List i() {
        return this.a.b();
    }

    public void j(List list, List list2) {
    }

    public void k(List list) {
        this.a.e(list);
    }

    public void l(List list, Runnable runnable) {
        this.a.f(list, runnable);
    }
}
