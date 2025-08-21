package o;

import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import o.n42;
/* loaded from: classes4.dex */
public class m52 {
    public final Comparator c = new a();
    public final Comparator d = new b();
    public final List a = new ArrayList();
    public final boolean b = GlobalConfig.getAppContext().getSharedPreferences("pref.switches", 0).getBoolean("key.enable_event_record", false);

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(n42 n42Var, n42 n42Var2) {
            if (n42Var.a() < n42Var2.a()) {
                return 1;
            }
            if (n42Var.a() == n42Var2.a()) {
                return 0;
            }
            return -1;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Comparator {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(n42 n42Var, n42 n42Var2) {
            if (n42Var.getOrder() < n42Var2.getOrder()) {
                return -1;
            }
            if (n42Var.getOrder() == n42Var2.getOrder()) {
                return 0;
            }
            return 1;
        }
    }

    public final void a(n42 n42Var) {
        if (!this.b) {
            return;
        }
        n42Var.b(this.a.size());
        this.a.add(n42Var);
    }

    public void b() {
        this.a.clear();
    }

    public void c() {
        n42.c d;
        if (this.b && (d = d()) != null && !d.e()) {
            d.d();
        }
    }

    public final n42.c d() {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            n42 n42Var = (n42) this.a.get(size);
            if (n42Var instanceof n42.c) {
                return (n42.c) n42Var;
            }
        }
        return null;
    }

    public final synchronized n42.c e(String str) {
        n42.c cVar = new n42.c(str);
        int indexOf = this.a.indexOf(cVar);
        if (indexOf == -1) {
            return null;
        }
        n42 n42Var = (n42) this.a.get(indexOf);
        if (h(n42Var)) {
            return null;
        }
        if (!((n42.c) n42Var).e()) {
            return (n42.c) n42Var;
        }
        int indexOf2 = this.a.indexOf(cVar);
        if (indexOf2 <= indexOf) {
            return null;
        }
        while (indexOf <= indexOf2) {
            n42 n42Var2 = (n42) this.a.get(indexOf);
            if (cVar.equals(n42Var2) && !((n42.c) n42Var2).e()) {
                return (n42.c) n42Var2;
            }
            indexOf++;
        }
        return null;
    }

    public String f() {
        if (this.a.size() <= 0) {
            return "";
        }
        c();
        Collections.sort(this.a, this.c);
        int size = this.a.size();
        int min = Math.min(5, size);
        List<n42> subList = this.a.subList(0, min);
        for (int i = size - 1; i > min && (this.a.get(i) instanceof n42.b); i--) {
            subList.add((n42) this.a.get(i));
        }
        Collections.sort(subList, this.d);
        StringBuilder sb = new StringBuilder();
        for (n42 n42Var : subList) {
            sb.append(g(n42Var));
        }
        return sb.toString();
    }

    public final String g(n42 n42Var) {
        return String.format(Locale.getDefault(), "order [%d],cost [%d ms] %s\r\n", Integer.valueOf(n42Var.getOrder()), Long.valueOf(n42Var.a()), n42Var.c());
    }

    public final boolean h(n42 n42Var) {
        if (n42Var != null && (n42Var instanceof n42.c)) {
            return false;
        }
        return true;
    }

    public void i(n42 n42Var) {
        if (!this.b) {
            return;
        }
        if (n42Var instanceof n42.b) {
            a(n42Var);
            return;
        }
        n42.c e = e(n42Var.c());
        if (e != null) {
            e.d();
        } else {
            a(n42Var);
        }
    }
}
