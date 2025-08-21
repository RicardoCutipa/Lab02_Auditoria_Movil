package f3;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
/* compiled from: vidmate.java */
/* loaded from: classes.dex */
public final class l implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o4.a f1332a;

    public l(o4.a aVar) {
        this.f1332a = aVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f1332a.e(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f1332a.b();
    }
}
