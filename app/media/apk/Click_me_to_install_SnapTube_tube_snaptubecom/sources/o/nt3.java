package o;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
/* loaded from: classes2.dex */
public class nt3 implements o59 {
    public final Context a;
    public final n52 b;
    public final xt0 c;
    public final SchedulerConfig d;
    public AlarmManager e;

    public nt3(Context context, n52 n52Var, SchedulerConfig schedulerConfig) {
        this(context, n52Var, (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM), schedulerConfig);
    }

    @Override // o.o59
    public void a(p88 p88Var, int i, boolean z) {
        int i2;
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("backendName", p88Var.b());
        builder.appendQueryParameter("priority", String.valueOf(y36.a(p88Var.d())));
        if (p88Var.c() != null) {
            builder.appendQueryParameter("extras", Base64.encodeToString(p88Var.c(), 0));
        }
        Intent intent = new Intent(this.a, AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra("attemptNumber", i);
        long D = this.b.D(p88Var);
        long f = this.d.f(p88Var.d(), D, i);
        pb4.c("JobInfoScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", p88Var, Long.valueOf(f), Long.valueOf(D), Integer.valueOf(i));
        Context context = this.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 23) {
            i2 = 67108864;
        } else {
            i2 = 0;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, i2);
        if (i3 >= 23) {
            if (i3 >= 31) {
                this.e.setAndAllowWhileIdle(2, this.c.a() + f, broadcast);
                return;
            } else {
                this.e.setExact(2, this.c.a() + f, broadcast);
                return;
            }
        }
        this.e.set(2, this.c.a() + f, broadcast);
    }

    @Override // o.o59
    public void b(p88 p88Var, int i) {
        a(p88Var, i, false);
    }

    public nt3(Context context, n52 n52Var, AlarmManager alarmManager, SchedulerConfig schedulerConfig) {
        this.a = context;
        this.b = n52Var;
        this.e = alarmManager;
        this.c = new if8();
        this.d = schedulerConfig;
    }
}
