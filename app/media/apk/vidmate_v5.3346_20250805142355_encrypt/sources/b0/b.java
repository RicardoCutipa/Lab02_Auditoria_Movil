package b0;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import g0.f;
import g0.g;
import g0.i;
import g0.o;
import g0.q;
import h0.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import x.h;
import x.m;
import y.d;
import y.j;
/* compiled from: SystemJobScheduler.java */
/* loaded from: classes.dex */
public final class b implements d {
    public static final String e = h.b("SystemJobScheduler");

    /* renamed from: a  reason: collision with root package name */
    public final Context f316a;

    /* renamed from: b  reason: collision with root package name */
    public final JobScheduler f317b;

    /* renamed from: c  reason: collision with root package name */
    public final j f318c;

    /* renamed from: d  reason: collision with root package name */
    public final a f319d;

    public b(Context context, j jVar) {
        a aVar = new a(context);
        this.f316a = context;
        this.f318c = jVar;
        this.f317b = (JobScheduler) context.getSystemService("jobscheduler");
        this.f319d = aVar;
    }

    public static void a(JobScheduler jobScheduler, int i6) {
        try {
            jobScheduler.cancel(i6);
        } catch (Throwable unused) {
            h a6 = h.a();
            String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i6));
            a6.getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0012 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList c(android.content.Context r5, android.app.job.JobScheduler r6, java.lang.String r7) {
        /*
            java.util.ArrayList r5 = e(r5, r6)
            r6 = 0
            if (r5 != 0) goto L8
            return r6
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 2
            r0.<init>(r1)
            java.util.Iterator r5 = r5.iterator()
        L12:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r5.next()
            android.app.job.JobInfo r1 = (android.app.job.JobInfo) r1
            java.lang.String r2 = "EXTRA_WORK_SPEC_ID"
            android.os.PersistableBundle r3 = r1.getExtras()
            if (r3 == 0) goto L31
            boolean r4 = r3.containsKey(r2)     // Catch: java.lang.NullPointerException -> L31
            if (r4 == 0) goto L31
            java.lang.String r2 = r3.getString(r2)     // Catch: java.lang.NullPointerException -> L31
            goto L32
        L31:
            r2 = r6
        L32:
            boolean r2 = r7.equals(r2)
            if (r2 == 0) goto L12
            int r1 = r1.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            goto L12
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b0.b.c(android.content.Context, android.app.job.JobScheduler, java.lang.String):java.util.ArrayList");
    }

    public static ArrayList e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable unused) {
            h.a().getClass();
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

    @Override // y.d
    public final void b(String str) {
        ArrayList c6 = c(this.f316a, this.f317b, str);
        if (c6 != null && !c6.isEmpty()) {
            Iterator it = c6.iterator();
            while (it.hasNext()) {
                a(this.f317b, ((Integer) it.next()).intValue());
            }
            ((i) this.f318c.f4716c.k()).c(str);
        }
    }

    @Override // y.d
    public final void d(o... oVarArr) {
        int i6;
        int i7;
        int i8;
        int i9;
        ArrayList c6;
        int i10;
        int i11;
        int i12;
        WorkDatabase workDatabase = this.f318c.f4716c;
        int length = oVarArr.length;
        int i13 = 0;
        int i14 = 0;
        while (i14 < length) {
            o oVar = oVarArr[i14];
            workDatabase.c();
            try {
                o h6 = ((q) workDatabase.n()).h(oVar.f1451a);
                if (h6 == null) {
                    h a6 = h.a();
                    String str = e;
                    a6.c(str, "Skipping scheduling " + oVar.f1451a + " because it's no longer in the DB", new Throwable[i13]);
                    workDatabase.h();
                } else if (h6.f1452b != m.ENQUEUED) {
                    h a7 = h.a();
                    String str2 = e;
                    a7.c(str2, "Skipping scheduling " + oVar.f1451a + " because it is no longer enqueued", new Throwable[i13]);
                    workDatabase.h();
                } else {
                    g a8 = ((i) workDatabase.k()).a(oVar.f1451a);
                    if (a8 != null) {
                        i9 = a8.f1439b;
                        i8 = i14;
                    } else {
                        this.f318c.f4715b.getClass();
                        int i15 = this.f318c.f4715b.f220g;
                        synchronized (e.class) {
                            workDatabase.c();
                            Long a9 = ((f) workDatabase.j()).a("next_job_scheduler_id");
                            if (a9 != null) {
                                i6 = a9.intValue();
                            } else {
                                i6 = 0;
                            }
                            if (i6 == Integer.MAX_VALUE) {
                                i7 = 0;
                            } else {
                                i7 = i6 + 1;
                            }
                            i8 = i14;
                            ((f) workDatabase.j()).b(new g0.d(i7, "next_job_scheduler_id"));
                            workDatabase.h();
                            workDatabase.f();
                            if (i6 >= 0 && i6 <= i15) {
                                i9 = i6;
                            }
                            ((f) workDatabase.j()).b(new g0.d(1, "next_job_scheduler_id"));
                            i9 = 0;
                        }
                    }
                    if (a8 == null) {
                        ((i) this.f318c.f4716c.k()).b(new g(oVar.f1451a, i9));
                    }
                    g(oVar, i9);
                    if (Build.VERSION.SDK_INT == 23 && (c6 = c(this.f316a, this.f317b, oVar.f1451a)) != null) {
                        int indexOf = c6.indexOf(Integer.valueOf(i9));
                        if (indexOf >= 0) {
                            c6.remove(indexOf);
                        }
                        if (!c6.isEmpty()) {
                            i12 = ((Integer) c6.get(0)).intValue();
                        } else {
                            this.f318c.f4715b.getClass();
                            int i16 = this.f318c.f4715b.f220g;
                            synchronized (e.class) {
                                workDatabase.c();
                                try {
                                    Long a10 = ((f) workDatabase.j()).a("next_job_scheduler_id");
                                    if (a10 != null) {
                                        i10 = a10.intValue();
                                    } else {
                                        i10 = 0;
                                    }
                                    if (i10 == Integer.MAX_VALUE) {
                                        i11 = 0;
                                    } else {
                                        i11 = i10 + 1;
                                    }
                                    ((f) workDatabase.j()).b(new g0.d(i11, "next_job_scheduler_id"));
                                    workDatabase.h();
                                    if (i10 >= 0 && i10 <= i16) {
                                        i12 = i10;
                                    }
                                    ((f) workDatabase.j()).b(new g0.d(1, "next_job_scheduler_id"));
                                    i12 = 0;
                                } finally {
                                }
                            }
                        }
                        g(oVar, i12);
                    }
                    workDatabase.h();
                    workDatabase.f();
                    i14 = i8 + 1;
                    i13 = 0;
                }
                i8 = i14;
                workDatabase.f();
                i14 = i8 + 1;
                i13 = 0;
            } finally {
            }
        }
    }

    @Override // y.d
    public final boolean f() {
        return true;
    }

    public final void g(o oVar, int i6) {
        int i7;
        int i8;
        JobInfo a6 = this.f319d.a(oVar, i6);
        h a7 = h.a();
        String str = e;
        String.format("Scheduling work ID %s Job ID %s", oVar.f1451a, Integer.valueOf(i6));
        a7.getClass();
        try {
            if (this.f317b.schedule(a6) == 0) {
                h.a().c(str, String.format("Unable to schedule work ID %s", oVar.f1451a), new Throwable[0]);
                if (oVar.f1466q && oVar.f1467r == 1) {
                    oVar.f1466q = false;
                    String.format("Scheduling a non-expedited job (work ID %s)", oVar.f1451a);
                    h.a().getClass();
                    g(oVar, i6);
                }
            }
        } catch (IllegalStateException e6) {
            ArrayList e7 = e(this.f316a, this.f317b);
            if (e7 != null) {
                i7 = e7.size();
            } else {
                i7 = 0;
            }
            Locale locale = Locale.getDefault();
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(i7);
            objArr[1] = Integer.valueOf(((q) this.f318c.f4716c.n()).e().size());
            androidx.work.a aVar = this.f318c.f4715b;
            if (Build.VERSION.SDK_INT == 23) {
                i8 = aVar.f221h / 2;
            } else {
                i8 = aVar.f221h;
            }
            objArr[2] = Integer.valueOf(i8);
            String format = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", objArr);
            h.a().getClass();
            throw new IllegalStateException(format, e6);
        } catch (Throwable unused) {
            h a8 = h.a();
            String.format("Unable to schedule %s", oVar);
            a8.getClass();
        }
    }
}
