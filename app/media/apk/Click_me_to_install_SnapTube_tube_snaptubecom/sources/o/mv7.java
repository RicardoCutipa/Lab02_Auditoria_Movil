package o;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
/* loaded from: classes.dex */
public class mv7 implements ju6 {
    public static final String e = gb4.f("SystemJobScheduler");
    public final Context a;
    public final JobScheduler b;
    public final c59 c;
    public final lv7 d;

    public mv7(Context context, c59 c59Var) {
        this(context, c59Var, (JobScheduler) context.getSystemService("jobscheduler"), new lv7(context));
    }

    public static void b(Context context) {
        List<JobInfo> g;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (g = g(context, jobScheduler)) != null && !g.isEmpty()) {
            for (JobInfo jobInfo : g) {
                e(jobScheduler, jobInfo.getId());
            }
        }
    }

    public static void e(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            gb4.c().b(e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static List f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> g = g(context, jobScheduler);
        if (g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : g) {
            if (str.equals(h(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    public static List g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            gb4.c().b(e, "getAllPendingJobs() is not reliable on this device.", th);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static String h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras != null) {
            try {
                if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                    return extras.getString("EXTRA_WORK_SPEC_ID");
                }
                return null;
            } catch (NullPointerException unused) {
                return null;
            }
        }
        return null;
    }

    public static boolean i(Context context, c59 c59Var) {
        int i;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> g = g(context, jobScheduler);
        List<String> b = c59Var.u().o().b();
        boolean z = false;
        if (g != null) {
            i = g.size();
        } else {
            i = 0;
        }
        HashSet hashSet = new HashSet(i);
        if (g != null && !g.isEmpty()) {
            for (JobInfo jobInfo : g) {
                String h = h(jobInfo);
                if (!TextUtils.isEmpty(h)) {
                    hashSet.add(h);
                } else {
                    e(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator it2 = b.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (!hashSet.contains((String) it2.next())) {
                    gb4.c().a(e, "Reconciling jobs", new Throwable[0]);
                    z = true;
                    break;
                }
            } else {
                break;
            }
        }
        if (z) {
            WorkDatabase u = c59Var.u();
            u.beginTransaction();
            try {
                q59 r = u.r();
                for (String str : b) {
                    r.l(str, -1L);
                }
                u.setTransactionSuccessful();
                u.endTransaction();
            } catch (Throwable th) {
                u.endTransaction();
                throw th;
            }
        }
        return z;
    }

    @Override // o.ju6
    public void a(p59... p59VarArr) {
        int d;
        List f;
        int d2;
        WorkDatabase u = this.c.u();
        gi3 gi3Var = new gi3(u);
        for (p59 p59Var : p59VarArr) {
            u.beginTransaction();
            try {
                p59 g = u.r().g(p59Var.a);
                if (g == null) {
                    gb4.c().h(e, "Skipping scheduling " + p59Var.a + " because it's no longer in the DB", new Throwable[0]);
                    u.setTransactionSuccessful();
                } else if (g.b != WorkInfo.State.ENQUEUED) {
                    gb4.c().h(e, "Skipping scheduling " + p59Var.a + " because it is no longer enqueued", new Throwable[0]);
                    u.setTransactionSuccessful();
                } else {
                    xu7 a = u.o().a(p59Var.a);
                    if (a != null) {
                        d = a.b;
                    } else {
                        d = gi3Var.d(this.c.o().i(), this.c.o().g());
                    }
                    if (a == null) {
                        this.c.u().o().c(new xu7(p59Var.a, d));
                    }
                    j(p59Var, d);
                    if (Build.VERSION.SDK_INT == 23 && (f = f(this.a, this.b, p59Var.a)) != null) {
                        int indexOf = f.indexOf(Integer.valueOf(d));
                        if (indexOf >= 0) {
                            f.remove(indexOf);
                        }
                        if (!f.isEmpty()) {
                            d2 = ((Integer) f.get(0)).intValue();
                        } else {
                            d2 = gi3Var.d(this.c.o().i(), this.c.o().g());
                        }
                        j(p59Var, d2);
                    }
                    u.setTransactionSuccessful();
                }
            } finally {
                u.endTransaction();
            }
        }
    }

    @Override // o.ju6
    public void c(String str) {
        List<Integer> f = f(this.a, this.b, str);
        if (f != null && !f.isEmpty()) {
            for (Integer num : f) {
                e(this.b, num.intValue());
            }
            this.c.u().o().d(str);
        }
    }

    @Override // o.ju6
    public boolean d() {
        return true;
    }

    public void j(p59 p59Var, int i) {
        int i2;
        JobInfo a = this.d.a(p59Var, i);
        gb4 c = gb4.c();
        String str = e;
        c.a(str, String.format("Scheduling work ID %s Job ID %s", p59Var.a, Integer.valueOf(i)), new Throwable[0]);
        try {
            if (this.b.schedule(a) == 0) {
                gb4.c().h(str, String.format("Unable to schedule work ID %s", p59Var.a), new Throwable[0]);
                if (p59Var.q && p59Var.r == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    p59Var.q = false;
                    gb4.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", p59Var.a), new Throwable[0]);
                    j(p59Var, i);
                }
            }
        } catch (IllegalStateException e2) {
            List g = g(this.a, this.b);
            if (g != null) {
                i2 = g.size();
            } else {
                i2 = 0;
            }
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(i2), Integer.valueOf(this.c.u().r().d().size()), Integer.valueOf(this.c.o().h()));
            gb4.c().b(e, format, new Throwable[0]);
            throw new IllegalStateException(format, e2);
        } catch (Throwable th) {
            gb4.c().b(e, String.format("Unable to schedule %s", p59Var), th);
        }
    }

    public mv7(Context context, c59 c59Var, JobScheduler jobScheduler, lv7 lv7Var) {
        this.a = context;
        this.c = c59Var;
        this.b = jobScheduler;
        this.d = lv7Var;
    }
}
