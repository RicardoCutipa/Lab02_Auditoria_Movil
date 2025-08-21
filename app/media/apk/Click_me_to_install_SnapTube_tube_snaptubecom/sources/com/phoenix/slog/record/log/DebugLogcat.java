package com.phoenix.slog.record.log;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes3.dex */
public class DebugLogcat extends Logcat {
    public static final Parcelable.Creator<DebugLogcat> CREATOR = new a();

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public DebugLogcat createFromParcel(Parcel parcel) {
            return new DebugLogcat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public DebugLogcat[] newArray(int i) {
            return new DebugLogcat[i];
        }
    }

    @Override // com.phoenix.slog.record.log.Logcat
    public String b() {
        return "logcat_debug";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public DebugLogcat(long j, String str, String str2, Throwable th) {
        super(j, str, str2, th, false);
        this.a = 3;
    }

    public DebugLogcat(Parcel parcel) {
        super(parcel);
    }
}
