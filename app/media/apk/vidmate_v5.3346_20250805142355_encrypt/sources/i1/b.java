package i1;

import android.os.IBinder;
import android.os.Parcel;
import h1.a;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class b extends l1.b implements c {
    public b(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    @Override // i1.c
    public final h1.a d(h1.b bVar, String str, int i6) {
        Parcel E = E();
        int i7 = l1.c.f2247a;
        E.writeStrongBinder(bVar);
        E.writeString(str);
        E.writeInt(i6);
        Parcel F = F(E, 4);
        h1.a F2 = a.AbstractBinderC0025a.F(F.readStrongBinder());
        F.recycle();
        return F2;
    }

    @Override // i1.c
    public final int j(h1.b bVar, String str, boolean z5) {
        Parcel E = E();
        int i6 = l1.c.f2247a;
        E.writeStrongBinder(bVar);
        E.writeString(str);
        E.writeInt(z5 ? 1 : 0);
        Parcel F = F(E, 5);
        int readInt = F.readInt();
        F.recycle();
        return readInt;
    }

    @Override // i1.c
    public final h1.a o(h1.b bVar, String str, int i6) {
        Parcel E = E();
        int i7 = l1.c.f2247a;
        E.writeStrongBinder(bVar);
        E.writeString(str);
        E.writeInt(i6);
        Parcel F = F(E, 2);
        h1.a F2 = a.AbstractBinderC0025a.F(F.readStrongBinder());
        F.recycle();
        return F2;
    }

    @Override // i1.c
    public final int t(h1.b bVar, String str, boolean z5) {
        Parcel E = E();
        int i6 = l1.c.f2247a;
        E.writeStrongBinder(bVar);
        E.writeString(str);
        E.writeInt(z5 ? 1 : 0);
        Parcel F = F(E, 3);
        int readInt = F.readInt();
        F.recycle();
        return readInt;
    }

    @Override // i1.c
    public final int u() {
        Parcel F = F(E(), 6);
        int readInt = F.readInt();
        F.recycle();
        return readInt;
    }
}
