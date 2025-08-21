package o;

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes2.dex */
public class ye9 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashSet d = new HashSet();
    public final HashSet e = new HashSet();
    public final HashSet f = new HashSet();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();
    public final Map i = new WeakHashMap();
    public boolean j;

    /* loaded from: classes2.dex */
    public static class a {
        public abstract mh9 a();

        public abstract ArrayList b();
    }

    public View a(String str) {
        return (View) this.c.get(str);
    }

    public final Boolean b(View view) {
        if (view.hasWindowFocus()) {
            this.i.remove(view);
            return Boolean.FALSE;
        } else if (this.i.containsKey(view)) {
            return (Boolean) this.i.get(view);
        } else {
            Map map = this.i;
            Boolean bool = Boolean.FALSE;
            map.put(view, bool);
            return bool;
        }
    }

    public final String c(View view, boolean z) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        if (b(view).booleanValue() && !z) {
            return "noWindowFocus";
        }
        HashSet hashSet = new HashSet();
        while (view != null) {
            String a2 = fi9.a(view);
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

    public void d() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.j = false;
        this.h.clear();
    }

    public final void e(se9 se9Var) {
        for (Object obj : se9Var.k()) {
            j58.a(obj);
            f(null, se9Var);
        }
    }

    public final void f(mh9 mh9Var, se9 se9Var) {
        throw null;
    }

    public String g(String str) {
        return (String) this.g.get(str);
    }

    public HashSet h() {
        return this.f;
    }

    public a i(View view) {
        return (a) this.b.get(view);
    }

    public String j(View view) {
        if (this.a.size() == 0) {
            return null;
        }
        String str = (String) this.a.get(view);
        if (str != null) {
            this.a.remove(view);
        }
        return str;
    }

    public HashSet k() {
        return this.e;
    }

    public boolean l(String str) {
        return this.h.contains(str);
    }

    public com.iab.omid.library.vungle.walking.c m(View view) {
        if (this.d.contains(view)) {
            return com.iab.omid.library.vungle.walking.c.PARENT_VIEW;
        }
        if (this.j) {
            return com.iab.omid.library.vungle.walking.c.OBSTRUCTION_VIEW;
        }
        return com.iab.omid.library.vungle.walking.c.UNDERLYING_VIEW;
    }

    public void n() {
        this.j = true;
    }

    public void o() {
        qg9 e = qg9.e();
        if (e != null) {
            for (se9 se9Var : e.a()) {
                View j = se9Var.j();
                if (se9Var.m()) {
                    String o2 = se9Var.o();
                    if (j != null) {
                        boolean e2 = fi9.e(j);
                        if (e2) {
                            this.h.add(o2);
                        }
                        String c = c(j, e2);
                        if (c == null) {
                            this.e.add(o2);
                            this.a.put(j, o2);
                            e(se9Var);
                        } else if (c != "noWindowFocus") {
                            this.f.add(o2);
                            this.c.put(o2, j);
                            this.g.put(o2, c);
                        }
                    } else {
                        this.f.add(o2);
                        this.g.put(o2, "noAdView");
                    }
                }
            }
        }
    }

    public boolean p(View view) {
        if (this.i.containsKey(view)) {
            this.i.put(view, Boolean.TRUE);
            return false;
        }
        return true;
    }
}
