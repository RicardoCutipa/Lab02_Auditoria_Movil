package p1;

import a1.b;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class l6 implements ServiceConnection, b.a, b.InterfaceC0000b {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f3706a;

    /* renamed from: b  reason: collision with root package name */
    public volatile n3 f3707b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c6 f3708c;

    public l6(c6 c6Var) {
        this.f3708c = c6Var;
    }

    @Override // a1.b.a
    public final void a(int i6) {
        a1.n.c("MeasurementServiceConnection.onConnectionSuspended");
        this.f3708c.k().f3774n.b("Service connection suspended");
        this.f3708c.i().a(new g5(2, this));
    }

    @Override // a1.b.a
    public final void b() {
        a1.n.c("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                this.f3708c.i().a(new r0.e(this, this.f3707b.i(), 4));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f3707b = null;
                this.f3706a = false;
            }
        }
    }

    @Override // a1.b.InterfaceC0000b
    public final void c(x0.b bVar) {
        a1.n.c("MeasurementServiceConnection.onConnectionFailed");
        m3 m3Var = ((m4) this.f3708c.f98b).f3783i;
        if (m3Var == null || !m3Var.f4054c) {
            m3Var = null;
        }
        if (m3Var != null) {
            m3Var.f3770j.a(bVar, "Service connection failed");
        }
        synchronized (this) {
            this.f3706a = false;
            this.f3707b = null;
        }
        this.f3708c.i().a(new z0.j(1, this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object g3Var;
        a1.n.c("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f3706a = false;
                this.f3708c.k().f3767g.b("Service connected with null binder");
                return;
            }
            Object obj = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    if (queryLocalInterface instanceof e3) {
                        g3Var = (e3) queryLocalInterface;
                    } else {
                        g3Var = new g3(iBinder);
                    }
                    obj = g3Var;
                    this.f3708c.k().f3775o.b("Bound to IMeasurementService interface");
                } else {
                    this.f3708c.k().f3767g.a(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                this.f3708c.k().f3767g.b("Service connect failed to get IMeasurementService");
            }
            if (obj == null) {
                this.f3706a = false;
                try {
                    d1.a b6 = d1.a.b();
                    Context l6 = this.f3708c.l();
                    l6 l6Var = this.f3708c.f3471d;
                    b6.getClass();
                    l6.unbindService(l6Var);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f3708c.i().a(new z0.k(5, this, obj));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        a1.n.c("MeasurementServiceConnection.onServiceDisconnected");
        this.f3708c.k().f3774n.b("Service disconnected");
        this.f3708c.i().a(new z0.k(6, this, componentName));
    }
}
