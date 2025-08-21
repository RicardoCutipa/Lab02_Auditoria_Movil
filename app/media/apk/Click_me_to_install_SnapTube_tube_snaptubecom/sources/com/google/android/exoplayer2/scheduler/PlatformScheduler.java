package com.google.android.exoplayer2.scheduler;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.PersistableBundle;
import com.google.android.exoplayer2.offline.DownloadService;
import o.hu6;
import o.ju;
import o.ni8;
/* loaded from: classes2.dex */
public abstract class PlatformScheduler implements hu6 {

    /* loaded from: classes2.dex */
    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PlatformScheduler.b("PlatformSchedulerService started");
            PersistableBundle extras = jobParameters.getExtras();
            if (new Requirements(extras.getInt(DownloadService.KEY_REQUIREMENTS)).a(this)) {
                PlatformScheduler.b("Requirements are met");
                String string = extras.getString("service_action");
                String string2 = extras.getString("service_package");
                Intent intent = new Intent((String) ju.e(string)).setPackage(string2);
                PlatformScheduler.b("Starting service action: " + string + " package: " + string2);
                ni8.M0(this, intent);
                return false;
            }
            PlatformScheduler.b("Requirements are not met");
            jobFinished(jobParameters, true);
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

    public static void b(String str) {
    }
}
