package o;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.firebase.dynamiclinks.internal.DynamicLinkData;
import com.google.firebase.dynamiclinks.internal.ShortDynamicLinkImpl;
/* loaded from: classes2.dex */
public interface da3 extends IInterface {
    void E(Status status, ShortDynamicLinkImpl shortDynamicLinkImpl);

    void t(Status status, DynamicLinkData dynamicLinkData);

    /* loaded from: classes2.dex */
    public static abstract class a extends Binder implements da3 {

        /* renamed from: o.da3$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static class C0505a implements da3 {
            public IBinder a;

            public C0505a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }
        }

        public a() {
            attachInterface(this, "com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
        }

        public static da3 f0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
            if (queryLocalInterface != null && (queryLocalInterface instanceof da3)) {
                return (da3) queryLocalInterface;
            }
            return new C0505a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Status status;
            Status status2;
            DynamicLinkData dynamicLinkData = null;
            ShortDynamicLinkImpl shortDynamicLinkImpl = null;
            if (i != 1) {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
                    return true;
                }
                parcel.enforceInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
                if (parcel.readInt() != 0) {
                    status2 = Status.CREATOR.createFromParcel(parcel);
                } else {
                    status2 = null;
                }
                if (parcel.readInt() != 0) {
                    shortDynamicLinkImpl = ShortDynamicLinkImpl.CREATOR.createFromParcel(parcel);
                }
                E(status2, shortDynamicLinkImpl);
                return true;
            }
            parcel.enforceInterface("com.google.firebase.dynamiclinks.internal.IDynamicLinksCallbacks");
            if (parcel.readInt() != 0) {
                status = Status.CREATOR.createFromParcel(parcel);
            } else {
                status = null;
            }
            if (parcel.readInt() != 0) {
                dynamicLinkData = DynamicLinkData.CREATOR.createFromParcel(parcel);
            }
            t(status, dynamicLinkData);
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
