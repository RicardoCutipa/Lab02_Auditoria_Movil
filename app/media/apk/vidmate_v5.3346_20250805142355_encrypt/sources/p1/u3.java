package p1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class u3 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final v6 f3963a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3964b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3965c;

    public u3(v6 v6Var) {
        this.f3963a = v6Var;
    }

    public final void a() {
        this.f3963a.G();
        this.f3963a.i().n();
        this.f3963a.i().n();
        if (!this.f3964b) {
            return;
        }
        this.f3963a.k().f3775o.b("Unregistering connectivity change receiver");
        this.f3964b = false;
        this.f3965c = false;
        try {
            this.f3963a.f3994i.f3776a.unregisterReceiver(this);
        } catch (IllegalArgumentException e) {
            this.f3963a.k().f3767g.a(e, "Failed to unregister the network broadcast receiver");
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f3963a.G();
        String action = intent.getAction();
        this.f3963a.k().f3775o.a(action, "NetworkBroadcastReceiver received action");
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            boolean z5 = this.f3963a.C().z();
            if (this.f3965c != z5) {
                this.f3965c = z5;
                this.f3963a.i().a(new x3(this, z5, 0));
                return;
            }
            return;
        }
        this.f3963a.k().f3770j.a(action, "NetworkBroadcastReceiver received unknown action");
    }
}
