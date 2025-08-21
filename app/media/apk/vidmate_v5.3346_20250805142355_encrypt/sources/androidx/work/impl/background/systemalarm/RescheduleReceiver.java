package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import x.h;
import y.j;
/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    static {
        h.b("RescheduleReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        h a6 = h.a();
        String.format("Received intent %s", intent);
        a6.getClass();
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                j b6 = j.b(context);
                BroadcastReceiver.PendingResult goAsync = goAsync();
                b6.getClass();
                synchronized (j.f4713l) {
                    b6.f4721i = goAsync;
                    if (b6.f4720h) {
                        goAsync.finish();
                        b6.f4721i = null;
                    }
                }
                return;
            } catch (IllegalStateException unused) {
                h.a().getClass();
                return;
            }
        }
        String str = a.f252d;
        Intent intent2 = new Intent(context, SystemAlarmService.class);
        intent2.setAction("ACTION_RESCHEDULE");
        context.startService(intent2);
    }
}
