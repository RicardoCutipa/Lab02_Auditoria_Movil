package p1;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class g3 extends n1.a implements e3 {
    public g3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // p1.e3
    public final void B(long j6, String str, String str2, String str3) {
        Parcel E = E();
        E.writeLong(j6);
        E.writeString(str);
        E.writeString(str2);
        E.writeString(str3);
        G(E, 10);
    }

    @Override // p1.e3
    public final List<n7> C(String str, String str2, String str3) {
        Parcel E = E();
        E.writeString(str);
        E.writeString(str2);
        E.writeString(str3);
        Parcel F = F(E, 17);
        ArrayList createTypedArrayList = F.createTypedArrayList(n7.CREATOR);
        F.recycle();
        return createTypedArrayList;
    }

    @Override // p1.e3
    public final void D(e7 e7Var) {
        Parcel E = E();
        n1.q.c(E, e7Var);
        G(E, 6);
    }

    @Override // p1.e3
    public final String h(e7 e7Var) {
        Parcel E = E();
        n1.q.c(E, e7Var);
        Parcel F = F(E, 11);
        String readString = F.readString();
        F.recycle();
        return readString;
    }

    @Override // p1.e3
    public final void i(n7 n7Var, e7 e7Var) {
        Parcel E = E();
        n1.q.c(E, n7Var);
        n1.q.c(E, e7Var);
        G(E, 12);
    }

    @Override // p1.e3
    public final List<y6> l(String str, String str2, String str3, boolean z5) {
        Parcel E = E();
        E.writeString(str);
        E.writeString(str2);
        E.writeString(str3);
        ClassLoader classLoader = n1.q.f3001a;
        E.writeInt(z5 ? 1 : 0);
        Parcel F = F(E, 15);
        ArrayList createTypedArrayList = F.createTypedArrayList(y6.CREATOR);
        F.recycle();
        return createTypedArrayList;
    }

    @Override // p1.e3
    public final List<n7> n(String str, String str2, e7 e7Var) {
        Parcel E = E();
        E.writeString(str);
        E.writeString(str2);
        n1.q.c(E, e7Var);
        Parcel F = F(E, 16);
        ArrayList createTypedArrayList = F.createTypedArrayList(n7.CREATOR);
        F.recycle();
        return createTypedArrayList;
    }

    @Override // p1.e3
    public final ArrayList p(e7 e7Var, boolean z5) {
        Parcel E = E();
        n1.q.c(E, e7Var);
        E.writeInt(z5 ? 1 : 0);
        Parcel F = F(E, 7);
        ArrayList createTypedArrayList = F.createTypedArrayList(y6.CREATOR);
        F.recycle();
        return createTypedArrayList;
    }

    @Override // p1.e3
    public final void r(e7 e7Var) {
        Parcel E = E();
        n1.q.c(E, e7Var);
        G(E, 18);
    }

    @Override // p1.e3
    public final void v(e7 e7Var) {
        Parcel E = E();
        n1.q.c(E, e7Var);
        G(E, 4);
    }

    @Override // p1.e3
    public final void w(y6 y6Var, e7 e7Var) {
        Parcel E = E();
        n1.q.c(E, y6Var);
        n1.q.c(E, e7Var);
        G(E, 2);
    }

    @Override // p1.e3
    public final void x(k kVar, e7 e7Var) {
        Parcel E = E();
        n1.q.c(E, kVar);
        n1.q.c(E, e7Var);
        G(E, 1);
    }

    @Override // p1.e3
    public final List<y6> y(String str, String str2, boolean z5, e7 e7Var) {
        Parcel E = E();
        E.writeString(str);
        E.writeString(str2);
        ClassLoader classLoader = n1.q.f3001a;
        E.writeInt(z5 ? 1 : 0);
        n1.q.c(E, e7Var);
        Parcel F = F(E, 14);
        ArrayList createTypedArrayList = F.createTypedArrayList(y6.CREATOR);
        F.recycle();
        return createTypedArrayList;
    }

    @Override // p1.e3
    public final byte[] z(k kVar, String str) {
        Parcel E = E();
        n1.q.c(E, kVar);
        E.writeString(str);
        Parcel F = F(E, 9);
        byte[] createByteArray = F.createByteArray();
        F.recycle();
        return createByteArray;
    }
}
