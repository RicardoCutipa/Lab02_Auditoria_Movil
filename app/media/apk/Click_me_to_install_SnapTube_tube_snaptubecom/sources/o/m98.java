package o;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o.ef9;
import o.hf9;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class m98 implements ef9.a {
    public static m98 i = new m98();
    public static Handler j = new Handler(Looper.getMainLooper());
    public static Handler k = null;
    public static final Runnable l = new b();
    public static final Runnable m = new c();
    public int b;
    public long h;
    public List a = new ArrayList();
    public boolean c = false;
    public final List d = new ArrayList();
    public hf9 f = new hf9();
    public zf9 e = new zf9();
    public bg9 g = new bg9(new og9());

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m98.this.g.c();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            m98.p().u();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (m98.k != null) {
                m98.k.post(m98.l);
                m98.k.postDelayed(m98.m, 200L);
            }
        }
    }

    public static m98 p() {
        return i;
    }

    @Override // o.ef9.a
    public void a(View view, ef9 ef9Var, JSONObject jSONObject, boolean z) {
        com.iab.omid.library.mmadbridge.walking.c m2;
        boolean z2;
        if (!ei9.d(view) || (m2 = this.f.m(view)) == com.iab.omid.library.mmadbridge.walking.c.UNDERLYING_VIEW) {
            return;
        }
        JSONObject a2 = ef9Var.a(view);
        ng9.j(jSONObject, a2);
        if (!j(view, a2)) {
            boolean g = g(view, a2);
            if (!z && !g) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (this.c && m2 == com.iab.omid.library.mmadbridge.walking.c.OBSTRUCTION_VIEW && !z2) {
                this.d.add(new jf9(view));
            }
            e(view, ef9Var, a2, m2, z2);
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

    public final void e(View view, ef9 ef9Var, JSONObject jSONObject, com.iab.omid.library.mmadbridge.walking.c cVar, boolean z) {
        boolean z2;
        if (cVar == com.iab.omid.library.mmadbridge.walking.c.PARENT_VIEW) {
            z2 = true;
        } else {
            z2 = false;
        }
        ef9Var.a(view, jSONObject, this, z2, z);
    }

    public final void f(String str, View view, JSONObject jSONObject) {
        ef9 b2 = this.e.b();
        String g = this.f.g(str);
        if (g != null) {
            JSONObject a2 = b2.a(view);
            ng9.g(a2, str);
            ng9.n(a2, g);
            ng9.j(jSONObject, a2);
        }
    }

    public final boolean g(View view, JSONObject jSONObject) {
        hf9.a j2 = this.f.j(view);
        if (j2 != null) {
            ng9.i(jSONObject, j2);
            return true;
        }
        return false;
    }

    public final boolean j(View view, JSONObject jSONObject) {
        String k2 = this.f.k(view);
        if (k2 != null) {
            ng9.g(jSONObject, k2);
            ng9.f(jSONObject, Boolean.valueOf(this.f.o(view)));
            this.f.l();
            return true;
        }
        return false;
    }

    public final void l() {
        d(sh9.b() - this.h);
    }

    public final void m() {
        this.b = 0;
        this.d.clear();
        this.c = false;
        Iterator it2 = lg9.e().a().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (((bf9) it2.next()).s()) {
                this.c = true;
                break;
            }
        }
        this.h = sh9.b();
    }

    public void n() {
        this.f.n();
        long b2 = sh9.b();
        ef9 a2 = this.e.a();
        if (this.f.h().size() > 0) {
            Iterator it2 = this.f.h().iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                JSONObject a3 = a2.a(null);
                f(str, this.f.a(str), a3);
                ng9.m(a3);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                this.g.b(a3, hashSet, b2);
            }
        }
        if (this.f.i().size() > 0) {
            JSONObject a4 = a2.a(null);
            e(null, a2, a4, com.iab.omid.library.mmadbridge.walking.c.PARENT_VIEW, false);
            ng9.m(a4);
            this.g.d(a4, this.f.i(), b2);
            if (this.c) {
                for (bf9 bf9Var : lg9.e().a()) {
                    bf9Var.k(this.d);
                }
            }
        } else {
            this.g.c();
        }
        this.f.c();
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
    }
}
