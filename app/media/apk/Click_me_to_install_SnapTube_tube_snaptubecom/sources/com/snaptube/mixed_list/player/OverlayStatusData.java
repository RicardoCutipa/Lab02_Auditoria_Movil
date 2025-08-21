package com.snaptube.mixed_list.player;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes3.dex */
public class OverlayStatusData implements Parcelable {
    public static final Parcelable.Creator<OverlayStatusData> CREATOR = new a();
    public int a;
    public long b;
    public float c;

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public OverlayStatusData createFromParcel(Parcel parcel) {
            return new OverlayStatusData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public OverlayStatusData[] newArray(int i) {
            return new OverlayStatusData[i];
        }
    }

    public OverlayStatusData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeLong(this.b);
        parcel.writeFloat(this.c);
    }

    public OverlayStatusData(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readLong();
        this.c = parcel.readFloat();
    }
}
