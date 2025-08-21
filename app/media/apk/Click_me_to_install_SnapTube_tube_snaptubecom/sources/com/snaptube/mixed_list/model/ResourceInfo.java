package com.snaptube.mixed_list.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.gson.JsonSyntaxException;
import java.io.Serializable;
import o.d03;
/* loaded from: classes3.dex */
public class ResourceInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<ResourceInfo> CREATOR = new a();
    public String cover;
    public String id;
    public String title;
    public String url;
    public long viewCount;

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ResourceInfo createFromParcel(Parcel parcel) {
            return new ResourceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ResourceInfo[] newArray(int i) {
            return new ResourceInfo[i];
        }
    }

    @Nullable
    public static ResourceInfo from(String str) {
        try {
            return (ResourceInfo) d03.b(str, ResourceInfo.class);
        } catch (JsonSyntaxException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "{\"id\":\"" + this.id + "\", \"url\":\"" + this.url + "\", \"cover\":\"" + this.cover + "\", \"title\":\"" + this.title + "\", \"viewCount\":\"" + this.viewCount + "\"}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.url);
        parcel.writeString(this.cover);
        parcel.writeString(this.title);
        parcel.writeLong(this.viewCount);
    }

    public ResourceInfo(String str, String str2, String str3, String str4, long j) {
        this.id = str;
        this.url = str2;
        this.cover = str3;
        this.title = str4;
        this.viewCount = j;
    }

    private ResourceInfo(Parcel parcel) {
        this.id = parcel.readString();
        this.url = parcel.readString();
        this.cover = parcel.readString();
        this.title = parcel.readString();
        this.viewCount = parcel.readLong();
    }
}
