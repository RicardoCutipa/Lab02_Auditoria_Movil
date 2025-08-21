package o;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import o.t93;
/* loaded from: classes.dex */
public interface u93 extends IInterface {
    public static final String d = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* loaded from: classes.dex */
    public static class b {
        public static Object c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void d(Parcel parcel, Parcelable parcelable, int i) {
            if (parcelable != null) {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i);
                return;
            }
            parcel.writeInt(0);
        }
    }

    boolean B(t93 t93Var, Uri uri, int i, Bundle bundle);

    boolean H(t93 t93Var, Bundle bundle);

    boolean I(t93 t93Var, Bundle bundle);

    boolean L(t93 t93Var, Bundle bundle);

    boolean M(long j);

    boolean O(t93 t93Var, IBinder iBinder, Bundle bundle);

    boolean W(t93 t93Var, int i, Uri uri, Bundle bundle);

    Bundle i(String str, Bundle bundle);

    boolean j(t93 t93Var, Uri uri);

    int m(t93 t93Var, String str, Bundle bundle);

    boolean n(t93 t93Var, Uri uri, Bundle bundle);

    boolean u(t93 t93Var);

    boolean z(t93 t93Var, Uri uri, Bundle bundle, List list);

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements u93 {

        /* renamed from: o.u93$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0566a implements u93 {
            public IBinder a;

            public C0566a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // o.u93
            public boolean H(t93 t93Var, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(u93.d);
                    obtain.writeStrongInterface(t93Var);
                    boolean z = false;
                    b.d(obtain, bundle, 0);
                    this.a.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // o.u93
            public boolean L(t93 t93Var, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(u93.d);
                    obtain.writeStrongInterface(t93Var);
                    boolean z = false;
                    b.d(obtain, bundle, 0);
                    this.a.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // o.u93
            public boolean O(t93 t93Var, IBinder iBinder, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(u93.d);
                    obtain.writeStrongInterface(t93Var);
                    obtain.writeStrongBinder(iBinder);
                    boolean z = false;
                    b.d(obtain, bundle, 0);
                    this.a.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // o.u93
            public boolean u(t93 t93Var) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(u93.d);
                    obtain.writeStrongInterface(t93Var);
                    boolean z = false;
                    this.a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, u93.d);
        }

        public static u93 f0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(u93.d);
            if (queryLocalInterface != null && (queryLocalInterface instanceof u93)) {
                return (u93) queryLocalInterface;
            }
            return new C0566a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = u93.d;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 2:
                    boolean M = M(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(M ? 1 : 0);
                    break;
                case 3:
                    boolean u = u(t93.a.f0(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(u ? 1 : 0);
                    break;
                case 4:
                    Parcelable.Creator creator = Bundle.CREATOR;
                    boolean z = z(t93.a.f0(parcel.readStrongBinder()), (Uri) b.c(parcel, Uri.CREATOR), (Bundle) b.c(parcel, creator), parcel.createTypedArrayList(creator));
                    parcel2.writeNoException();
                    parcel2.writeInt(z ? 1 : 0);
                    break;
                case 5:
                    Bundle i3 = i(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.d(parcel2, i3, 1);
                    break;
                case 6:
                    boolean I = I(t93.a.f0(parcel.readStrongBinder()), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(I ? 1 : 0);
                    break;
                case 7:
                    boolean j = j(t93.a.f0(parcel.readStrongBinder()), (Uri) b.c(parcel, Uri.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(j ? 1 : 0);
                    break;
                case 8:
                    int m = m(t93.a.f0(parcel.readStrongBinder()), parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(m);
                    break;
                case 9:
                    boolean W = W(t93.a.f0(parcel.readStrongBinder()), parcel.readInt(), (Uri) b.c(parcel, Uri.CREATOR), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(W ? 1 : 0);
                    break;
                case 10:
                    boolean H = H(t93.a.f0(parcel.readStrongBinder()), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(H ? 1 : 0);
                    break;
                case 11:
                    boolean n = n(t93.a.f0(parcel.readStrongBinder()), (Uri) b.c(parcel, Uri.CREATOR), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(n ? 1 : 0);
                    break;
                case 12:
                    boolean B = B(t93.a.f0(parcel.readStrongBinder()), (Uri) b.c(parcel, Uri.CREATOR), parcel.readInt(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(B ? 1 : 0);
                    break;
                case 13:
                    boolean L = L(t93.a.f0(parcel.readStrongBinder()), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(L ? 1 : 0);
                    break;
                case 14:
                    boolean O = O(t93.a.f0(parcel.readStrongBinder()), parcel.readStrongBinder(), (Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(O ? 1 : 0);
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
