package o;

import android.text.TextUtils;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.List;
import o.fi5;
/* loaded from: classes.dex */
public class x32 implements Runnable {
    public static final String c = gb4.f("EnqueueRunnable");
    public final s49 a;
    public final gi5 b = new gi5();

    public x32(s49 s49Var) {
        this.a = s49Var;
    }

    public static boolean b(s49 s49Var) {
        boolean c2 = c(s49Var.g(), s49Var.f(), (String[]) s49.l(s49Var).toArray(new String[0]), s49Var.d(), s49Var.b());
        s49Var.k();
        return c2;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d8 A[LOOP:5: B:119:0x01d2->B:121:0x01d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(o.c59 r19, java.util.List r20, java.lang.String[] r21, java.lang.String r22, androidx.work.ExistingWorkPolicy r23) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.x32.c(o.c59, java.util.List, java.lang.String[], java.lang.String, androidx.work.ExistingWorkPolicy):boolean");
    }

    public static boolean e(s49 s49Var) {
        List<s49> e = s49Var.e();
        boolean z = false;
        if (e != null) {
            boolean z2 = false;
            for (s49 s49Var2 : e) {
                if (!s49Var2.j()) {
                    z2 |= e(s49Var2);
                } else {
                    gb4.c().h(c, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", s49Var2.c())), new Throwable[0]);
                }
            }
            z = z2;
        }
        return b(s49Var) | z;
    }

    public static void g(p59 p59Var) {
        h31 h31Var = p59Var.j;
        String str = p59Var.c;
        if (!str.equals(ConstraintTrackingWorker.class.getName())) {
            if (h31Var.f() || h31Var.i()) {
                b.a aVar = new b.a();
                aVar.c(p59Var.e).e("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
                p59Var.c = ConstraintTrackingWorker.class.getName();
                p59Var.e = aVar.a();
            }
        }
    }

    public static boolean h(c59 c59Var, String str) {
        try {
            Class<?> cls = Class.forName(str);
            for (ju6 ju6Var : c59Var.t()) {
                if (cls.isAssignableFrom(ju6Var.getClass())) {
                    return true;
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        return false;
    }

    public boolean a() {
        WorkDatabase u = this.a.g().u();
        u.beginTransaction();
        try {
            boolean e = e(this.a);
            u.setTransactionSuccessful();
            return e;
        } finally {
            u.endTransaction();
        }
    }

    public fi5 d() {
        return this.b;
    }

    public void f() {
        c59 g = this.a.g();
        qu6.b(g.o(), g.u(), g.t());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!this.a.h()) {
                if (a()) {
                    yk5.a(this.a.g().n(), RescheduleReceiver.class, true);
                    f();
                }
                this.b.a(fi5.a);
                return;
            }
            throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.a));
        } catch (Throwable th) {
            this.b.a(new fi5.b.a(th));
        }
    }
}
