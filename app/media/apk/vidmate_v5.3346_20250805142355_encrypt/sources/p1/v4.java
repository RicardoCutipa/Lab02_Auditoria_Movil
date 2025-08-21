package p1;

import android.content.SharedPreferences;
import java.io.FileOutputStream;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class v4 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3979a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3980b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f3981c;

    public /* synthetic */ v4(int i6, Object obj, Object obj2) {
        this.f3979a = i6;
        this.f3980b = obj;
        this.f3981c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f3979a) {
            case 0:
                ((q4) this.f3981c).f3883a.I();
                return ((q4) this.f3981c).f3883a.D().E(((e7) this.f3980b).f3518a);
            case 1:
                t2.f fVar = (t2.f) this.f3981c;
                com.google.firebase.remoteconfig.internal.b bVar = ((t2.a) this.f3980b).f4443g;
                synchronized (bVar.f1027b) {
                    SharedPreferences.Editor edit = bVar.f1026a.edit();
                    fVar.getClass();
                    edit.putLong("fetch_timeout_in_seconds", 60L).putLong("minimum_fetch_interval_in_seconds", fVar.f4446a).commit();
                }
                return null;
            default:
                u2.d dVar = (u2.d) this.f3981c;
                u2.f fVar2 = ((u2.c) this.f3980b).f4511b;
                synchronized (fVar2) {
                    FileOutputStream openFileOutput = fVar2.f4524a.openFileOutput(fVar2.f4525b, 0);
                    openFileOutput.write(dVar.toString().getBytes("UTF-8"));
                    openFileOutput.close();
                }
                return null;
        }
    }

    public v4(q4 q4Var, e7 e7Var) {
        this.f3979a = 0;
        this.f3981c = q4Var;
        this.f3980b = e7Var;
    }
}
