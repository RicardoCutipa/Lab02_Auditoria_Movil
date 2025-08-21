package p1;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class s6 extends w6 {
    public final AlarmManager e;

    /* renamed from: f  reason: collision with root package name */
    public final u6 f3940f;

    /* renamed from: g  reason: collision with root package name */
    public Integer f3941g;

    public s6(v6 v6Var) {
        super(v6Var);
        this.e = (AlarmManager) l().getSystemService("alarm");
        this.f3940f = new u6(this, v6Var.f3994i, v6Var);
    }

    @Override // p1.w6
    public final boolean u() {
        this.e.cancel(z());
        if (Build.VERSION.SDK_INT >= 24) {
            ((JobScheduler) l().getSystemService("jobscheduler")).cancel(y());
            return false;
        }
        return false;
    }

    public final void x() {
        s();
        k().f3775o.b("Unscheduling upload");
        this.e.cancel(z());
        this.f3940f.c();
        if (Build.VERSION.SDK_INT >= 24) {
            ((JobScheduler) l().getSystemService("jobscheduler")).cancel(y());
        }
    }

    public final int y() {
        String str;
        if (this.f3941g == null) {
            String valueOf = String.valueOf(l().getPackageName());
            if (valueOf.length() != 0) {
                str = "measurement".concat(valueOf);
            } else {
                str = new String("measurement");
            }
            this.f3941g = Integer.valueOf(str.hashCode());
        }
        return this.f3941g.intValue();
    }

    public final PendingIntent z() {
        Context l6 = l();
        return PendingIntent.getBroadcast(l6, 0, new Intent().setClassName(l6, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), 0);
    }
}
