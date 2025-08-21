package p1;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.boost_multidex.Constants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.ArrayList;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class d7 implements Parcelable.Creator<e7> {
    @Override // android.os.Parcelable.Creator
    public final e7 createFromParcel(Parcel parcel) {
        boolean z5;
        int l6 = b1.b.l(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        Boolean bool = null;
        ArrayList<String> arrayList = null;
        String str8 = null;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = -2147483648L;
        boolean z6 = true;
        boolean z7 = false;
        int i6 = 0;
        boolean z8 = true;
        boolean z9 = true;
        boolean z10 = false;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    str = b1.b.c(parcel, readInt);
                    break;
                case 3:
                    str2 = b1.b.c(parcel, readInt);
                    break;
                case 4:
                    str3 = b1.b.c(parcel, readInt);
                    break;
                case 5:
                    str4 = b1.b.c(parcel, readInt);
                    break;
                case 6:
                    j6 = b1.b.i(parcel, readInt);
                    break;
                case 7:
                    j7 = b1.b.i(parcel, readInt);
                    break;
                case 8:
                    str5 = b1.b.c(parcel, readInt);
                    break;
                case 9:
                    z6 = b1.b.f(parcel, readInt);
                    break;
                case 10:
                    z7 = b1.b.f(parcel, readInt);
                    break;
                case 11:
                    j11 = b1.b.i(parcel, readInt);
                    break;
                case 12:
                    str6 = b1.b.c(parcel, readInt);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 13 */:
                    j8 = b1.b.i(parcel, readInt);
                    break;
                case Constants.MIN_SDK_VERSION /* 14 */:
                    j9 = b1.b.i(parcel, readInt);
                    break;
                case 15:
                    i6 = b1.b.h(parcel, readInt);
                    break;
                case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                    z8 = b1.b.f(parcel, readInt);
                    break;
                case 17:
                    z9 = b1.b.f(parcel, readInt);
                    break;
                case 18:
                    z10 = b1.b.f(parcel, readInt);
                    break;
                case 19:
                    str7 = b1.b.c(parcel, readInt);
                    break;
                case 20:
                default:
                    b1.b.k(parcel, readInt);
                    break;
                case 21:
                    int j12 = b1.b.j(parcel, readInt);
                    if (j12 == 0) {
                        bool = null;
                        break;
                    } else {
                        b1.b.n(parcel, j12, 4);
                        if (parcel.readInt() != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        bool = Boolean.valueOf(z5);
                        break;
                    }
                case Constants.ENDHDR /* 22 */:
                    j10 = b1.b.i(parcel, readInt);
                    break;
                case 23:
                    int j13 = b1.b.j(parcel, readInt);
                    int dataPosition = parcel.dataPosition();
                    if (j13 == 0) {
                        arrayList = null;
                        break;
                    } else {
                        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                        parcel.setDataPosition(dataPosition + j13);
                        arrayList = createStringArrayList;
                        break;
                    }
                case 24:
                    str8 = b1.b.c(parcel, readInt);
                    break;
            }
        }
        b1.b.e(parcel, l6);
        return new e7(str, str2, str3, str4, j6, j7, str5, z6, z7, j11, str6, j8, j9, i6, z8, z9, z10, str7, bool, j10, arrayList, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ e7[] newArray(int i6) {
        return new e7[i6];
    }
}
