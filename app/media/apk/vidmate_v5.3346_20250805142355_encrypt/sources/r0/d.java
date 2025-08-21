package r0;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;
import r0.f;
/* compiled from: JobInfoScheduler.java */
/* loaded from: classes.dex */
public final class d implements n {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4216a;

    /* renamed from: b  reason: collision with root package name */
    public final s0.c f4217b;

    /* renamed from: c  reason: collision with root package name */
    public final f f4218c;

    public d(Context context, s0.c cVar, f fVar) {
        this.f4216a = context;
        this.f4217b = cVar;
        this.f4218c = fVar;
    }

    @Override // r0.n
    public final void a(o0.j jVar, int i6) {
        boolean z5;
        ComponentName componentName = new ComponentName(this.f4216a, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f4216a.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(this.f4216a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(jVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(v0.a.a(jVar.d())).array());
        if (jVar.c() != null) {
            adler32.update(jVar.c());
        }
        int value = (int) adler32.getValue();
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i7 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == value) {
                if (i7 >= i6) {
                    z5 = true;
                }
            }
        }
        z5 = false;
        if (z5) {
            return;
        }
        long v5 = this.f4217b.v(jVar);
        f fVar = this.f4218c;
        JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
        l0.d d2 = jVar.d();
        builder.setMinimumLatency(fVar.b(d2, v5, i6));
        Set<f.b> b6 = fVar.c().get(d2).b();
        if (b6.contains(f.b.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (b6.contains(f.b.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (b6.contains(f.b.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i6);
        persistableBundle.putString("backendName", jVar.b());
        persistableBundle.putInt("priority", v0.a.a(jVar.d()));
        if (jVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(jVar.c(), 0));
        }
        builder.setExtras(persistableBundle);
        this.f4218c.b(jVar.d(), v5, i6);
        jobScheduler.schedule(builder.build());
    }
}
