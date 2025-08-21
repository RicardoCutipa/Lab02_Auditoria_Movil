package f3;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.nemo.vidmate.shadow.service.remote;
/* compiled from: remote.java */
/* loaded from: classes.dex */
public final class k implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o4.a f1330a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ remote f1331b;

    public k(remote remoteVar, o4.a aVar) {
        this.f1331b = remoteVar;
        this.f1330a = aVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f1331b.f();
        this.f1330a.e(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f1331b.f();
        this.f1330a.b();
    }
}
