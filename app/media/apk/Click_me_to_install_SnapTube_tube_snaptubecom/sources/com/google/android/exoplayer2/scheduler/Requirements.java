package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ju;
import o.ni8;
/* loaded from: classes2.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new a();
    public final int a;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface RequirementFlags {
    }

    /* loaded from: classes2.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public Requirements[] newArray(int i) {
            return new Requirements[i];
        }
    }

    public Requirements(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
    }

    public static boolean i(ConnectivityManager connectivityManager) {
        Network activeNetwork;
        if (ni8.a >= 24) {
            activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                return false;
            }
            try {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                    return true;
                }
                return false;
            } catch (Throwable unused) {
                return true;
            }
        }
        return true;
    }

    public boolean a(Context context) {
        if (c(context) == 0) {
            return true;
        }
        return false;
    }

    public final int b(Context context) {
        if (!j()) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) ju.e(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && i(connectivityManager)) {
            if (!n() || !connectivityManager.isActiveNetworkMetered()) {
                return 0;
            }
            return 2;
        }
        return this.a & 3;
    }

    public int c(Context context) {
        int b = b(context);
        if (d() && !e(context)) {
            b |= 8;
        }
        if (h() && !f(context)) {
            return b | 4;
        }
        return b;
    }

    public boolean d() {
        if ((this.a & 8) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean e(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        if (intExtra != 2 && intExtra != 5) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Requirements.class == obj.getClass() && this.a == ((Requirements) obj).a) {
            return true;
        }
        return false;
    }

    public final boolean f(Context context) {
        boolean isDeviceIdleMode;
        PowerManager powerManager = (PowerManager) ju.e(context.getSystemService("power"));
        int i = ni8.a;
        if (i >= 23) {
            isDeviceIdleMode = powerManager.isDeviceIdleMode();
            return isDeviceIdleMode;
        } else if (i < 20 ? !powerManager.isScreenOn() : !powerManager.isInteractive()) {
            return true;
        } else {
            return false;
        }
    }

    public boolean h() {
        if ((this.a & 4) != 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.a;
    }

    public boolean j() {
        if ((this.a & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean n() {
        if ((this.a & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }
}
