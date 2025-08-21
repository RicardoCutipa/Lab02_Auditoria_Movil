package o;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o.ve9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class l98 implements ve9.a {
    public static l98 i = new l98();
    public static Handler j = new Handler(Looper.getMainLooper());
    public static Handler k = null;
    public static final Runnable l = new b();
    public static final Runnable m = new c();
    public int b;
    public long h;
    public List a = new ArrayList();
    public boolean c = false;
    public final List d = new ArrayList();
    public ye9 f = new ye9();
    public sf9 e = new sf9();
    public uf9 g = new uf9(new jg9());

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l98.this.g.c();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            l98.p().u();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (l98.k != null) {
                l98.k.post(l98.l);
                l98.k.postDelayed(l98.m, 200L);
            }
        }
    }

    public static l98 p() {
        return i;
    }

    @Override // o.ve9.a
    public void a(View view, ve9 ve9Var, JSONObject jSONObject, boolean z) {
        com.iab.omid.library.vungle.walking.c m2;
        boolean z2;
        if (!fi9.f(view) || (m2 = this.f.m(view)) == com.iab.omid.library.vungle.walking.c.UNDERLYING_VIEW) {
            return;
        }
        JSONObject a2 = ve9Var.a(view);
        sg9.j(jSONObject, a2);
        if (!j(view, a2)) {
            boolean g = g(view, a2);
            if (!z && !g) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (this.c && m2 == com.iab.omid.library.vungle.walking.c.OBSTRUCTION_VIEW && !z2) {
                this.d.add(new af9(view));
            }
            e(view, ve9Var, a2, m2, z2);
        }
        this.b++;
    }

    public final void d(long j2) {
        if (this.a.size() > 0) {
            Iterator it2 = this.a.iterator();
            if (it2.hasNext()) {
                j58.a(it2.next());
                TimeUnit.NANOSECONDS.toMillis(j2);
                throw null;
            }
        }
    }

    public final void e(View view, ve9 ve9Var, JSONObject jSONObject, com.iab.omid.library.vungle.walking.c cVar, boolean z) {
        boolean z2;
        if (cVar == com.iab.omid.library.vungle.walking.c.PARENT_VIEW) {
            z2 = true;
        } else {
            z2 = false;
        }
        ve9Var.a(view, jSONObject, this, z2, z);
    }

    public final void f(String str, View view, JSONObject jSONObject) {
        ve9 b2 = this.e.b();
        String g = this.f.g(str);
        if (g != null) {
            JSONObject a2 = b2.a(view);
            sg9.g(a2, str);
            sg9.o(a2, g);
            sg9.j(jSONObject, a2);
        }
    }

    public final boolean g(View view, JSONObject jSONObject) {
        this.f.i(view);
        return false;
    }

    public final boolean j(View view, JSONObject jSONObject) {
        String j2 = this.f.j(view);
        if (j2 != null) {
            sg9.g(jSONObject, j2);
            sg9.f(jSONObject, Boolean.valueOf(this.f.p(view)));
            sg9.n(jSONObject, Boolean.valueOf(this.f.l(j2)));
            this.f.n();
            return true;
        }
        return false;
    }

    public final void l() {
        d(vh9.b() - this.h);
    }

    public final void m() {
        this.b = 0;
        this.d.clear();
        this.c = false;
        Iterator it2 = qg9.e().a().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (((se9) it2.next()).l()) {
                this.c = true;
                break;
            }
        }
        this.h = vh9.b();
    }

    public void n() {
        this.f.o();
        long b2 = vh9.b();
        ve9 a2 = this.e.a();
        if (this.f.h().size() > 0) {
            Iterator it2 = this.f.h().iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                JSONObject a3 = a2.a(null);
                f(str, this.f.a(str), a3);
                sg9.m(a3);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                this.g.b(a3, hashSet, b2);
            }
        }
        if (this.f.k().size() > 0) {
            JSONObject a4 = a2.a(null);
            e(null, a2, a4, com.iab.omid.library.vungle.walking.c.PARENT_VIEW, false);
            sg9.m(a4);
            this.g.d(a4, this.f.k(), b2);
            if (this.c) {
                for (se9 se9Var : qg9.e().a()) {
                    se9Var.g(this.d);
                }
            }
        } else {
            this.g.c();
        }
        this.f.d();
    }

    public void o() {
        t();
    }

    public void q() {
        r();
    }

    public final void r() {
        if (k == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            k = handler;
            handler.post(l);
            k.postDelayed(m, 200L);
        }
    }

    public void s() {
        o();
        this.a.clear();
        j.post(new a());
    }

    public final void t() {
        Handler handler = k;
        if (handler != null) {
            handler.removeCallbacks(m);
            k = null;
        }
    }

    public final void u() {
        m();
        n();
        l();
        ki9.f().a();
    }
}
