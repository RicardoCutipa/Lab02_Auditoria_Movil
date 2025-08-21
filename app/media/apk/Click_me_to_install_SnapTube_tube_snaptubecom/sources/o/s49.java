package o;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class s49 extends r49 {
    public static final String j = gb4.f("WorkContinuationImpl");
    public final c59 a;
    public final String b;
    public final ExistingWorkPolicy c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;
    public boolean h;
    public fi5 i;

    public s49(c59 c59Var, List list) {
        this(c59Var, null, ExistingWorkPolicy.KEEP, list, null);
    }

    public static boolean i(s49 s49Var, Set set) {
        set.addAll(s49Var.c());
        Set l = l(s49Var);
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            if (l.contains((String) it2.next())) {
                return true;
            }
        }
        List<s49> e = s49Var.e();
        if (e != null && !e.isEmpty()) {
            for (s49 s49Var2 : e) {
                if (i(s49Var2, set)) {
                    return true;
                }
            }
        }
        set.removeAll(s49Var.c());
        return false;
    }

    public static Set l(s49 s49Var) {
        HashSet hashSet = new HashSet();
        List<s49> e = s49Var.e();
        if (e != null && !e.isEmpty()) {
            for (s49 s49Var2 : e) {
                hashSet.addAll(s49Var2.c());
            }
        }
        return hashSet;
    }

    @Override // o.r49
    public fi5 a() {
        if (!this.h) {
            x32 x32Var = new x32(this);
            this.a.v().b(x32Var);
            this.i = x32Var.d();
        } else {
            gb4.c().h(j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.e)), new Throwable[0]);
        }
        return this.i;
    }

    public ExistingWorkPolicy b() {
        return this.c;
    }

    public List c() {
        return this.e;
    }

    public String d() {
        return this.b;
    }

    public List e() {
        return this.g;
    }

    public List f() {
        return this.d;
    }

    public c59 g() {
        return this.a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.h;
    }

    public void k() {
        this.h = true;
    }

    public s49(c59 c59Var, String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        this(c59Var, str, existingWorkPolicy, list, null);
    }

    public s49(c59 c59Var, String str, ExistingWorkPolicy existingWorkPolicy, List list, List list2) {
        this.a = c59Var;
        this.b = str;
        this.c = existingWorkPolicy;
        this.d = list;
        this.g = list2;
        this.e = new ArrayList(list.size());
        this.f = new ArrayList();
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                this.f.addAll(((s49) it2.next()).f);
            }
        }
        for (int i = 0; i < list.size(); i++) {
            String a = ((androidx.work.e) list.get(i)).a();
            this.e.add(a);
            this.f.add(a);
        }
    }
}
