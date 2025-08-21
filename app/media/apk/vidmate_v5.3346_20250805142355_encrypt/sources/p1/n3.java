package p1;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class n3 extends a1.b<e3> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(Context context, Looper looper, l6 l6Var, l6 l6Var2) {
        super(context, looper, a1.f.f51b, x0.f.f4649b, 93, l6Var, l6Var2, null);
        synchronized (a1.f.f50a) {
            if (a1.f.f51b == null) {
                a1.f.f51b = new a1.w(context.getApplicationContext());
            }
        }
    }

    @Override // a1.b
    public final /* synthetic */ e3 b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        if (queryLocalInterface instanceof e3) {
            return (e3) queryLocalInterface;
        }
        return new g3(iBinder);
    }

    @Override // a1.b
    public final int f() {
        return 12451000;
    }

    @Override // a1.b
    public final String j() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // a1.b
    public final String k() {
        return "com.google.android.gms.measurement.START";
    }
}
