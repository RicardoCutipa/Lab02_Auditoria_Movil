package com.snaptube.mixed_list.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
/* loaded from: classes3.dex */
public final class CommentInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<CommentInfo> CREATOR = new a();
    public String commentId;
    public String parentId;
    public String resourceId;

    /* loaded from: classes3.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public CommentInfo createFromParcel(Parcel parcel) {
            return new CommentInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public CommentInfo[] newArray(int i) {
            return new CommentInfo[i];
        }
    }

    public CommentInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.commentId);
        parcel.writeString(this.parentId);
        parcel.writeString(this.resourceId);
    }

    public CommentInfo(Parcel parcel) {
        this.commentId = parcel.readString();
        this.parentId = parcel.readString();
        this.resourceId = parcel.readString();
    }
}
