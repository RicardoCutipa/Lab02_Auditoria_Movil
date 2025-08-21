package com.phoenix.slog.record.log;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes3.dex */
public class NetCheckLogcat extends Logcat {
    public static final Parcelable.Creator<NetCheckLogcat> CREATOR = new a();

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public NetCheckLogcat createFromParcel(Parcel parcel) {
            return new NetCheckLogcat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public NetCheckLogcat[] newArray(int i) {
            return new NetCheckLogcat[i];
        }
    }

    @Override // com.phoenix.slog.record.log.Logcat
    public String b() {
        return "logcat_netCheck";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public NetCheckLogcat(long j, String str, String str2) {
        super(j, str, str2, null, false);
        this.a = 16;
    }

    public NetCheckLogcat(Parcel parcel) {
        super(parcel);
    }
}
