package com.tencent.shadow.core.common;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public class InstalledApk implements Parcelable {
    public static final Parcelable.Creator<InstalledApk> CREATOR = new Parcelable.Creator<InstalledApk>() { // from class: com.tencent.shadow.core.common.InstalledApk.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InstalledApk createFromParcel(Parcel parcel) {
            return new InstalledApk(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InstalledApk[] newArray(int i6) {
            return new InstalledApk[i6];
        }
    };
    public final String UUID;
    public final String apkFilePath;
    public final String libraryPath;
    public final String oDexPath;
    public final String partKey;
    public final String pluginVersion;

    public InstalledApk(String str, String str2, String str3, String str4, String str5, String str6) {
        this.apkFilePath = str;
        this.oDexPath = str2;
        this.libraryPath = str3;
        this.partKey = str4;
        this.UUID = str5;
        this.pluginVersion = str6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.apkFilePath);
        parcel.writeString(this.oDexPath);
        parcel.writeString(this.libraryPath);
        parcel.writeString(this.partKey);
        parcel.writeString(this.UUID);
        parcel.writeString(this.pluginVersion);
    }

    public InstalledApk(Parcel parcel) {
        this.apkFilePath = parcel.readString();
        this.oDexPath = parcel.readString();
        this.libraryPath = parcel.readString();
        this.partKey = parcel.readString();
        this.UUID = parcel.readString();
        this.pluginVersion = parcel.readString();
    }
}
