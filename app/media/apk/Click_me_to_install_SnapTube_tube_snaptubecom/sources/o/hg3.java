package o;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* loaded from: classes3.dex */
public interface hg3 extends IInterface {
    void q(int i, int i2);

    /* loaded from: classes3.dex */
    public static abstract class a extends Binder implements hg3 {

        /* renamed from: o.hg3$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C0525a implements hg3 {
            public IBinder a;

            public C0525a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public a() {
            attachInterface(this, "com.snaptube.license.ISnaptubeLicenseResultListener");
        }

        public static hg3 f0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.snaptube.license.ISnaptubeLicenseResultListener");
            if (queryLocalInterface != null && (queryLocalInterface instanceof hg3)) {
                return (hg3) queryLocalInterface;
            }
            return new C0525a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.snaptube.license.ISnaptubeLicenseResultListener");
                return true;
            }
            parcel.enforceInterface("com.snaptube.license.ISnaptubeLicenseResultListener");
            q(parcel.readInt(), parcel.readInt());
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
