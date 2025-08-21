package o;

import android.view.View;
import com.iab.omid.library.vungle.adsession.AdSessionContextType;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
/* loaded from: classes2.dex */
public class se9 extends gc {
    public final kc a;
    public final ic b;
    public final uh9 c;
    public af9 d;
    public AdSessionStatePublisher e;
    public boolean f;
    public boolean g;
    public final String h;
    public boolean i;
    public boolean j;

    public se9(ic icVar, kc kcVar) {
        this(icVar, kcVar, UUID.randomUUID().toString());
    }

    @Override // o.gc
    public void b() {
        if (this.g) {
            return;
        }
        this.d.clear();
        u();
        this.g = true;
        p().q();
        qg9.e().d(this);
        p().l();
        this.e = null;
    }

    @Override // o.gc
    public void c(View view) {
        if (this.g || j() == view) {
            return;
        }
        i(view);
        p().a();
        f(view);
    }

    @Override // o.gc
    public void d() {
        if (!this.f && this.e != null) {
            this.f = true;
            qg9.e().f(this);
            this.e.b(ii9.d().c());
            this.e.e(ue9.a().c());
            this.e.h(this, this.a);
        }
    }

    public final void e() {
        if (!this.i) {
            return;
        }
        throw new IllegalStateException("Impression event can only be sent once");
    }

    public final void f(View view) {
        Collection<se9> c = qg9.e().c();
        if (c != null && !c.isEmpty()) {
            for (se9 se9Var : c) {
                if (se9Var != this && se9Var.j() == view) {
                    se9Var.d.clear();
                }
            }
        }
    }

    public void g(List list) {
        if (l()) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                View view = (View) ((af9) it2.next()).get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            throw null;
        }
    }

    public final void h() {
        if (!this.j) {
            return;
        }
        throw new IllegalStateException("Loaded event can only be sent once");
    }

    public final void i(View view) {
        this.d = new af9(view);
    }

    public View j() {
        return (View) this.d.get();
    }

    public List k() {
        return this.c.a();
    }

    public boolean l() {
        return false;
    }

    public boolean m() {
        if (this.f && !this.g) {
            return true;
        }
        return false;
    }

    public boolean n() {
        return this.g;
    }

    public String o() {
        return this.h;
    }

    public AdSessionStatePublisher p() {
        return this.e;
    }

    public boolean q() {
        return this.b.b();
    }

    public boolean r() {
        return this.f;
    }

    public void s() {
        e();
        p().r();
        this.i = true;
    }

    public void t() {
        h();
        p().t();
        this.j = true;
    }

    public void u() {
        if (this.g) {
            return;
        }
        this.c.b();
    }

    public se9(ic icVar, kc kcVar, String str) {
        this.c = new uh9();
        this.f = false;
        this.g = false;
        this.b = icVar;
        this.a = kcVar;
        this.h = str;
        i(null);
        this.e = (kcVar.c() == AdSessionContextType.HTML || kcVar.c() == AdSessionContextType.JAVASCRIPT) ? new we9(str, kcVar.j()) : new of9(str, kcVar.f(), kcVar.g());
        this.e.u();
        qg9.e().b(this);
        this.e.g(icVar);
    }
}
