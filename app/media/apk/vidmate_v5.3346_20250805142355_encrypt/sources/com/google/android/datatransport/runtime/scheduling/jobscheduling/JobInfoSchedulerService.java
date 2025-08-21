package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import o0.c;
import o0.j;
import o0.n;
import r0.e;
import r0.g;
import v0.a;
/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f406a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i6 = jobParameters.getExtras().getInt("priority");
        int i7 = jobParameters.getExtras().getInt("attemptNumber");
        n.b(getApplicationContext());
        c.a a6 = j.a();
        a6.b(string);
        a6.c(a.b(i6));
        if (string2 != null) {
            a6.f3266b = Base64.decode(string2, 0);
        }
        r0.j jVar = n.a().f3286d;
        jVar.e.execute(new g(jVar, a6.a(), i7, new e(0, this, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
