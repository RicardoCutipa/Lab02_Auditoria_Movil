package a1;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class d0 extends l1.b implements c0 {
    public d0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // a1.c0
    public final boolean A(x0.u uVar, h1.b bVar) {
        Parcel E = E();
        int i6 = l1.c.f2247a;
        boolean z5 = true;
        E.writeInt(1);
        uVar.writeToParcel(E, 0);
        E.writeStrongBinder(bVar);
        Parcel F = F(E, 5);
        if (F.readInt() == 0) {
            z5 = false;
        }
        F.recycle();
        return z5;
    }
}
