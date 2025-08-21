package j2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2034a;
    @GuardedBy("this")

    /* renamed from: b  reason: collision with root package name */
    public String f2035b;
    @GuardedBy("this")

    /* renamed from: c  reason: collision with root package name */
    public String f2036c;
    @GuardedBy("this")

    /* renamed from: d  reason: collision with root package name */
    public int f2037d;
    @GuardedBy("this")
    public int e = 0;

    public k(Context context) {
        this.f2034a = context;
    }

    public static String b(u1.c cVar) {
        cVar.a();
        String str = cVar.f4490c.e;
        if (str != null) {
            return str;
        }
        cVar.a();
        String str2 = cVar.f4490c.f4500b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] split = str2.split(":");
        if (split.length < 2) {
            return null;
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public final PackageInfo a(String str) {
        try {
            return this.f2034a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(valueOf.length() + 23);
            sb.append("Failed to find package ");
            sb.append(valueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }

    public final synchronized int c() {
        int i6 = this.e;
        if (i6 != 0) {
            return i6;
        }
        PackageManager packageManager = this.f2034a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            return 0;
        }
        if (!e1.e.a()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && queryIntentServices.size() > 0) {
                this.e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && queryBroadcastReceivers.size() > 0) {
            this.e = 2;
            return 2;
        }
        Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
        if (e1.e.a()) {
            this.e = 2;
        } else {
            this.e = 1;
        }
        return this.e;
    }

    public final synchronized void d() {
        PackageInfo a6 = a(this.f2034a.getPackageName());
        if (a6 != null) {
            this.f2035b = Integer.toString(a6.versionCode);
            this.f2036c = a6.versionName;
        }
    }
}
