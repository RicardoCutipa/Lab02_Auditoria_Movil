package j2;

import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import java.util.concurrent.ExecutionException;
import javax.annotation.concurrent.GuardedBy;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: g  reason: collision with root package name */
    public static int f2043g;

    /* renamed from: h  reason: collision with root package name */
    public static PendingIntent f2044h;

    /* renamed from: b  reason: collision with root package name */
    public final Context f2046b;

    /* renamed from: c  reason: collision with root package name */
    public final k f2047c;
    public Messenger e;

    /* renamed from: f  reason: collision with root package name */
    public b0 f2049f;
    @GuardedBy("responseCallbacks")

    /* renamed from: a  reason: collision with root package name */
    public final d.f<String, s1.i<Bundle>> f2045a = new d.f<>();

    /* renamed from: d  reason: collision with root package name */
    public Messenger f2048d = new Messenger(new p(this, Looper.getMainLooper()));

    public n(Context context, k kVar) {
        this.f2046b = context;
        this.f2047c = kVar;
    }

    public final Bundle a(Bundle bundle) {
        int i6;
        int i7;
        PackageInfo a6;
        k kVar = this.f2047c;
        synchronized (kVar) {
            if (kVar.f2037d == 0 && (a6 = kVar.a("com.google.android.gms")) != null) {
                kVar.f2037d = a6.versionCode;
            }
            i6 = kVar.f2037d;
        }
        if (i6 >= 12000000) {
            d a7 = d.a(this.f2046b);
            synchronized (a7) {
                i7 = a7.f2004d;
                a7.f2004d = i7 + 1;
            }
            try {
                return (Bundle) s1.k.a(a7.b(new h(i7, bundle, 1)));
            } catch (InterruptedException | ExecutionException e) {
                Log.isLoggable("FirebaseInstanceId", 3);
                if (!(e.getCause() instanceof i) || ((i) e.getCause()).f2029a != 4) {
                    return null;
                }
                Bundle c6 = c(bundle);
                if (c6 != null && c6.containsKey("google.messenger")) {
                    Bundle c7 = c(bundle);
                    if (c7 != null && c7.containsKey("google.messenger")) {
                        return null;
                    }
                    return c7;
                }
                return c6;
            }
        }
        Bundle c8 = c(bundle);
        if (c8 != null && c8.containsKey("google.messenger")) {
            Bundle c9 = c(bundle);
            if (c9 != null && c9.containsKey("google.messenger")) {
                return null;
            }
            return c9;
        }
        return c8;
    }

    public final void b(String str, Bundle bundle) {
        String str2;
        synchronized (this.f2045a) {
            s1.i<Bundle> remove = this.f2045a.remove(str);
            if (remove == null) {
                String valueOf = String.valueOf(str);
                if (valueOf.length() != 0) {
                    str2 = "Missing callback for ".concat(valueOf);
                } else {
                    str2 = new String("Missing callback for ");
                }
                Log.w("FirebaseInstanceId", str2);
                return;
            }
            remove.a(bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle c(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.n.c(android.os.Bundle):android.os.Bundle");
    }
}
