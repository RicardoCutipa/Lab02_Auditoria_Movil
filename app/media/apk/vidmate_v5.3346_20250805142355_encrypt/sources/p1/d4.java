package p1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class d4 implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final String f3494a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e4 f3495b;

    public d4(e4 e4Var, String str) {
        this.f3495b = e4Var;
        this.f3494a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object e3Var;
        if (iBinder == null) {
            this.f3495b.f3507a.k().f3770j.b("Install Referrer connection returned with null binder");
            return;
        }
        try {
            int i6 = n1.b4.f2750a;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            if (queryLocalInterface instanceof n1.v1) {
                e3Var = (n1.v1) queryLocalInterface;
            } else {
                e3Var = new n1.e3(iBinder);
            }
            if (e3Var == null) {
                this.f3495b.f3507a.k().f3770j.b("Install Referrer Service implementation was not found");
                return;
            }
            this.f3495b.f3507a.k().f3775o.b("Install Referrer Service connected");
            this.f3495b.f3507a.i().a(new g4(this, e3Var, this, 0));
        } catch (Exception e) {
            this.f3495b.f3507a.k().f3770j.a(e, "Exception occurred while calling Install Referrer API");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f3495b.f3507a.k().f3775o.b("Install Referrer Service disconnected");
    }
}
