package o;

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes2.dex */
public class hf9 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashSet d = new HashSet();
    public final HashSet e = new HashSet();
    public final HashSet f = new HashSet();
    public final HashMap g = new HashMap();
    public final Map h = new WeakHashMap();
    public boolean i;

    /* loaded from: classes2.dex */
    public static class a {
        public final jh9 a;
        public final ArrayList b = new ArrayList();

        public a(jh9 jh9Var, String str) {
            this.a = jh9Var;
            b(str);
        }

        public jh9 a() {
            return this.a;
        }

        public void b(String str) {
            this.b.add(str);
        }

        public ArrayList c() {
            return this.b;
        }
    }

    public View a(String str) {
        return (View) this.c.get(str);
    }

    public final String b(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (f(view).booleanValue()) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String a2 = ei9.a(view);
            if (a2 != null) {
                return a2;
            }
            hashSet.add(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        this.d.addAll(hashSet);
        return null;
    }

    public void c() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.i = false;
    }

    public final void d(bf9 bf9Var) {
        for (jh9 jh9Var : bf9Var.q()) {
            e(jh9Var, bf9Var);
        }
    }

    public final void e(jh9 jh9Var, bf9 bf9Var) {
        View view = (View) jh9Var.c().get();
        if (view == null) {
            return;
        }
        a aVar = (a) this.b.get(view);
        if (aVar != null) {
            aVar.b(bf9Var.v());
        } else {
            this.b.put(view, new a(jh9Var, bf9Var.v()));
        }
    }

    public final Boolean f(View view) {
        if (view.hasWindowFocus()) {
            this.h.remove(view);
            return Boolean.FALSE;
        } else if (this.h.containsKey(view)) {
            return (Boolean) this.h.get(view);
        } else {
            Map map = this.h;
            Boolean bool = Boolean.FALSE;
            map.put(view, bool);
            return bool;
        }
    }

    public String g(String str) {
        return (String) this.g.get(str);
    }

    public HashSet h() {
        return this.f;
    }

    public HashSet i() {
        return this.e;
    }

    public a j(View view) {
        a aVar = (a) this.b.get(view);
        if (aVar != null) {
            this.b.remove(view);
        }
        return aVar;
    }

    public String k(View view) {
        if (this.a.size() == 0) {
            return null;
        }
        String str = (String) this.a.get(view);
        if (str != null) {
            this.a.remove(view);
        }
        return str;
    }

    public void l() {
        this.i = true;
    }

    public com.iab.omid.library.mmadbridge.walking.c m(View view) {
        if (this.d.contains(view)) {
            return com.iab.omid.library.mmadbridge.walking.c.PARENT_VIEW;
        }
        if (this.i) {
            return com.iab.omid.library.mmadbridge.walking.c.OBSTRUCTION_VIEW;
        }
        return com.iab.omid.library.mmadbridge.walking.c.UNDERLYING_VIEW;
    }

    public void n() {
        lg9 e = lg9.e();
        if (e != null) {
            for (bf9 bf9Var : e.a()) {
                View o2 = bf9Var.o();
                if (bf9Var.t()) {
                    String v = bf9Var.v();
                    if (o2 != null) {
                        String b = b(o2);
                        if (b == null) {
                            this.e.add(v);
                            this.a.put(o2, v);
                            d(bf9Var);
                        } else if (b != "noWindowFocus") {
                            this.f.add(v);
                            this.c.put(v, o2);
                            this.g.put(v, b);
                        }
                    } else {
                        this.f.add(v);
                        this.g.put(v, "noAdView");
                    }
                }
            }
        }
    }

    public boolean o(View view) {
        if (this.h.containsKey(view)) {
            this.h.put(view, Boolean.TRUE);
            return false;
        }
        return true;
    }
}
