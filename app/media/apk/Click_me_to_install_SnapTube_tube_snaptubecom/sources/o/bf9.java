package o;

import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContextType;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class bf9 extends hc {
    public static final Pattern k = Pattern.compile("^[a-zA-Z0-9 ]+$");
    public final lc a;
    public final jc b;
    public jf9 d;
    public AdSessionStatePublisher e;
    public boolean i;
    public boolean j;
    public final List c = new ArrayList();
    public boolean f = false;
    public boolean g = false;
    public final String h = UUID.randomUUID().toString();

    public bf9(jc jcVar, lc lcVar) {
        AdSessionStatePublisher ff9Var;
        this.b = jcVar;
        this.a = lcVar;
        r(null);
        if (lcVar.c() != AdSessionContextType.HTML && lcVar.c() != AdSessionContextType.JAVASCRIPT) {
            ff9Var = new pf9(lcVar.f(), lcVar.g());
        } else {
            ff9Var = new ff9(lcVar.j());
        }
        this.e = ff9Var;
        this.e.w();
        lg9.e().b(this);
        this.e.i(jcVar);
    }

    public static void i(View view) {
        if (view != null) {
            return;
        }
        throw new IllegalArgumentException("FriendlyObstruction is null");
    }

    public void A() {
        h();
        w().u();
        this.i = true;
    }

    @Override // o.hc
    public void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.g) {
            return;
        }
        i(view);
        j(str);
        if (m(view) == null) {
            this.c.add(new jh9(view, friendlyObstructionPurpose, str));
        }
    }

    @Override // o.hc
    public void c() {
        if (this.g) {
            return;
        }
        this.d.clear();
        e();
        this.g = true;
        w().t();
        lg9.e().d(this);
        w().o();
        this.e = null;
    }

    @Override // o.hc
    public void d(View view) {
        if (this.g) {
            return;
        }
        zh9.c(view, "AdView is null");
        if (o() == view) {
            return;
        }
        r(view);
        w().a();
        p(view);
    }

    @Override // o.hc
    public void e() {
        if (this.g) {
            return;
        }
        this.c.clear();
    }

    @Override // o.hc
    public void f(View view) {
        if (this.g) {
            return;
        }
        i(view);
        jh9 m = m(view);
        if (m != null) {
            this.c.remove(m);
        }
    }

    @Override // o.hc
    public void g() {
        if (this.f) {
            return;
        }
        this.f = true;
        lg9.e().f(this);
        this.e.b(gi9.d().c());
        this.e.g(df9.a().c());
        this.e.k(this, this.a);
    }

    public final void h() {
        if (!this.i) {
            return;
        }
        throw new IllegalStateException("Impression event can only be sent once");
    }

    public final void j(String str) {
        if (str != null) {
            if (str.length() <= 50) {
                if (!k.matcher(str).matches()) {
                    throw new IllegalArgumentException("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
                }
                return;
            }
            throw new IllegalArgumentException("FriendlyObstruction has detailed reason over 50 characters in length");
        }
    }

    public void k(List list) {
        if (s()) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                View view = (View) ((jf9) it2.next()).get();
                if (view != null) {
                    arrayList.add(view);
                }
            }
            throw null;
        }
    }

    public void l(JSONObject jSONObject) {
        n();
        w().m(jSONObject);
        this.j = true;
    }

    public final jh9 m(View view) {
        for (jh9 jh9Var : this.c) {
            if (jh9Var.c().get() == view) {
                return jh9Var;
            }
        }
        return null;
    }

    public final void n() {
        if (!this.j) {
            return;
        }
        throw new IllegalStateException("Loaded event can only be sent once");
    }

    public View o() {
        return (View) this.d.get();
    }

    public final void p(View view) {
        Collection<bf9> c = lg9.e().c();
        if (c != null && !c.isEmpty()) {
            for (bf9 bf9Var : c) {
                if (bf9Var != this && bf9Var.o() == view) {
                    bf9Var.d.clear();
                }
            }
        }
    }

    public List q() {
        return this.c;
    }

    public final void r(View view) {
        this.d = new jf9(view);
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        if (this.f && !this.g) {
            return true;
        }
        return false;
    }

    public boolean u() {
        return this.g;
    }

    public String v() {
        return this.h;
    }

    public AdSessionStatePublisher w() {
        return this.e;
    }

    public boolean x() {
        return this.b.b();
    }

    public boolean y() {
        return this.b.c();
    }

    public boolean z() {
        return this.f;
    }
}
