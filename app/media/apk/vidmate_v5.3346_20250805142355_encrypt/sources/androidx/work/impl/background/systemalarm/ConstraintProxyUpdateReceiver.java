package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import h0.f;
import x.h;
import y.j;
/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f246a = 0;

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Intent f247a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Context f248b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ BroadcastReceiver.PendingResult f249c;

        public a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f247a = intent;
            this.f248b = context;
            this.f249c = pendingResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                boolean booleanExtra = this.f247a.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f247a.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f247a.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f247a.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                h a6 = h.a();
                int i6 = ConstraintProxyUpdateReceiver.f246a;
                String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4));
                a6.getClass();
                f.a(this.f248b, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                f.a(this.f248b, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                f.a(this.f248b, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                f.a(this.f248b, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f249c.finish();
            }
        }
    }

    static {
        h.b("ConstrntProxyUpdtRecvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(str)) {
            h a6 = h.a();
            String.format("Ignoring unknown action %s", str);
            a6.getClass();
            return;
        }
        ((j0.b) j.b(context).f4717d).a(new a(intent, context, goAsync()));
    }
}
