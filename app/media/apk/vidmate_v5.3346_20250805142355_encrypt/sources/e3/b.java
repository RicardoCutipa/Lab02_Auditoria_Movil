package e3;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import f4.m;
/* compiled from: AsyncBinder.java */
/* loaded from: classes.dex */
public class b extends Binder {

    /* renamed from: a  reason: collision with root package name */
    public o4.a<IBinder> f1196a;

    @Override // android.os.Binder
    public boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        IBinder iBinder;
        o4.a<IBinder> aVar = this.f1196a;
        if (aVar == null) {
            iBinder = null;
        } else {
            f4.b bVar = new f4.b();
            new m(aVar).d(bVar);
            iBinder = (IBinder) bVar.next();
        }
        if (iBinder == null) {
            return false;
        }
        return iBinder.transact(i6, parcel, parcel2, i7);
    }
}
