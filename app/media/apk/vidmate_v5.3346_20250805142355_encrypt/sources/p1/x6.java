package p1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class x6 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4055a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4056b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4057c;

    public x6(Context context, Intent intent) {
        this.f4056b = context;
        this.f4057c = intent;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        ServiceInfo serviceInfo;
        String str2;
        String str3;
        int i6;
        ComponentName startService;
        switch (this.f4055a) {
            case 0:
                return ((v6) this.f4057c).A((e7) this.f4056b).p();
            default:
                Context context = (Context) this.f4056b;
                Object obj = j2.b.f1993c;
                j2.o a6 = j2.o.a();
                a6.getClass();
                Log.isLoggable("FirebaseInstanceId", 3);
                a6.f2053d.offer((Intent) this.f4057c);
                Intent intent = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent.setPackage(context.getPackageName());
                synchronized (a6) {
                    str = a6.f2050a;
                    if (str == null) {
                        ResolveInfo resolveService = context.getPackageManager().resolveService(intent, 0);
                        if (resolveService != null && (serviceInfo = resolveService.serviceInfo) != null) {
                            if (context.getPackageName().equals(serviceInfo.packageName) && (str2 = serviceInfo.name) != null) {
                                if (str2.startsWith(".")) {
                                    String valueOf = String.valueOf(context.getPackageName());
                                    String valueOf2 = String.valueOf(serviceInfo.name);
                                    if (valueOf2.length() != 0) {
                                        str3 = valueOf.concat(valueOf2);
                                    } else {
                                        str3 = new String(valueOf);
                                    }
                                    a6.f2050a = str3;
                                } else {
                                    a6.f2050a = serviceInfo.name;
                                }
                                str = a6.f2050a;
                            }
                            str = null;
                        }
                        str = null;
                    }
                }
                if (str != null) {
                    if (Log.isLoggable("FirebaseInstanceId", 3) && str.length() != 0) {
                        "Restricting intent to a specific service: ".concat(str);
                    }
                    intent.setClassName(context.getPackageName(), str);
                }
                try {
                    if (a6.b(context)) {
                        startService = j2.w.a(context, intent);
                    } else {
                        startService = context.startService(intent);
                    }
                    if (startService == null) {
                        i6 = 404;
                    } else {
                        i6 = -1;
                    }
                } catch (IllegalStateException unused) {
                    i6 = 402;
                } catch (SecurityException unused2) {
                    i6 = 401;
                }
                return Integer.valueOf(i6);
        }
    }

    public x6(v6 v6Var, e7 e7Var) {
        this.f4057c = v6Var;
        this.f4056b = e7Var;
    }
}
