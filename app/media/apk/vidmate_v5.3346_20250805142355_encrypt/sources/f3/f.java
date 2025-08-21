package f3;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: RemoteAsyncBinder.java */
/* loaded from: classes.dex */
public final class f extends e3.b {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f1318b = 0;

    @Override // e3.b, android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 == 1) {
            o4.a<IBinder> aVar = this.f1196a;
            if (aVar == null) {
                return false;
            }
            parcel.enforceInterface("com.nemo.vidmate.download.service.IDownloadInf");
            aVar.d(new d4.f(new y2.d(2, parcel.readStrongBinder()), new l.d(7)));
            return true;
        }
        return super.onTransact(i6, parcel, parcel2, i7);
    }
}
