package m;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import m.a;
/* compiled from: BackStackRecord.java */
/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f2297a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2298b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2299c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2300d;
    public final int e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2301f;

    /* renamed from: g  reason: collision with root package name */
    public final CharSequence f2302g;

    /* renamed from: h  reason: collision with root package name */
    public final int f2303h;

    /* renamed from: i  reason: collision with root package name */
    public final CharSequence f2304i;

    /* renamed from: j  reason: collision with root package name */
    public final ArrayList<String> f2305j;

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList<String> f2306k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f2307l;

    /* compiled from: BackStackRecord.java */
    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public final b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b[] newArray(int i6) {
            return new b[i6];
        }
    }

    public b(m.a aVar) {
        int size = aVar.f2275b.size();
        this.f2297a = new int[size * 6];
        if (aVar.f2281i) {
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                a.C0038a c0038a = aVar.f2275b.get(i7);
                int[] iArr = this.f2297a;
                int i8 = i6 + 1;
                iArr[i6] = c0038a.f2292a;
                int i9 = i8 + 1;
                d dVar = c0038a.f2293b;
                iArr[i8] = dVar != null ? dVar.f2311d : -1;
                int i10 = i9 + 1;
                iArr[i9] = c0038a.f2294c;
                int i11 = i10 + 1;
                iArr[i10] = c0038a.f2295d;
                int i12 = i11 + 1;
                iArr[i11] = c0038a.e;
                i6 = i12 + 1;
                iArr[i12] = c0038a.f2296f;
            }
            this.f2298b = aVar.f2279g;
            this.f2299c = aVar.f2280h;
            this.f2300d = aVar.f2282j;
            this.e = aVar.f2284l;
            this.f2301f = aVar.f2285m;
            this.f2302g = aVar.f2286n;
            this.f2303h = aVar.f2287o;
            this.f2304i = aVar.f2288p;
            this.f2305j = aVar.f2289q;
            this.f2306k = aVar.f2290r;
            this.f2307l = aVar.f2291s;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeIntArray(this.f2297a);
        parcel.writeInt(this.f2298b);
        parcel.writeInt(this.f2299c);
        parcel.writeString(this.f2300d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f2301f);
        TextUtils.writeToParcel(this.f2302g, parcel, 0);
        parcel.writeInt(this.f2303h);
        TextUtils.writeToParcel(this.f2304i, parcel, 0);
        parcel.writeStringList(this.f2305j);
        parcel.writeStringList(this.f2306k);
        parcel.writeInt(this.f2307l ? 1 : 0);
    }

    public b(Parcel parcel) {
        this.f2297a = parcel.createIntArray();
        this.f2298b = parcel.readInt();
        this.f2299c = parcel.readInt();
        this.f2300d = parcel.readString();
        this.e = parcel.readInt();
        this.f2301f = parcel.readInt();
        this.f2302g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f2303h = parcel.readInt();
        this.f2304i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f2305j = parcel.createStringArrayList();
        this.f2306k = parcel.createStringArrayList();
        this.f2307l = parcel.readInt() != 0;
    }
}
