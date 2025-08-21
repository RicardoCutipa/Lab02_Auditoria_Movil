package a1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class t extends b1.a {
    public static final Parcelable.Creator<t> CREATOR = new s();

    /* renamed from: a  reason: collision with root package name */
    public Bundle f78a;

    /* renamed from: b  reason: collision with root package name */
    public x0.d[] f79b;

    /* renamed from: c  reason: collision with root package name */
    public int f80c;

    public t(Bundle bundle, x0.d[] dVarArr, int i6) {
        this.f78a = bundle;
        this.f79b = dVarArr;
        this.f80c = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        u1.a.y(parcel, 1, this.f78a);
        u1.a.C(parcel, 2, this.f79b, i6);
        int i7 = this.f80c;
        u1.a.Q(parcel, 3, 4);
        parcel.writeInt(i7);
        u1.a.P(parcel, D);
    }

    public t() {
    }
}
