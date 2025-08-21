package e0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import x.h;
/* compiled from: BroadcastReceiverConstraintTracker.java */
/* loaded from: classes.dex */
public abstract class c<T> extends d<T> {

    /* renamed from: f  reason: collision with root package name */
    public final a f1163f;

    /* compiled from: BroadcastReceiverConstraintTracker.java */
    /* loaded from: classes.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent != null) {
                c.this.f(intent);
            }
        }
    }

    static {
        h.b("BrdcstRcvrCnstrntTrckr");
    }

    public c(Context context, j0.a aVar) {
        super(context, aVar);
        this.f1163f = new a();
    }

    @Override // e0.d
    public final void c() {
        h a6 = h.a();
        String.format("%s: registering receiver", getClass().getSimpleName());
        a6.getClass();
        this.f1166b.registerReceiver(this.f1163f, e());
    }

    @Override // e0.d
    public final void d() {
        h a6 = h.a();
        String.format("%s: unregistering receiver", getClass().getSimpleName());
        a6.getClass();
        this.f1166b.unregisterReceiver(this.f1163f);
    }

    public abstract IntentFilter e();

    public abstract void f(Intent intent);
}
