package o;

import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public abstract class qu6 {
    public static final String a = gb4.f("Schedulers");

    public static ju6 a(Context context, c59 c59Var) {
        if (Build.VERSION.SDK_INT >= 23) {
            mv7 mv7Var = new mv7(context, c59Var);
            yk5.a(context, SystemJobService.class, true);
            gb4.c().a(a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
            return mv7Var;
        }
        ju6 c = c(context);
        if (c == null) {
            ou7 ou7Var = new ou7(context);
            yk5.a(context, SystemAlarmService.class, true);
            gb4.c().a(a, "Created SystemAlarmScheduler", new Throwable[0]);
            return ou7Var;
        }
        return c;
    }

    public static void b(androidx.work.a aVar, WorkDatabase workDatabase, List list) {
        if (list != null && list.size() != 0) {
            q59 r = workDatabase.r();
            workDatabase.beginTransaction();
            try {
                List<p59> n = r.n(aVar.h());
                List j = r.j(200);
                if (n != null && n.size() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    for (p59 p59Var : n) {
                        r.l(p59Var.a, currentTimeMillis);
                    }
                }
                workDatabase.setTransactionSuccessful();
                workDatabase.endTransaction();
                if (n != null && n.size() > 0) {
                    p59[] p59VarArr = (p59[]) n.toArray(new p59[n.size()]);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ju6 ju6Var = (ju6) it2.next();
                        if (ju6Var.d()) {
                            ju6Var.a(p59VarArr);
                        }
                    }
                }
                if (j != null && j.size() > 0) {
                    p59[] p59VarArr2 = (p59[]) j.toArray(new p59[j.size()]);
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ju6 ju6Var2 = (ju6) it3.next();
                        if (!ju6Var2.d()) {
                            ju6Var2.a(p59VarArr2);
                        }
                    }
                }
            } catch (Throwable th) {
                workDatabase.endTransaction();
                throw th;
            }
        }
    }

    public static ju6 c(Context context) {
        try {
            ju6 ju6Var = (ju6) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class).newInstance(context);
            gb4.c().a(a, String.format("Created %s", "androidx.work.impl.background.gcm.GcmScheduler"), new Throwable[0]);
            return ju6Var;
        } catch (Throwable th) {
            gb4.c().a(a, "Unable to create GCM Scheduler", th);
            return null;
        }
    }
}
