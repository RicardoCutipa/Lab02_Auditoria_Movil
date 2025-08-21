package com.phoenix.slog.record.log;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes3.dex */
public class InfoLogcat extends Logcat {
    public static final Parcelable.Creator<InfoLogcat> CREATOR = new a();

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public InfoLogcat createFromParcel(Parcel parcel) {
            return new InfoLogcat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public InfoLogcat[] newArray(int i) {
            return new InfoLogcat[i];
        }
    }

    @Override // com.phoenix.slog.record.log.Logcat
    public String b() {
        return "logcat_info";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public InfoLogcat(long j, String str, String str2, Throwable th) {
        super(j, str, str2, th, false);
        this.a = 4;
    }

    public InfoLogcat(Parcel parcel) {
        super(parcel);
    }
}
