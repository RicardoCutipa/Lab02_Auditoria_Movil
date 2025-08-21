package com.bytedance.adsdk.ugeno.dZO;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public abstract class EW implements Parcelable {
    private final Parcelable NP;
    public static final EW EW = new EW() { // from class: com.bytedance.adsdk.ugeno.dZO.EW.1
    };
    public static final Parcelable.Creator<EW> CREATOR = new Parcelable.ClassLoaderCreator<EW>() { // from class: com.bytedance.adsdk.ugeno.dZO.EW.2
        @Override // android.os.Parcelable.Creator
        /* renamed from: EW */
        public EW createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: EW */
        public EW createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return EW.EW;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: EW */
        public EW[] newArray(int i) {
            return new EW[i];
        }
    };

    public final Parcelable EW() {
        return this.NP;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.NP, i);
    }

    private EW() {
        this.NP = null;
    }

    public EW(Parcelable parcelable) {
        if (parcelable != null) {
            this.NP = parcelable == EW ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public EW(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.NP = readParcelable == null ? EW : readParcelable;
    }
}
