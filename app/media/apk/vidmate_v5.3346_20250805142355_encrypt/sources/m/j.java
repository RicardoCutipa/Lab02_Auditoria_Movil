package m;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: FragmentState.java */
/* loaded from: classes.dex */
public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public final String f2394a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2395b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2396c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2397d;
    public final int e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2398f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f2399g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f2400h;

    /* renamed from: i  reason: collision with root package name */
    public final Bundle f2401i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f2402j;

    /* renamed from: k  reason: collision with root package name */
    public Bundle f2403k;

    /* renamed from: l  reason: collision with root package name */
    public d f2404l;

    /* compiled from: FragmentState.java */
    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<j> {
        @Override // android.os.Parcelable.Creator
        public final j createFromParcel(Parcel parcel) {
            return new j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final j[] newArray(int i6) {
            return new j[i6];
        }
    }

    public j(d dVar) {
        this.f2394a = dVar.getClass().getName();
        this.f2395b = dVar.f2311d;
        this.f2396c = dVar.f2318l;
        this.f2397d = dVar.f2329w;
        this.e = dVar.f2330x;
        this.f2398f = dVar.f2331y;
        this.f2399g = dVar.B;
        this.f2400h = dVar.A;
        this.f2401i = dVar.f2312f;
        this.f2402j = dVar.f2332z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f2394a);
        parcel.writeInt(this.f2395b);
        parcel.writeInt(this.f2396c ? 1 : 0);
        parcel.writeInt(this.f2397d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f2398f);
        parcel.writeInt(this.f2399g ? 1 : 0);
        parcel.writeInt(this.f2400h ? 1 : 0);
        parcel.writeBundle(this.f2401i);
        parcel.writeInt(this.f2402j ? 1 : 0);
        parcel.writeBundle(this.f2403k);
    }

    public j(Parcel parcel) {
        this.f2394a = parcel.readString();
        this.f2395b = parcel.readInt();
        this.f2396c = parcel.readInt() != 0;
        this.f2397d = parcel.readInt();
        this.e = parcel.readInt();
        this.f2398f = parcel.readString();
        this.f2399g = parcel.readInt() != 0;
        this.f2400h = parcel.readInt() != 0;
        this.f2401i = parcel.readBundle();
        this.f2402j = parcel.readInt() != 0;
        this.f2403k = parcel.readBundle();
    }
}
