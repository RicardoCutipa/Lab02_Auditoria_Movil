package o;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.Lifecycle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class pq4 {
    public final Runnable a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final Map c = new HashMap();

    /* loaded from: classes.dex */
    public static class a {
        public final Lifecycle a;
        public androidx.lifecycle.g b;

        public a(Lifecycle lifecycle, androidx.lifecycle.g gVar) {
            this.a = lifecycle;
            this.b = gVar;
            lifecycle.a(gVar);
        }

        public void a() {
            this.a.d(this.b);
            this.b = null;
        }
    }

    public pq4(Runnable runnable) {
        this.a = runnable;
    }

    public void c(wq4 wq4Var) {
        this.b.add(wq4Var);
        this.a.run();
    }

    public void d(final wq4 wq4Var, j24 j24Var) {
        c(wq4Var);
        Lifecycle lifecycle = j24Var.getLifecycle();
        a aVar = (a) this.c.remove(wq4Var);
        if (aVar != null) {
            aVar.a();
        }
        this.c.put(wq4Var, new a(lifecycle, new androidx.lifecycle.g() { // from class: o.oq4
            @Override // androidx.lifecycle.g
            public final void onStateChanged(j24 j24Var2, Lifecycle.Event event) {
                pq4.this.f(wq4Var, j24Var2, event);
            }
        }));
    }

    public void e(final wq4 wq4Var, j24 j24Var, final Lifecycle.State state) {
        Lifecycle lifecycle = j24Var.getLifecycle();
        a aVar = (a) this.c.remove(wq4Var);
        if (aVar != null) {
            aVar.a();
        }
        this.c.put(wq4Var, new a(lifecycle, new androidx.lifecycle.g() { // from class: o.nq4
            @Override // androidx.lifecycle.g
            public final void onStateChanged(j24 j24Var2, Lifecycle.Event event) {
                pq4.this.g(state, wq4Var, j24Var2, event);
            }
        }));
    }

    public final /* synthetic */ void f(wq4 wq4Var, j24 j24Var, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            l(wq4Var);
        }
    }

    public final /* synthetic */ void g(Lifecycle.State state, wq4 wq4Var, j24 j24Var, Lifecycle.Event event) {
        if (event == Lifecycle.Event.upTo(state)) {
            c(wq4Var);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            l(wq4Var);
        } else if (event == Lifecycle.Event.downFrom(state)) {
            this.b.remove(wq4Var);
            this.a.run();
        }
    }

    public void h(Menu menu, MenuInflater menuInflater) {
        Iterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            ((wq4) it2.next()).onCreateMenu(menu, menuInflater);
        }
    }

    public void i(Menu menu) {
        Iterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            ((wq4) it2.next()).onMenuClosed(menu);
        }
    }

    public boolean j(MenuItem menuItem) {
        Iterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            if (((wq4) it2.next()).onMenuItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void k(Menu menu) {
        Iterator it2 = this.b.iterator();
        while (it2.hasNext()) {
            ((wq4) it2.next()).onPrepareMenu(menu);
        }
    }

    public void l(wq4 wq4Var) {
        this.b.remove(wq4Var);
        a aVar = (a) this.c.remove(wq4Var);
        if (aVar != null) {
            aVar.a();
        }
        this.a.run();
    }
}
