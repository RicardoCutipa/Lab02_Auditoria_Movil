package a1;

import a1.b;
import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class j implements k {

    /* renamed from: a  reason: collision with root package name */
    public final IBinder f63a;

    public j(IBinder iBinder) {
        this.f63a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f63a;
    }

    @Override // a1.k
    public final void k(b.i iVar, e eVar) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(iVar);
            obtain.writeInt(1);
            eVar.writeToParcel(obtain, 0);
            this.f63a.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
