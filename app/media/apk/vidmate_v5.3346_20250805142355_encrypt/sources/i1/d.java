package i1;

import android.os.IBinder;
import android.os.Parcel;
import h1.a;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class d extends l1.b implements e {
    public d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    @Override // i1.e
    public final h1.a e(h1.b bVar, String str, int i6, h1.b bVar2) {
        Parcel E = E();
        int i7 = l1.c.f2247a;
        E.writeStrongBinder(bVar);
        E.writeString(str);
        E.writeInt(i6);
        E.writeStrongBinder(bVar2);
        Parcel F = F(E, 3);
        h1.a F2 = a.AbstractBinderC0025a.F(F.readStrongBinder());
        F.recycle();
        return F2;
    }

    @Override // i1.e
    public final h1.a q(h1.b bVar, String str, int i6, h1.b bVar2) {
        Parcel E = E();
        int i7 = l1.c.f2247a;
        E.writeStrongBinder(bVar);
        E.writeString(str);
        E.writeInt(i6);
        E.writeStrongBinder(bVar2);
        Parcel F = F(E, 2);
        h1.a F2 = a.AbstractBinderC0025a.F(F.readStrongBinder());
        F.recycle();
        return F2;
    }
}
