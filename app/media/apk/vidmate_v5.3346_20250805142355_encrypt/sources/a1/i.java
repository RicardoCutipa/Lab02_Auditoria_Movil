package a1;

import a1.b;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public abstract class i extends l1.a {
    public i() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // l1.a
    public final boolean E(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                int readInt = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                t tVar = (t) l1.c.a(parcel, t.CREATOR);
                b.i iVar = (b.i) this;
                n.h(iVar.f32a, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
                n.g(tVar);
                iVar.f32a.getClass();
                Bundle bundle = tVar.f78a;
                n.h(iVar.f32a, "onPostInitComplete can be called only once per call to getRemoteService");
                b bVar = iVar.f32a;
                int i7 = iVar.f33b;
                b.f fVar = bVar.e;
                fVar.sendMessage(fVar.obtainMessage(1, i7, -1, new b.j(readInt, readStrongBinder, bundle)));
                iVar.f32a = null;
            } else {
                parcel.readInt();
                Bundle bundle2 = (Bundle) l1.c.a(parcel, Bundle.CREATOR);
                Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
            }
        } else {
            b.i iVar2 = (b.i) this;
            n.h(iVar2.f32a, "onPostInitComplete can be called only once per call to getRemoteService");
            b bVar2 = iVar2.f32a;
            int i8 = iVar2.f33b;
            b.f fVar2 = bVar2.e;
            fVar2.sendMessage(fVar2.obtainMessage(1, i8, -1, new b.j(parcel.readInt(), parcel.readStrongBinder(), (Bundle) l1.c.a(parcel, Bundle.CREATOR))));
            iVar2.f32a = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
