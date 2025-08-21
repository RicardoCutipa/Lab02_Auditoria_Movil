package x0;

import a1.m;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.boost_multidex.BuildConfig;
import com.bytedance.boost_multidex.Constants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Arrays;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class b extends b1.a {

    /* renamed from: a  reason: collision with root package name */
    public final int f4635a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4636b;

    /* renamed from: c  reason: collision with root package name */
    public final PendingIntent f4637c;

    /* renamed from: d  reason: collision with root package name */
    public final String f4638d;
    public static final b e = new b(0);
    public static final Parcelable.Creator<b> CREATOR = new l();

    public b() {
        throw null;
    }

    public b(int i6, int i7, PendingIntent pendingIntent, String str) {
        this.f4635a = i6;
        this.f4636b = i7;
        this.f4637c = pendingIntent;
        this.f4638d = str;
    }

    public static String h(int i6) {
        if (i6 != 99) {
            if (i6 != 1500) {
                switch (i6) {
                    case BuildConfig.VERSION_CODE /* -1 */:
                        return "UNKNOWN";
                    case 0:
                        return "SUCCESS";
                    case 1:
                        return "SERVICE_MISSING";
                    case 2:
                        return "SERVICE_VERSION_UPDATE_REQUIRED";
                    case 3:
                        return "SERVICE_DISABLED";
                    case 4:
                        return "SIGN_IN_REQUIRED";
                    case 5:
                        return "INVALID_ACCOUNT";
                    case 6:
                        return "RESOLUTION_REQUIRED";
                    case 7:
                        return "NETWORK_ERROR";
                    case 8:
                        return "INTERNAL_ERROR";
                    case 9:
                        return "SERVICE_INVALID";
                    case 10:
                        return "DEVELOPER_ERROR";
                    case 11:
                        return "LICENSE_CHECK_FAILED";
                    default:
                        switch (i6) {
                            case ModuleDescriptor.MODULE_VERSION /* 13 */:
                                return "CANCELED";
                            case Constants.MIN_SDK_VERSION /* 14 */:
                                return "TIMEOUT";
                            case 15:
                                return "INTERRUPTED";
                            case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                                return "API_UNAVAILABLE";
                            case 17:
                                return "SIGN_IN_FAILED";
                            case 18:
                                return "SERVICE_UPDATING";
                            case 19:
                                return "SERVICE_MISSING_PERMISSION";
                            case 20:
                                return "RESTRICTED_PROFILE";
                            case 21:
                                return "API_VERSION_UPDATE_REQUIRED";
                            default:
                                StringBuilder sb = new StringBuilder(31);
                                sb.append("UNKNOWN_ERROR_CODE(");
                                sb.append(i6);
                                sb.append(")");
                                return sb.toString();
                        }
                }
            }
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        return "UNFINISHED";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f4636b == bVar.f4636b && a1.m.a(this.f4637c, bVar.f4637c) && a1.m.a(this.f4638d, bVar.f4638d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4636b), this.f4637c, this.f4638d});
    }

    public final String toString() {
        m.a aVar = new m.a(this);
        aVar.a(h(this.f4636b), "statusCode");
        aVar.a(this.f4637c, "resolution");
        aVar.a(this.f4638d, "message");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        int i7 = this.f4635a;
        u1.a.Q(parcel, 1, 4);
        parcel.writeInt(i7);
        int i8 = this.f4636b;
        u1.a.Q(parcel, 2, 4);
        parcel.writeInt(i8);
        u1.a.A(parcel, 3, this.f4637c, i6);
        u1.a.B(parcel, 4, this.f4638d);
        u1.a.P(parcel, D);
    }

    public b(int i6) {
        this(1, i6, null, null);
    }

    public b(int i6, PendingIntent pendingIntent) {
        this(1, i6, pendingIntent, null);
    }
}
