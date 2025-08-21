package m;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: FragmentManager.java */
/* loaded from: classes.dex */
public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public j[] f2390a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f2391b;

    /* renamed from: c  reason: collision with root package name */
    public b[] f2392c;

    /* renamed from: d  reason: collision with root package name */
    public int f2393d;
    public int e;

    /* compiled from: FragmentManager.java */
    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<i> {
        @Override // android.os.Parcelable.Creator
        public final i createFromParcel(Parcel parcel) {
            return new i(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final i[] newArray(int i6) {
            return new i[i6];
        }
    }

    public i() {
        this.f2393d = -1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeTypedArray(this.f2390a, i6);
        parcel.writeIntArray(this.f2391b);
        parcel.writeTypedArray(this.f2392c, i6);
        parcel.writeInt(this.f2393d);
        parcel.writeInt(this.e);
    }

    public i(Parcel parcel) {
        this.f2393d = -1;
        this.f2390a = (j[]) parcel.createTypedArray(j.CREATOR);
        this.f2391b = parcel.createIntArray();
        this.f2392c = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f2393d = parcel.readInt();
        this.e = parcel.readInt();
    }
}
