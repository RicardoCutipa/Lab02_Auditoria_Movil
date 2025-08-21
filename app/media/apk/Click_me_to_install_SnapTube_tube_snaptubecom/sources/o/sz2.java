package o;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.WorkInfo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public class sz2 implements ju6, p49, j62 {
    public static final String i = gb4.f("GreedyScheduler");
    public final Context a;
    public final c59 b;
    public final q49 c;
    public zi1 e;
    public boolean f;
    public Boolean h;
    public final Set d = new HashSet();
    public final Object g = new Object();

    public sz2(Context context, androidx.work.a aVar, rx7 rx7Var, c59 c59Var) {
        this.a = context;
        this.b = c59Var;
        this.c = new q49(context, rx7Var, this);
        this.e = new zi1(this, aVar.k());
    }

    @Override // o.ju6
    public void a(p59... p59VarArr) {
        if (this.h == null) {
            g();
        }
        if (!this.h.booleanValue()) {
            gb4.c().d(i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (p59 p59Var : p59VarArr) {
            long a = p59Var.a();
            long currentTimeMillis = System.currentTimeMillis();
            if (p59Var.b == WorkInfo.State.ENQUEUED) {
                if (currentTimeMillis < a) {
                    zi1 zi1Var = this.e;
                    if (zi1Var != null) {
                        zi1Var.a(p59Var);
                    }
                } else if (p59Var.b()) {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 23 && p59Var.j.h()) {
                        gb4.c().a(i, String.format("Ignoring WorkSpec %s, Requires device idle.", p59Var), new Throwable[0]);
                    } else if (i2 >= 24 && p59Var.j.e()) {
                        gb4.c().a(i, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", p59Var), new Throwable[0]);
                    } else {
                        hashSet.add(p59Var);
                        hashSet2.add(p59Var.a);
                    }
                } else {
                    gb4.c().a(i, String.format("Starting work for %s", p59Var.a), new Throwable[0]);
                    this.b.A(p59Var.a);
                }
            }
        }
        synchronized (this.g) {
            try {
                if (!hashSet.isEmpty()) {
                    gb4.c().a(i, String.format("Starting tracking for [%s]", TextUtils.join(RequestTimeModel.DELIMITER, hashSet2)), new Throwable[0]);
                    this.d.addAll(hashSet);
                    this.c.d(this.d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.p49
    public void b(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            gb4.c().a(i, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.b.D(str);
        }
    }

    @Override // o.ju6
    public void c(String str) {
        if (this.h == null) {
            g();
        }
        if (!this.h.booleanValue()) {
            gb4.c().d(i, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        h();
        gb4.c().a(i, String.format("Cancelling work ID %s", str), new Throwable[0]);
        zi1 zi1Var = this.e;
        if (zi1Var != null) {
            zi1Var.b(str);
        }
        this.b.D(str);
    }

    @Override // o.ju6
    public boolean d() {
        return false;
    }

    @Override // o.j62
    public void e(String str, boolean z) {
        i(str);
    }

    @Override // o.p49
    public void f(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            gb4.c().a(i, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.b.A(str);
        }
    }

    public final void g() {
        this.h = Boolean.valueOf(r46.b(this.a, this.b.o()));
    }

    public final void h() {
        if (!this.f) {
            this.b.s().c(this);
            this.f = true;
        }
    }

    public final void i(String str) {
        synchronized (this.g) {
            try {
                Iterator it2 = this.d.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    p59 p59Var = (p59) it2.next();
                    if (p59Var.a.equals(str)) {
                        gb4.c().a(i, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.d.remove(p59Var);
                        this.c.d(this.d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
