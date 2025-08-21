package com.google.android.gms.common.api;

import a1.m;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import b1.a;
import com.bytedance.boost_multidex.BuildConfig;
import com.bytedance.boost_multidex.Constants;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Arrays;
import y0.c;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class Status extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR;
    public static final Status e = new Status(0, null);

    /* renamed from: a  reason: collision with root package name */
    public final int f411a;

    /* renamed from: b  reason: collision with root package name */
    public final int f412b;

    /* renamed from: c  reason: collision with root package name */
    public final String f413c;

    /* renamed from: d  reason: collision with root package name */
    public final PendingIntent f414d;

    static {
        new Status(14, null);
        new Status(8, null);
        new Status(15, null);
        new Status(16, null);
        new Status(17, null);
        new Status(18, null);
        CREATOR = new c();
    }

    public Status() {
        throw null;
    }

    public Status(int i6, int i7, PendingIntent pendingIntent, String str) {
        this.f411a = i6;
        this.f412b = i7;
        this.f413c = str;
        this.f414d = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        if (this.f411a != status.f411a || this.f412b != status.f412b || !m.a(this.f413c, status.f413c) || !m.a(this.f414d, status.f414d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f411a), Integer.valueOf(this.f412b), this.f413c, this.f414d});
    }

    public final String toString() {
        m.a aVar = new m.a(this);
        String str = this.f413c;
        if (str == null) {
            int i6 = this.f412b;
            switch (i6) {
                case BuildConfig.VERSION_CODE /* -1 */:
                    str = "SUCCESS_CACHE";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    StringBuilder sb = new StringBuilder(32);
                    sb.append("unknown status code: ");
                    sb.append(i6);
                    str = sb.toString();
                    break;
                case 2:
                    str = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    str = "SERVICE_DISABLED";
                    break;
                case 4:
                    str = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    str = "INVALID_ACCOUNT";
                    break;
                case 6:
                    str = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    str = "NETWORK_ERROR";
                    break;
                case 8:
                    str = "INTERNAL_ERROR";
                    break;
                case 10:
                    str = "DEVELOPER_ERROR";
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 13 */:
                    str = "ERROR";
                    break;
                case Constants.MIN_SDK_VERSION /* 14 */:
                    str = "INTERRUPTED";
                    break;
                case 15:
                    str = "TIMEOUT";
                    break;
                case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                    str = "CANCELED";
                    break;
                case 17:
                    str = "API_NOT_CONNECTED";
                    break;
                case 18:
                    str = "DEAD_CLIENT";
                    break;
            }
        }
        aVar.a(str, "statusCode");
        aVar.a(this.f414d, "resolution");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        int i7 = this.f412b;
        u1.a.Q(parcel, 1, 4);
        parcel.writeInt(i7);
        u1.a.B(parcel, 2, this.f413c);
        u1.a.A(parcel, 3, this.f414d, i6);
        int i8 = this.f411a;
        u1.a.Q(parcel, 1000, 4);
        parcel.writeInt(i8);
        u1.a.P(parcel, D);
    }

    public Status(int i6, String str) {
        this(1, i6, null, str);
    }
}
