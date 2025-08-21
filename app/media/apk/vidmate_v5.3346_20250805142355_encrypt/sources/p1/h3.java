package p1;

import android.os.Parcel;
import com.bytedance.boost_multidex.Constants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.ArrayList;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public abstract class h3 extends n1.e1 implements e3 {
    public h3() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // n1.e1
    public final boolean E(int i6, Parcel parcel, Parcel parcel2) {
        boolean z5 = false;
        switch (i6) {
            case 1:
                ((q4) this).x((k) n1.q.a(parcel, k.CREATOR), (e7) n1.q.a(parcel, e7.CREATOR));
                parcel2.writeNoException();
                break;
            case 2:
                ((q4) this).w((y6) n1.q.a(parcel, y6.CREATOR), (e7) n1.q.a(parcel, e7.CREATOR));
                parcel2.writeNoException();
                break;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                ((q4) this).v((e7) n1.q.a(parcel, e7.CREATOR));
                parcel2.writeNoException();
                break;
            case 5:
                ((q4) this).H((k) n1.q.a(parcel, k.CREATOR), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                break;
            case 6:
                ((q4) this).D((e7) n1.q.a(parcel, e7.CREATOR));
                parcel2.writeNoException();
                break;
            case 7:
                e7 e7Var = (e7) n1.q.a(parcel, e7.CREATOR);
                if (parcel.readInt() != 0) {
                    z5 = true;
                }
                ArrayList p2 = ((q4) this).p(e7Var, z5);
                parcel2.writeNoException();
                parcel2.writeTypedList(p2);
                break;
            case 9:
                byte[] z6 = ((q4) this).z((k) n1.q.a(parcel, k.CREATOR), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(z6);
                break;
            case 10:
                ((q4) this).B(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                break;
            case 11:
                String h6 = ((q4) this).h((e7) n1.q.a(parcel, e7.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(h6);
                break;
            case 12:
                ((q4) this).i((n7) n1.q.a(parcel, n7.CREATOR), (e7) n1.q.a(parcel, e7.CREATOR));
                parcel2.writeNoException();
                break;
            case ModuleDescriptor.MODULE_VERSION /* 13 */:
                ((q4) this).I((n7) n1.q.a(parcel, n7.CREATOR));
                parcel2.writeNoException();
                break;
            case Constants.MIN_SDK_VERSION /* 14 */:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                ClassLoader classLoader = n1.q.f3001a;
                if (parcel.readInt() != 0) {
                    z5 = true;
                }
                List<y6> y5 = ((q4) this).y(readString, readString2, z5, (e7) n1.q.a(parcel, e7.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(y5);
                break;
            case 15:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                ClassLoader classLoader2 = n1.q.f3001a;
                if (parcel.readInt() != 0) {
                    z5 = true;
                }
                List<y6> l6 = ((q4) this).l(readString3, readString4, readString5, z5);
                parcel2.writeNoException();
                parcel2.writeTypedList(l6);
                break;
            case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                List<n7> n6 = ((q4) this).n(parcel.readString(), parcel.readString(), (e7) n1.q.a(parcel, e7.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(n6);
                break;
            case 17:
                List<n7> C = ((q4) this).C(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeTypedList(C);
                break;
            case 18:
                ((q4) this).r((e7) n1.q.a(parcel, e7.CREATOR));
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
