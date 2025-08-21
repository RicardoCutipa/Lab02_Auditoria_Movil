package o;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import o.hg3;
/* loaded from: classes3.dex */
public interface ig3 extends IInterface {
    void f(hg3 hg3Var);

    /* loaded from: classes3.dex */
    public static abstract class a extends Binder implements ig3 {

        /* renamed from: o.ig3$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C0530a implements ig3 {
            public static ig3 b;
            public IBinder a;

            public C0530a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // o.ig3
            public void f(hg3 hg3Var) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.snaptube.license.ISnaptubeLicensingService");
                    if (hg3Var != null) {
                        iBinder = hg3Var.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (!this.a.transact(1, obtain, null, 1) && a.g0() != null) {
                        a.g0().f(hg3Var);
                        obtain.recycle();
                        return;
                    }
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain.recycle();
                    throw th;
                }
            }
        }

        public a() {
            attachInterface(this, "com.snaptube.license.ISnaptubeLicensingService");
        }

        public static ig3 f0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.snaptube.license.ISnaptubeLicensingService");
            if (queryLocalInterface != null && (queryLocalInterface instanceof ig3)) {
                return (ig3) queryLocalInterface;
            }
            return new C0530a(iBinder);
        }

        public static ig3 g0() {
            return C0530a.b;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.snaptube.license.ISnaptubeLicensingService");
                return true;
            }
            parcel.enforceInterface("com.snaptube.license.ISnaptubeLicensingService");
            f(hg3.a.f0(parcel.readStrongBinder()));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
