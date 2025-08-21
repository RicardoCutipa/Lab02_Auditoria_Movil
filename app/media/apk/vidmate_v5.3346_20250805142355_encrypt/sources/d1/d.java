package d1;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.boost_multidex.Constants;
import com.google.android.gms.common.stats.WakeLockEvent;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.ArrayList;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class d implements Parcelable.Creator<WakeLockEvent> {
    @Override // android.os.Parcelable.Creator
    public final WakeLockEvent createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        String str = null;
        ArrayList<String> arrayList = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        float f6 = 0.0f;
        boolean z5 = false;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    i6 = b1.b.h(parcel, readInt);
                    break;
                case 2:
                    j6 = b1.b.i(parcel, readInt);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    b1.b.k(parcel, readInt);
                    break;
                case 4:
                    str = b1.b.c(parcel, readInt);
                    break;
                case 5:
                    i8 = b1.b.h(parcel, readInt);
                    break;
                case 6:
                    int j9 = b1.b.j(parcel, readInt);
                    int dataPosition = parcel.dataPosition();
                    if (j9 == 0) {
                        arrayList = null;
                        break;
                    } else {
                        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                        parcel.setDataPosition(dataPosition + j9);
                        arrayList = createStringArrayList;
                        break;
                    }
                case 8:
                    j7 = b1.b.i(parcel, readInt);
                    break;
                case 10:
                    str3 = b1.b.c(parcel, readInt);
                    break;
                case 11:
                    i7 = b1.b.h(parcel, readInt);
                    break;
                case 12:
                    str2 = b1.b.c(parcel, readInt);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 13 */:
                    str4 = b1.b.c(parcel, readInt);
                    break;
                case Constants.MIN_SDK_VERSION /* 14 */:
                    i9 = b1.b.h(parcel, readInt);
                    break;
                case 15:
                    b1.b.m(parcel, readInt, 4);
                    f6 = parcel.readFloat();
                    break;
                case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                    j8 = b1.b.i(parcel, readInt);
                    break;
                case 17:
                    str5 = b1.b.c(parcel, readInt);
                    break;
                case 18:
                    z5 = b1.b.f(parcel, readInt);
                    break;
            }
        }
        b1.b.e(parcel, l6);
        return new WakeLockEvent(i6, j6, i7, str, i8, arrayList, str2, j7, i9, str3, str4, f6, j8, str5, z5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ WakeLockEvent[] newArray(int i6) {
        return new WakeLockEvent[i6];
    }
}
