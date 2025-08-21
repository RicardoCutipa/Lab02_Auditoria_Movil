package o;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import o.da3;
/* loaded from: classes2.dex */
public interface ea3 extends IInterface {
    void T(da3 da3Var, String str);

    void a(da3 da3Var, Bundle bundle);

    /* loaded from: classes2.dex */
    public static abstract class a extends Binder implements ea3 {

        /* renamed from: o.ea3$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static class C0511a implements ea3 {
            public static ea3 b;
            public IBinder a;

            public C0511a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // o.ea3
            public void T(da3 da3Var, String str) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
                    if (da3Var != null) {
                        iBinder = da3Var.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeString(str);
                    if (!this.a.transact(1, obtain, obtain2, 0) && a.g0() != null) {
                        a.g0().T(da3Var, str);
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    obtain2.readException();
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public a() {
            attachInterface(this, "com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
        }

        public static ea3 f0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
            if (queryLocalInterface != null && (queryLocalInterface instanceof ea3)) {
                return (ea3) queryLocalInterface;
            }
            return new C0511a(iBinder);
        }

        public static ea3 g0() {
            return C0511a.b;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Bundle bundle;
            if (i != 1) {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
                    return true;
                }
                parcel.enforceInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
                da3 f0 = da3.a.f0(parcel.readStrongBinder());
                if (parcel.readInt() != 0) {
                    bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                } else {
                    bundle = null;
                }
                a(f0, bundle);
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksService");
            T(da3.a.f0(parcel.readStrongBinder()), parcel.readString());
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
