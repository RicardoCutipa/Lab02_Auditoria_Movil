package j2;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2013a;

    /* renamed from: b  reason: collision with root package name */
    public final e f2014b;

    public /* synthetic */ f(e eVar, int i6) {
        this.f2013a = i6;
        this.f2014b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2013a) {
            case 0:
                e eVar = this.f2014b;
                synchronized (eVar) {
                    if (eVar.f2006a == 1) {
                        eVar.a(1, "Timed out while binding");
                    }
                }
                return;
            default:
                e eVar2 = this.f2014b;
                while (true) {
                    synchronized (eVar2) {
                        if (eVar2.f2006a == 2) {
                            if (eVar2.f2009d.isEmpty()) {
                                eVar2.c();
                                return;
                            }
                            j<?> jVar = (j) eVar2.f2009d.poll();
                            eVar2.e.put(jVar.f2030a, jVar);
                            eVar2.f2010f.f2002b.schedule(new z0.k(eVar2, jVar, 13), 30L, TimeUnit.SECONDS);
                            Log.isLoggable("MessengerIpcClient", 3);
                            Context context = eVar2.f2010f.f2001a;
                            Messenger messenger = eVar2.f2007b;
                            Message obtain = Message.obtain();
                            obtain.what = jVar.f2032c;
                            obtain.arg1 = jVar.f2030a;
                            obtain.replyTo = messenger;
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("oneWay", jVar.c());
                            bundle.putString("pkg", context.getPackageName());
                            bundle.putBundle("data", jVar.f2033d);
                            obtain.setData(bundle);
                            try {
                                p.f fVar = eVar2.f2008c;
                                Object obj = fVar.f3347b;
                                if (((Messenger) obj) != null) {
                                    ((Messenger) obj).send(obtain);
                                } else {
                                    Object obj2 = fVar.f3348c;
                                    if (((b0) obj2) != null) {
                                        Messenger messenger2 = ((b0) obj2).f1997a;
                                        messenger2.getClass();
                                        messenger2.send(obtain);
                                    } else {
                                        throw new IllegalStateException("Both messengers are null");
                                        break;
                                    }
                                }
                            } catch (RemoteException e) {
                                eVar2.a(2, e.getMessage());
                            }
                        } else {
                            return;
                        }
                    }
                }
        }
    }
}
