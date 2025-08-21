package com.phoenix.slog.record.log;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes3.dex */
public class VerboseLogcat extends Logcat {
    public static final Parcelable.Creator<VerboseLogcat> CREATOR = new a();

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public VerboseLogcat createFromParcel(Parcel parcel) {
            return new VerboseLogcat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public VerboseLogcat[] newArray(int i) {
            return new VerboseLogcat[i];
        }
    }

    @Override // com.phoenix.slog.record.log.Logcat
    public String b() {
        return "logcat_verbose";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public VerboseLogcat(long j, String str, String str2, Throwable th) {
        super(j, str, str2, th, false);
        this.a = 2;
    }

    public VerboseLogcat(Parcel parcel) {
        super(parcel);
    }
}
