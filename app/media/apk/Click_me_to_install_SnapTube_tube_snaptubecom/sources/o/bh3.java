package o;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public interface bh3 extends IInterface {
    public static final String h = "android$support$customtabs$trusted$ITrustedWebActivityService".replace('$', '.');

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

    Bundle G();

    int R();

    Bundle S(Bundle bundle);

    void V(Bundle bundle);

    Bundle k(String str, Bundle bundle, IBinder iBinder);

    Bundle s();

    Bundle x(Bundle bundle);

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements bh3 {
        public a() {
            attachInterface(this, bh3.h);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = bh3.h;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 2:
                    Bundle x = x((Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.d(parcel2, x, 1);
                    break;
                case 3:
                    V((Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    break;
                case 4:
                    int R = R();
                    parcel2.writeNoException();
                    parcel2.writeInt(R);
                    break;
                case 5:
                    Bundle G = G();
                    parcel2.writeNoException();
                    b.d(parcel2, G, 1);
                    break;
                case 6:
                    Bundle S = S((Bundle) b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    b.d(parcel2, S, 1);
                    break;
                case 7:
                    Bundle s = s();
                    parcel2.writeNoException();
                    b.d(parcel2, s, 1);
                    break;
                case 8:
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
                case 9:
                    Bundle k = k(parcel.readString(), (Bundle) b.c(parcel, Bundle.CREATOR), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    b.d(parcel2, k, 1);
                    break;
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
