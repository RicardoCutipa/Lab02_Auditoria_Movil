package q1;

import a1.o;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class c extends b1.a {
    public static final Parcelable.Creator<c> CREATOR = new d();

    /* renamed from: a  reason: collision with root package name */
    public final int f4113a;

    /* renamed from: b  reason: collision with root package name */
    public final x0.b f4114b;

    /* renamed from: c  reason: collision with root package name */
    public final o f4115c;

    public c(int i6, x0.b bVar, o oVar) {
        this.f4113a = i6;
        this.f4114b = bVar;
        this.f4115c = oVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        int i7 = this.f4113a;
        u1.a.Q(parcel, 1, 4);
        parcel.writeInt(i7);
        u1.a.A(parcel, 2, this.f4114b, i6);
        u1.a.A(parcel, 3, this.f4115c, i6);
        u1.a.P(parcel, D);
    }
}
