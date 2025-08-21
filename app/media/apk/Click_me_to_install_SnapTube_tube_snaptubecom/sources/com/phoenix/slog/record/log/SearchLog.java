package com.phoenix.slog.record.log;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes3.dex */
public class SearchLog implements ILog {
    public static final Parcelable.Creator<SearchLog> CREATOR = new a();
    public final String a;
    public final String b;
    public final Throwable c;

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public SearchLog createFromParcel(Parcel parcel) {
            return new SearchLog(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SearchLog[] newArray(int i) {
            return new SearchLog[i];
        }
    }

    public SearchLog(String str, String str2, Throwable th) {
        this.a = str;
        this.b = str2;
        this.c = th;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeSerializable(this.c);
    }

    public SearchLog(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = (Throwable) parcel.readSerializable();
    }
}
