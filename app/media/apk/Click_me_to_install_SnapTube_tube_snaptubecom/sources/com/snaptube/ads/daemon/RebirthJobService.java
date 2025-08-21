package com.snaptube.ads.daemon;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import com.snaptube.util.ProductionEnv;
import o.jv7;
@RequiresApi(api = 24)
/* loaded from: classes3.dex */
public class RebirthJobService extends JobService {
    public static int b = 100;
    public Thread a;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ JobParameters a;
        public final /* synthetic */ int b;

        public a(JobParameters jobParameters, int i) {
            this.a = jobParameters;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int jobId = this.a.getJobId();
            ProductionEnv.d("RebirthJobService", "keppProceessAlive() jobId = [" + jobId + "], duration = [" + this.b + "]");
            try {
                Thread.sleep(this.b);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                RebirthJobService.this.jobFinished(this.a, true);
            }
        }
    }

    public static JobInfo a(Context context, Uri uri) {
        JobInfo.Builder addTriggerContentUri;
        JobInfo.Builder triggerContentMaxDelay;
        JobInfo.Builder triggerContentUpdateDelay;
        addTriggerContentUri = new JobInfo.Builder(b, new ComponentName(context, RebirthJobService.class)).addTriggerContentUri(jv7.a(uri, 1));
        triggerContentMaxDelay = addTriggerContentUri.setTriggerContentMaxDelay(10L);
        triggerContentUpdateDelay = triggerContentMaxDelay.setTriggerContentUpdateDelay(300000L);
        return triggerContentUpdateDelay.setRequiredNetworkType(1).setBackoffCriteria(300000L, 0).setMinimumLatency(30000L).setOverrideDeadline(3600000L).build();
    }

    public static void b(Context context) {
        ((JobScheduler) context.getSystemService("jobscheduler")).cancel(b);
    }

    public static void c(Context context) {
        ((JobScheduler) context.getSystemService("jobscheduler")).schedule(a(context.getApplicationContext(), Uri.parse("content://downloads/my_downloads")));
        ProductionEnv.d("RebirthJobService", "onAppCreate()");
    }

    public final void d(JobParameters jobParameters, int i) {
        Thread thread = new Thread(new a(jobParameters, i));
        this.a = thread;
        thread.start();
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        d(jobParameters, 30000);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        Thread thread = this.a;
        if (thread != null) {
            thread.interrupt();
            this.a = null;
            return true;
        }
        return true;
    }
}
