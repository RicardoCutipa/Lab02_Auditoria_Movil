package a1;

import a1.h;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class o extends b1.a {
    public static final Parcelable.Creator<o> CREATOR = new r();

    /* renamed from: a  reason: collision with root package name */
    public final int f69a;

    /* renamed from: b  reason: collision with root package name */
    public IBinder f70b;

    /* renamed from: c  reason: collision with root package name */
    public x0.b f71c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f72d;
    public boolean e;

    public o(int i6, IBinder iBinder, x0.b bVar, boolean z5, boolean z6) {
        this.f69a = i6;
        this.f70b = iBinder;
        this.f71c = bVar;
        this.f72d = z5;
        this.e = z6;
    }

    public final boolean equals(Object obj) {
        Object c0001a;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f71c.equals(oVar.f71c)) {
            IBinder iBinder = this.f70b;
            int i6 = h.a.f62a;
            Object obj2 = null;
            if (iBinder == null) {
                c0001a = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof h) {
                    c0001a = (h) queryLocalInterface;
                } else {
                    c0001a = new h.a.C0001a(iBinder);
                }
            }
            IBinder iBinder2 = oVar.f70b;
            if (iBinder2 != null) {
                IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface2 instanceof h) {
                    obj2 = (h) queryLocalInterface2;
                } else {
                    obj2 = new h.a.C0001a(iBinder2);
                }
            }
            if (c0001a.equals(obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int D = u1.a.D(parcel, 20293);
        int i7 = this.f69a;
        u1.a.Q(parcel, 1, 4);
        parcel.writeInt(i7);
        u1.a.z(parcel, 2, this.f70b);
        u1.a.A(parcel, 3, this.f71c, i6);
        boolean z5 = this.f72d;
        u1.a.Q(parcel, 4, 4);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.e;
        u1.a.Q(parcel, 5, 4);
        parcel.writeInt(z6 ? 1 : 0);
        u1.a.P(parcel, D);
    }
}
