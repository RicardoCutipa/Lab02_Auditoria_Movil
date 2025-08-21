package o;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* loaded from: classes4.dex */
public interface qg3 extends IInterface {
    void C(String str, String str2, boolean z);

    void U(String str, String str2, int i, boolean z);

    void g(String str, String str2, int i);

    int p();

    /* loaded from: classes4.dex */
    public static abstract class a extends Binder implements qg3 {

        /* renamed from: o.qg3$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static class C0555a implements qg3 {
            public static qg3 b;
            public IBinder a;

            public C0555a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // o.qg3
            public void C(String str, String str2, boolean z) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeInt(z ? 1 : 0);
                    if (!this.a.transact(1, obtain, obtain2, 0) && a.g0() != null) {
                        a.g0().C(str, str2, z);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // o.qg3
            public void U(String str, String str2, int i, boolean z) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    if (!this.a.transact(3, obtain, obtain2, 0) && a.g0() != null) {
                        a.g0().U(str, str2, i, z);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public a() {
            attachInterface(this, "com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
        }

        public static qg3 f0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
            if (queryLocalInterface != null && (queryLocalInterface instanceof qg3)) {
                return (qg3) queryLocalInterface;
            }
            return new C0555a(iBinder);
        }

        public static qg3 g0() {
            return C0555a.b;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            boolean z = false;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 1598968902) {
                                return super.onTransact(i, parcel, parcel2, i2);
                            }
                            parcel2.writeString("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
                            return true;
                        }
                        parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
                        int p = p();
                        parcel2.writeNoException();
                        parcel2.writeInt(p);
                        return true;
                    }
                    parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
                    String readString = parcel.readString();
                    String readString2 = parcel.readString();
                    int readInt = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    U(readString, readString2, readInt, z);
                    parcel2.writeNoException();
                    return true;
                }
                parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
                g(parcel.readString(), parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
            parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            }
            C(readString3, readString4, z);
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
