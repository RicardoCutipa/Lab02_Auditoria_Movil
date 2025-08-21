package p;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: IMultiInstanceInvalidationCallback.java */
/* loaded from: classes.dex */
public final class c implements d {

    /* renamed from: a  reason: collision with root package name */
    public IBinder f3345a;

    public c(IBinder iBinder) {
        this.f3345a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3345a;
    }

    @Override // p.d
    public final void m(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
            obtain.writeStringArray(strArr);
            this.f3345a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
