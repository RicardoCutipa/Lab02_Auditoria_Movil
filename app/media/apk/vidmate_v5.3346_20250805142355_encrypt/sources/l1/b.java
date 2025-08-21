package l1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public class b implements IInterface {

    /* renamed from: a  reason: collision with root package name */
    public final IBinder f2245a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2246b;

    public b(IBinder iBinder, String str) {
        this.f2245a = iBinder;
        this.f2246b = str;
    }

    public final Parcel E() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f2246b);
        return obtain;
    }

    public final Parcel F(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f2245a.transact(i6, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2245a;
    }
}
