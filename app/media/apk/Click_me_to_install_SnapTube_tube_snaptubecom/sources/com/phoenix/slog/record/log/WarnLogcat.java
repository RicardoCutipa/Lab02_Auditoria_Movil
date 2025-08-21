package com.phoenix.slog.record.log;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes3.dex */
public class WarnLogcat extends Logcat {
    public static final Parcelable.Creator<WarnLogcat> CREATOR = new a();

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public WarnLogcat createFromParcel(Parcel parcel) {
            return new WarnLogcat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public WarnLogcat[] newArray(int i) {
            return new WarnLogcat[i];
        }
    }

    @Override // com.phoenix.slog.record.log.Logcat
    public String b() {
        return "logcat_warn";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public WarnLogcat(long j, String str, String str2, Throwable th) {
        super(j, str, str2, th, false);
        this.a = 5;
    }

    public WarnLogcat(Parcel parcel) {
        super(parcel);
    }
}
