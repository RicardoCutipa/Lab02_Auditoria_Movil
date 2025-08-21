package o;

import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import java.util.LinkedList;
import java.util.UUID;
import o.fi5;
/* loaded from: classes.dex */
public abstract class eh0 implements Runnable {
    public final gi5 a = new gi5();

    /* loaded from: classes.dex */
    public class a extends eh0 {
        public final /* synthetic */ c59 b;
        public final /* synthetic */ UUID c;

        public a(c59 c59Var, UUID uuid) {
            this.b = c59Var;
            this.c = uuid;
        }

        @Override // o.eh0
        public void g() {
            WorkDatabase u = this.b.u();
            u.beginTransaction();
            try {
                a(this.b, this.c.toString());
                u.setTransactionSuccessful();
                u.endTransaction();
                f(this.b);
            } catch (Throwable th) {
                u.endTransaction();
                throw th;
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends eh0 {
        public final /* synthetic */ c59 b;
        public final /* synthetic */ String c;
        public final /* synthetic */ boolean d;

        public b(c59 c59Var, String str, boolean z) {
            this.b = c59Var;
            this.c = str;
            this.d = z;
        }

        @Override // o.eh0
        public void g() {
            WorkDatabase u = this.b.u();
            u.beginTransaction();
            try {
                for (String str : u.r().e(this.c)) {
                    a(this.b, str);
                }
                u.setTransactionSuccessful();
                u.endTransaction();
                if (this.d) {
                    f(this.b);
                }
            } catch (Throwable th) {
                u.endTransaction();
                throw th;
            }
        }
    }

    public static eh0 b(UUID uuid, c59 c59Var) {
        return new a(c59Var, uuid);
    }

    public static eh0 c(String str, c59 c59Var, boolean z) {
        return new b(c59Var, str, z);
    }

    public void a(c59 c59Var, String str) {
        e(c59Var.u(), str);
        c59Var.s().l(str);
        for (ju6 ju6Var : c59Var.t()) {
            ju6Var.c(str);
        }
    }

    public fi5 d() {
        return this.a;
    }

    public final void e(WorkDatabase workDatabase, String str) {
        q59 r = workDatabase.r();
        ok1 j = workDatabase.j();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo.State f = r.f(str2);
            if (f != WorkInfo.State.SUCCEEDED && f != WorkInfo.State.FAILED) {
                r.b(WorkInfo.State.CANCELLED, str2);
            }
            linkedList.addAll(j.a(str2));
        }
    }

    public void f(c59 c59Var) {
        qu6.b(c59Var.o(), c59Var.u(), c59Var.t());
    }

    public abstract void g();

    @Override // java.lang.Runnable
    public void run() {
        try {
            g();
            this.a.a(fi5.a);
        } catch (Throwable th) {
            this.a.a(new fi5.b.a(th));
        }
    }
}
