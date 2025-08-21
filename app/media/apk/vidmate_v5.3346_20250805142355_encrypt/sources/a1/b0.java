package a1;

import android.os.IBinder;
import android.os.Parcel;
import h1.a;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class b0 extends l1.b implements a0 {
    public b0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // a1.a0
    public final h1.a b() {
        Parcel F = F(E(), 1);
        h1.a F2 = a.AbstractBinderC0025a.F(F.readStrongBinder());
        F.recycle();
        return F2;
    }

    @Override // a1.a0
    public final int c() {
        Parcel F = F(E(), 2);
        int readInt = F.readInt();
        F.recycle();
        return readInt;
    }
}
